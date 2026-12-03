const CANONICAL_ALIAS_MAP = {
  "/privacy": "/privacy-policy/",
  "/privacy.html": "/privacy-policy/",
  "/privacy-policy.html": "/privacy-policy/",
  "/terms": "/terms-and-conditions/",
  "/terms.html": "/terms-and-conditions/",
  "/terms-of-service": "/terms-and-conditions/",
  "/tos": "/terms-and-conditions/",
  "/terms-and-conditions.html": "/terms-and-conditions/",
  "/about": "/about-us/",
  "/about.html": "/about-us/",
  "/about-us.html": "/about-us/",
  "/contact": "/contact-us/",
  "/contact.html": "/contact-us/",
  "/contact-us.html": "/contact-us/",
  "/user-data-deletion": "/data-deletion/",
  "/data-deletion.html": "/data-deletion/",
  "/return-policy": "/refund-policy/",
  "/refund-policy.html": "/refund-policy/",
  "/delivery-policy": "/shipping-policy/",
  "/shipping-policy.html": "/shipping-policy/",
  "/exchange": "/exchange-policy/",
  "/exchange-policy.html": "/exchange-policy/",
  "/cancellation": "/cancellation-policy/",
  "/cancellation-policy.html": "/cancellation-policy/",
  "/cookies": "/cookie-policy/",
  "/cookie-policy.html": "/cookie-policy/",
  "/payment": "/payment-policy/",
  "/payment-policy.html": "/payment-policy/",
  "/faq.html": "/faq/",
  "/all-pages": "/pages/",
  "/links": "/pages/"
};

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    const lowerPath = url.pathname.toLowerCase();
    const normalizedPath = lowerPath.length > 1 && lowerPath.endsWith("/")
      ? lowerPath.slice(0, -1)
      : lowerPath;

    // 0. CORS Preflight & Gemini Vision Product Description Endpoint (POST /api/ai-describe)
    if (normalizedPath === "/api/ai-describe") {
      const corsHeaders = {
        "access-control-allow-origin": "*",
        "access-control-allow-methods": "POST, OPTIONS",
        "access-control-allow-headers": "content-type, x-gemini-key"
      };
      if (request.method === "OPTIONS") {
        return new Response(null, { status: 204, headers: corsHeaders });
      }
      if (request.method !== "POST") {
        return new Response(JSON.stringify({ error: "Method not allowed" }), {
          status: 405,
          headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
        });
      }
      try {
        const body = await request.json();

        // Fast CORS-free image-to-base64 bridge for Web Firebase AI Logic Vision
        if (body?.fetchImageOnly) {
          const targetUrl = String(body?.imageUrl || "").trim();
          if (!targetUrl.startsWith("http://") && !targetUrl.startsWith("https://")) {
            return new Response(JSON.stringify({ ok: false }), {
              status: 200,
              headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
            });
          }
          try {
            const imgRes = await fetch(targetUrl, { headers: { "user-agent": "Mozilla/5.0" } });
            if (imgRes.ok) {
              const contentType = (imgRes.headers.get("content-type") || "image/jpeg").split(";")[0].trim();
              if (contentType.startsWith("image/")) {
                const buf = await imgRes.arrayBuffer();
                if (buf.byteLength > 0 && buf.byteLength <= 8_000_000) {
                  const bytes = new Uint8Array(buf);
                  let binary = "";
                  const chunk = 0x8000;
                  for (let i = 0; i < bytes.length; i += chunk) {
                    binary += String.fromCharCode.apply(null, bytes.subarray(i, i + chunk));
                  }
                  return new Response(JSON.stringify({ ok: true, mimeType: contentType, base64: btoa(binary) }), {
                    status: 200,
                    headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
                  });
                }
              }
            }
          } catch (_) {}
          return new Response(JSON.stringify({ ok: false }), {
            status: 200,
            headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
          });
        }

        const apiKey = (env?.GEMINI_API_KEY || request.headers.get("x-gemini-key") || body?.geminiApiKey || "").trim();
        if (!apiKey) {
          return new Response(JSON.stringify({
            error: "MISSING_API_KEY",
            message: "Worker GEMINI_API_KEY সেট করা নেই।"
          }), {
            status: 400,
            headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
          });
        }

        const pName = String(body?.productName || "").trim();
        const category = String(body?.category || "").trim();
        const brand = String(body?.brand || "").trim();
        const regularPrice = Number(body?.price || 0);
        const offerPrice = Number(body?.offerPrice || 0);
        const colors = Array.isArray(body?.colors) ? body.colors.filter(Boolean) : [];
        const sizes = Array.isArray(body?.sizes) ? body.sizes.filter(Boolean) : [];
        const ageGroups = Array.isArray(body?.ageGroups) ? body.ageGroups.filter(Boolean) : [];
        const imageInput = String(body?.imageBase64 || body?.imageUrl || "").trim();

        const aiCfg = body?.aiSettings || {};
        const whyTitle = String(aiCfg.aiSectionTitle || "কেন কিনবেন আমাদের থেকে?").trim() || "কেন কিনবেন আমাদের থেকে?";
        const trustPoints = String(aiCfg.aiTrustPoints || "১০০% অরিজিনাল ও প্রিমিয়াম কোয়ালিটি নিশ্চিত\nছবির সাথে হুবহু মিল ও নিখুঁত ফিনিশিং\nসারা বাংলাদেশে দ্রুত ও নিরাপদ হোম ডেলিভারি\nক্যাশ অন ডেলিভারি (COD) ও সহজ এক্সচেঞ্জ সুবিধা").trim();
        const toneStyle = String(aiCfg.aiToneStyle || "আকর্ষণীয় ও প্রফেশনাল").trim();
        const closingCta = String(aiCfg.aiClosingCta || "স্টক সীমিত — পছন্দ হলে দেরি না করে এখনই অর্ডার কনফার্ম করুন!").trim();
        const extraPrompt = String(aiCfg.aiExtraPrompt || "").trim();

        let inlineImagePart = null;
        if (imageInput.startsWith("data:image/")) {
          const commaIdx = imageInput.indexOf(",");
          if (commaIdx > 0) {
            const meta = imageInput.slice(5, commaIdx);
            const mimeType = meta.split(";")[0] || "image/jpeg";
            const base64Data = imageInput.slice(commaIdx + 1).trim();
            if (base64Data.length > 20 && base64Data.length < 14_000_000) {
              inlineImagePart = { inline_data: { mime_type: mimeType, data: base64Data } };
            }
          }
        } else if (imageInput.startsWith("http://") || imageInput.startsWith("https://")) {
          try {
            const imgRes = await fetch(imageInput, { headers: { "user-agent": "Mozilla/5.0" } });
            if (imgRes.ok) {
              const contentType = (imgRes.headers.get("content-type") || "image/jpeg").split(";")[0].trim();
              if (contentType.startsWith("image/")) {
                const buf = await imgRes.arrayBuffer();
                if (buf.byteLength > 0 && buf.byteLength <= 8_000_000) {
                  const bytes = new Uint8Array(buf);
                  let binary = "";
                  const chunk = 0x8000;
                  for (let i = 0; i < bytes.length; i += chunk) {
                    binary += String.fromCharCode.apply(null, bytes.subarray(i, i + chunk));
                  }
                  inlineImagePart = { inline_data: { mime_type: contentType, data: btoa(binary) } };
                }
              }
            }
          } catch (_) {
            // Proceed gracefully with text details if external image host blocks fetch
          }
        }

        const promptLines = [
          "You are an elite Bangladeshi e-commerce conversion copywriter for SAJGOJ FASHION.",
          "Your job is to write a deeply persuasive, attractive, trustworthy Bengali product description that makes customers excited to buy immediately.",
          `Writing Tone/Style: ${toneStyle}`,
          "",
          "PRODUCT INFORMATION:",
          pName ? `- Product Name: ${pName}` : "- Product Name: Infer accurately from the attached product photo",
          category ? `- Category: ${category}` : "",
          brand && brand !== "No Brand" ? `- Brand: ${brand}` : "",
          regularPrice > 0 ? `- Regular Price: ৳${regularPrice}` : "",
          offerPrice > 0 && offerPrice < regularPrice ? `- Special Offer Price: ৳${offerPrice}` : "",
          colors.length ? `- Colors: ${colors.join(", ")}` : "",
          sizes.length ? `- Sizes: ${sizes.join(", ")}` : "",
          ageGroups.length ? `- Age Groups: ${ageGroups.join(", ")}` : "",
          inlineImagePart ? "- IMAGE ATTACHED: Carefully inspect the product image! Describe exact visual details you actually see—such as color shades, design motifs, fabric/stone/pearl texture, border/workmanship, elegance, and which occasions/outfits it suits best. Do NOT invent false specifications not visible in the image or details." : "",
          "",
          "STRICT OUTPUT STRUCTURE IN BENGALI (Plain clean text with tasteful emojis, NO markdown # or ** bold syntax so it looks clean inside e-commerce description boxes):",
          "1. Catchy 1-line Emotional Hook / Tagline tailored specifically to this exact product.",
          "2. Engaging 3-4 line Product Story & Visual Details paragraph describing look, feel, craftsmanship, comfort, and best occasions (e.g., বিয়ে, দাওয়াত, উৎসব বা দৈনন্দিন ফ্যাশন).",
          "3. Blank line, then exact section headline:",
          `✨ ${whyTitle}`,
          "Under this headline, write 4-5 crisp, high-converting bullet points (using ✔ or •) that specifically combine THIS product's standout advantages with these brand trust promises:",
          trustPoints,
          closingCta ? `4. Blank line, then finish with an inspiring closing call-to-action line inspired by: "${closingCta}"` : "",
          extraPrompt ? `5. Special Admin Instructions to follow: ${extraPrompt}` : "",
          "Output ONLY the final ready-to-publish Bengali product description text."
        ].filter(Boolean).join("\n");

        const parts = [];
        if (inlineImagePart) parts.push(inlineImagePart);
        parts.push({ text: promptLines });

        const modelsToTry = ["gemini-2.5-flash", "gemini-2.0-flash"];
        let generatedText = "";
        let lastErrText = "";

        for (const modelId of modelsToTry) {
          const geminiRes = await fetch(
            `https://generativelanguage.googleapis.com/v1beta/models/${modelId}:generateContent?key=${encodeURIComponent(apiKey)}`,
            {
              method: "POST",
              headers: { "content-type": "application/json" },
              body: JSON.stringify({
                contents: [{ role: "user", parts }],
                generationConfig: { temperature: 0.78, maxOutputTokens: 1024 }
              })
            }
          );
          const data = await geminiRes.json().catch(() => ({}));
          if (geminiRes.ok) {
            generatedText = (data?.candidates?.[0]?.content?.parts || [])
              .map(p => p?.text || "")
              .join("\n")
              .trim();
            if (generatedText) break;
          } else {
            lastErrText = data?.error?.message || `HTTP ${geminiRes.status}`;
            if (geminiRes.status !== 404) break;
          }
        }

        if (!generatedText) {
          return new Response(JSON.stringify({
            error: "GEMINI_API_ERROR",
            message: lastErrText || "Gemini থেকে বিবরণ পাওয়া যায়নি। API Key বা ইন্টারনেট যাচাই করুন।"
          }), {
            status: 502,
            headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
          });
        }

        return new Response(JSON.stringify({
          description: generatedText,
          usedImage: Boolean(inlineImagePart)
        }), {
          status: 200,
          headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
        });
      } catch (err) {
        return new Response(JSON.stringify({
          error: "SERVER_ERROR",
          message: err?.message || "AI বিবরণ তৈরিতে সমস্যা হয়েছে।"
        }), {
          status: 500,
          headers: { ...corsHeaders, "content-type": "application/json;charset=UTF-8" }
        });
      }
    }

    // 1. Meta / Facebook Developer App Data Deletion Callback (POST /data-deletion)
    if (request.method === "POST" && (normalizedPath === "/data-deletion" || normalizedPath === "/user-data-deletion")) {
      const code = `SAJGOJ-DEL-${Date.now().toString(36).toUpperCase()}-${Math.random().toString(36).slice(2, 6).toUpperCase()}`;
      const statusUrl = `${url.origin}/data-deletion?code=${encodeURIComponent(code)}`;
      return new Response(
        JSON.stringify({ url: statusUrl, confirmation_code: code }),
        {
          status: 200,
          headers: {
            "content-type": "application/json;charset=UTF-8",
            "access-control-allow-origin": "*"
          }
        }
      );
    }

    // 2. POS and Admin routes
    if (lowerPath === "/pos" || lowerPath === "/pos.html") {
      return Response.redirect(`${url.origin}/pos/${url.search || ""}`, 302);
    }
    if (normalizedPath === "/admin" || normalizedPath === "/login" || normalizedPath === "/backend") {
      return Response.redirect(`${url.origin}/#admin`, 302);
    }

    // 3. Clean direct 200 OK static serving for legal/policy aliases (no redirect loops for Facebook/Google bots)
    const canonicalAssetPath = CANONICAL_ALIAS_MAP[normalizedPath];
    if (canonicalAssetPath && env.ASSETS) {
      const assetReq = new Request(`${url.origin}${canonicalAssetPath}`, {
        method: request.method === "HEAD" ? "HEAD" : "GET",
        headers: request.headers
      });
      return env.ASSETS.fetch(assetReq);
    }

    // 4. Static assets & SPA fallback for dynamic routes (/categories, /category/*, /products, /product/*, /checkout, /cart, /order-tracking, /offers)
    if (env.ASSETS) {
      return env.ASSETS.fetch(request);
    }

    return new Response("SAJGOJ FASHION is running", {
      headers: { "content-type": "text/html;charset=UTF-8" }
    });
  }
};
