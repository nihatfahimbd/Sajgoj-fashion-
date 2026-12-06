package com.example

import android.Manifest
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.core.view.WindowCompat
import com.example.firebase.configureAppCheck
import com.example.notifications.OrderNotificationHelper
import com.example.ui.SajgojWebAppScreen
import com.example.ui.theme.SajgojFashionTheme

class MainActivity : ComponentActivity() {
  private val deepLinkOrderIdState = mutableStateOf<String?>(null)
  private val deepLinkUrlState = mutableStateOf<String?>(null)

  private fun extractDeepLinkFromIntent(incomingIntent: Intent?) {
    if (incomingIntent == null) return
    val orderId = incomingIntent.getStringExtra(OrderNotificationHelper.EXTRA_ORDER_ID)
    if (!orderId.isNullOrBlank()) {
      deepLinkOrderIdState.value = orderId
    }
    if (incomingIntent.action == Intent.ACTION_VIEW && incomingIntent.data != null) {
      val url = incomingIntent.dataString
      if (!url.isNullOrBlank()) {
        deepLinkUrlState.value = url
      }
    }
  }

  override fun onNewIntent(intent: Intent) {
    super.onNewIntent(intent)
    setIntent(intent)
    extractDeepLinkFromIntent(intent)
  }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    configureAppCheck(this, intent)
    OrderNotificationHelper.ensureNotificationChannel(this)
    extractDeepLinkFromIntent(intent)

    val creamArgb = android.graphics.Color.parseColor("#FFFDF9")
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.light(creamArgb, creamArgb),
      navigationBarStyle = SystemBarStyle.light(creamArgb, creamArgb)
    )
    WindowCompat.getInsetsController(window, window.decorView).apply {
      isAppearanceLightStatusBars = true
      isAppearanceLightNavigationBars = true
    }

    setContent {
      SajgojFashionTheme {
        val pendingDeepLinkOrderId by deepLinkOrderIdState
        val pendingDeepLinkUrl by deepLinkUrlState

        val notificationPermLauncher = rememberLauncherForActivityResult(
          contract = ActivityResultContracts.RequestPermission()
        ) { }

        LaunchedEffect(Unit) {
          if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !OrderNotificationHelper.hasNotificationPermission(this@MainActivity)
          ) {
            val prefs = getSharedPreferences("sajgoj_app_shell_prefs", Context.MODE_PRIVATE)
            val askedBefore = prefs.getBoolean("asked_post_notifications", false)
            if (!askedBefore) {
              prefs.edit().putBoolean("asked_post_notifications", true).apply()
              notificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
          }
        }

        SajgojWebAppScreen(
          deepLinkUrl = pendingDeepLinkUrl,
          deepLinkOrderId = pendingDeepLinkOrderId,
          onConsumeDeepLinks = {
            deepLinkUrlState.value = null
            deepLinkOrderIdState.value = null
          }
        )
      }
    }
  }
}
