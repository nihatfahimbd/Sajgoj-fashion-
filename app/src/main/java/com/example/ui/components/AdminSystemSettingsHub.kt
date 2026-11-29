package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.RestorePage
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Store
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PixelConfig
import com.example.data.model.StoreConfig
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentRed
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminSystemSettingsHub(
  config: StoreConfig,
  pixelConfig: PixelConfig,
  productsCount: Int,
  ordersCount: Int,
  onSaveConfig: (StoreConfig) -> Unit,
  onSavePixel: (PixelConfig) -> Unit,
  onResetDefaults: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedSubTab by remember { mutableStateOf("GENERAL") } // GENERAL, PAYMENTS, INTEGRATIONS, APPEARANCE, BACKUP
  val activePayments = remember(config) {
    listOf(
      config.bkashEnabled,
      config.nagadEnabled,
      config.rocketEnabled,
      config.codEnabled,
      config.visaEnabled
    ).count { it }
  }

  Column(modifier = modifier.fillMaxSize()) {
    // 1. Cream + Black + Red Hero Card
    CreamRedHeroCard(
      title = "সিস্টেম ও ইন্টিগ্রেশন",
      subtitle = "স্টোর প্রোফাইল, পেমেন্ট গেটওয়ে, পিক্সেল ও ডাটা ব্যাকআপ",
      icon = Icons.Outlined.Settings,
      modifier = Modifier.testTag("system_settings_hero_card"),
      bottomContent = {
        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          CreamRedHeroChip(
            text = "স্টোর লাইভ",
            dotColor = Color(0xFF16A34A)
          )
          CreamRedHeroChip(
            text = "$activePayments/5 পেমেন্ট চালু",
            dotColor = AdminHubPrimaryRed
          )
          CreamRedHeroChip(
            text = if (pixelConfig.isEnabled) "Meta Pixel সক্রিয়" else "Pixel বন্ধ",
            dotColor = if (pixelConfig.isEnabled) Color(0xFF16A34A) else Color(0xFFD97706)
          )
        }
      }
    )

    Spacer(modifier = Modifier.height(10.dp))

    // 2. Wrapped Cream Sub-Tab Track with Red Borders (No Horizontal Clipping)
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = AdminHubCreamBg,
      border = BorderStroke(1.5.dp, AdminHubRedBorder),
      shadowElevation = 2.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      FlowRow(
        modifier = Modifier
          .fillMaxWidth()
          .padding(7.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        CreamRedSubTabPill(
          label = "স্টোর ও কন্ট্যাক্ট",
          icon = Icons.Outlined.Storefront,
          selected = selectedSubTab == "GENERAL",
          onClick = { selectedSubTab = "GENERAL" },
          modifier = Modifier.testTag("settings_subtab_GENERAL")
        )
        CreamRedSubTabPill(
          label = "পেমেন্ট মেথড",
          icon = Icons.Outlined.Payments,
          selected = selectedSubTab == "PAYMENTS",
          onClick = { selectedSubTab = "PAYMENTS" },
          modifier = Modifier.testTag("settings_subtab_PAYMENTS")
        )
        CreamRedSubTabPill(
          label = "পিক্সেল ও ট্র্যাকিং",
          icon = Icons.Outlined.Analytics,
          selected = selectedSubTab == "INTEGRATIONS",
          onClick = { selectedSubTab = "INTEGRATIONS" },
          modifier = Modifier.testTag("settings_subtab_INTEGRATIONS")
        )
        CreamRedSubTabPill(
          label = "থিম ও ডিজাইন",
          icon = Icons.Outlined.Palette,
          selected = selectedSubTab == "APPEARANCE",
          onClick = { selectedSubTab = "APPEARANCE" },
          modifier = Modifier.testTag("settings_subtab_APPEARANCE")
        )
        CreamRedSubTabPill(
          label = "ব্যাকআপ",
          icon = Icons.Outlined.CloudDone,
          selected = selectedSubTab == "BACKUP",
          onClick = { selectedSubTab = "BACKUP" },
          modifier = Modifier.testTag("settings_subtab_BACKUP")
        )
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // 3. Animated Sub-Tab Content
    AnimatedContent(
      targetState = selectedSubTab,
      transitionSpec = {
        (fadeIn(animationSpec = tween(180)) + expandVertically(animationSpec = tween(180)))
          .togetherWith(fadeOut(animationSpec = tween(140)))
      },
      label = "system_settings_tab_transition",
      modifier = Modifier.weight(1f)
    ) { tab ->
      when (tab) {
        "GENERAL" -> GeneralStoreSettingsSection(
          config = config,
          onSaveConfig = onSaveConfig
        )

        "PAYMENTS" -> Column(
          modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          PaymentMethodsToggleSection(
            config = config,
            onSaveConfig = onSaveConfig
          )
          Spacer(modifier = Modifier.height(12.dp))
        }

        "INTEGRATIONS" -> PaymentAndPixelSettingsSection(
          config = config,
          pixelConfig = pixelConfig,
          onSaveConfig = onSaveConfig,
          onSavePixel = onSavePixel
        )

        "APPEARANCE" -> {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            StorefrontDesignStudioPanel(
              config = config,
              onSaveConfig = onSaveConfig
            )
            Spacer(modifier = Modifier.height(12.dp))
          }
        }

        "BACKUP" -> SystemBackupAndResetSection(
          productsCount = productsCount,
          ordersCount = ordersCount,
          onReset = onResetDefaults,
          onShowToast = onShowToast
        )
      }
    }
  }
}

@Composable
private fun GeneralStoreSettingsSection(
  config: StoreConfig,
  onSaveConfig: (StoreConfig) -> Unit
) {
  var storeName by remember(config.storeName) { mutableStateOf(config.storeName) }
  var tagline by remember(config.tagline) { mutableStateOf(config.tagline) }
  var announcement by remember(config.announcementText) { mutableStateOf(config.announcementText) }
  var isAnnouncementEnabled by remember(config.isAnnouncementEnabled) { mutableStateOf(config.isAnnouncementEnabled) }
  var phone by remember(config.phone) { mutableStateOf(config.phone) }
  var whatsapp by remember(config.whatsapp) { mutableStateOf(config.whatsapp) }
  var email by remember(config.email) { mutableStateOf(config.email) }
  var websiteUrl by remember(config.websiteUrl) { mutableStateOf(config.websiteUrl) }
  var address by remember(config.address) { mutableStateOf(config.address) }
  var showGoogleMap by remember(config.showGoogleMap) { mutableStateOf(config.showGoogleMap) }
  var googleMapQuery by remember(config.googleMapQuery) { mutableStateOf(config.googleMapQuery) }
  var googleMapUrl by remember(config.googleMapUrl) { mutableStateOf(config.googleMapUrl) }
  var savedSuccess by remember { mutableStateOf(false) }

  LaunchedEffect(savedSuccess) {
    if (savedSuccess) {
      delay(2500)
      savedSuccess = false
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    // Card 1: Brand Identity & Announcement
    SettingsSectionCard(
      title = "ব্র্যান্ড ও অ্যানাউন্সমেন্ট",
      subtitle = "স্টোরের নাম, স্লোগান ও টপ নোটিশ বার",
      icon = Icons.Outlined.Store
    ) {
      OutlinedTextField(
        value = storeName,
        onValueChange = { storeName = it },
        label = { Text("স্টোরের নাম") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.Storefront, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("settings_store_name_input")
      )

      OutlinedTextField(
        value = tagline,
        onValueChange = { tagline = it },
        label = { Text("ট্যাগলাইন / স্লোগান") },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("settings_tagline_input")
      )

      Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isAnnouncementEnabled) Color.White else AdminHubCreamNested,
        border = BorderStroke(1.2.dp, if (isAnnouncementEnabled) AdminHubRedBorder else AdminHubRedBorderSoft),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
          ) {
            Box(
              modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(AdminHubCreamBg)
                .border(1.dp, AdminHubRedBorder, RoundedCornerShape(8.dp)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Outlined.Campaign,
                contentDescription = null,
                tint = AdminHubPrimaryRed,
                modifier = Modifier.size(17.dp)
              )
            }
            Column {
              Text(
                text = "অ্যানাউন্সমেন্ট বার চালু",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AdminHubBlackText
              )
              Text(
                text = "হোম পেজের একদম উপরে নোটিশ দেখাবে",
                fontSize = 10.sp,
                color = AdminHubBlackSubtle
              )
            }
          }
          Switch(
            checked = isAnnouncementEnabled,
            onCheckedChange = { isAnnouncementEnabled = it },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AccentGreen)
          )
        }
      }

      AnimatedVisibility(
        visible = isAnnouncementEnabled,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut()
      ) {
        OutlinedTextField(
          value = announcement,
          onValueChange = { announcement = it },
          label = { Text("অ্যানাউন্সমেন্ট নোটিশ টেক্সট") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          colors = creamOutlinedTextFieldColors(),
          modifier = Modifier.fillMaxWidth()
        )
      }
    }

    // Card 2: Contact Channels & Showroom
    SettingsSectionCard(
      title = "যোগাযোগ ও শোরুম তথ্য",
      subtitle = "কাস্টমার হেল্পলাইন, WhatsApp ও ইনভয়েস ঠিকানা",
      icon = Icons.Outlined.Call
    ) {
      OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text("হটলাইন ফোন নম্বর") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.Call, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
      )

      OutlinedTextField(
        value = whatsapp,
        onValueChange = { whatsapp = it },
        label = { Text("WhatsApp হেল্পলাইন নম্বর") },
        leadingIcon = {
          Icon(imageVector = Icons.AutoMirrored.Outlined.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
      )

      OutlinedTextField(
        value = email,
        onValueChange = { email = it },
        label = { Text("ইমেইল ঠিকানা") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.Email, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
      )

      val context = LocalContext.current
      OutlinedTextField(
        value = websiteUrl,
        onValueChange = { websiteUrl = it },
        label = { Text("স্টোর ওয়েবসাইট / ডোমেইন URL") },
        placeholder = { Text("https://sajgoj.nfbd.workers.dev") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.Language, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("settings_website_url_input")
      )

      OutlinedButton(
        onClick = {
          val normalized = websiteUrl.trim().let { raw ->
            when {
              raw.isBlank() -> "https://sajgoj.nfbd.workers.dev"
              raw.startsWith("http://") || raw.startsWith("https://") -> raw
              else -> "https://$raw"
            }
          }
          try {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(normalized)))
          } catch (_: Exception) {
            Toast.makeText(context, "ওয়েবসাইট লিংক খুলতে সমস্যা হয়েছে", Toast.LENGTH_SHORT).show()
          }
        },
        border = BorderStroke(1.3.dp, AdminHubRedBorder),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = AdminHubBlackText),
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(min = 48.dp)
          .testTag("settings_open_website_btn")
      ) {
        Icon(
          imageVector = Icons.Outlined.Language,
          contentDescription = null,
          tint = AdminHubPrimaryRed,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text("ডোমেইন ভিজিট করুন ↗", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
      }

      OutlinedTextField(
        value = address,
        onValueChange = { address = it },
        label = { Text("শপ / শোরুম ঠিকানা") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.LocationOn, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
      )

      Spacer(modifier = Modifier.height(6.dp))

      // Google Map Location Sub-Panel
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AdminHubCreamNested,
        border = BorderStroke(1.4.dp, AdminHubRedBorder),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("settings_google_map_panel")
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "📍 Google Map লোকেশন",
                fontSize = 12.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AdminHubBlackText
              )
              Text(
                text = "স্টোরফ্রন্ট ও কন্ট্যাক্ট পেজে শোরুমের লাইভ ম্যাপ দেখাবে",
                fontSize = 10.sp,
                color = AdminHubBlackSubtle
              )
            }
            Switch(
              checked = showGoogleMap,
              onCheckedChange = { showGoogleMap = it },
              colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AccentGreen),
              modifier = Modifier.testTag("settings_show_google_map_switch")
            )
          }

          OutlinedTextField(
            value = googleMapQuery,
            onValueChange = { googleMapQuery = it },
            label = { Text("ম্যাপ পিন ঠিকানা বা Lat,Lng") },
            placeholder = { Text("Eastern Plaza, Hatirpool, Dhaka") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = creamOutlinedTextFieldColors(),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("settings_google_map_query_input")
          )

          OutlinedTextField(
            value = googleMapUrl,
            onValueChange = { googleMapUrl = it },
            label = { Text("Google Maps শেয়ার লিংক (ঐচ্ছিক)") },
            placeholder = { Text("https://maps.app.goo.gl/...") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = creamOutlinedTextFieldColors(),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("settings_google_map_url_input")
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            OutlinedButton(
              onClick = { googleMapQuery = address },
              border = BorderStroke(1.2.dp, AdminHubRedBorder),
              colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = AdminHubBlackText),
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
            ) {
              Text("ঠিকানা কপি", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
            }
            OutlinedButton(
              onClick = {
                val target = googleMapUrl.trim().takeIf { it.startsWith("http") }
                  ?: "https://www.google.com/maps/search/?api=1&query=${Uri.encode(googleMapQuery.ifBlank { address })}"
                try {
                  context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(target)))
                } catch (_: Exception) {
                  Toast.makeText(context, "ম্যাপ লিংক খুলতে সমস্যা হয়েছে", Toast.LENGTH_SHORT).show()
                }
              },
              border = BorderStroke(1.2.dp, AdminHubRedBorder),
              colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = AdminHubBlackText),
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("settings_test_google_map_btn")
            ) {
              Text("ম্যাপ টেস্ট ↗", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
            }
          }
        }
      }
    }

    CreamRedPrimaryButton(
      text = if (savedSuccess) "✓ স্টোর সেটিংস সংরক্ষিত হয়েছে" else "স্টোর সেটিংস সেভ করুন",
      icon = if (savedSuccess) Icons.Default.Check else Icons.Outlined.Storefront,
      containerColor = if (savedSuccess) Color(0xFF15803D) else AdminHubPrimaryRed,
      onClick = {
        onSaveConfig(
          config.copy(
            storeName = storeName.trim().ifBlank { config.storeName },
            tagline = tagline.trim().ifBlank { config.tagline },
            announcementText = announcement.trim(),
            isAnnouncementEnabled = isAnnouncementEnabled,
            phone = phone.trim(),
            whatsapp = whatsapp.trim(),
            email = email.trim(),
            websiteUrl = websiteUrl.trim().let { raw ->
              when {
                raw.isBlank() -> "https://sajgoj.nfbd.workers.dev"
                raw.startsWith("http://") || raw.startsWith("https://") -> raw.trimEnd('/')
                else -> "https://${raw.trimEnd('/')}"
              }
            },
            address = address.trim(),
            showGoogleMap = showGoogleMap,
            googleMapQuery = googleMapQuery.trim().ifBlank { address.trim() },
            googleMapUrl = googleMapUrl.trim()
          )
        )
        savedSuccess = true
      },
      modifier = Modifier
        .fillMaxWidth()
        .testTag("save_general_store_settings_btn")
    )

    Spacer(modifier = Modifier.height(14.dp))
  }
}

@Composable
private fun PaymentAndPixelSettingsSection(
  config: StoreConfig,
  pixelConfig: PixelConfig,
  onSaveConfig: (StoreConfig) -> Unit,
  onSavePixel: (PixelConfig) -> Unit
) {
  var pixelId by remember(pixelConfig.pixelId) { mutableStateOf(pixelConfig.pixelId) }
  var isPixelEnabled by remember(pixelConfig.isEnabled) { mutableStateOf(pixelConfig.isEnabled) }
  var pixelSaved by remember { mutableStateOf(false) }

  LaunchedEffect(pixelSaved) {
    if (pixelSaved) {
      delay(2500)
      pixelSaved = false
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    SettingsSectionCard(
      title = "Meta / Facebook Pixel ট্র্যাকিং",
      subtitle = "ইভেন্ট কনভার্সন ও এডস ট্র্যাকিং কনফিগারেশন",
      icon = Icons.Outlined.Analytics,
      trailingBadge = {
        Surface(
          shape = RoundedCornerShape(50),
          color = Color.White,
          border = BorderStroke(1.2.dp, AdminHubRedBorder)
        ) {
          Text(
            text = if (isPixelEnabled) "Connected" else "Paused",
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (isPixelEnabled) Color(0xFF15803D) else AdminHubPrimaryRed,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
          )
        }
      }
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isPixelEnabled) Color.White else AdminHubCreamNested,
        border = BorderStroke(1.2.dp, if (isPixelEnabled) AdminHubRedBorder else AdminHubRedBorderSoft),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "পিক্সেল ইভেন্ট ট্র্যাকিং চালু রাখুন",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = AdminHubBlackText
          )
          Switch(
            checked = isPixelEnabled,
            onCheckedChange = { isPixelEnabled = it },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AccentGreen)
          )
        }
      }

      OutlinedTextField(
        value = pixelId,
        onValueChange = { pixelId = it },
        label = { Text("Meta Pixel ID (Numeric)") },
        leadingIcon = {
          Icon(imageVector = Icons.Outlined.Analytics, contentDescription = null, modifier = Modifier.size(18.dp))
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("settings_pixel_id_input")
      )

      CreamRedPrimaryButton(
        text = if (pixelSaved) "✓ পিক্সেল সেটিংস সেভ হয়েছে" else "পিক্সেল কনফিগারেশন সেভ করুন",
        icon = if (pixelSaved) Icons.Default.Check else Icons.Outlined.Analytics,
        containerColor = if (pixelSaved) Color(0xFF15803D) else AdminHubPrimaryRed,
        onClick = {
          onSavePixel(pixelConfig.copy(isEnabled = isPixelEnabled, pixelId = pixelId.trim()))
          pixelSaved = true
        },
        modifier = Modifier
          .fillMaxWidth()
          .testTag("save_pixel_settings_btn")
      )
    }

    Spacer(modifier = Modifier.height(14.dp))
  }
}

@Composable
private fun SystemBackupAndResetSection(
  productsCount: Int,
  ordersCount: Int,
  onReset: () -> Unit,
  onShowToast: (String) -> Unit
) {
  val context = LocalContext.current
  var copiedRecently by remember { mutableStateOf(false) }
  var confirmResetExpanded by remember { mutableStateOf(false) }

  LaunchedEffect(copiedRecently) {
    if (copiedRecently) {
      delay(2500)
      copiedRecently = false
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    // 1. Cream/Black/Red Metric Tiles
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      BackupStatCard(
        icon = Icons.Outlined.Inventory2,
        label = "মোট ক্যাটালগ পণ্য",
        value = "$productsCount টি",
        modifier = Modifier.weight(1f)
      )
      BackupStatCard(
        icon = Icons.Outlined.ShoppingBag,
        label = "মোট সংরক্ষিত অর্ডার",
        value = "$ordersCount টি",
        modifier = Modifier.weight(1f)
      )
    }

    // 2. Export Backup Card
    SettingsSectionCard(
      title = "ক্লিপবোর্ড ডাটা ব্যাকআপ",
      subtitle = "আপনার ক্যাটালগ ও অর্ডারের সামারি JSON আকারে এক্সপোর্ট করুন",
      icon = Icons.Outlined.CloudDone
    ) {
      CreamRedPrimaryButton(
        text = if (copiedRecently) "✓ ক্লিপবোর্ডে কপি হয়েছে" else "JSON ব্যাকআপ কপি করুন",
        icon = if (copiedRecently) Icons.Default.Check else Icons.Default.ContentCopy,
        containerColor = if (copiedRecently) Color(0xFF15803D) else AdminHubPrimaryRed,
        onClick = {
          val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
          val clip = ClipData.newPlainText(
            "SAJGOJ_BACKUP",
            "{\"app\":\"SAJGOJ_FASHION\",\"products\":$productsCount,\"orders\":$ordersCount,\"status\":\"SUCCESS\"}"
          )
          clipboard.setPrimaryClip(clip)
          copiedRecently = true
          onShowToast("ব্যাকআপ ডেটা সফলভাবে ক্লিপবোর্ডে কপি হয়েছে!")
        },
        modifier = Modifier
          .fillMaxWidth()
          .testTag("copy_json_backup_btn")
      )
    }

    // 3. Two-Step Danger Zone Card (Cream + Red Border + Black Text)
    SettingsSectionCard(
      title = "ফ্যাক্টরি রিসেট (Danger Zone)",
      subtitle = "কাস্টম পরিবর্তন মুছে প্রাথমিক ক্যাটালগ ও ডিফল্ট অর্ডারে ফিরে যান",
      icon = Icons.Outlined.WarningAmber
    ) {
      AnimatedContent(
        targetState = confirmResetExpanded,
        label = "reset_confirm_toggle"
      ) { confirming ->
        if (!confirming) {
          OutlinedButton(
            onClick = { confirmResetExpanded = true },
            border = BorderStroke(1.4.dp, AdminHubRedBorder),
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = AdminHubPrimaryRed),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("trigger_reset_defaults_btn")
          ) {
            Icon(
              imageVector = Icons.Outlined.RestorePage,
              contentDescription = null,
              tint = AdminHubPrimaryRed,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "ডিফল্ট ক্যাটালগ রিস্টোর করুন",
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold,
              color = AdminHubPrimaryRed
            )
          }
        } else {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "আপনি কি নিশ্চিত? লোকাল ও কাস্টম সেটিংস ডিফল্টে ফিরে যাবে।",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              color = AdminHubPrimaryRed
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Button(
                onClick = {
                  confirmResetExpanded = false
                  onReset()
                },
                colors = ButtonDefaults.buttonColors(containerColor = AccentRed, contentColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                  .weight(1f)
                  .height(48.dp)
                  .testTag("confirm_reset_defaults_btn")
              ) {
                Text("হ্যাঁ, রিস্টোর করুন", fontSize = 12.sp, fontWeight = FontWeight.Bold)
              }
              OutlinedButton(
                onClick = { confirmResetExpanded = false },
                border = BorderStroke(1.3.dp, AdminHubRedBorder),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = AdminHubBlackText),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(48.dp)
              ) {
                Text("বাতিল", fontSize = 12.sp, color = AdminHubBlackText, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(14.dp))
  }
}

@Composable
private fun SettingsSectionCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  trailingBadge: (@Composable () -> Unit)? = null,
  content: @Composable () -> Unit
) {
  val shape = RoundedCornerShape(18.dp)
  Surface(
    shape = shape,
    color = AdminHubCreamBg,
    border = BorderStroke(1.6.dp, AdminHubRedBorder),
    shadowElevation = 2.dp,
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(AdminHubCreamNested)
          .padding(horizontal = 14.dp, vertical = 11.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
          ) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AdminHubCreamBg)
                .border(1.3.dp, AdminHubRedBorder, RoundedCornerShape(10.dp)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AdminHubPrimaryRed,
                modifier = Modifier.size(19.dp)
              )
            }
            Column {
              Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                color = AdminHubBlackText
              )
              Text(
                text = subtitle,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Medium,
                color = AdminHubBlackSubtle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
          trailingBadge?.invoke()
        }
      }
      HorizontalDivider(color = AdminHubRedBorder, thickness = 1.2.dp)

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        content()
      }
    }
  }
}

@Composable
private fun BackupStatCard(
  icon: ImageVector,
  label: String,
  value: String,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = AdminHubCreamBg,
    border = BorderStroke(1.5.dp, AdminHubRedBorder),
    shadowElevation = 2.dp,
    modifier = modifier
  ) {
    Row(
      modifier = Modifier.padding(13.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Box(
        modifier = Modifier
          .size(38.dp)
          .clip(RoundedCornerShape(11.dp))
          .background(AdminHubCreamNested)
          .border(1.3.dp, AdminHubRedBorder, RoundedCornerShape(11.dp)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = AdminHubPrimaryRed,
          modifier = Modifier.size(19.dp)
        )
      }
      Column {
        Text(
          text = value,
          fontSize = 16.5.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubPrimaryRed
        )
        Text(
          text = label,
          fontSize = 10.5.sp,
          fontWeight = FontWeight.Bold,
          color = AdminHubBlackText,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
  }
}
