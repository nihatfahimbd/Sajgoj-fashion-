const fs = require('fs');
const path = require('path');
let esbuild;
try {
  esbuild = require('esbuild');
} catch (e) {
  console.log('📦 esbuild not found, installing automatically...');
  require('child_process').execSync('npm install --no-audit --no-fund esbuild', { stdio: 'inherit' });
  esbuild = require('esbuild');
}

console.log('⚡ Starting high-performance production build for Cloudflare...');

if (!fs.existsSync('public')) {
  fs.mkdirSync('public', { recursive: true });
}

// 1. Read index.html
const rawHtml = fs.readFileSync('index.html', 'utf8');

const startTag = '<script type="text/babel">';
const endTag = '</script>';
const startIndex = rawHtml.indexOf(startTag);
const endIndex = rawHtml.lastIndexOf(endTag);

if (startIndex === -1 || endIndex === -1) {
  console.error('❌ Could not locate <script type="text/babel"> block in index.html');
  process.exit(1);
}

const beforeScript = rawHtml.substring(0, startIndex);
const jsxCode = rawHtml.substring(startIndex + startTag.length, endIndex);
const afterScript = rawHtml.substring(endIndex + endTag.length);

console.log(`📦 Transpiling and minifying ${jsxCode.length} bytes of React JSX with esbuild...`);
const t0 = Date.now();

// 2. Pre-compile JSX -> Minified JS AOT (Ahead-of-Time)
const result = esbuild.transformSync(jsxCode, {
  loader: 'jsx',
  minify: true,
  target: 'es2020',
  jsxFactory: 'React.createElement',
  jsxFragment: 'React.Fragment'
});

const t1 = Date.now();
console.log(`⚡ Pre-compilation completed in ${t1 - t0}ms. Output: ${result.code.length} bytes.`);

// Write compiled JS
fs.writeFileSync(path.join('public', 'app.min.js'), result.code);

// 2b. Bundle Framer Motion for browser global (window.FramerMotion) sharing window.React / window.ReactDOM
async function bundleFramerMotion() {
  const fmEntry = `
    import * as FM from 'framer-motion';
    if (typeof window !== 'undefined') {
      window.FramerMotion = FM;
      window.Motion = FM;
    }
    export default FM;
  `;
  const reactShimPlugin = {
    name: 'react-global-shim',
    setup(build) {
      build.onResolve({ filter: /^(react|react-dom|react\/jsx-runtime|react\/jsx-dev-runtime|react-dom\/client)$/ }, (args) => ({
        path: args.path,
        namespace: 'react-global-shim'
      }));
      build.onLoad({ filter: /.*/, namespace: 'react-global-shim' }, (args) => {
        if (args.path === 'react') {
          return {
            contents: `const R = window.React; module.exports = R;`,
            loader: 'js'
          };
        }
        if (args.path === 'react-dom' || args.path === 'react-dom/client') {
          return {
            contents: `const RD = window.ReactDOM; module.exports = RD;`,
            loader: 'js'
          };
        }
        return {
          contents: `
            const R = window.React;
            export const Fragment = R.Fragment;
            export function jsx(type, props, key) {
              const p = key !== undefined ? { ...(props || {}), key } : (props || {});
              const { children, ...rest } = p;
              return children !== undefined
                ? R.createElement(type, rest, children)
                : R.createElement(type, rest);
            }
            export const jsxs = jsx;
            export const jsxDEV = jsx;
          `,
          loader: 'js'
        };
      });
    }
  };
  const fmOut = await esbuild.build({
    stdin: {
      contents: fmEntry,
      resolveDir: process.cwd(),
      loader: 'js'
    },
    bundle: true,
    minify: true,
    format: 'iife',
    target: 'es2020',
    platform: 'browser',
    define: { 'process.env.NODE_ENV': '"production"' },
    plugins: [reactShimPlugin],
    write: false
  });
  const fmCode = fmOut.outputFiles[0].text;
  fs.writeFileSync('framer-motion.min.js', fmCode);
  fs.writeFileSync(path.join('public', 'framer-motion.min.js'), fmCode);
  console.log(`🎬 Bundled framer-motion.min.js (${fmCode.length} bytes)`);
}

(async () => {
  await bundleFramerMotion();

  // 3. Transform HTML for ultra-fast loading:
  // - Remove Babel-standalone entirely (saving ~4.5 MB!)
  // - Replace inline JSX script with <script src="./app.min.js" defer></script>
  // - Add defer to heavy secondary scripts (qrcodejs, jsQR, jspdf)
  let optimizedHead = beforeScript
    .replace(/<script\s+src="[^"]*babel-standalone[^"]*"><\/script>/gi, '')
    .replace(/<script\s+src="([^"]*qrcode[^"]*)"><\/script>/gi, '<script src="$1" defer></script>')
    .replace(/<script\s+src="([^"]*jsqr[^"]*)"><\/script>/gi, '<script src="$1" defer></script>')
    .replace(/<script\s+src="([^"]*jspdf[^"]*)"><\/script>/gi, '<script src="$1" defer></script>');

  const optimizedHtml = optimizedHead + '<script src="./app.min.js" defer></script>' + afterScript;

  // Write public/index.html and public/200.html
  fs.writeFileSync(path.join('public', 'index.html'), optimizedHtml);
  fs.writeFileSync(path.join('public', '200.html'), optimizedHtml);

  // 4. Sync PWA files & icons
  ['manifest.webmanifest', 'pwa-512x512.png', 'pwa-192x192.png', 'apple-touch-icon.png', 'favicon.png', 'favicon.ico', 'logo.png', 'framer-motion.min.js'].forEach(file => {
    if (fs.existsSync(file)) {
      fs.copyFileSync(file, path.join('public', file));
    }
  });

  // 5. Update and sync Service Worker to public/sw.js and ensure app.min.js is precached
  if (fs.existsSync('sw.js')) {
    let swContent = fs.readFileSync('sw.js', 'utf8');
    if (!swContent.includes('./app.min.js')) {
      swContent = swContent.replace("'./200.html',", "'./200.html',\n  './app.min.js',");
    }
    fs.writeFileSync(path.join('public', 'sw.js'), swContent);
  } else if (fs.existsSync('public/sw.js')) {
    let swContent = fs.readFileSync('public/sw.js', 'utf8');
    if (!swContent.includes('./app.min.js')) {
      swContent = swContent.replace("'./200.html',", "'./200.html',\n  './app.min.js',");
      fs.writeFileSync(path.join('public', 'sw.js'), swContent);
    }
  }

  // 6. Generate standalone crawlable legal/compliance pages, /pages directory, sitemap.xml & robots.txt
  const { generateStaticPages } = require('./generate-static-pages');
  generateStaticPages('public');

  // 7. Ensure no invalid _redirects file
  if (fs.existsSync('public/_redirects')) fs.unlinkSync('public/_redirects');
  if (fs.existsSync('_redirects')) fs.unlinkSync('_redirects');

  console.log('✅ Ultra-fast production build complete! Babel removed, JS pre-compiled & minified.');
})().catch((err) => {
  console.error('❌ Build failed:', err);
  process.exit(1);
});
