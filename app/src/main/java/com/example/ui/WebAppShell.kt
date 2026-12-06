package com.example.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.Message
import android.print.PrintAttributes
import android.print.PrintManager
import android.provider.MediaStore
import android.util.Base64
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.PermissionRequest
import android.webkit.ServiceWorkerController
import android.webkit.URLUtil
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import kotlinx.coroutines.delay
import java.io.File

object SajgojWebConfig {
  const val HOME_URL = "https://sajgoj.nfbd.workers.dev/"
  const val HOST = "sajgoj.nfbd.workers.dev"

  fun resolveLaunchUrl(deepLinkUrl: String?, orderId: String?): String {
    val cleanUrl = deepLinkUrl?.trim().orEmpty()
    if (cleanUrl.isNotBlank()) {
      val parsed = runCatching { Uri.parse(cleanUrl) }.getOrNull()
      if (parsed != null && parsed.host?.equals(HOST, ignoreCase = true) == true) {
        return parsed.buildUpon().scheme("https").build().toString()
      }
    }
    val cleanOrder = orderId?.trim().orEmpty()
    if (cleanOrder.isNotBlank()) {
      return "$HOME_URL?order=${Uri.encode(cleanOrder)}"
    }
    return HOME_URL
  }

  fun shouldStayInWebView(uri: Uri?): Boolean {
    if (uri == null) return false
    val scheme = uri.scheme?.lowercase().orEmpty()
    if (scheme != "http" && scheme != "https") return false
    val host = uri.host?.lowercase().orEmpty()
    return host == HOST ||
      host.endsWith(".$HOST") ||
      host == "accounts.google.com" ||
      host == "accounts.youtube.com" ||
      host.endsWith(".firebaseapp.com") ||
      host.endsWith(".web.app") ||
      host.endsWith(".googleapis.com") ||
      host.endsWith(".gstatic.com") ||
      host == "www.google.com"
  }
}

private val BrandCream = Color(0xFFFFFDF9)
private val BrandMaroon = Color(0xFF6A0D1B)
private val BrandMaroonDeep = Color(0xFF470610)
private val BrandGold = Color(0xFFD4AF37)
private val BrandInk = Color(0xFF1F1617)
private val BrandMuted = Color(0xFF6B5B5D)

@Composable
fun SajgojWebAppScreen(
  deepLinkUrl: String?,
  deepLinkOrderId: String?,
  onConsumeDeepLinks: () -> Unit,
) {
  val context = LocalContext.current
  val lifecycleOwner = LocalLifecycleOwner.current

  var webViewRef by remember { mutableStateOf<WebView?>(null) }
  var popupWebView by remember { mutableStateOf<WebView?>(null) }

  var isInitialSplashVisible by remember { mutableStateOf(true) }
  var showSlowNetworkReload by remember { mutableStateOf(false) }
  var loadProgress by remember { mutableIntStateOf(5) }
  var isPageLoading by remember { mutableStateOf(true) }
  var hasMainFrameError by remember { mutableStateOf(false) }
  var canGoBack by remember { mutableStateOf(false) }
  var confirmExitPending by remember { mutableStateOf(false) }

  var pendingFileCallback by remember { mutableStateOf<ValueCallback<Array<Uri>>?>(null) }
  var pendingWebPermissionRequest by remember { mutableStateOf<PermissionRequest?>(null) }

  val initialTargetUrl = remember {
    SajgojWebConfig.resolveLaunchUrl(deepLinkUrl, deepLinkOrderId)
  }

  // Keep splash visible with live progress until storefront renders; show reload hint if slow, and guard against indefinite hang
  LaunchedEffect(isInitialSplashVisible) {
    if (isInitialSplashVisible) {
      showSlowNetworkReload = false
      delay(8000L)
      if (isInitialSplashVisible) {
        showSlowNetworkReload = true
      }
      delay(14000L)
      isInitialSplashVisible = false
    }
  }

  LaunchedEffect(confirmExitPending) {
    if (confirmExitPending) {
      delay(2000L)
      confirmExitPending = false
    }
  }

  // Handle incoming deep links when activity is already running
  LaunchedEffect(deepLinkUrl, deepLinkOrderId) {
    val activeWeb = webViewRef
    if (activeWeb != null && (!deepLinkUrl.isNullOrBlank() || !deepLinkOrderId.isNullOrBlank())) {
      val nextUrl = SajgojWebConfig.resolveLaunchUrl(deepLinkUrl, deepLinkOrderId)
      hasMainFrameError = false
      activeWeb.loadUrl(nextUrl)
      onConsumeDeepLinks()
    } else if (!deepLinkUrl.isNullOrBlank() || !deepLinkOrderId.isNullOrBlank()) {
      onConsumeDeepLinks()
    }
  }

  // Zero-permission Photo Picker (single & multiple) for images/videos
  val singleMediaPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia()
  ) { uri ->
    val callback = pendingFileCallback
    pendingFileCallback = null
    callback?.onReceiveValue(if (uri != null) arrayOf(uri) else null)
  }

  val multipleMediaPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickMultipleVisualMedia(10)
  ) { uris ->
    val callback = pendingFileCallback
    pendingFileCallback = null
    callback?.onReceiveValue(if (uris.isNotEmpty()) uris.toTypedArray() else null)
  }

  // Document/JSON/CSV picker for Admin backup imports
  val documentPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.OpenDocument()
  ) { uri ->
    val callback = pendingFileCallback
    pendingFileCallback = null
    callback?.onReceiveValue(if (uri != null) arrayOf(uri) else null)
  }

  val webPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestMultiplePermissions()
  ) { results ->
    val req = pendingWebPermissionRequest
    pendingWebPermissionRequest = null
    if (req != null) {
      val grantedResources = mutableListOf<String>()
      req.resources.forEach { res ->
        when (res) {
          PermissionRequest.RESOURCE_VIDEO_CAPTURE -> {
            if (results[Manifest.permission.CAMERA] == true ||
              ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
            ) {
              grantedResources += res
            }
          }
          PermissionRequest.RESOURCE_AUDIO_CAPTURE -> {
            if (results[Manifest.permission.RECORD_AUDIO] == true ||
              ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
            ) {
              grantedResources += res
            }
          }
        }
      }
      if (grantedResources.isNotEmpty()) {
        req.grant(grantedResources.toTypedArray())
      } else {
        req.deny()
        Toast.makeText(context, context.getString(R.string.web_permission_denied), Toast.LENGTH_SHORT).show()
      }
    }
  }

  // Sync WebView lifecycle & flush cookies cleanly
  DisposableEffect(lifecycleOwner, webViewRef) {
    val observer = LifecycleEventObserver { _, event ->
      when (event) {
        Lifecycle.Event.ON_RESUME -> {
          webViewRef?.onResume()
          CookieManager.getInstance().flush()
        }
        Lifecycle.Event.ON_PAUSE -> {
          CookieManager.getInstance().flush()
          webViewRef?.onPause()
        }
        Lifecycle.Event.ON_DESTROY -> {
          pendingFileCallback?.onReceiveValue(null)
          pendingFileCallback = null
          pendingWebPermissionRequest?.deny()
          pendingWebPermissionRequest = null
        }
        else -> Unit
      }
    }
    lifecycleOwner.lifecycle.addObserver(observer)
    onDispose {
      lifecycleOwner.lifecycle.removeObserver(observer)
    }
  }

  BackHandler(enabled = popupWebView != null || canGoBack || !confirmExitPending) {
    val activePopup = popupWebView
    if (activePopup != null) {
      if (activePopup.canGoBack()) {
        activePopup.goBack()
      } else {
        activePopup.destroy()
        popupWebView = null
      }
      return@BackHandler
    }

    val activeWeb = webViewRef
    if (activeWeb != null && activeWeb.canGoBack()) {
      activeWeb.goBack()
      return@BackHandler
    }

    if (!confirmExitPending) {
      confirmExitPending = true
      Toast.makeText(context, context.getString(R.string.web_back_exit_hint), Toast.LENGTH_SHORT).show()
    }
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(BrandCream)
      .windowInsetsPadding(WindowInsets.safeDrawing)
  ) {
    AndroidView(
      modifier = Modifier
        .fillMaxSize()
        .testTag("sajgoj_webview"),
      factory = { viewContext ->
        createConfiguredWebView(
          context = viewContext,
          onProgressChanged = { progress ->
            if (progress > 0) {
              loadProgress = progress
            }
          },
          onPageStarted = {
            isPageLoading = true
            hasMainFrameError = false
          },
          onPageCommit = { view ->
            attachRootReadyWatcher(view)
          },
          onPageFinished = { view ->
            isPageLoading = false
            canGoBack = view.canGoBack()
            injectWebAppHelpers(view)
            attachRootReadyWatcher(view)
            CookieManager.getInstance().flush()
            view.postDelayed({
              isInitialSplashVisible = false
            }, 350L)
          },
          onAppRendered = {
            isInitialSplashVisible = false
          },
          onHistoryUpdated = { view ->
            canGoBack = view.canGoBack()
          },
          onMainFrameError = {
            isPageLoading = false
            isInitialSplashVisible = false
            hasMainFrameError = true
          },
          onShowFileChooser = { callback, params ->
            pendingFileCallback?.onReceiveValue(null)
            pendingFileCallback = callback

            val acceptTypes = params?.acceptTypes
              ?.map { it.trim().lowercase() }
              ?.filter { it.isNotBlank() }
              .orEmpty()
            val allowMultiple = params?.mode == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE

            val wantsDocumentOnly = acceptTypes.isNotEmpty() && acceptTypes.none {
              it.startsWith("image/") || it.startsWith("video/") || it == "*/*"
            }

            if (wantsDocumentOnly) {
              documentPicker.launch(arrayOf("application/json", "text/csv", "text/plain", "*/*"))
            } else {
              val requestType = when {
                acceptTypes.any { it.startsWith("video/") } && acceptTypes.none { it.startsWith("image/") } ->
                  ActivityResultContracts.PickVisualMedia.VideoOnly
                acceptTypes.any { it.startsWith("image/") } && acceptTypes.any { it.startsWith("video/") } ->
                  ActivityResultContracts.PickVisualMedia.ImageAndVideo
                else -> ActivityResultContracts.PickVisualMedia.ImageOnly
              }
              val mediaReq = PickVisualMediaRequest(requestType)
              if (allowMultiple) {
                multipleMediaPicker.launch(mediaReq)
              } else {
                singleMediaPicker.launch(mediaReq)
              }
            }
            true
          },
          onWebPermissionRequest = { request ->
            val neededAndroidPerms = mutableListOf<String>()
            val immediateGrant = mutableListOf<String>()

            request.resources.forEach { res ->
              when (res) {
                PermissionRequest.RESOURCE_VIDEO_CAPTURE -> {
                  if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                    immediateGrant += res
                  } else {
                    neededAndroidPerms += Manifest.permission.CAMERA
                  }
                }
                PermissionRequest.RESOURCE_AUDIO_CAPTURE -> {
                  if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                    immediateGrant += res
                  } else {
                    neededAndroidPerms += Manifest.permission.RECORD_AUDIO
                  }
                }
              }
            }

            if (neededAndroidPerms.isEmpty()) {
              if (immediateGrant.isNotEmpty()) {
                request.grant(immediateGrant.toTypedArray())
              } else {
                request.deny()
              }
            } else {
              pendingWebPermissionRequest?.deny()
              pendingWebPermissionRequest = request
              webPermissionLauncher.launch(neededAndroidPerms.toTypedArray())
            }
          },
          onCreatePopupWindow = { createdPopup ->
            popupWebView = createdPopup
          },
          onClosePopupWindow = {
            popupWebView?.destroy()
            popupWebView = null
          }
        ).also { webView ->
          webViewRef = webView
          webView.loadUrl(initialTargetUrl)
        }
      },
      update = { view ->
        canGoBack = view.canGoBack()
      }
    )

    // Subtle top progress bar for transitions after initial load
    if (isPageLoading && !isInitialSplashVisible && loadProgress in 1..99) {
      LinearProgressIndicator(
        progress = { loadProgress / 100f },
        modifier = Modifier
          .fillMaxWidth()
          .height(2.5.dp)
          .align(Alignment.TopCenter),
        color = BrandGold,
        trackColor = BrandMaroon.copy(alpha = 0.14f)
      )
    }

    // Offline / Network error recovery overlay
    AnimatedVisibility(
      visible = hasMainFrameError,
      enter = fadeIn(tween(220)),
      exit = fadeOut(tween(180))
    ) {
      OfflineRecoveryOverlay(
        isNetworkAvailable = isNetworkConnected(context),
        onRetry = {
          hasMainFrameError = false
          isPageLoading = true
          val current = webViewRef?.url?.takeIf { it.startsWith("https://${SajgojWebConfig.HOST}") }
          webViewRef?.loadUrl(current ?: SajgojWebConfig.HOME_URL)
        }
      )
    }

    // Branded SAJGOJ Splash overlay during cold startup
    AnimatedVisibility(
      visible = isInitialSplashVisible && !hasMainFrameError,
      enter = fadeIn(tween(150)),
      exit = fadeOut(tween(320))
    ) {
      BrandedSplashOverlay(
        progress = loadProgress.coerceIn(5, 100),
        showSlowReload = showSlowNetworkReload,
        onReload = {
          showSlowNetworkReload = false
          hasMainFrameError = false
          isPageLoading = true
          loadProgress = 5
          webViewRef?.reload()
        }
      )
    }
  }

  // OAuth / Popup WebView dialog (used for Google Sign-In popup flows)
  val activePopup = popupWebView
  if (activePopup != null) {
    Dialog(
      onDismissRequest = {
        activePopup.destroy()
        popupWebView = null
      },
      properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
      Surface(
        modifier = Modifier
          .fillMaxSize()
          .windowInsetsPadding(WindowInsets.safeDrawing),
        color = BrandCream
      ) {
        Column(modifier = Modifier.fillMaxSize()) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .background(BrandMaroon)
              .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = stringResource(R.string.web_popup_title),
              color = BrandGold,
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp
            )
            IconButton(
              onClick = {
                activePopup.destroy()
                popupWebView = null
              },
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("close_popup_button")
            ) {
              Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = stringResource(R.string.web_popup_close),
                tint = Color.White
              )
            }
          }
          AndroidView(
            modifier = Modifier
              .fillMaxSize()
              .weight(1f),
            factory = { activePopup }
          )
        }
      }
    }
  }
}

@Composable
private fun BrandedSplashOverlay(
  progress: Int,
  showSlowReload: Boolean,
  onReload: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(BrandCream, Color(0xFFFDF3EA))
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(14.dp),
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 360.dp)
        .padding(horizontal = 32.dp)
    ) {
      Box(
        modifier = Modifier
          .size(92.dp)
          .clip(CircleShape)
          .background(Color(0xFF141112))
          .border(2.dp, BrandGold, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Image(
          painter = painterResource(id = R.drawable.app_icon_logo),
          contentDescription = stringResource(R.string.web_brand_logo_desc),
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize()
        )
      }

      Text(
        text = stringResource(R.string.app_name),
        color = BrandMaroon,
        fontSize = 22.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 1.2.sp
      )

      Text(
        text = stringResource(R.string.web_splash_tagline),
        color = BrandMuted,
        fontSize = 13.sp,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(6.dp))

      LinearProgressIndicator(
        progress = { progress / 100f },
        modifier = Modifier
          .fillMaxWidth(0.72f)
          .height(6.dp)
          .clip(RoundedCornerShape(99.dp)),
        color = BrandMaroon,
        trackColor = BrandGold.copy(alpha = 0.25f)
      )

      Text(
        text = if (progress >= 25) {
          stringResource(R.string.web_loading_progress_fmt, progress)
        } else {
          stringResource(R.string.web_loading_hint)
        },
        color = BrandMuted,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
      )

      AnimatedVisibility(visible = showSlowReload) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.padding(top = 6.dp)
        ) {
          Text(
            text = stringResource(R.string.web_slow_reload_hint),
            color = BrandMuted,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
          )
          OutlinedButton(
            onClick = onReload,
            modifier = Modifier
              .height(44.dp)
              .testTag("splash_reload_button"),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, BrandGold),
            colors = ButtonDefaults.outlinedButtonColors(
              containerColor = Color.White,
              contentColor = BrandMaroon
            )
          ) {
            Icon(
              imageVector = Icons.Rounded.Refresh,
              contentDescription = null,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.size(6.dp))
            Text(
              text = stringResource(R.string.web_retry_button),
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp
            )
          }
        }
      }
    }
  }
}

@Composable
private fun OfflineRecoveryOverlay(
  isNetworkAvailable: Boolean,
  onRetry: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(BrandCream)
      .padding(24.dp),
    contentAlignment = Alignment.Center
  ) {
    Surface(
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 420.dp),
      shape = RoundedCornerShape(24.dp),
      color = Color.White,
      tonalElevation = 2.dp,
      border = BorderStroke(1.dp, BrandGold.copy(alpha = 0.45f))
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Box(
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(BrandMaroon.copy(alpha = 0.08f)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Rounded.WifiOff,
            contentDescription = stringResource(R.string.web_offline_title),
            tint = BrandMaroon,
            modifier = Modifier.size(32.dp)
          )
        }

        Text(
          text = stringResource(R.string.web_offline_title),
          style = MaterialTheme.typography.titleMedium,
          color = BrandInk,
          fontWeight = FontWeight.Bold,
          textAlign = TextAlign.Center
        )

        Text(
          text = if (isNetworkAvailable) {
            "সার্ভারের সাথে সংযোগ করতে সাময়িক সমস্যা হয়েছে। অনুগ্রহ করে আবার চেষ্টা করুন।"
          } else {
            stringResource(R.string.web_offline_subtitle)
          },
          style = MaterialTheme.typography.bodyMedium,
          color = BrandMuted,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        Button(
          onClick = onRetry,
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag("retry_web_button"),
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = BrandMaroon,
            contentColor = BrandGold
          ),
          border = BorderStroke(1.dp, BrandGold)
        ) {
          Icon(
            imageVector = Icons.Rounded.Refresh,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.size(8.dp))
          Text(
            text = stringResource(R.string.web_retry_button),
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
          )
        }
      }
    }
  }
}

@SuppressLint("SetJavaScriptEnabled")
private fun createConfiguredWebView(
  context: Context,
  onProgressChanged: (Int) -> Unit,
  onPageStarted: () -> Unit,
  onPageCommit: (WebView) -> Unit,
  onPageFinished: (WebView) -> Unit,
  onAppRendered: () -> Unit,
  onHistoryUpdated: (WebView) -> Unit,
  onMainFrameError: () -> Unit,
  onShowFileChooser: (ValueCallback<Array<Uri>>?, WebChromeClient.FileChooserParams?) -> Boolean,
  onWebPermissionRequest: (PermissionRequest) -> Unit,
  onCreatePopupWindow: (WebView) -> Unit,
  onClosePopupWindow: () -> Unit,
): WebView {
  return WebView(context).apply {
    layoutParams = ViewGroup.LayoutParams(
      ViewGroup.LayoutParams.MATCH_PARENT,
      ViewGroup.LayoutParams.MATCH_PARENT
    )
    setBackgroundColor(android.graphics.Color.parseColor("#FFFDF9"))
    overScrollMode = WebView.OVER_SCROLL_NEVER

    applyStandardWebSettings(this, context)

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
      runCatching {
        ServiceWorkerController.getInstance().serviceWorkerWebSettings.apply {
          allowContentAccess = true
          allowFileAccess = false
          cacheMode = WebSettings.LOAD_DEFAULT
        }
      }
    }

    CookieManager.getInstance().setAcceptCookie(true)
    CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)

    addJavascriptInterface(SajgojNativeBridge(context, this, onAppRendered), "SajgojApp")

    setDownloadListener { url, userAgent, contentDisposition, mimeType, _ ->
      handleWebDownload(context, this, url, userAgent, contentDisposition, mimeType)
    }

    webViewClient = object : WebViewClient() {
      override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
        val uri = request?.url ?: return false
        if (SajgojWebConfig.shouldStayInWebView(uri)) {
          return false
        }
        launchExternalUri(context, uri)
        return true
      }

      override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
        super.onPageStarted(view, url, favicon)
        onPageStarted()
      }

      override fun onPageCommitVisible(view: WebView?, url: String?) {
        super.onPageCommitVisible(view, url)
        if (view != null) {
          onPageCommit(view)
        }
      }

      override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        if (view != null) {
          onPageFinished(view)
        }
      }

      override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
        super.doUpdateVisitedHistory(view, url, isReload)
        if (view != null) {
          onHistoryUpdated(view)
        }
      }

      override fun onReceivedError(
        view: WebView?,
        request: WebResourceRequest?,
        error: WebResourceError?,
      ) {
        super.onReceivedError(view, request, error)
        if (request?.isForMainFrame == true) {
          onMainFrameError()
        }
      }
    }

    webChromeClient = object : WebChromeClient() {
      override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        onProgressChanged(newProgress)
      }

      override fun onShowFileChooser(
        webView: WebView?,
        filePathCallback: ValueCallback<Array<Uri>>?,
        fileChooserParams: FileChooserParams?,
      ): Boolean {
        return onShowFileChooser(filePathCallback, fileChooserParams)
      }

      override fun onPermissionRequest(request: PermissionRequest?) {
        if (request != null) {
          onWebPermissionRequest(request)
        }
      }

      override fun onCreateWindow(
        view: WebView?,
        isDialog: Boolean,
        isUserGesture: Boolean,
        resultMsg: Message?,
      ): Boolean {
        val transport = resultMsg?.obj as? WebView.WebViewTransport ?: return false
        val popupView = WebView(context).apply {
          layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
          )
          applyStandardWebSettings(this, context)
          CookieManager.getInstance().setAcceptCookie(true)
          CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)

          webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
              popup: WebView?,
              request: WebResourceRequest?,
            ): Boolean {
              val uri = request?.url ?: return false
              if (SajgojWebConfig.shouldStayInWebView(uri)) {
                return false
              }
              launchExternalUri(context, uri)
              onClosePopupWindow()
              return true
            }
          }

          webChromeClient = object : WebChromeClient() {
            override fun onCloseWindow(window: WebView?) {
              onClosePopupWindow()
            }
          }
        }

        transport.webView = popupView
        resultMsg.sendToTarget()
        onCreatePopupWindow(popupView)
        return true
      }

      override fun onCloseWindow(window: WebView?) {
        onClosePopupWindow()
      }
    }
  }
}

@SuppressLint("SetJavaScriptEnabled")
private fun applyStandardWebSettings(webView: WebView, context: Context) {
  webView.settings.apply {
    javaScriptEnabled = true
    domStorageEnabled = true
    databaseEnabled = true
    loadWithOverviewMode = true
    useWideViewPort = true
    setSupportZoom(false)
    builtInZoomControls = false
    displayZoomControls = false
    allowFileAccess = false
    allowContentAccess = true
    javaScriptCanOpenWindowsAutomatically = true
    setSupportMultipleWindows(true)
    mediaPlaybackRequiresUserGesture = false
    cacheMode = if (isNetworkConnected(context)) {
      WebSettings.LOAD_DEFAULT
    } else {
      WebSettings.LOAD_CACHE_ELSE_NETWORK
    }
    mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE

    val defaultUa = userAgentString.orEmpty()
    userAgentString = defaultUa
      .replace("; wv)", ")")
      .replace(" wv ", " ")
      .trim()
  }
}

private fun attachRootReadyWatcher(webView: WebView) {
  val js = """
    (function() {
      if (window.__sajgojReadyObserverAttached) return;
      window.__sajgojReadyObserverAttached = true;
      function checkReady() {
        var root = document.getElementById('root');
        if (root && root.childElementCount > 0) {
          if (window.SajgojApp && window.SajgojApp.notifyAppReady) {
            try { window.SajgojApp.notifyAppReady(); } catch (e) {}
          }
          return true;
        }
        return false;
      }
      if (checkReady()) return;
      var target = document.getElementById('root') || document.body || document.documentElement;
      if (target && typeof MutationObserver !== 'undefined') {
        var obs = new MutationObserver(function() {
          if (checkReady()) obs.disconnect();
        });
        obs.observe(target, { childList: true, subtree: true });
      }
    })();
  """.trimIndent()
  webView.evaluateJavascript(js, null)
}

private fun injectWebAppHelpers(webView: WebView) {
  val js = """
    (function() {
      if (window.__sajgojNativePatched) return;
      window.__sajgojNativePatched = true;
      if (window.SajgojApp) {
        window.print = function() {
          try { window.SajgojApp.printPage(); } catch (e) {}
        };
        if (!navigator.share) {
          navigator.share = function(data) {
            return new Promise(function(resolve) {
              try {
                window.SajgojApp.shareText(
                  String((data && data.title) || 'SAJGOJ FASHION'),
                  String((data && data.text) || ''),
                  String((data && data.url) || location.href)
                );
              } catch (e) {}
              resolve();
            });
          };
        }
        document.addEventListener('click', function(ev) {
          var anchor = ev.target && ev.target.closest ? ev.target.closest('a[download]') : null;
          if (!anchor) return;
          var href = anchor.getAttribute('href') || '';
          if (href.indexOf('blob:') === 0 || href.indexOf('data:') === 0) {
            ev.preventDefault();
            var filename = anchor.getAttribute('download') || ('sajgoj-export-' + Date.now() + '.csv');
            fetch(href).then(function(r) { return r.blob(); }).then(function(blob) {
              var reader = new FileReader();
              reader.onloadend = function() {
                if (reader.result && window.SajgojApp) {
                  window.SajgojApp.saveBase64Download(String(reader.result), filename, blob.type || 'application/octet-stream');
                }
              };
              reader.readAsDataURL(blob);
            }).catch(function() {});
          }
        }, true);
      }
    })();
  """.trimIndent()
  webView.evaluateJavascript(js, null)
}

private class SajgojNativeBridge(
  private val context: Context,
  private val webView: WebView,
  private val onAppRendered: () -> Unit,
) {
  @JavascriptInterface
  fun notifyAppReady() {
    webView.post {
      onAppRendered()
    }
  }

  @JavascriptInterface
  fun printPage() {
    webView.post {
      val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return@post
      val jobName = context.getString(R.string.web_print_job_name)
      val adapter = webView.createPrintDocumentAdapter(jobName)
      printManager.print(jobName, adapter, PrintAttributes.Builder().build())
    }
  }

  @JavascriptInterface
  fun shareText(title: String, text: String, url: String) {
    webView.post {
      val body = listOf(text.trim(), url.trim()).filter { it.isNotEmpty() }.joinToString("\n")
      val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, title.ifBlank { "SAJGOJ FASHION" })
        putExtra(Intent.EXTRA_TEXT, body)
      }
      runCatching {
        context.startActivity(Intent.createChooser(intent, title.ifBlank { "SAJGOJ FASHION" }))
      }
    }
  }

  @JavascriptInterface
  fun saveBase64Download(dataUrl: String, fileName: String, mimeType: String) {
    webView.post {
      saveDataUrlToDevice(context, dataUrl, fileName, mimeType)
    }
  }
}

private fun handleWebDownload(
  context: Context,
  webView: WebView,
  url: String,
  userAgent: String,
  contentDisposition: String,
  mimeType: String,
) {
  if (url.startsWith("data:")) {
    val guessedName = URLUtil.guessFileName(url, contentDisposition, mimeType)
    saveDataUrlToDevice(context, url, guessedName, mimeType)
    return
  }
  if (url.startsWith("blob:")) {
    val safeName = URLUtil.guessFileName(url, contentDisposition, mimeType).replace("'", "")
    val safeMime = mimeType.ifBlank { "application/octet-stream" }.replace("'", "")
    val safeUrl = url.replace("'", "")
    webView.evaluateJavascript(
      """
        fetch('$safeUrl').then(function(r){return r.blob();}).then(function(b){
          var fr=new FileReader();
          fr.onloadend=function(){ if(fr.result && window.SajgojApp) window.SajgojApp.saveBase64Download(String(fr.result),'$safeName','$safeMime'); };
          fr.readAsDataURL(b);
        });
      """.trimIndent(),
      null
    )
    return
  }

  runCatching {
    val fileName = URLUtil.guessFileName(url, contentDisposition, mimeType)
    val request = DownloadManager.Request(Uri.parse(url)).apply {
      setMimeType(mimeType)
      addRequestHeader("User-Agent", userAgent)
      val cookies = CookieManager.getInstance().getCookie(url)
      if (!cookies.isNullOrBlank()) {
        addRequestHeader("Cookie", cookies)
      }
      setTitle(fileName)
      setDescription("SAJGOJ FASHION")
      setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
      setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
    }
    val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as? DownloadManager
    dm?.enqueue(request)
    Toast.makeText(context, context.getString(R.string.web_download_saved), Toast.LENGTH_SHORT).show()
  }.onFailure {
    launchExternalUri(context, Uri.parse(url))
  }
}

private fun saveDataUrlToDevice(
  context: Context,
  dataUrl: String,
  fileName: String,
  fallbackMime: String,
) {
  runCatching {
    val commaIdx = dataUrl.indexOf(',')
    val header = if (commaIdx > 0) dataUrl.substring(0, commaIdx) else ""
    val payload = if (commaIdx > 0) dataUrl.substring(commaIdx + 1) else dataUrl
    val resolvedMime = header
      .removePrefix("data:")
      .substringBefore(';')
      .ifBlank { fallbackMime.ifBlank { "application/octet-stream" } }
    val bytes = if (header.contains(";base64", ignoreCase = true)) {
      Base64.decode(payload, Base64.DEFAULT)
    } else {
      Uri.decode(payload).toByteArray(Charsets.UTF_8)
    }
    val safeName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_").ifBlank { "sajgoj-file.dat" }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
      val values = ContentValues().apply {
        put(MediaStore.Downloads.DISPLAY_NAME, safeName)
        put(MediaStore.Downloads.MIME_TYPE, resolvedMime)
        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
      }
      val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
      if (uri != null) {
        context.contentResolver.openOutputStream(uri)?.use { it.write(bytes) }
        Toast.makeText(context, "${context.getString(R.string.web_download_saved)}: $safeName", Toast.LENGTH_SHORT).show()
        return
      }
    }

    val dir = File(context.cacheDir, "downloads").apply { mkdirs() }
    val outFile = File(dir, safeName)
    outFile.writeBytes(bytes)
    val shareUri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
      type = resolvedMime
      putExtra(Intent.EXTRA_STREAM, shareUri)
      addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(shareIntent, safeName))
  }.onFailure {
    Toast.makeText(context, context.getString(R.string.web_download_failed), Toast.LENGTH_SHORT).show()
  }
}

private fun launchExternalUri(context: Context, uri: Uri) {
  val raw = uri.toString()
  if (raw.startsWith("intent://", ignoreCase = true)) {
    val parsedIntent = runCatching { Intent.parseUri(raw, Intent.URI_INTENT_SCHEME) }.getOrNull()
    if (parsedIntent != null) {
      runCatching {
        context.startActivity(parsedIntent)
        return
      }
      val fallbackUrl = parsedIntent.getStringExtra("browser_fallback_url")
      if (!fallbackUrl.isNullOrBlank()) {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(fallbackUrl))) }
      }
    }
    return
  }

  val action = when (uri.scheme?.lowercase()) {
    "tel" -> Intent.ACTION_DIAL
    "mailto" -> Intent.ACTION_SENDTO
    else -> Intent.ACTION_VIEW
  }
  val intent = Intent(action, uri)
  try {
    context.startActivity(intent)
  } catch (_: ActivityNotFoundException) {
    Toast.makeText(context, "অ্যাপটি খুলতে পারেনি: ${uri.scheme ?: ""}", Toast.LENGTH_SHORT).show()
  }
}

private fun isNetworkConnected(context: Context): Boolean {
  val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return true
  val network = cm.activeNetwork ?: return false
  val caps = cm.getNetworkCapabilities(network) ?: return false
  return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}
