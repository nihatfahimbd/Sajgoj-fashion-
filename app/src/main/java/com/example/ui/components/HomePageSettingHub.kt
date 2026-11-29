package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.DashboardCustomize
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.NewReleases
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.ViewCarousel
import androidx.compose.material.icons.outlined.WebAsset
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BannerItem
import com.example.data.model.BlockCustomStyle
import com.example.data.model.Category
import com.example.data.model.HomePageConfig
import com.example.data.model.HomeSectionConfig
import com.example.data.model.Product
import com.example.data.model.StoreConfig
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentRed
import com.example.ui.theme.parseColorHex
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomePageSettingHub(
  homeSections: List<HomeSectionConfig>,
  products: List<Product>,
  categories: List<Category>,
  banners: List<BannerItem>,
  storeConfig: StoreConfig,
  onToggleSection: (String) -> Unit,
  onMoveSection: (String, Int) -> Unit,
  onUpdateSection: (String, (HomeSectionConfig) -> HomeSectionConfig) -> Unit,
  onToggleProductInSection: (String, String) -> Unit,
  onAddCustomSection: (HomeSectionConfig) -> Unit,
  onDeleteSection: (String) -> Unit,
  onResetSectionsToDefault: () -> Unit,
  onAddBannerClick: () -> Unit,
  onEditBannerClick: (BannerItem) -> Unit = {},
  onToggleBanner: (String) -> Unit,
  onToggleBannerOverlay: (String) -> Unit = {},
  onDeleteBanner: (String) -> Unit,
  onSaveStoreConfig: (StoreConfig) -> Unit,
  modifier: Modifier = Modifier
) {
  var subTab by remember { mutableStateOf("BLOCKS") } // BLOCKS, BANNERS, HEADER, DESIGN, FOOTER_PAGES
  var expandedEditorSectionId by remember { mutableStateOf<String?>("best_deals") }
  var customizingSectionId by remember { mutableStateOf<String?>(null) }
  var sectionProductQueries by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
  var creatorType by remember { mutableStateOf<String?>(null) }

  // Add New Creator States
  var newTitle by remember { mutableStateOf("") }
  var newSubtitle by remember { mutableStateOf("") }
  var newCategory by remember {
    mutableStateOf(
      categories.firstOrNull { it.type == "main" }?.name
        ?: categories.firstOrNull()?.name
        ?: "শাড়ি"
    )
  }
  var newColumnsPerRow by remember { mutableStateOf(3) }
  var newRowCount by remember { mutableStateOf(1) }
  var newDisplayStyle by remember { mutableStateOf("slider") }
  var newBannerButtonText by remember { mutableStateOf("অফার দেখুন") }

  val enabledCount = remember(homeSections) { homeSections.count { it.enabled } }
  val activeBannerCount = remember(banners) { banners.count { it.isActive } }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(AdminHubCreamBg)
  ) {
    // 1. Cream/Black/Red Hero Card
    CreamRedHeroCard(
      title = "হোম পেজ বিল্ডার",
      subtitle = "সেকশন অর্ডার, গ্রিড লেআউট, ব্যানার ও ব্লক কাস্টমাইজেশন",
      icon = Icons.Outlined.DashboardCustomize,
      trailingContent = {
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = AdminHubCreamNested,
          border = BorderStroke(1.5.dp, AdminHubRedBorder),
          modifier = Modifier
            .heightIn(min = 42.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onResetSectionsToDefault)
            .testTag("reset_home_layout_btn")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = "ডিফল্ট রিসেট",
              tint = AdminHubPrimaryRed,
              modifier = Modifier.size(16.dp)
            )
            Text(
              text = "রিসেট",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = AdminHubBlackText
            )
          }
        }
      },
      bottomContent = {
        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          CreamRedHeroChip(
            text = "$enabledCount/${homeSections.size} সেকশন চালু",
            dotColor = Color(0xFF16A34A)
          )
          CreamRedHeroChip(
            text = "$activeBannerCount ব্যানার লাইভ",
            dotColor = AdminHubPrimaryRed
          )
          if (storeConfig.isAnnouncementEnabled) {
            CreamRedHeroChip(
              text = "নোটিশ চালু",
              dotColor = Color(0xFFD97706)
            )
          }
        }
      }
    )

    Spacer(modifier = Modifier.height(10.dp))

    // 2. Cream & Red Wrapped Sub-Tab Selector (no clipped tabs)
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
          .padding(6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        CreamRedSubTabPill(
          label = "সেকশন (${homeSections.size})",
          icon = Icons.Outlined.GridView,
          selected = subTab == "BLOCKS",
          onClick = { subTab = "BLOCKS" },
          modifier = Modifier.testTag("home_setting_subtab_BLOCKS")
        )
        CreamRedSubTabPill(
          label = "ব্যানার (${banners.size})",
          icon = Icons.Outlined.Collections,
          selected = subTab == "BANNERS",
          onClick = { subTab = "BANNERS" },
          modifier = Modifier.testTag("home_setting_subtab_BANNERS")
        )
        CreamRedSubTabPill(
          label = "হেডার",
          icon = Icons.Outlined.WebAsset,
          selected = subTab == "HEADER",
          onClick = { subTab = "HEADER" },
          modifier = Modifier.testTag("home_setting_subtab_HEADER")
        )
        CreamRedSubTabPill(
          label = "ডিজাইন",
          icon = Icons.Outlined.Palette,
          selected = subTab == "DESIGN",
          onClick = { subTab = "DESIGN" },
          modifier = Modifier.testTag("home_setting_subtab_DESIGN")
        )
        CreamRedSubTabPill(
          label = "পেজ ও কনটেন্ট",
          icon = Icons.Outlined.Description,
          selected = subTab == "FOOTER_PAGES",
          onClick = { subTab = "FOOTER_PAGES" },
          modifier = Modifier.testTag("home_setting_subtab_FOOTER_PAGES")
        )
        CreamRedSubTabPill(
          label = "অফার পেজ (${storeConfig.offerPage.customProductIds.size})",
          icon = Icons.Outlined.LocalOffer,
          selected = subTab == "OFFERS_PAGE",
          onClick = { subTab = "OFFERS_PAGE" },
          modifier = Modifier.testTag("home_setting_subtab_OFFERS_PAGE")
        )
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // 3. Smooth Animated Sub-Tab Switching
    AnimatedContent(
      targetState = subTab,
      transitionSpec = {
        (fadeIn(animationSpec = tween(180)) + expandVertically(animationSpec = tween(180)))
          .togetherWith(fadeOut(animationSpec = tween(140)))
      },
      label = "home_setting_subtab_content",
      modifier = Modifier.weight(1f)
    ) { activeSubTab ->
      when (activeSubTab) {
        "BLOCKS" -> {
          LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
          ) {
            // Quick-Action Block Creator Card
            item(key = "block_creator_card") {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = AdminHubCreamBg,
                border = BorderStroke(
                  if (creatorType != null) 2.dp else 1.5.dp,
                  AdminHubRedBorder
                ),
                shadowElevation = if (creatorType != null) 4.dp else 2.dp,
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text = "নতুন সেকশন বা ব্যানার যোগ করুন",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AdminHubBlackText
                      )
                      Text(
                        text = "যেকোনো কার্ডে ট্যাপ করে হোম পেজে নতুন ব্লক যুক্ত করুন",
                        fontSize = 11.sp,
                        color = AdminHubBlackText
                      )
                    }
                    if (creatorType != null) {
                      IconButton(
                        onClick = { creatorType = null },
                        modifier = Modifier.size(36.dp)
                      ) {
                        Icon(
                          imageVector = Icons.Default.Close,
                          contentDescription = "বন্ধ করুন",
                          tint = AdminHubBlackText,
                          modifier = Modifier.size(18.dp)
                        )
                      }
                    }
                  }

                  Spacer(modifier = Modifier.height(10.dp))

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                  ) {
                    CreatorQuickTile(
                      icon = Icons.Outlined.Category,
                      title = "ক্যাটাগরি",
                      subtitle = "ব্লক যোগ",
                      accentColor = AdminHubPrimaryRed,
                      selected = creatorType == "category_products",
                      onClick = {
                        if (creatorType == "category_products") {
                          creatorType = null
                        } else {
                          creatorType = "category_products"
                          newTitle = "$newCategory স্পেশাল"
                          newSubtitle = "নির্বাচিত ক্যাটাগরির প্রোডাক্ট"
                        }
                      },
                      modifier = Modifier
                        .weight(1f)
                        .testTag("add_new_preset_category_products")
                    )
                    CreatorQuickTile(
                      icon = Icons.Outlined.Campaign,
                      title = "প্রোমো ব্যানার",
                      subtitle = "অফার বিজ্ঞাপন",
                      accentColor = AdminHubPrimaryRed,
                      selected = creatorType == "promo_banner",
                      onClick = {
                        if (creatorType == "promo_banner") {
                          creatorType = null
                        } else {
                          creatorType = "promo_banner"
                          newTitle = "ঈদ ধামাকা বিজ্ঞাপন অফার"
                          newSubtitle = "অফার বা প্রমোশন ব্যানার"
                        }
                      },
                      modifier = Modifier
                        .weight(1f)
                        .testTag("add_new_preset_promo_banner")
                    )
                    CreatorQuickTile(
                      icon = Icons.Outlined.AutoAwesome,
                      title = "কাস্টম ব্লক",
                      subtitle = "নিজস্ব সংগ্রহ",
                      accentColor = AdminHubPrimaryRed,
                      selected = creatorType == "custom_products",
                      onClick = {
                        if (creatorType == "custom_products") {
                          creatorType = null
                        } else {
                          creatorType = "custom_products"
                          newTitle = "স্পেশাল সিলেকশন"
                          newSubtitle = "নিজের পছন্দমতো কালেকশন"
                        }
                      },
                      modifier = Modifier
                        .weight(1f)
                        .testTag("add_new_preset_custom_products")
                    )
                  }

                  AnimatedVisibility(
                    visible = creatorType != null,
                    enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                  ) {
                    Column(
                      modifier = Modifier.padding(top = 12.dp),
                      verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                      HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

                      OutlinedTextField(
                        value = newTitle,
                        onValueChange = { newTitle = it },
                        label = { Text("ব্লক / ব্যানারের নাম *", fontSize = 11.5.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = creamOutlinedTextFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                      )

                      OutlinedTextField(
                        value = newSubtitle,
                        onValueChange = { newSubtitle = it },
                        label = { Text("বিবরণ / সাবটাইটেল", fontSize = 11.5.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = creamOutlinedTextFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                      )

                      if (creatorType == "category_products" || creatorType == "promo_banner") {
                        Text(
                          text = if (creatorType == "category_products") "মেইন ক্যাটাগরি নির্বাচন করুন:" else "ব্যানার লিংক ক্যাটাগরি:",
                          fontSize = 11.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = AdminHubBlackText
                        )
                        Row(
                          modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                          horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                          categories.filter { it.type != "parent" }.forEach { cat ->
                            val chosen = newCategory == cat.name
                            CreamRedChoiceChip(
                              label = "${cat.icon} ${cat.name}",
                              selected = chosen,
                              onClick = {
                                newCategory = cat.name
                                if (creatorType == "category_products") {
                                  newTitle = "${cat.name} কালেকশন"
                                }
                              }
                            )
                          }
                        }
                      }

                      if (creatorType == "promo_banner") {
                        OutlinedTextField(
                          value = newBannerButtonText,
                          onValueChange = { newBannerButtonText = it },
                          label = { Text("বাটন টেক্সট (যেমন: অফার দেখুন)", fontSize = 11.5.sp) },
                          singleLine = true,
                          shape = RoundedCornerShape(12.dp),
                          colors = creamOutlinedTextFieldColors(),
                          modifier = Modifier.fillMaxWidth()
                        )
                      } else {
                        Text(
                          text = "ডিসপ্লে গ্রিড সেটআপ:",
                          fontSize = 11.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = AdminHubBlackText
                        )
                        FlowRow(
                          horizontalArrangement = Arrangement.spacedBy(6.dp),
                          verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                          listOf(2 to "২ কলাম", 3 to "৩ কলাম", 4 to "৪ কলাম").forEach { (cols, label) ->
                            CreamRedChoiceChip(
                              label = label,
                              selected = newColumnsPerRow == cols,
                              onClick = { newColumnsPerRow = cols }
                            )
                          }
                          listOf("slider" to "স্লাইডার", "grid" to "গ্রিড").forEach { (styleKey, styleLabel) ->
                            CreamRedChoiceChip(
                              label = styleLabel,
                              selected = newDisplayStyle == styleKey,
                              onClick = { newDisplayStyle = styleKey }
                            )
                          }
                          (1..4).forEach { r ->
                            CreamRedChoiceChip(
                              label = "${r} লাইন",
                              selected = newRowCount == r,
                              onClick = {
                                newRowCount = r
                                if (r > 1) newDisplayStyle = "grid"
                              }
                            )
                          }
                        }
                      }

                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                      ) {
                        Button(
                          onClick = {
                            if (newTitle.isNotBlank() && creatorType != null) {
                              val secId = "custom_${System.currentTimeMillis()}"
                              val created = HomeSectionConfig(
                                id = secId,
                                type = creatorType!!,
                                title = newTitle.trim(),
                                subtitle = newSubtitle.trim(),
                                icon = when (creatorType) {
                                  "promo_banner" -> "📢"
                                  "category_products" -> "🏷️"
                                  else -> "✨"
                                },
                                badge = if (creatorType == "promo_banner") "AD / OFFER" else newCategory,
                                layout = if (creatorType == "promo_banner") "banner" else if (newDisplayStyle == "slider") "slider3" else "grid3x2",
                                columnsPerRow = newColumnsPerRow,
                                rowCount = newRowCount,
                                displayStyle = if (creatorType == "promo_banner") "banner" else newDisplayStyle,
                                enabled = true,
                                isCustom = true,
                                categoryName = newCategory,
                                bannerButtonText = newBannerButtonText.ifBlank { "অফার দেখুন" },
                                bannerLinkCategory = newCategory,
                                maxItems = if (newDisplayStyle == "slider") 12 else (newColumnsPerRow * newRowCount)
                              )
                              onAddCustomSection(created)
                              expandedEditorSectionId = secId
                              creatorType = null
                            }
                          },
                          colors = ButtonDefaults.buttonColors(containerColor = AdminHubPrimaryRed, contentColor = Color.White),
                          shape = RoundedCornerShape(12.dp),
                          modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("save_new_home_block_btn")
                        ) {
                          Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                          Spacer(modifier = Modifier.width(6.dp))
                          Text("হোম পেজে যুক্ত করুন", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                          onClick = { creatorType = null },
                          border = BorderStroke(1.2.dp, AdminHubRedBorder),
                          shape = RoundedCornerShape(12.dp),
                          modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                          Text("বাতিল", fontSize = 12.sp, color = AdminHubBlackText, fontWeight = FontWeight.Bold)
                        }
                      }
                    }
                  }
                }
              }
            }

            // Dynamic Ordered Section Cards (Cream Background + Black Text + Red Border + Per-Block Customize)
            itemsIndexed(homeSections, key = { _, s -> s.id }) { index, section ->
              val isProductBlock = section.type in setOf(
                "new_products", "hot_sale", "b2g1_offers", "best_deals", "all_products", "category_products", "custom_products"
              )
              val isLayoutConfigurable = isProductBlock || section.type == "reels_showcase" || section.type == "combo_packs"
              val gridCfg = remember(section) { resolveBlockGridConfig(section) }
              val layoutSummary = "${gridCfg.cols} কলাম × ${gridCfg.rows} লাইন • ${if (gridCfg.isSlider) "স্লাইডার" else "গ্রিড"}"
              val isExpanded = expandedEditorSectionId == section.id
              val isCustomizerOpen = customizingSectionId == section.id
              val hasCustomStyle = section.customStyle != BlockCustomStyle()
              val blockSearch = sectionProductQueries[section.id].orEmpty()

              val cardBg by animateColorAsState(
                targetValue = if (section.enabled) AdminHubCreamBg else AdminHubCreamNested.copy(alpha = 0.7f),
                label = "block_bg_color"
              )

              Surface(
                shape = RoundedCornerShape(18.dp),
                color = cardBg,
                border = BorderStroke(if (isExpanded || isCustomizerOpen) 2.dp else 1.5.dp, AdminHubRedBorder),
                shadowElevation = if (isExpanded || isCustomizerOpen) 4.dp else 2.dp,
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("home_setting_block_${section.id}")
              ) {
                Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                  // Left Red Status Accent Strip
                  Box(
                    modifier = Modifier
                      .width(5.dp)
                      .fillMaxHeight()
                      .background(
                        if (section.enabled) AdminHubPrimaryRed else AdminHubRedBorder.copy(alpha = 0.4f)
                      )
                  )

                  Column(
                    modifier = Modifier
                      .weight(1f)
                      .padding(13.dp)
                  ) {
                    // Header Row: Icon + Rank + Title + Spec + Switch
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                      ) {
                        Box(
                          modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(AdminHubCreamNested)
                            .border(1.5.dp, AdminHubRedBorder, RoundedCornerShape(12.dp)),
                          contentAlignment = Alignment.Center
                        ) {
                          Icon(
                            imageVector = sectionVectorIcon(section.type),
                            contentDescription = null,
                            tint = if (section.enabled) AdminHubPrimaryRed else AdminHubBlackText,
                            modifier = Modifier.size(20.dp)
                          )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                          Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                          ) {
                            Surface(
                              shape = RoundedCornerShape(7.dp),
                              color = if (section.enabled) AdminHubPrimaryRed else Color(0xFF525252)
                            ) {
                              Text(
                                text = (index + 1).toString().padStart(2, '0'),
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                              )
                            }
                            Text(
                              text = section.title,
                              fontSize = 13.5.sp,
                              fontWeight = FontWeight.ExtraBold,
                              color = AdminHubBlackText,
                              maxLines = 1,
                              overflow = TextOverflow.Ellipsis
                            )
                          }

                          Spacer(modifier = Modifier.height(3.dp))

                          Text(
                            text = when (section.type) {
                              "search_bar" -> "স্ট্রাকচারাল ব্লক • সার্চ ও ক্যাটাগরি বার (↑↓)"
                              "top_banner" -> "স্ট্রাকচারাল ব্লক • হিরো ব্যানার ক্যারোসেল (↑↓)"
                              "voucher_strip" -> "স্ট্রাকচারাল ব্লক • ভাউচার কার্ড স্ট্রিপ (↑↓)"
                              "category_slider" -> "স্ট্রাকচারাল ব্লক • ক্যাটাগরি আইকন রো (↑↓)"
                              "google_map" -> "স্ট্রাকচারাল ব্লক • Google Map লোকেশন কার্ড (↑↓)"
                              "footer_block" -> "স্ট্রাকচারাল ব্লক • ফুটার, ট্রাস্ট ব্যাজ ও কপিরাইট (↑↓)"
                              "new_products" -> "$layoutSummary • নতুন + ${section.productIds.size} পিন্ড"
                              "hot_sale" -> "$layoutSummary • ${products.count { it.isHotSale || section.productIds.contains(it.id) }} টি পণ্য"
                              "combo_packs" -> "$layoutSummary • বান্ডেল অফার"
                              "b2g1_offers" -> "$layoutSummary • ${products.count { it.isB2G1 || section.productIds.contains(it.id) }} টি পণ্য"
                              "best_deals" -> "$layoutSummary • ${section.productIds.size} সিলেক্টেড"
                              "reels_showcase" -> "$layoutSummary • শপেবল রিলস"
                              "all_products" -> "$layoutSummary • সম্পূর্ণ ক্যাটালগ"
                              "category_products" -> "$layoutSummary • ${section.categoryName}"
                              "promo_banner" -> "প্রমোশন ব্যানার • ${section.bannerLinkCategory}"
                              else -> section.subtitle.ifBlank { section.type }
                            } + if (hasCustomStyle) " • 🎨 কাস্টম" else "",
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = AdminHubBlackText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                          )
                        }
                      }

                      Spacer(modifier = Modifier.width(6.dp))

                      Switch(
                        checked = section.enabled,
                        onCheckedChange = { onToggleSection(section.id) },
                        colors = SwitchDefaults.colors(
                          checkedThumbColor = Color.White,
                          checkedTrackColor = AccentGreen,
                          uncheckedThumbColor = Color.White,
                          uncheckedTrackColor = Color(0xFF94A3B8)
                        ),
                        modifier = Modifier.testTag("toggle_section_${section.id}")
                      )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Action Footer Rail: Reorder Stepper | Customize Design Pill | Config/Product Pill | Delete
                    FlowRow(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                      verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                      // Grouped Reorder Stepper
                      Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = AdminHubCreamNested,
                        border = BorderStroke(1.2.dp, AdminHubRedBorder)
                      ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                          IconButton(
                            onClick = { onMoveSection(section.id, -1) },
                            enabled = index > 0,
                            modifier = Modifier
                              .size(38.dp)
                              .testTag("move_up_${section.id}")
                          ) {
                            Icon(
                              imageVector = Icons.Default.ArrowUpward,
                              contentDescription = "উপরে নিন",
                              tint = if (index > 0) AdminHubPrimaryRed else Color(0xFFCBD5E1),
                              modifier = Modifier.size(16.dp)
                            )
                          }
                          Box(
                            modifier = Modifier
                              .width(1.dp)
                              .height(18.dp)
                              .background(AdminHubRedBorder.copy(alpha = 0.5f))
                          )
                          IconButton(
                            onClick = { onMoveSection(section.id, 1) },
                            enabled = index < homeSections.lastIndex,
                            modifier = Modifier
                              .size(38.dp)
                              .testTag("move_down_${section.id}")
                          ) {
                            Icon(
                              imageVector = Icons.Default.ArrowDownward,
                              contentDescription = "নিচে নিন",
                              tint = if (index < homeSections.lastIndex) AdminHubPrimaryRed else Color(0xFFCBD5E1),
                              modifier = Modifier.size(16.dp)
                            )
                          }
                        }
                      }

                      // Per-Block Customize Button (Available on EVERY block)
                      Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isCustomizerOpen) AdminHubPrimaryRed else Color.White,
                        border = BorderStroke(1.5.dp, AdminHubRedBorder),
                        modifier = Modifier
                          .heightIn(min = 38.dp)
                          .clip(RoundedCornerShape(10.dp))
                          .clickable {
                            if (isCustomizerOpen) {
                              customizingSectionId = null
                            } else {
                              customizingSectionId = section.id
                              expandedEditorSectionId = null
                            }
                          }
                          .testTag("customize_block_${section.id}")
                      ) {
                        Row(
                          modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Outlined.Palette,
                            contentDescription = "কাস্টমাইজ",
                            tint = if (isCustomizerOpen) Color.White else AdminHubPrimaryRed,
                            modifier = Modifier.size(15.dp)
                          )
                          Text(
                            text = if (isCustomizerOpen) "ডিজাইন বন্ধ" else "কাস্টমাইজ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isCustomizerOpen) Color.White else AdminHubBlackText
                          )
                        }
                      }

                      if (isLayoutConfigurable || section.type == "promo_banner") {
                        Surface(
                          shape = RoundedCornerShape(10.dp),
                          color = if (isExpanded) AdminHubPrimaryRed else AdminHubCreamNested,
                          border = BorderStroke(1.2.dp, AdminHubRedBorder),
                          modifier = Modifier
                            .heightIn(min = 38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable {
                              if (isExpanded) {
                                expandedEditorSectionId = null
                              } else {
                                expandedEditorSectionId = section.id
                                customizingSectionId = null
                              }
                            }
                            .testTag("manage_block_${section.id}")
                        ) {
                          Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                          ) {
                            Icon(
                              imageVector = Icons.Outlined.Tune,
                              contentDescription = null,
                              tint = if (isExpanded) Color.White else AdminHubBlackText,
                              modifier = Modifier.size(14.dp)
                            )
                            Text(
                              text = when {
                                isExpanded -> "বন্ধ করুন"
                                isProductBlock -> "কনফিগার ও প্রোডাক্ট"
                                section.type == "reels_showcase" || section.type == "combo_packs" -> "গ্রিড ও কলাম"
                                else -> "ব্যানার এডিট"
                              },
                              fontSize = 11.sp,
                              fontWeight = FontWeight.Bold,
                              color = if (isExpanded) Color.White else AdminHubBlackText
                            )
                            Icon(
                              imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                              contentDescription = null,
                              tint = if (isExpanded) Color.White else AdminHubBlackText,
                              modifier = Modifier.size(15.dp)
                            )
                          }
                        }
                      }

                      val isStructuralSection = section.type in setOf(
                        "search_bar", "top_banner", "voucher_strip", "category_slider", "google_map", "footer_block"
                      )
                      if (!isStructuralSection) {
                        Surface(
                          shape = RoundedCornerShape(10.dp),
                          color = Color.White,
                          border = BorderStroke(1.2.dp, AdminHubRedBorder)
                        ) {
                          IconButton(
                            onClick = { onDeleteSection(section.id) },
                            modifier = Modifier
                              .size(38.dp)
                              .testTag("delete_section_${section.id}")
                          ) {
                            Icon(
                              imageVector = Icons.Outlined.DeleteOutline,
                              contentDescription = "ব্লক মুছুন",
                              tint = AdminHubPrimaryRed,
                              modifier = Modifier.size(17.dp)
                            )
                          }
                        }
                      }
                    }

                    // Per-Block Design Customizer Drawer
                    AnimatedVisibility(
                      visible = isCustomizerOpen,
                      enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                      exit = shrinkVertically() + fadeOut()
                    ) {
                      Column(modifier = Modifier.padding(top = 12.dp)) {
                        BlockDesignCustomizerPanel(
                          section = section,
                          onUpdateStyle = { nextStyle ->
                            onUpdateSection(section.id) { it.copy(customStyle = nextStyle) }
                          },
                          onResetStyle = {
                            onUpdateSection(section.id) { it.copy(customStyle = BlockCustomStyle()) }
                          }
                        )
                      }
                    }

                    // Smooth Animated Inline Editor Drawer
                    AnimatedVisibility(
                      visible = isExpanded,
                      enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                      exit = shrinkVertically() + fadeOut()
                    ) {
                      Column(
                        modifier = Modifier.padding(top = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                      ) {
                        HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

                        var editTitle by remember(section.id, section.title) { mutableStateOf(section.title) }
                        var editSubtitle by remember(section.id, section.subtitle) { mutableStateOf(section.subtitle) }
                        var editIcon by remember(section.id, section.icon) { mutableStateOf(section.icon) }

                        Row(
                          modifier = Modifier.fillMaxWidth(),
                          horizontalArrangement = Arrangement.spacedBy(6.dp),
                          verticalAlignment = Alignment.CenterVertically
                        ) {
                          OutlinedTextField(
                            value = editIcon,
                            onValueChange = { editIcon = it },
                            label = { Text("আইকন", fontSize = 10.sp) },
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            colors = creamOutlinedTextFieldColors(),
                            modifier = Modifier.width(66.dp)
                          )
                          OutlinedTextField(
                            value = editTitle,
                            onValueChange = { editTitle = it },
                            label = { Text("ব্লকের শিরোনাম", fontSize = 10.sp) },
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            colors = creamOutlinedTextFieldColors(),
                            modifier = Modifier.weight(1f)
                          )
                          Button(
                            onClick = {
                              if (editTitle.isNotBlank()) {
                                onUpdateSection(section.id) {
                                  it.copy(
                                    title = editTitle.trim(),
                                    subtitle = editSubtitle.trim(),
                                    icon = editIcon.trim().ifBlank { it.icon }
                                  )
                                }
                              }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AdminHubPrimaryRed, contentColor = Color.White),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier.heightIn(min = 48.dp)
                          ) {
                            Text("সেভ", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                          }
                        }

                        OutlinedTextField(
                          value = editSubtitle,
                          onValueChange = { editSubtitle = it },
                          label = { Text("সাবটাইটেল / বিবরণ (ঐচ্ছিক)", fontSize = 10.5.sp) },
                          singleLine = true,
                          shape = RoundedCornerShape(10.dp),
                          colors = creamOutlinedTextFieldColors(),
                          modifier = Modifier.fillMaxWidth()
                        )

                        if (section.type == "category_products") {
                          Row(
                            modifier = Modifier
                              .fillMaxWidth()
                              .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                          ) {
                            categories.filter { it.type != "parent" }.forEach { cat ->
                              CreamRedChoiceChip(
                                label = "${cat.icon} ${cat.name}",
                                selected = section.categoryName == cat.name,
                                onClick = {
                                  onUpdateSection(section.id) {
                                    it.copy(categoryName = cat.name, badge = cat.name)
                                  }
                                }
                              )
                            }
                          }
                        }

                        if (isLayoutConfigurable) {
                          Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = AdminHubCreamNested,
                            border = BorderStroke(1.2.dp, AdminHubRedBorder),
                            modifier = Modifier.fillMaxWidth()
                          ) {
                            Column(
                              modifier = Modifier.padding(12.dp),
                              verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                              Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                              ) {
                                Text(
                                  text = "কলাম ও গ্রিড ডিসপ্লে",
                                  fontSize = 12.sp,
                                  fontWeight = FontWeight.ExtraBold,
                                  color = AdminHubBlackText
                                )
                                Surface(
                                  shape = RoundedCornerShape(8.dp),
                                  color = Color.White,
                                  border = BorderStroke(1.2.dp, AdminHubRedBorder)
                                ) {
                                  Text(
                                    text = layoutSummary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AdminHubBlackText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                  )
                                }
                              }

                              // Dynamic Live Mini-Grid Preview Diagram
                              MiniLayoutPreviewDiagram(
                                cols = gridCfg.cols,
                                rows = if (gridCfg.isSlider) 1 else gridCfg.rows,
                                isSlider = gridCfg.isSlider
                              )

                              // Columns per row (2 / 3 / 4) & Mode (Slider / Grid)
                              Row(
                                modifier = Modifier
                                  .fillMaxWidth()
                                  .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                              ) {
                                Text(
                                  text = "কলাম:",
                                  fontSize = 10.5.sp,
                                  fontWeight = FontWeight.Bold,
                                  color = AdminHubBlackText
                                )
                                listOf(2 to "২টি", 3 to "৩টি", 4 to "৪টি").forEach { (cols, label) ->
                                  CreamRedChoiceChip(
                                    label = label,
                                    selected = gridCfg.cols == cols,
                                    onClick = {
                                      onUpdateSection(section.id) { sec ->
                                        val targetMax = if (sec.displayStyle == "grid") {
                                          cols * gridCfg.rows
                                        } else if (sec.type == "reels_showcase") {
                                          cols
                                        } else {
                                          maxOf(sec.maxItems, cols * 2)
                                        }
                                        sec.copy(columnsPerRow = cols, maxItems = targetMax)
                                      }
                                    },
                                    modifier = Modifier.testTag("cols_${section.id}_$cols")
                                  )
                                }

                                Spacer(modifier = Modifier.width(4.dp))

                                listOf("slider" to "স্লাইডার", "grid" to "গ্রিড").forEach { (styleKey, styleLabel) ->
                                  CreamRedChoiceChip(
                                    label = styleLabel,
                                    selected = (if (gridCfg.isSlider) "slider" else "grid") == styleKey,
                                    onClick = {
                                      onUpdateSection(section.id) { sec ->
                                        val nextRows = if (styleKey == "slider") 1 else maxOf(gridCfg.rows, 2)
                                        sec.copy(
                                          displayStyle = styleKey,
                                          rowCount = nextRows,
                                          layout = if (styleKey == "slider") "slider3" else "grid3x2",
                                          maxItems = if (styleKey == "slider") {
                                            if (sec.type == "reels_showcase") gridCfg.cols else 12
                                          } else {
                                            gridCfg.cols * nextRows
                                          }
                                        )
                                      }
                                    },
                                    modifier = Modifier.testTag("style_${section.id}_$styleKey")
                                  )
                                }
                              }

                              // Row Count (1..4)
                              Row(
                                modifier = Modifier
                                  .fillMaxWidth()
                                  .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                              ) {
                                Text(
                                  text = "লাইন:",
                                  fontSize = 10.5.sp,
                                  fontWeight = FontWeight.Bold,
                                  color = AdminHubBlackText
                                )
                                (1..4).forEach { r ->
                                  CreamRedChoiceChip(
                                    label = "${r} লাইন",
                                    selected = gridCfg.rows == r,
                                    onClick = {
                                      onUpdateSection(section.id) { sec ->
                                        val nextStyle = if (r > 1) "grid" else sec.displayStyle
                                        sec.copy(
                                          rowCount = r,
                                          displayStyle = nextStyle,
                                          layout = if (nextStyle == "grid") "grid3x2" else "slider3",
                                          maxItems = if (nextStyle == "grid") {
                                            gridCfg.cols * r
                                          } else if (sec.type == "reels_showcase") {
                                            gridCfg.cols
                                          } else {
                                            12
                                          }
                                        )
                                      }
                                    },
                                    modifier = Modifier.testTag("rows_${section.id}_$r")
                                  )
                                }
                              }
                            }
                          }
                        }

                        if (isProductBlock) {
                          OutlinedTextField(
                            value = blockSearch,
                            onValueChange = { q ->
                              sectionProductQueries = sectionProductQueries + (section.id to q)
                            },
                            leadingIcon = {
                              Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = AdminHubPrimaryRed,
                                modifier = Modifier.size(18.dp)
                              )
                            },
                            placeholder = {
                              Text(
                                "${section.title}-এর প্রোডাক্ট খুঁজুন (নাম, SKU)...",
                                fontSize = 11.sp
                              )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = creamOutlinedTextFieldColors(),
                            modifier = Modifier
                              .fillMaxWidth()
                              .testTag("block_search_${section.id}")
                          )

                          val filteredBlockProducts = remember(products, blockSearch) {
                            val q = blockSearch.trim().lowercase()
                            if (q.isEmpty()) products
                            else products.filter {
                              "${it.name} ${it.sku} ${it.category}".lowercase().contains(q)
                            }
                          }

                          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            filteredBlockProducts.take(15).forEach { prod ->
                              val isSelected = when (section.type) {
                                "hot_sale" -> prod.isHotSale || section.productIds.contains(prod.id)
                                "b2g1_offers" -> prod.isB2G1 || section.productIds.contains(prod.id)
                                "best_deals" -> section.productIds.contains(prod.id) || prod.isBestDeal
                                else -> section.productIds.contains(prod.id)
                              }
                              Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) AdminHubCreamNested else Color.White,
                                border = BorderStroke(
                                  1.2.dp,
                                  AdminHubRedBorder
                                ),
                                modifier = Modifier
                                  .fillMaxWidth()
                                  .clickable { onToggleProductInSection(section.id, prod.id) }
                                  .testTag("picker_${section.id}_${prod.id}")
                              ) {
                                Row(
                                  modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                  verticalAlignment = Alignment.CenterVertically,
                                  horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                  Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                                    modifier = Modifier.weight(1f)
                                  ) {
                                    AppImage(
                                      model = prod.imageUrl,
                                      contentDescription = prod.name,
                                      modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(9.dp))
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                      Text(
                                        text = prod.name,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AdminHubBlackText,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                      )
                                      Text(
                                        text = "${prod.category} • SKU: ${prod.sku} • ৳${prod.price}",
                                        fontSize = 10.sp,
                                        color = AdminHubBlackText,
                                        maxLines = 1
                                      )
                                    }
                                  }

                                  Surface(
                                    shape = RoundedCornerShape(9.dp),
                                    color = if (isSelected) AdminHubPrimaryRed else Color.White,
                                    border = BorderStroke(1.2.dp, AdminHubRedBorder)
                                  ) {
                                    Text(
                                      text = if (isSelected) "✓ যুক্ত" else "+ যোগ",
                                      fontSize = 10.5.sp,
                                      fontWeight = FontWeight.Bold,
                                      color = if (isSelected) Color.White else AdminHubBlackText,
                                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }

        "BANNERS" -> {
          Column(modifier = Modifier.fillMaxSize()) {
            CreamRedHubCard(
              containerColor = AdminHubCreamBg,
              borderColor = AdminHubRedBorder,
              borderWidth = 1.5.dp,
              contentPadding = 14.dp
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "হিরো ব্যানার স্লাইডার (${banners.size})",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    color = AdminHubBlackText
                  )
                  Text(
                    text = "স্টোরফ্রন্টের শীর্ষ ব্যানার চালু/বন্ধ ও নতুন ব্যানার যোগ করুন",
                    fontSize = 11.sp,
                    color = AdminHubBlackText
                  )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = AdminHubPrimaryRed,
                  border = BorderStroke(1.2.dp, AdminHubRedBorder),
                  shadowElevation = 2.dp,
                  modifier = Modifier
                    .heightIn(min = 44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onAddBannerClick)
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                  ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Text("নতুন ব্যানার", fontSize = 11.5.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                  }
                }
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Global Banner Settings Overlay On/Off Switch
            val currentHp = storeConfig.pageConfig.homePage
            PageConfigSwitchRow(
              title = "Banner Overlay On/Off",
              subtitle = if (currentHp.bannerOverlayEnabled) {
                "চালু: ব্যানারের টাইটেল/সাবটাইটেল/বাটন দেখাবে (যদি লেখা থাকে)"
              } else {
                "বন্ধ (Off): কোনো লেখা দেখাবে না, শুধু পরিষ্কার ব্যানার ছবি দেখাবে"
              },
              checked = currentHp.bannerOverlayEnabled,
              onCheckedChange = { enabled ->
                onSaveStoreConfig(
                  storeConfig.copy(
                    pageConfig = storeConfig.pageConfig.copy(
                      homePage = currentHp.copy(bannerOverlayEnabled = enabled)
                    )
                  )
                )
              },
              testTag = "home_banner_global_overlay_switch"
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
              verticalArrangement = Arrangement.spacedBy(10.dp),
              contentPadding = PaddingValues(bottom = 24.dp)
            ) {
              itemsIndexed(banners) { _, b ->
                Surface(
                  shape = RoundedCornerShape(16.dp),
                  color = AdminHubCreamBg,
                  border = BorderStroke(1.5.dp, AdminHubRedBorder),
                  shadowElevation = 2.dp,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Column(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                  ) {
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      AppImage(
                        model = b.imageUrl,
                        contentDescription = b.title.ifBlank { "ব্যানার ছবি" },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                          .width(74.dp)
                          .height(54.dp)
                          .clip(RoundedCornerShape(10.dp))
                      )
                      Spacer(modifier = Modifier.width(12.dp))
                      Column(modifier = Modifier.weight(1f)) {
                        Text(
                          text = b.title.ifBlank { "(শুধু ছবি — টাইটেল নেই)" },
                          fontSize = 13.sp,
                          fontWeight = FontWeight.ExtraBold,
                          color = AdminHubBlackText,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis
                        )
                        if (b.subtitle.isNotBlank()) {
                          Text(
                            text = b.subtitle,
                            fontSize = 11.sp,
                            color = AdminHubBlackText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                          )
                        }
                        Row(
                          horizontalArrangement = Arrangement.spacedBy(6.dp),
                          verticalAlignment = Alignment.CenterVertically,
                          modifier = Modifier.padding(top = 3.dp)
                        ) {
                          if (b.buttonText.isNotBlank()) {
                            Surface(
                              shape = RoundedCornerShape(6.dp),
                              color = AdminHubCreamNested,
                              border = BorderStroke(1.dp, AdminHubRedBorder)
                            ) {
                              Text(
                                text = b.buttonText,
                                fontSize = 10.sp,
                                color = AdminHubBlackText,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                              )
                            }
                          }
                          Text(
                            text = if (b.link.isNotBlank()) "🔗 ${b.link}" else "লিংক নেই",
                            fontSize = 10.sp,
                            color = AdminHubBlackText,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                          )
                        }
                      }
                      Switch(
                        checked = b.isActive,
                        onCheckedChange = { onToggleBanner(b.id) },
                        colors = SwitchDefaults.colors(
                          checkedThumbColor = Color.White,
                          checkedTrackColor = AccentGreen,
                          uncheckedThumbColor = Color.White,
                          uncheckedTrackColor = Color(0xFF94A3B8)
                        )
                      )
                    }

                    // Per-banner action row: Hide/Show Overlay, Edit, Delete
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      OutlinedButton(
                        onClick = { onToggleBannerOverlay(b.id) },
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.2.dp, AdminHubRedBorder),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                          .weight(1f)
                          .heightIn(min = 42.dp)
                          .testTag("home_banner_overlay_btn_${b.id}")
                      ) {
                        Icon(
                          imageVector = if (b.showOverlay) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                          contentDescription = null,
                          tint = AdminHubPrimaryRed,
                          modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                          text = if (b.showOverlay) "Hide Overlay" else "Show Overlay",
                          fontSize = 10.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = AdminHubBlackText,
                          maxLines = 1
                        )
                      }

                      OutlinedButton(
                        onClick = { onEditBannerClick(b) },
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.2.dp, AdminHubRedBorder),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                          .heightIn(min = 42.dp)
                          .testTag("home_banner_edit_btn_${b.id}")
                      ) {
                        Icon(
                          imageVector = Icons.Outlined.Edit,
                          contentDescription = "এডিট",
                          tint = AdminHubBlackText,
                          modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("এডিট", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
                      }

                      OutlinedButton(
                        onClick = { onDeleteBanner(b.id) },
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.2.dp, AdminHubRedBorder),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                          .heightIn(min = 42.dp)
                          .testTag("home_banner_delete_btn_${b.id}")
                      ) {
                        Icon(
                          imageVector = Icons.Outlined.DeleteOutline,
                          contentDescription = "ডিলিট",
                          tint = AdminHubPrimaryRed,
                          modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ডিলিট", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
                      }
                    }
                  }
                }
              }
            }
          }
        }

        "HEADER" -> {
          var storeName by remember(storeConfig.storeName) { mutableStateOf(storeConfig.storeName) }
          var tagline by remember(storeConfig.tagline) { mutableStateOf(storeConfig.tagline) }
          var announcementText by remember(storeConfig.announcementText) { mutableStateOf(storeConfig.announcementText) }
          var isAnnouncementEnabled by remember(storeConfig.isAnnouncementEnabled) { mutableStateOf(storeConfig.isAnnouncementEnabled) }
          var headerSavedBanner by remember { mutableStateOf(false) }

          LaunchedEffect(headerSavedBanner) {
            if (headerSavedBanner) {
              delay(2500)
              headerSavedBanner = false
            }
          }

          Column(
            modifier = Modifier
              .fillMaxSize()
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            // Live Mini Storefront Header Preview
            val previewAnnBg = if (storeConfig.design.useCustomHeaderColors) {
              parseColorHex(storeConfig.design.announcementBg, AdminHubPrimaryRed)
            } else {
              AdminHubPrimaryRed
            }
            val previewAnnTxt = if (storeConfig.design.useCustomHeaderColors) {
              parseColorHex(storeConfig.design.announcementTextColor, Color.White)
            } else {
              Color.White
            }
            val previewCartBg = if (storeConfig.design.useCustomHeaderColors) {
              parseColorHex(storeConfig.design.cartBg, AdminHubPrimaryRed)
            } else {
              AdminHubPrimaryRed
            }
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = AdminHubCreamBg,
              border = BorderStroke(1.5.dp, AdminHubRedBorder),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Text(
                  text = "লাইভ হেডার প্রিভিউ",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = AdminHubBlackText
                )
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  border = BorderStroke(1.2.dp, AdminHubRedBorder),
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Column {
                    if (isAnnouncementEnabled) {
                      Box(
                        modifier = Modifier
                          .fillMaxWidth()
                          .background(previewAnnBg)
                          .padding(horizontal = 10.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center
                      ) {
                        Text(
                          text = announcementText.ifBlank { "ঈদ স্পেশাল অফার চলছে!" },
                          fontSize = 10.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = previewAnnTxt,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis
                        )
                      }
                    }
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                      Column(modifier = Modifier.weight(1f)) {
                        Text(
                          text = storeName.ifBlank { "SAJGOJ FASHION" },
                          fontSize = 13.5.sp,
                          fontWeight = FontWeight.Black,
                          color = AdminHubBlackText,
                          maxLines = 1
                        )
                        Text(
                          text = tagline.ifBlank { "রয়েল বুটিক ও জুয়েলারি কালেকশন" },
                          fontSize = 10.sp,
                          color = AdminHubBlackText,
                          fontWeight = FontWeight.SemiBold,
                          maxLines = 1
                        )
                      }
                      Surface(
                        shape = RoundedCornerShape(50),
                        color = previewCartBg
                      ) {
                        Text(
                          text = "কার্ট (0)",
                          fontSize = 10.sp,
                          fontWeight = FontWeight.Bold,
                          color = Color.White,
                          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                      }
                    }
                  }
                }
              }
            }

            Surface(
              shape = RoundedCornerShape(18.dp),
              color = AdminHubCreamBg,
              border = BorderStroke(1.5.dp, AdminHubRedBorder),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
              ) {
                Text(
                  text = "ব্র্যান্ড ও অ্যানাউন্সমেন্ট সেটিংস",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = AdminHubBlackText
                )

                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = AdminHubCreamNested,
                  border = BorderStroke(1.2.dp, AdminHubRedBorder),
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
                      text = "অ্যানাউন্সমেন্ট বার প্রদর্শন করুন",
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = AdminHubBlackText
                    )
                    Switch(
                      checked = isAnnouncementEnabled,
                      onCheckedChange = { isAnnouncementEnabled = it },
                      colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AccentGreen)
                    )
                  }
                }

                OutlinedTextField(
                  value = announcementText,
                  onValueChange = { announcementText = it },
                  label = { Text("অ্যানাউন্সমেন্ট নোটিশ টেক্সট") },
                  singleLine = true,
                  shape = RoundedCornerShape(12.dp),
                  colors = creamOutlinedTextFieldColors(),
                  modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                  value = storeName,
                  onValueChange = { storeName = it },
                  label = { Text("স্টোর ব্র্যান্ড নাম") },
                  singleLine = true,
                  shape = RoundedCornerShape(12.dp),
                  colors = creamOutlinedTextFieldColors(),
                  modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                  value = tagline,
                  onValueChange = { tagline = it },
                  label = { Text("ট্যাগলাইন / স্লোগান") },
                  singleLine = true,
                  shape = RoundedCornerShape(12.dp),
                  colors = creamOutlinedTextFieldColors(),
                  modifier = Modifier.fillMaxWidth()
                )

                CreamRedPrimaryButton(
                  text = if (headerSavedBanner) "হেডার সেটিংস সেভ হয়েছে" else "হেডার সেটিংস সেভ করুন",
                  icon = if (headerSavedBanner) Icons.Default.Check else Icons.Outlined.Storefront,
                  containerColor = if (headerSavedBanner) Color(0xFF059669) else AdminHubPrimaryRed,
                  onClick = {
                    onSaveStoreConfig(
                      storeConfig.copy(
                        storeName = storeName.trim().ifBlank { storeConfig.storeName },
                        tagline = tagline.trim().ifBlank { storeConfig.tagline },
                        announcementText = announcementText.trim(),
                        isAnnouncementEnabled = isAnnouncementEnabled
                      )
                    )
                    headerSavedBanner = true
                  },
                  modifier = Modifier.fillMaxWidth()
                )
              }
            }
          }
        }

        "DESIGN" -> {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            HomePageLivePreview(
              hp = storeConfig.pageConfig.homePage,
              storeConfig = storeConfig,
              homeSections = homeSections,
              categories = categories
            )

            Surface(
              shape = RoundedCornerShape(16.dp),
              color = AdminHubCreamBg,
              border = BorderStroke(1.5.dp, AdminHubRedBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                HomePageDeveloperStudio(
                  hp = storeConfig.pageConfig.homePage,
                  homeSections = homeSections,
                  categories = categories,
                  storeConfig = storeConfig,
                  onUpdateHomePage = { nextHp ->
                    onSaveStoreConfig(
                      storeConfig.copy(
                        pageConfig = storeConfig.pageConfig.copy(homePage = nextHp)
                      )
                    )
                  },
                  onToggleSection = onToggleSection,
                  onMoveSection = onMoveSection,
                  onResetHomePage = {
                    onSaveStoreConfig(
                      storeConfig.copy(
                        pageConfig = storeConfig.pageConfig.copy(homePage = HomePageConfig())
                      )
                    )
                  }
                )
              }
            }

            StorefrontDesignStudioPanel(
              config = storeConfig,
              onSaveConfig = onSaveStoreConfig
            )
          }
        }

        "FOOTER_PAGES" -> {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = AdminHubCreamBg,
              border = BorderStroke(1.5.dp, AdminHubRedBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                FooterPagesEditorControls(
                  hp = storeConfig.pageConfig.homePage,
                  storeConfig = storeConfig,
                  onUpdate = { nextHp ->
                    onSaveStoreConfig(
                      storeConfig.copy(
                        pageConfig = storeConfig.pageConfig.copy(homePage = nextHp)
                      )
                    )
                  }
                )
              }
            }
          }
        }

        "OFFERS_PAGE" -> {
          val op = storeConfig.offerPage
          var offerProductSearch by remember { mutableStateOf("") }
          var pageTitleInput by remember(op.pageTitle) { mutableStateOf(op.pageTitle) }
          var pageSubtitleInput by remember(op.pageSubtitle) { mutableStateOf(op.pageSubtitle) }
          var comboTitleInput by remember(op.comboBlockTitle) { mutableStateOf(op.comboBlockTitle) }
          var b2g1TitleInput by remember(op.b2g1BlockTitle) { mutableStateOf(op.b2g1BlockTitle) }
          var customTitleInput by remember(op.customBlockTitle) { mutableStateOf(op.customBlockTitle) }
          var customIconInput by remember(op.customBlockIcon) { mutableStateOf(op.customBlockIcon) }

          val filteredOfferProducts = remember(products, offerProductSearch) {
            val q = offerProductSearch.trim().lowercase()
            if (q.isEmpty()) products
            else products.filter {
              "${it.name} ${it.sku} ${it.category}".lowercase().contains(q)
            }
          }

          val virtualOfferCustomSection = HomeSectionConfig(
            id = "offers_tab_custom_products",
            type = "offer_custom_products",
            title = customTitleInput.ifBlank { "স্পেশাল অফার প্রোডাক্ট" },
            icon = customIconInput.ifBlank { "🔥" },
            layout = if (op.customDisplayStyle == "slider") "slider3" else "grid",
            displayStyle = op.customDisplayStyle.ifBlank { "grid" },
            columnsPerRow = op.customColumnsPerRow.coerceIn(2, 4),
            rowCount = op.customRowCount.coerceIn(1, 4),
            productIds = op.customProductIds,
            customStyle = op.customStyle
          )

          Column(
            modifier = Modifier
              .fillMaxSize()
              .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            CreamRedHubCard(
              containerColor = AdminHubCreamBg,
              borderColor = AdminHubRedBorder,
              borderWidth = 1.5.dp,
              contentPadding = 14.dp
            ) {
              Text(
                text = "🎁 অফার পেজ ও কাস্টমাইজ অফার প্রোডাক্ট",
                fontSize = 15.sp,
                fontWeight = FontWeight.Black,
                color = AdminHubBlackText
              )
              Text(
                text = "নিচের \"অফার\" বাটনে ক্লিক করলে ভাউচার পেজের বদলে হোম পেজ স্টাইলে কম্বো প্যাক, Buy 2 Get 1 Free ও আপনার নির্বাচিত কাস্টম অফার প্রোডাক্ট দেখাবে।",
                fontSize = 11.sp,
                color = AdminHubBlackText
              )

              OutlinedTextField(
                value = pageTitleInput,
                onValueChange = {
                  pageTitleInput = it
                  onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(pageTitle = it)))
                },
                label = { Text("অফার পেজ শিরোনাম", fontSize = 11.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = creamOutlinedTextFieldColors(),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("offer_page_title_input")
              )

              OutlinedTextField(
                value = pageSubtitleInput,
                onValueChange = {
                  pageSubtitleInput = it
                  onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(pageSubtitle = it)))
                },
                label = { Text("সাব-টাইটেল", fontSize = 11.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = creamOutlinedTextFieldColors(),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("offer_page_subtitle_input")
              )

              // 3 Block Visibility & Title Controls
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = AdminHubCreamNested,
                border = BorderStroke(1.2.dp, AdminHubRedBorder),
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
                    Text("🎁 কম্বো প্যাক ব্লক দেখান", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
                    Switch(
                      checked = op.showComboBlock,
                      onCheckedChange = {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(showComboBlock = it)))
                      },
                      colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AdminHubPrimaryRed),
                      modifier = Modifier.testTag("offer_page_combo_switch")
                    )
                  }
                  OutlinedTextField(
                    value = comboTitleInput,
                    onValueChange = {
                      comboTitleInput = it
                      onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(comboBlockTitle = it)))
                    },
                    label = { Text("কম্বো ব্লকের শিরোনাম", fontSize = 11.sp) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = creamOutlinedTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                  )

                  HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text("🎉 Buy 2 Get 1 Free ব্লক দেখান", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
                    Switch(
                      checked = op.showB2G1Block,
                      onCheckedChange = {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(showB2G1Block = it)))
                      },
                      colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AdminHubPrimaryRed),
                      modifier = Modifier.testTag("offer_page_b2g1_switch")
                    )
                  }
                  OutlinedTextField(
                    value = b2g1TitleInput,
                    onValueChange = {
                      b2g1TitleInput = it
                      onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(b2g1BlockTitle = it)))
                    },
                    label = { Text("Buy 2 Get 1 ব্লকের শিরোনাম", fontSize = 11.sp) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = creamOutlinedTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                  )

                  HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text("🔥 কাস্টম অফার প্রোডাক্ট ব্লক দেখান", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
                    Switch(
                      checked = op.showCustomProductsBlock,
                      onCheckedChange = {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(showCustomProductsBlock = it)))
                      },
                      colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AdminHubPrimaryRed),
                      modifier = Modifier.testTag("offer_page_custom_switch")
                    )
                  }
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                  ) {
                    OutlinedTextField(
                      value = customTitleInput,
                      onValueChange = {
                        customTitleInput = it
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customBlockTitle = it)))
                      },
                      label = { Text("কাস্টম ব্লক শিরোনাম", fontSize = 11.sp) },
                      singleLine = true,
                      shape = RoundedCornerShape(10.dp),
                      colors = creamOutlinedTextFieldColors(),
                      modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                      value = customIconInput,
                      onValueChange = {
                        customIconInput = it
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customBlockIcon = it)))
                      },
                      label = { Text("আইকন", fontSize = 11.sp) },
                      singleLine = true,
                      shape = RoundedCornerShape(10.dp),
                      colors = creamOutlinedTextFieldColors(),
                      modifier = Modifier.width(84.dp)
                    )
                  }
                }
              }
            }

            // Custom Offer Products Layout & Picker Card
            CreamRedHubCard(
              containerColor = AdminHubCreamBg,
              borderColor = AdminHubRedBorder,
              borderWidth = 1.5.dp,
              contentPadding = 14.dp
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "🛍️ কাস্টমাইজ অফার প্রোডাক্ট নির্বাচন (${op.customProductIds.size} টি)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = AdminHubBlackText
                  )
                  Text(
                    text = if (op.customProductIds.isEmpty()) "পণ্য নির্বাচন না করলে স্টোরের ডিসকাউন্ট পণ্য দেখাবে" else "আপনার নির্বাচিত প্রোডাক্টগুলো হোম পেজ স্টাইলে দেখাবে",
                    fontSize = 10.5.sp,
                    color = AdminHubBlackText
                  )
                }
                if (op.customProductIds.isNotEmpty()) {
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = AdminHubCreamNested,
                    border = BorderStroke(1.2.dp, AdminHubRedBorder),
                    modifier = Modifier
                      .clickable {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customProductIds = emptyList())))
                      }
                      .testTag("offer_page_clear_custom_products")
                  ) {
                    Text(
                      text = "🧹 ক্লিয়ার",
                      fontSize = 10.5.sp,
                      fontWeight = FontWeight.Bold,
                      color = AdminHubBlackText,
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                  }
                }
              }

              // Slider vs Grid & Columns/Rows selector
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                listOf("grid" to "গ্রিড (Grid)", "slider" to "স্লাইডার (Slider)").forEach { (styleKey, styleLabel) ->
                  val selected = op.customDisplayStyle == styleKey
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) AdminHubPrimaryRed else Color.White,
                    border = BorderStroke(1.2.dp, AdminHubRedBorder),
                    modifier = Modifier
                      .weight(1f)
                      .heightIn(min = 42.dp)
                      .clickable {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customDisplayStyle = styleKey)))
                      }
                  ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 8.dp)) {
                      Text(
                        text = styleLabel,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) Color.White else AdminHubBlackText
                      )
                    }
                  }
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                listOf(2, 3, 4).forEach { col ->
                  val selected = op.customColumnsPerRow == col
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) AdminHubPrimaryRed else Color.White,
                    border = BorderStroke(1.2.dp, AdminHubRedBorder),
                    modifier = Modifier
                      .weight(1f)
                      .clickable {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customColumnsPerRow = col)))
                      }
                  ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 7.dp)) {
                      Text(
                        text = "$col কলাম",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) Color.White else AdminHubBlackText
                      )
                    }
                  }
                }
                listOf(1, 2, 3, 4).forEach { rowC ->
                  val selected = op.customRowCount == rowC
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) AdminHubPrimaryRed else Color.White,
                    border = BorderStroke(1.2.dp, AdminHubRedBorder),
                    modifier = Modifier
                      .weight(1f)
                      .clickable {
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customRowCount = rowC)))
                      }
                  ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 7.dp)) {
                      Text(
                        text = "${rowC}L",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) Color.White else AdminHubBlackText
                      )
                    }
                  }
                }
              }

              OutlinedTextField(
                value = offerProductSearch,
                onValueChange = { offerProductSearch = it },
                leadingIcon = {
                  Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = AdminHubPrimaryRed,
                    modifier = Modifier.size(18.dp)
                  )
                },
                placeholder = { Text("অফার প্রোডাক্ট খুঁজুন (নাম, SKU)...", fontSize = 11.sp) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = creamOutlinedTextFieldColors(),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("offer_page_product_search")
              )

              Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                filteredOfferProducts.take(25).forEach { prod ->
                  val isSelected = op.customProductIds.contains(prod.id)
                  Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) AdminHubCreamNested else Color.White,
                    border = BorderStroke(1.2.dp, AdminHubRedBorder),
                    modifier = Modifier
                      .fillMaxWidth()
                      .clickable {
                        val nextIds = if (isSelected) op.customProductIds - prod.id else listOf(prod.id) + op.customProductIds
                        onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customProductIds = nextIds)))
                      }
                      .testTag("offer_page_picker_${prod.id}")
                  ) {
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(9.dp),
                        modifier = Modifier.weight(1f)
                      ) {
                        AppImage(
                          model = prod.imageUrl,
                          contentDescription = prod.name,
                          modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(9.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                          Text(
                            text = prod.name,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = AdminHubBlackText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                          )
                          Text(
                            text = "${prod.category} • SKU: ${prod.sku} • ৳${prod.price}",
                            fontSize = 10.sp,
                            color = AdminHubBlackText,
                            maxLines = 1
                          )
                        }
                      }
                      Surface(
                        shape = RoundedCornerShape(9.dp),
                        color = if (isSelected) AdminHubPrimaryRed else Color.White,
                        border = BorderStroke(1.2.dp, AdminHubRedBorder)
                      ) {
                        Text(
                          text = if (isSelected) "✓ যুক্ত" else "+ যোগ",
                          fontSize = 10.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = if (isSelected) Color.White else AdminHubBlackText,
                          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                      }
                    }
                  }
                }
              }

              BlockDesignCustomizerPanel(
                section = virtualOfferCustomSection,
                onUpdateStyle = { nextStyle ->
                  onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customStyle = nextStyle)))
                },
                onResetStyle = {
                  onSaveStoreConfig(storeConfig.copy(offerPage = op.copy(customStyle = BlockCustomStyle())))
                }
              )
            }
            Spacer(modifier = Modifier.height(24.dp))
          }
        }
      }
    }
  }
}

@Composable
private fun CreatorQuickTile(
  icon: ImageVector,
  title: String,
  subtitle: String,
  accentColor: Color,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = if (selected) AdminHubCreamNested else Color.White,
    border = BorderStroke(
      width = if (selected) 2.dp else 1.3.dp,
      color = AdminHubRedBorder
    ),
    shadowElevation = if (selected) 3.dp else 1.dp,
    modifier = modifier
      .heightIn(min = 76.dp)
      .clip(RoundedCornerShape(14.dp))
      .clickable(onClick = onClick)
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
      Box(
        modifier = Modifier
          .size(32.dp)
          .clip(CircleShape)
          .background(accentColor),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(17.dp)
        )
      }
      Text(
        text = title,
        fontSize = 11.sp,
        fontWeight = FontWeight.ExtraBold,
        color = AdminHubBlackText,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      Text(
        text = subtitle,
        fontSize = 9.5.sp,
        color = AdminHubBlackText,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}

@Composable
private fun MiniLayoutPreviewDiagram(
  cols: Int,
  rows: Int,
  isSlider: Boolean
) {
  val safeCols = cols.coerceIn(2, 4)
  val safeRows = rows.coerceIn(1, 3)
  Surface(
    shape = RoundedCornerShape(10.dp),
    color = Color.White,
    border = BorderStroke(1.2.dp, AdminHubRedBorder),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier.padding(8.dp),
      verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
      repeat(safeRows) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
          repeat(safeCols) {
            Box(
              modifier = Modifier
                .weight(1f)
                .height(if (isSlider) 26.dp else 20.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(AdminHubCreamNested)
                .border(1.dp, AdminHubRedBorder, RoundedCornerShape(6.dp))
            )
          }
          if (isSlider) {
            Box(
              modifier = Modifier
                .width(12.dp)
                .height(26.dp)
                .clip(RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp))
                .background(AdminHubCreamChip)
                .border(1.dp, AdminHubRedBorder, RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp))
            )
          }
        }
      }
    }
  }
}

private fun sectionVectorIcon(type: String): ImageVector = when (type) {
  "search_bar" -> Icons.Default.Search
  "top_banner", "hero_banner", "promo_banner" -> Icons.Outlined.ViewCarousel
  "voucher_strip", "b2g1_offers" -> Icons.Outlined.LocalOffer
  "category_slider", "category_products" -> Icons.Outlined.Category
  "google_map" -> Icons.Outlined.Storefront
  "footer_block" -> Icons.Outlined.WebAsset
  "new_products" -> Icons.Outlined.NewReleases
  "hot_sale" -> Icons.Outlined.LocalFireDepartment
  "combo_packs" -> Icons.Outlined.ShoppingBag
  "reels_showcase" -> Icons.Outlined.Movie
  "custom_products" -> Icons.Outlined.AutoAwesome
  else -> Icons.Outlined.GridView
}
