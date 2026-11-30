package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ProfilePageConfig
import com.example.data.model.StoreConfig
import com.example.ui.theme.parseColorHex

private val PROFILE_OVERVIEW_BLOCK_NAMES = mapOf(
  "announcement" to "📢 বিশেষ মেম্বার নোটিশ ব্যানার",
  "custom_blocks" to "✨ নতুন যুক্ত কাস্টম ব্লকসমূহ",
  "wallet_card" to "💳 ওয়ালেট ব্যালেন্স কুইক কার্ড",
  "vip_card" to "👑 VIP লয়্যালটি মেম্বারশিপ কার্ড",
  "address_order_grid" to "📍 ডিফল্ট ঠিকানা ও অর্ডার ট্র্যাকিং"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminProfileCustomizerHub(
  storeConfig: StoreConfig,
  onUpdateStoreConfig: (StoreConfig) -> Unit,
  onShowToast: (String) -> Unit
) {
  var activeGroup by remember { mutableStateOf("colors") }
  val pp = storeConfig.pageConfig.profilePage

  fun saveProfilePage(updated: ProfilePageConfig) {
    onUpdateStoreConfig(
      storeConfig.copy(
        pageConfig = storeConfig.pageConfig.copy(profilePage = updated)
      )
    )
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("admin_profile_customizer_hub"),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    // 1. Header + Save & Reset Actions
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = AdminHubCreamBg,
      border = BorderStroke(1.5.dp, AdminHubRedBorder),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Text(
          text = "🎨 ইউজার প্রোফাইল পেজ কাস্টমাইজ (Full Access)",
          fontSize = 15.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubBlackText
        )
        Text(
          text = "কাস্টমার প্রোফাইল পেজের ব্যাকগ্রাউন্ড, বর্ডার, কালার, বাটন, ফন্ট, কনটেন্ট এবং নতুন ব্লক/বাটন পরিবর্তন করে সেভ করুন।",
          fontSize = 11.5.sp,
          color = AdminHubBlackSubtle
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          OutlinedButton(
            onClick = {
              saveProfilePage(ProfilePageConfig())
              onShowToast("↺ প্রোফাইল ডিজাইন ডিফল্টে রিসেট হয়েছে!")
            },
            border = BorderStroke(1.2.dp, AdminHubRedBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .testTag("profile_customizer_reset_btn")
          ) {
            Icon(Icons.Default.RestartAlt, contentDescription = null, tint = AdminHubBlackText, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("রিসেট", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText, maxLines = 1, softWrap = false)
          }

          Button(
            onClick = {
              saveProfilePage(pp)
              onShowToast("✅ প্রোফাইল পেজ ডিজাইন ক্লাউডে সেভ হয়েছে!")
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669), contentColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .weight(1.4f)
              .heightIn(min = 48.dp)
              .testTag("profile_customizer_save_btn")
          ) {
            Icon(Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("সেভ ও ক্লাউড সিঙ্ক", fontSize = 12.sp, fontWeight = FontWeight.Black, maxLines = 1, softWrap = false)
          }
        }
      }
    }

    // 2. Live Profile Preview Box
    ProfileLivePreviewCard(pp = pp)

    // 3. 6 Group Tabs
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .horizontalScroll(rememberScrollState()),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      val groups = listOf(
        "colors" to "🎨 কালার ও ব্যাকগ্রাউন্ড",
        "buttons_tabs" to "🔘 বাটন ও ট্যাব",
        "fonts_borders" to "🔤 ফন্ট ও বর্ডার",
        "content_labels" to "✏️ কনটেন্ট ও লেবেল",
        "blocks_order" to "🧱 ব্লক অর্ডার",
        "custom_items" to "➕ নতুন ব্লক/বাটন (${pp.customBlocks.size + pp.customButtons.size})"
      )
      groups.forEach { (id, label) ->
        val sel = activeGroup == id
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (sel) AdminHubPrimaryRed else Color.White,
          border = BorderStroke(1.2.dp, AdminHubRedBorder),
          onClick = { activeGroup = id },
          modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag("profile_customizer_tab_$id")
        ) {
          Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Text(
              text = label,
              fontSize = 12.sp,
              fontWeight = FontWeight.Black,
              color = if (sel) Color.White else AdminHubBlackText,
              maxLines = 1,
              softWrap = false
            )
          }
        }
      }
    }

    // 4. Active Section Controls
    when (activeGroup) {
      "colors" -> {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text("🎨 পেইজ, হিরো, KPI ও কার্ড কালার", fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
            PageColorHexPickerRow("পেইজ ব্যাকগ্রাউন্ড", pp.pageBgColor, "pp_page_bg") { saveProfilePage(pp.copy(pageBgColor = it)) }
            PageColorHexPickerRow("হিরো ব্যাকগ্রাউন্ড (Start)", pp.heroBgStart, "pp_hero_s") { saveProfilePage(pp.copy(heroBgStart = it)) }
            PageColorHexPickerRow("হিরো ব্যাকগ্রাউন্ড (End)", pp.heroBgEnd, "pp_hero_e") { saveProfilePage(pp.copy(heroBgEnd = it)) }
            PageColorHexPickerRow("হিরো বর্ডার কালার", pp.heroBorderColor, "pp_hero_b") { saveProfilePage(pp.copy(heroBorderColor = it)) }
            PageColorHexPickerRow("হিরো প্রধান টেক্সট", pp.heroTextColor, "pp_hero_t") { saveProfilePage(pp.copy(heroTextColor = it)) }
            PageColorHexPickerRow("হিরো সাব-টেক্সট", pp.heroSubTextColor, "pp_hero_st") { saveProfilePage(pp.copy(heroSubTextColor = it)) }
            PageColorHexPickerRow("KPI বক্স ব্যাকগ্রাউন্ড", pp.kpiCardBg, "pp_kpi_bg") { saveProfilePage(pp.copy(kpiCardBg = it)) }
            PageColorHexPickerRow("KPI বক্স বর্ডার", pp.kpiCardBorder, "pp_kpi_b") { saveProfilePage(pp.copy(kpiCardBorder = it)) }
            PageColorHexPickerRow("KPI লেবেল কালার", pp.kpiLabelColor, "pp_kpi_lbl") { saveProfilePage(pp.copy(kpiLabelColor = it)) }
            PageColorHexPickerRow("KPI ভ্যালু কালার", pp.kpiValueColor, "pp_kpi_val") { saveProfilePage(pp.copy(kpiValueColor = it)) }
            PageColorHexPickerRow("কার্ড ব্যাকগ্রাউন্ড", pp.cardBgColor, "pp_card_bg") { saveProfilePage(pp.copy(cardBgColor = it)) }
            PageColorHexPickerRow("ভেতরের কার্ড BG", pp.cardInnerBgColor, "pp_card_in") { saveProfilePage(pp.copy(cardInnerBgColor = it)) }
            PageColorHexPickerRow("কার্ড বর্ডার কালার", pp.cardBorderColor, "pp_card_b") { saveProfilePage(pp.copy(cardBorderColor = it)) }
            PageColorHexPickerRow("শিরোনাম (Heading) কালার", pp.headingColor, "pp_head") { saveProfilePage(pp.copy(headingColor = it)) }
            PageColorHexPickerRow("বডি টেক্সট কালার", pp.bodyTextColor, "pp_body") { saveProfilePage(pp.copy(bodyTextColor = it)) }
            PageColorHexPickerRow("গোল্ড / অ্যাক্সেন্ট কালার", pp.accentColor, "pp_acc") { saveProfilePage(pp.copy(accentColor = it)) }
          }
        }
      }

      "buttons_tabs" -> {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text("🔘 বাটন ও ট্যাব কালার ও রাউন্ডনেস", fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
            PageColorHexPickerRow("Primary বাটন BG", pp.primaryBtnBg, "pp_pbtn_bg") { saveProfilePage(pp.copy(primaryBtnBg = it)) }
            PageColorHexPickerRow("Primary বাটন টেক্সট", pp.primaryBtnText, "pp_pbtn_tx") { saveProfilePage(pp.copy(primaryBtnText = it)) }
            PageColorHexPickerRow("Secondary বাটন BG", pp.secondaryBtnBg, "pp_sbtn_bg") { saveProfilePage(pp.copy(secondaryBtnBg = it)) }
            PageColorHexPickerRow("Secondary বাটন টেক্সট", pp.secondaryBtnText, "pp_sbtn_tx") { saveProfilePage(pp.copy(secondaryBtnText = it)) }
            PageColorHexPickerRow("Secondary বাটন বর্ডার", pp.secondaryBtnBorder, "pp_sbtn_bd") { saveProfilePage(pp.copy(secondaryBtnBorder = it)) }
            PageColorHexPickerRow("Active ট্যাব BG", pp.tabActiveBg, "pp_tab_abg") { saveProfilePage(pp.copy(tabActiveBg = it)) }
            PageColorHexPickerRow("Active ট্যাব টেক্সট", pp.tabActiveText, "pp_tab_atx") { saveProfilePage(pp.copy(tabActiveText = it)) }
            PageColorHexPickerRow("Inactive ট্যাব BG", pp.tabInactiveBg, "pp_tab_ibg") { saveProfilePage(pp.copy(tabInactiveBg = it)) }
            PageColorHexPickerRow("Inactive ট্যাব টেক্সট", pp.tabInactiveText, "pp_tab_itx") { saveProfilePage(pp.copy(tabInactiveText = it)) }
            PageIntSliderRow("বাটন ও ট্যাব কর্নার রাউন্ডনেস", pp.buttonRadiusPx, 0..32) { saveProfilePage(pp.copy(buttonRadiusPx = it)) }
          }
        }
      }

      "fonts_borders" -> {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            Text("🔤 ফন্ট, বর্ডার ও টেক্সট সাইজ", fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              PAGE_FONT_CHOICES.forEach { (key, label) ->
                val sel = pp.fontFamily.equals(key, ignoreCase = true)
                Surface(
                  shape = RoundedCornerShape(999.dp),
                  color = if (sel) AdminHubPrimaryRed else Color.White,
                  border = BorderStroke(1.2.dp, AdminHubRedBorder),
                  onClick = { saveProfilePage(pp.copy(fontFamily = key)) },
                  modifier = Modifier.heightIn(min = 48.dp)
                ) {
                  Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                    Text(
                      text = label,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      fontFamily = resolvePageFontFamily(key),
                      color = if (sel) Color.White else AdminHubBlackText,
                      maxLines = 1,
                      softWrap = false
                    )
                  }
                }
              }
            }

            PageIntSliderRow("কার্ড কর্নার রাউন্ডনেস", pp.cardRadiusPx, 0..32) { saveProfilePage(pp.copy(cardRadiusPx = it)) }
            PageIntSliderRow("বর্ডার প্রস্থ (Border Width)", pp.borderWidthPx, 0..4) { saveProfilePage(pp.copy(borderWidthPx = it)) }
            PageTextStyleControlRow(
              title = "শিরোনাম (Heading) ফন্ট সাইজ",
              size = pp.headingSize,
              sizeRange = 13..28,
              isBold = pp.headingBold,
              isItalic = false,
              onSizeChange = { saveProfilePage(pp.copy(headingSize = it)) },
              onBoldChange = { saveProfilePage(pp.copy(headingBold = it)) },
              onItalicChange = {}
            )
            PageIntSliderRow("বডি টেক্সট সাইজ", pp.bodySize, 11..18, "sp") { saveProfilePage(pp.copy(bodySize = it)) }
            PageTextStyleControlRow(
              title = "বাটন টেক্সট ফন্ট সাইজ",
              size = pp.buttonSize,
              sizeRange = 10..18,
              isBold = pp.buttonBold,
              isItalic = false,
              onSizeChange = { saveProfilePage(pp.copy(buttonSize = it)) },
              onBoldChange = { saveProfilePage(pp.copy(buttonBold = it)) },
              onItalicChange = {}
            )
          }
        }
      }

      "content_labels" -> {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            // Announcement Banner Card
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.2.dp, AdminHubRedBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PageConfigSwitchRow(
                  title = "📢 বিশেষ মেম্বার নোটিশ ব্যানার",
                  subtitle = "প্রোফাইল ড্যাশবোর্ডে ঘোষণা ব্যানার চালু/বন্ধ করুন",
                  checked = pp.announcementEnabled,
                  onCheckedChange = { saveProfilePage(pp.copy(announcementEnabled = it)) },
                  testTag = "pp_announcement_switch"
                )
                PageRenameInputRow("ব্যানার শিরোনাম", pp.announcementTitle) { saveProfilePage(pp.copy(announcementTitle = it)) }
                PageRenameInputRow("ব্যানার মেসেজ", pp.announcementText) { saveProfilePage(pp.copy(announcementText = it)) }
                PageColorHexPickerRow("ব্যানার BG", pp.announcementBg, "pp_ann_bg") { saveProfilePage(pp.copy(announcementBg = it)) }
                PageColorHexPickerRow("ব্যানার টেক্সট", pp.announcementTextColor, "pp_ann_tx") { saveProfilePage(pp.copy(announcementTextColor = it)) }
                PageColorHexPickerRow("ব্যানার বর্ডার", pp.announcementBorderColor, "pp_ann_bd") { saveProfilePage(pp.copy(announcementBorderColor = it)) }
              }
            }

            Text("✏️ সব লেবেল ও টেক্সট কাস্টমাইজ", fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
            PageRenameInputRow("পেইজ ব্যাজ টাইটেল", pp.pageBadgeTitle) { saveProfilePage(pp.copy(pageBadgeTitle = it)) }
            PageRenameInputRow("Back বাটন লেখা", pp.backBtnLabel) { saveProfilePage(pp.copy(backBtnLabel = it)) }
            PageRenameInputRow("গেস্ট লগইন শিরোনাম", pp.guestTitle) { saveProfilePage(pp.copy(guestTitle = it)) }
            PageRenameInputRow("গেস্ট লগইন সাব-টাইটেল", pp.guestSubtitle) { saveProfilePage(pp.copy(guestSubtitle = it)) }
            PageRenameInputRow("হিরো চ্যাট বাটন", pp.heroChatBtnLabel) { saveProfilePage(pp.copy(heroChatBtnLabel = it)) }
            PageRenameInputRow("হিরো সেটিংস বাটন", pp.heroSettingsBtnLabel) { saveProfilePage(pp.copy(heroSettingsBtnLabel = it)) }
            PageRenameInputRow("হিরো লগআউট বাটন", pp.heroLogoutBtnLabel) { saveProfilePage(pp.copy(heroLogoutBtnLabel = it)) }
            PageRenameInputRow("KPI: ওয়ালেট লেবেল", pp.kpiWalletLabel) { saveProfilePage(pp.copy(kpiWalletLabel = it)) }
            PageRenameInputRow("KPI: VIP পয়েন্ট লেবেল", pp.kpiPointsLabel) { saveProfilePage(pp.copy(kpiPointsLabel = it)) }
            PageRenameInputRow("KPI: মোট অর্ডার লেবেল", pp.kpiOrdersLabel) { saveProfilePage(pp.copy(kpiOrdersLabel = it)) }
            PageRenameInputRow("KPI: ঠিকানা লেবেল", pp.kpiAddressLabel) { saveProfilePage(pp.copy(kpiAddressLabel = it)) }
            PageRenameInputRow("ট্যাব: ড্যাশবোর্ড", pp.tabOverviewLabel) { saveProfilePage(pp.copy(tabOverviewLabel = it)) }
            PageRenameInputRow("ট্যাব: অর্ডার হিস্ট্রি", pp.tabOrdersLabel) { saveProfilePage(pp.copy(tabOrdersLabel = it)) }
            PageRenameInputRow("ট্যাব: ওয়ালেট", pp.tabWalletLabel) { saveProfilePage(pp.copy(tabWalletLabel = it)) }
            PageRenameInputRow("ট্যাব: সেভড ঠিকানা", pp.tabAddressLabel) { saveProfilePage(pp.copy(tabAddressLabel = it)) }
            PageRenameInputRow("ট্যাব: VIP পয়েন্ট", pp.tabLoyaltyLabel) { saveProfilePage(pp.copy(tabLoyaltyLabel = it)) }
            PageRenameInputRow("ওয়ালেট নোটিশ বিবরণ", pp.walletNoticeText) { saveProfilePage(pp.copy(walletNoticeText = it)) }
          }
        }
      }

      "blocks_order" -> {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = AdminHubCreamBg,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text("🧱 ব্লক শো/হাইড ও অর্ডার", fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
            PageConfigSwitchRow(
              title = "👤 হিরো প্রোফাইল ব্যানার",
              subtitle = "উপরের মেম্বার প্রোফাইল ব্যানার দেখান/লুকান",
              checked = pp.showHeroBanner,
              onCheckedChange = { saveProfilePage(pp.copy(showHeroBanner = it)) },
              testTag = "pp_show_hero_switch"
            )
            PageConfigSwitchRow(
              title = "📊 KPI সামারি বক্স",
              subtitle = "হিরো ব্যানারের নিচের ওয়ালেট/পয়েন্ট বক্স",
              checked = pp.showKpiStrip,
              onCheckedChange = { saveProfilePage(pp.copy(showKpiStrip = it)) },
              testTag = "pp_show_kpi_switch"
            )
            PageConfigSwitchRow(
              title = "🎡 ভাগ্যচাকা (Spin) ট্যাব",
              subtitle = "ওয়েব প্রোফাইলের ভাগ্যচাকা ট্যাব চালু/বন্ধ",
              checked = pp.showSpinTab,
              onCheckedChange = { saveProfilePage(pp.copy(showSpinTab = it)) },
              testTag = "pp_show_spin_switch"
            )

            Text("ওভারভিউ ব্লকের ক্রম (উপরে/নিচে ও লুকান):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
            pp.overviewBlockOrder.forEachIndexed { idx, blkKey ->
              val isHidden = pp.hiddenOverviewBlocks.contains(blkKey)
              PageOrderItemRow(
                title = "${idx + 1}. ${PROFILE_OVERVIEW_BLOCK_NAMES[blkKey] ?: blkKey}",
                isHidden = isHidden,
                canMoveUp = idx > 0,
                canMoveDown = idx < pp.overviewBlockOrder.lastIndex,
                onMoveUp = {
                  if (idx > 0) {
                    val mut = pp.overviewBlockOrder.toMutableList()
                    val tmp = mut[idx - 1]
                    mut[idx - 1] = mut[idx]
                    mut[idx] = tmp
                    saveProfilePage(pp.copy(overviewBlockOrder = mut))
                  }
                },
                onMoveDown = {
                  if (idx < pp.overviewBlockOrder.lastIndex) {
                    val mut = pp.overviewBlockOrder.toMutableList()
                    val tmp = mut[idx + 1]
                    mut[idx + 1] = mut[idx]
                    mut[idx] = tmp
                    saveProfilePage(pp.copy(overviewBlockOrder = mut))
                  }
                },
                onToggleVisibility = {
                  val nextHidden = if (isHidden) {
                    pp.hiddenOverviewBlocks - blkKey
                  } else {
                    pp.hiddenOverviewBlocks + blkKey
                  }
                  saveProfilePage(pp.copy(hiddenOverviewBlocks = nextHidden))
                }
              )
            }
          }
        }
      }

      else -> {
        AdminProfileCustomItemsSection(
          pp = pp,
          onUpdatePp = ::saveProfilePage,
          onShowToast = onShowToast
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileLivePreviewCard(pp: ProfilePageConfig) {
  val pageBg = parseColorHex(pp.pageBgColor, Color(0xFFFFFAF5))
  val heroS = parseColorHex(pp.heroBgStart, Color(0xFF7A1C2B))
  val heroE = parseColorHex(pp.heroBgEnd, Color(0xFF1E1B4B))
  val heroB = parseColorHex(pp.heroBorderColor, Color(0xFFD4A574))
  val heroT = parseColorHex(pp.heroTextColor, Color.White)
  val heroSt = parseColorHex(pp.heroSubTextColor, Color(0xFFFFDCC0))
  val kpiBg = parseColorHex(pp.kpiCardBg, Color(0xFF661828))
  val kpiB = parseColorHex(pp.kpiCardBorder, Color(0xFFD4A574))
  val kpiLbl = parseColorHex(pp.kpiLabelColor, Color(0xFFFDE68A))
  val kpiVal = parseColorHex(pp.kpiValueColor, Color.White)
  val cardIn = parseColorHex(pp.cardInnerBgColor, Color(0xFFFFFAF5))
  val cardB = parseColorHex(pp.cardBorderColor, Color(0xFFF3E2D0))
  val headC = parseColorHex(pp.headingColor, Color(0xFF7A1C2B))
  val tabActBg = parseColorHex(pp.tabActiveBg, Color(0xFF7A1C2B))
  val tabActTx = parseColorHex(pp.tabActiveText, Color.White)
  val tabInBg = parseColorHex(pp.tabInactiveBg, Color(0xFFFFFAF5))
  val tabInTx = parseColorHex(pp.tabInactiveText, Color(0xFF4B5563))
  val radDp = pp.cardRadiusPx.coerceIn(0, 32).dp
  val btnRadDp = pp.buttonRadiusPx.coerceIn(0, 32).dp
  val brdDp = pp.borderWidthPx.coerceIn(0, 4).dp
  val fontFam = resolvePageFontFamily(pp.fontFamily)

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = pageBg,
    border = BorderStroke(1.5.dp, AdminHubRedBorder),
    modifier = Modifier.fillMaxWidth()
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
        Text(
          text = pp.pageBadgeTitle,
          fontSize = 11.5.sp,
          fontWeight = FontWeight.Black,
          fontFamily = fontFam,
          color = headC,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = "LIVE PREVIEW",
          fontSize = 9.5.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubPrimaryRed
        )
      }

      if (pp.showHeroBanner) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(radDp))
            .background(Brush.linearGradient(listOf(heroS, heroE)))
            .border(brdDp.coerceAtLeast(1.dp), heroB, RoundedCornerShape(radDp))
            .padding(12.dp)
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Box(
                modifier = Modifier
                  .size(34.dp)
                  .clip(CircleShape)
                  .background(Color.White.copy(alpha = 0.16f))
                  .border(1.5.dp, parseColorHex(pp.accentColor, heroB), CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Text("S", color = heroT, fontWeight = FontWeight.Black, fontSize = 14.sp)
              }
              Column {
                Text("সাজগোজ মেম্বার (প্রিভিউ)", color = heroT, fontWeight = FontWeight.Black, fontSize = 13.sp, fontFamily = fontFam)
                Text("017XXXXXXXX • VIP মেম্বার", color = heroSt, fontSize = 10.sp)
              }
            }

            if (pp.customButtons.any { it.enabled }) {
              FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                pp.customButtons.filter { it.enabled }.forEach { cb ->
                  Surface(
                    shape = RoundedCornerShape(btnRadDp),
                    color = parseColorHex(cb.bgColor, Color.White),
                    border = BorderStroke(1.dp, parseColorHex(cb.borderColor, heroB))
                  ) {
                    Text(
                      text = "${cb.icon} ${cb.label}",
                      fontSize = 10.sp,
                      fontWeight = FontWeight.Bold,
                      color = parseColorHex(cb.textColor, headC),
                      maxLines = 1,
                      softWrap = false,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                  }
                }
              }
            }

            if (pp.showKpiStrip) {
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(
                  pp.kpiWalletLabel to "৳৫০০",
                  pp.kpiPointsLabel to "২৫০",
                  pp.kpiOrdersLabel to "৪"
                ).forEach { (k, v) ->
                  Column(
                    modifier = Modifier
                      .weight(1f)
                      .clip(RoundedCornerShape(10.dp))
                      .background(kpiBg)
                      .border(1.dp, kpiB, RoundedCornerShape(10.dp))
                      .padding(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                  ) {
                    Text(k, fontSize = 9.sp, color = kpiLbl, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(v, fontSize = 11.sp, fontWeight = FontWeight.Black, color = kpiVal)
                  }
                }
              }
            }
          }
        }
      }

      if (pp.announcementEnabled) {
        Surface(
          shape = RoundedCornerShape(radDp),
          color = parseColorHex(pp.announcementBg, Color(0xFFFFFBEB)),
          border = BorderStroke(brdDp.coerceAtLeast(1.dp), parseColorHex(pp.announcementBorderColor, Color(0xFFF59E0B))),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(8.dp)) {
            Text(pp.announcementTitle, fontSize = 11.sp, fontWeight = FontWeight.Black, color = parseColorHex(pp.announcementTextColor, Color(0xFF78350F)))
            Text(pp.announcementText, fontSize = 10.sp, color = parseColorHex(pp.announcementTextColor, Color(0xFF78350F)), maxLines = 2)
          }
        }
      }

      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        listOf(pp.tabOverviewLabel to true, pp.tabOrdersLabel to false, pp.tabWalletLabel to false).forEach { (lbl, act) ->
          Surface(
            shape = RoundedCornerShape(btnRadDp),
            color = if (act) tabActBg else tabInBg,
            border = BorderStroke(1.dp, if (act) tabActBg else cardB)
          ) {
            Text(
              text = lbl,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = if (act) tabActTx else tabInTx,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
          }
        }
      }

      if (pp.customBlocks.any { it.enabled }) {
        val firstBlk = pp.customBlocks.first { it.enabled }
        Surface(
          shape = RoundedCornerShape(radDp),
          color = parseColorHex(firstBlk.bgColor, cardIn),
          border = BorderStroke(1.dp, parseColorHex(firstBlk.borderColor, cardB)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(8.dp)) {
            Text(firstBlk.title, fontSize = 11.sp, fontWeight = FontWeight.Black, color = parseColorHex(firstBlk.titleColor, headC))
            Text(firstBlk.body, fontSize = 10.sp, color = parseColorHex(firstBlk.textColor, AdminHubBlackSubtle), maxLines = 2)
          }
        }
      }
    }
  }
}
