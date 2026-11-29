package com.example.ui.components

import android.media.MediaPlayer
import android.net.Uri
import android.widget.VideoView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.BlockCustomStyle
import com.example.data.model.ComboPack
import com.example.data.model.HomePageConfig
import com.example.data.model.HomeSectionConfig
import com.example.data.model.Product
import com.example.data.model.ReelItem
import com.example.data.model.StoreDesignConfig
import com.example.ui.ProductSortOption
import com.example.ui.sortStorefrontProducts
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AntiqueGoldDark
import com.example.ui.theme.BorderGold
import com.example.ui.theme.CollectionRedBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DarkEspresso
import com.example.ui.theme.NavyBlue
import com.example.ui.theme.ReelsRedBadge
import com.example.ui.theme.RoyalMaroon
import com.example.ui.theme.parseColorHex

data class ResolvedBlockCustomStyle(
  val bgColor: Color,
  val borderColor: Color,
  val borderWidth: Dp,
  val radius: Dp,
  val titleBgColor: Color,
  val titleColor: Color,
  val textColor: Color,
  val accentColor: Color,
  val seeMoreTextColor: Color,
  val fontFamily: FontFamily?,
  val titleSize: TextUnit,
  val textSize: TextUnit
)

fun resolveBlockCustomStyle(
  custom: BlockCustomStyle,
  design: StoreDesignConfig,
  homePage: HomePageConfig
): ResolvedBlockCustomStyle {
  val bgColor = custom.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) }
    ?: if (design.useCustomBlockBg) parseColorHex(design.blockBgColor, Color.White) else Color.White
  val borderColor = custom.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, BorderGold) }
    ?: if (design.useCustomBlockBg) parseColorHex(design.blockBorderColor, BorderGold) else BorderGold.copy(alpha = 0.7f)
  val borderWidth = (if (custom.borderWidthPx >= 0) custom.borderWidthPx else homePage.blockBorderWidthPx).coerceIn(0, 8).dp
  val radius = (if (custom.radiusPx >= 0) custom.radiusPx else homePage.blockRadiusPx).coerceIn(0, 36).dp
  val titleBgColor = custom.titleBgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, NavyBlue) }
    ?: parseColorHex(design.blockTitleBg, NavyBlue)
  val titleColor = custom.titleColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) }
    ?: parseColorHex(design.blockTitleText, Color.White)
  val textColor = custom.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, DarkEspresso) }
    ?: DarkEspresso
  val defaultSeeMoreBg = parseColorHex(design.seeMoreBg, NavyBlue)
  val accentColor = custom.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, defaultSeeMoreBg) }
    ?: defaultSeeMoreBg
  val seeMoreTextColor = if (custom.accentColor.isNotBlank()) Color.White else parseColorHex(design.seeMoreText, Color.White)
  val fontFamily = if (custom.fontFamily.isNotBlank()) resolvePageFontFamily(custom.fontFamily) else null
  val titleSize = (if (custom.titleSizePx in 10..32) custom.titleSizePx else 14).sp
  val textSize = (if (custom.textSizePx in 9..24) custom.textSizePx else 11).sp
  return ResolvedBlockCustomStyle(
    bgColor = bgColor,
    borderColor = borderColor,
    borderWidth = borderWidth,
    radius = radius,
    titleBgColor = titleBgColor,
    titleColor = titleColor,
    textColor = textColor,
    accentColor = accentColor,
    seeMoreTextColor = seeMoreTextColor,
    fontFamily = fontFamily,
    titleSize = titleSize,
    textSize = textSize
  )
}

data class BlockGridConfig(
  val cols: Int,
  val rows: Int,
  val isSlider: Boolean,
  val defaultLimit: Int
)

fun resolveBlockGridConfig(section: HomeSectionConfig): BlockGridConfig {
  val cols = section.columnsPerRow.coerceIn(2, 4)
  val rows = section.rowCount.coerceIn(1, 4)
  val isSlider = when {
    section.displayStyle == "grid" -> false
    section.displayStyle == "slider" -> true
    section.layout == "grid3x2" || section.layout == "grid3x3" -> false
    else -> true
  }
  val defaultLimit = if (isSlider) {
    if (section.type == "reels_showcase") cols else maxOf(section.maxItems, cols * 2)
  } else {
    cols * rows
  }
  return BlockGridConfig(cols = cols, rows = rows, isSlider = isSlider, defaultLimit = defaultLimit)
}

fun resolveReelLinkedProduct(reel: ReelItem, products: List<Product>): Product {
  val found = products.find { it.id == reel.productId }
  val selling = reel.price.takeIf { it > 0 } ?: 1490
  val regular = ((selling * 1.2).toInt()).coerceAtLeast(selling + 200)
  return found ?: Product(
    id = reel.productId.ifBlank { reel.id },
    name = reel.title,
    price = selling,
    regularPrice = regular,
    offerPrice = selling,
    stock = 12,
    category = "রিলস কালেকশন",
    imageUrl = reel.posterUrl,
    sku = reel.id.uppercase(),
    description = reel.caption.ifBlank { reel.title },
    rating = 4.9f,
    reviewsCount = reel.likes.coerceAtLeast(15)
  )
}

@Composable
fun StorefrontReelsBlockCard(
  section: HomeSectionConfig,
  reels: List<ReelItem>,
  products: List<Product>,
  isExpanded: Boolean,
  onSeeMoreClick: () -> Unit,
  onReelClick: (ReelItem) -> Unit,
  onAddToCart: (Product) -> Unit,
  design: StoreDesignConfig = StoreDesignConfig(),
  homePage: HomePageConfig = HomePageConfig(),
  modifier: Modifier = Modifier
) {
  val activeReels = remember(reels) { reels.filter { it.active } }
  val cfg = remember(section) { resolveBlockGridConfig(section) }
  val defaultVisibleCount = if (cfg.isSlider) cfg.cols else (cfg.cols * cfg.rows)
  val displayReels = remember(activeReels, isExpanded, defaultVisibleCount) {
    if (isExpanded) activeReels else activeReels.take(defaultVisibleCount)
  }
  val bs = remember(section.customStyle, design, homePage) {
    resolveBlockCustomStyle(section.customStyle, design, homePage)
  }
  val captionBg = parseColorHex(design.reelsCaptionBg, ReelsRedBadge)
  val captionText = parseColorHex(design.reelsCaptionText, Color.White)
  val headerPillShape = RoundedCornerShape(homePage.blockHeaderRadiusPx.coerceIn(0, 32).dp)

  Surface(
    shape = RoundedCornerShape(bs.radius),
    color = bs.bgColor,
    border = if (bs.borderWidth > 0.dp) BorderStroke(bs.borderWidth, bs.borderColor) else null,
    shadowElevation = 1.dp,
    modifier = modifier
      .fillMaxWidth()
      .testTag("home_section_${section.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      val reelsHeaderTitle = section.title
        .takeIf { it.isNotBlank() && it != "রিলস ভিডিও শপ" && !it.contains("সাজগোজ রিলস") }
        ?: "Product Reels"

      val titleChip: @Composable () -> Unit = {
        Surface(
          shape = headerPillShape,
          color = bs.titleBgColor,
          shadowElevation = 2.dp
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
          ) {
            Text(text = section.icon.ifBlank { "🎬" }, fontSize = 13.sp, color = bs.titleColor)
            Text(
              text = reelsHeaderTitle,
              fontFamily = bs.fontFamily,
              fontSize = if (section.customStyle.titleSizePx > 0) bs.titleSize else 13.sp,
              fontWeight = FontWeight.Black,
              color = bs.titleColor,
              maxLines = 1
            )
          }
        }
      }

      val seeMoreChip: @Composable () -> Unit = {
        if (activeReels.isNotEmpty()) {
          Surface(
            shape = headerPillShape,
            color = bs.accentColor,
            shadowElevation = 2.dp,
            modifier = Modifier
              .clip(headerPillShape)
              .clickable { onSeeMoreClick() }
              .testTag("see_more_${section.id}")
          ) {
            Text(
              text = if (isExpanded) "কম দেখুন ▴" else "আরো দেখুন ›",
              fontFamily = bs.fontFamily,
              fontSize = 11.sp,
              fontWeight = FontWeight.Black,
              color = bs.seeMoreTextColor,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (homePage.blockHeaderReversed) seeMoreChip() else titleChip()

        Surface(
          shape = headerPillShape,
          color = captionBg,
          border = BorderStroke(1.dp, CollectionRedBorder),
          shadowElevation = 2.dp,
          modifier = Modifier.weight(1f)
        ) {
          Text(
            text = design.reelsCaptionLabel.ifBlank { section.subtitle.ifBlank { "পন্যের ভিডিও দেখে অর্ডার করুন" } },
            fontFamily = bs.fontFamily,
            fontSize = if (section.customStyle.textSizePx > 0) bs.textSize else 9.sp,
            fontWeight = FontWeight.Black,
            color = if (section.customStyle.textColor.isNotBlank()) bs.textColor else captionText,
            textAlign = TextAlign.Center,
            lineHeight = 11.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 5.dp)
          )
        }

        if (homePage.blockHeaderReversed) titleChip() else seeMoreChip()
      }

      if (displayReels.isEmpty()) {
        Text(
          text = "এখনো কোনো রিলস ভিডিও যুক্ত করা হয়নি।",
          fontFamily = bs.fontFamily,
          fontSize = bs.textSize,
          color = if (section.customStyle.textColor.isNotBlank()) bs.textColor else Color.Gray,
          modifier = Modifier.padding(vertical = 8.dp)
        )
      } else if (!isExpanded && cfg.isSlider) {
        // Exact configured columns (3 cards default, no peeking 4th card)
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val cardWidth = (maxWidth - (8.dp * (cfg.cols - 1))) / cfg.cols.toFloat()
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            items(displayReels, key = { "${section.id}_${it.id}" }) { reel ->
              val linkedProduct = remember(reel, products) { resolveReelLinkedProduct(reel, products) }
              CompactReelVideoCard(
                reel = reel,
                linkedProduct = linkedProduct,
                onVideoClick = { onReelClick(reel) },
                onAddToCart = { onAddToCart(linkedProduct) },
                design = design,
                modifier = Modifier.width(cardWidth)
              )
            }
          }
        }
      } else {
        // Configurable 2/3/4-Column Grid View
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          displayReels.chunked(cfg.cols).forEach { rowReels ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              rowReels.forEach { reel ->
                val linkedProduct = remember(reel, products) { resolveReelLinkedProduct(reel, products) }
                CompactReelVideoCard(
                  reel = reel,
                  linkedProduct = linkedProduct,
                  onVideoClick = { onReelClick(reel) },
                  onAddToCart = { onAddToCart(linkedProduct) },
                  design = design,
                  modifier = Modifier.weight(1f)
                )
              }
              repeat(cfg.cols - rowReels.size) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun StorefrontComboBlockCard(
  section: HomeSectionConfig,
  combos: List<ComboPack>,
  isExpanded: Boolean,
  onSeeMoreClick: () -> Unit,
  onAddComboToCart: (ComboPack) -> Unit,
  onComboClick: (ComboPack) -> Unit = onAddComboToCart,
  design: StoreDesignConfig = StoreDesignConfig(),
  homePage: HomePageConfig = HomePageConfig(),
  modifier: Modifier = Modifier
) {
  val activeCombos = remember(combos) { combos.filter { it.isActive } }
  val cfg = remember(section) { resolveBlockGridConfig(section) }
  val displayCombos = remember(activeCombos, isExpanded, cfg) {
    if (isExpanded) activeCombos
    else if (cfg.isSlider) activeCombos.take(maxOf(cfg.cols * 2, 6))
    else activeCombos.take(cfg.cols * cfg.rows)
  }
  val bs = remember(section.customStyle, design, homePage) {
    resolveBlockCustomStyle(section.customStyle, design, homePage)
  }
  val headerPillShape = RoundedCornerShape(homePage.blockHeaderRadiusPx.coerceIn(0, 32).dp)

  Surface(
    shape = RoundedCornerShape(bs.radius),
    color = bs.bgColor,
    border = if (bs.borderWidth > 0.dp) BorderStroke(bs.borderWidth, bs.borderColor) else null,
    shadowElevation = 1.dp,
    modifier = modifier
      .fillMaxWidth()
      .testTag("home_section_${section.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      val titleChip: @Composable () -> Unit = {
        Surface(
          shape = headerPillShape,
          color = bs.titleBgColor,
          shadowElevation = 2.dp
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp)
          ) {
            Text(text = section.icon.ifBlank { "🎁" }, fontSize = 14.sp, color = bs.titleColor)
            Text(
              text = section.title.ifBlank { "কম্বো প্যাক" },
              fontFamily = bs.fontFamily,
              fontSize = bs.titleSize,
              fontWeight = FontWeight.Black,
              color = bs.titleColor,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }
      val seeMoreChip: @Composable () -> Unit = {
        if (activeCombos.isNotEmpty()) {
          Surface(
            shape = headerPillShape,
            color = bs.accentColor,
            shadowElevation = 2.dp,
            modifier = Modifier
              .clip(headerPillShape)
              .clickable { onSeeMoreClick() }
              .testTag("see_more_${section.id}")
          ) {
            Text(
              text = if (isExpanded) "কম দেখুন ▴" else "আরো দেখুন ›",
              fontFamily = bs.fontFamily,
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Black,
              color = bs.seeMoreTextColor,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
          }
        }
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (homePage.blockHeaderReversed) {
          seeMoreChip()
          Spacer(modifier = Modifier.width(8.dp))
          Box(modifier = Modifier.weight(1f, fill = false), contentAlignment = Alignment.CenterEnd) { titleChip() }
        } else {
          Box(modifier = Modifier.weight(1f, fill = false)) { titleChip() }
          Spacer(modifier = Modifier.width(8.dp))
          seeMoreChip()
        }
      }

      if (section.subtitle.isNotBlank()) {
        Text(
          text = section.subtitle,
          fontFamily = bs.fontFamily,
          fontSize = bs.textSize,
          color = bs.textColor,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }

      if (displayCombos.isEmpty()) {
        Text(
          text = "এখনো কোনো কম্বো প্যাক যুক্ত করা হয়নি।",
          fontFamily = bs.fontFamily,
          fontSize = bs.textSize,
          color = if (section.customStyle.textColor.isNotBlank()) bs.textColor else Color.Gray,
          modifier = Modifier.padding(vertical = 8.dp)
        )
      } else if (!isExpanded && cfg.isSlider) {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val cardWidth = (maxWidth - (8.dp * (cfg.cols - 1))) / cfg.cols.toFloat()
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            items(displayCombos, key = { "${section.id}_${it.id}" }) { combo ->
              CompactComboPackCard(
                combo = combo,
                onViewCombo = { onComboClick(combo) },
                design = design,
                modifier = Modifier.width(cardWidth)
              )
            }
          }
        }
      } else {
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          displayCombos.chunked(cfg.cols).forEach { rowCombos ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              rowCombos.forEach { combo ->
                CompactComboPackCard(
                  combo = combo,
                  onViewCombo = { onComboClick(combo) },
                  design = design,
                  modifier = Modifier.weight(1f)
                )
              }
              repeat(cfg.cols - rowCombos.size) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun CompactComboPackCard(
  combo: ComboPack,
  onViewCombo: () -> Unit,
  design: StoreDesignConfig = StoreDesignConfig(),
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .clickable { onViewCombo() }
      .testTag("compact_combo_card_${combo.id}"),
    shape = RoundedCornerShape(10.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    border = BorderStroke(0.8.dp, Color(0xFFE5E7EB)),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
  ) {
    Column {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(1f)
          .background(CreamSurface)
      ) {
        AppImage(
          model = combo.imageUrl,
          contentDescription = combo.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
        )

        Box(
          modifier = Modifier
            .padding(4.dp)
            .align(Alignment.TopStart)
            .clip(RoundedCornerShape(6.dp))
            .background(AccentGreen)
            .padding(horizontal = 4.dp, vertical = 1.dp)
        ) {
          Text(
            text = "🎁 সেভ ৳${combo.savings}",
            color = Color.White,
            fontSize = 7.5.sp,
            fontWeight = FontWeight.Black
          )
        }

        Box(
          modifier = Modifier
            .padding(4.dp)
            .align(Alignment.BottomStart)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.Black.copy(alpha = 0.65f))
            .padding(horizontal = 4.dp, vertical = 1.dp)
        ) {
          Text(
            text = "${combo.productIds.size}টি পণ্য",
            color = Color(0xFFFACC15),
            fontSize = 7.5.sp,
            fontWeight = FontWeight.Black
          )
        }
      }

      StorefrontCardLowerNavyBody(
        title = combo.title,
        sellingPrice = combo.comboPrice,
        regularPrice = combo.regularPrice,
        inStock = combo.stock > 0,
        buttonTestTag = "combo_add_to_cart_${combo.id}",
        onActionClick = onViewCombo,
        design = design
      )
    }
  }
}

@Composable
private fun CompactReelVideoCard(
  reel: ReelItem,
  linkedProduct: Product,
  onVideoClick: () -> Unit,
  onAddToCart: () -> Unit,
  design: StoreDesignConfig = StoreDesignConfig(),
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .clickable { onVideoClick() }
      .testTag("compact_reel_card_${reel.id}"),
    shape = RoundedCornerShape(10.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    border = BorderStroke(0.8.dp, Color(0xFFE5E7EB)),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
  ) {
    Column {
      // Top 1:1 Media Thumbnail + Play Overlay (Same aspectRatio as CompactProductCard)
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(1f)
          .background(Color(0xFF1A0A0A))
      ) {
        AppImage(
          model = reel.posterUrl.ifBlank { linkedProduct.imageUrl },
          contentDescription = reel.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
        )

        // Subtle dark scrim for play button legibility
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                listOf(Color.Black.copy(alpha = 0.25f), Color.Transparent, Color.Black.copy(alpha = 0.45f))
              )
            )
        )

        // Top-left REELS badge
        Box(
          modifier = Modifier
            .padding(4.dp)
            .align(Alignment.TopStart)
            .clip(RoundedCornerShape(6.dp))
            .background(RoyalMaroon.copy(alpha = 0.9f))
            .padding(horizontal = 4.dp, vertical = 1.dp)
        ) {
          Text(
            text = "▶ REEL",
            color = Color.White,
            fontSize = 7.5.sp,
            fontWeight = FontWeight.Black
          )
        }

        // Top-right Views badge
        Box(
          modifier = Modifier
            .padding(4.dp)
            .align(Alignment.TopEnd)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.Black.copy(alpha = 0.65f))
            .padding(horizontal = 4.dp, vertical = 1.dp)
        ) {
          Text(
            text = "👁 ${reel.views}",
            color = Color.White,
            fontSize = 7.5.sp,
            fontWeight = FontWeight.Bold
          )
        }

        // Centered Play Circle
        Box(
          modifier = Modifier
            .size(34.dp)
            .align(Alignment.Center)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.6f))
            .border(1.5.dp, Color.White.copy(alpha = 0.9f), CircleShape),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "ভিডিও চালান",
            tint = Color.White,
            modifier = Modifier.size(20.dp)
          )
        }
      }

      StorefrontCardLowerNavyBody(
        title = linkedProduct.name.ifBlank { reel.title },
        sellingPrice = linkedProduct.price,
        regularPrice = linkedProduct.regularPrice,
        inStock = linkedProduct.stock > 0,
        buttonTestTag = "reel_add_to_cart_${reel.id}",
        onActionClick = onVideoClick,
        design = design,
        isPercentDiscount = com.example.data.model.ProductDiscountHelper.isPercentDiscountMode(linkedProduct),
        discountPercent = com.example.data.model.ProductDiscountHelper.effectiveDiscountPercent(linkedProduct)
      )
    }
  }
}

@Composable
fun ReelVideoPlayerDialog(
  initialReel: ReelItem,
  allReels: List<ReelItem>,
  products: List<Product>,
  onDismiss: () -> Unit,
  onLikeReel: (String) -> Unit,
  onAddToCart: (Product) -> Unit,
  onProductClick: (Product) -> Unit
) {
  BackHandler { onDismiss() }

  val activeReels = remember(allReels) { allReels.filter { it.active }.ifEmpty { listOf(initialReel) } }
  var currentReelId by remember(initialReel.id) { mutableStateOf(initialReel.id) }
  val currentIndex = remember(activeReels, currentReelId) {
    activeReels.indexOfFirst { it.id == currentReelId }.takeIf { it >= 0 } ?: 0
  }
  val currentReel = activeReels[currentIndex]
  val linkedProduct = remember(currentReel, products) { resolveReelLinkedProduct(currentReel, products) }

  var isPlaying by remember(currentReel.id) { mutableStateOf(true) }
  var isMuted by remember { mutableStateOf(false) }
  var isBuffering by remember(currentReel.id) { mutableStateOf(true) }
  var videoAspectRatio by remember(currentReel.id) { mutableFloatStateOf(9f / 16f) }
  var mediaPlayerRef by remember(currentReel.id) { mutableStateOf<MediaPlayer?>(null) }
  var videoViewRef by remember(currentReel.id) { mutableStateOf<VideoView?>(null) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 10.dp, vertical = 14.dp)
        .testTag("reel_original_player_dialog"),
      shape = RoundedCornerShape(22.dp),
      color = Color(0xFF0E0507),
      border = BorderStroke(1.5.dp, AntiqueGold.copy(alpha = 0.65f))
    ) {
      Column(
        modifier = Modifier.fillMaxWidth()
      ) {
        // Top Header Bar
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A0A0E))
            .padding(horizontal = 12.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
          ) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = RoyalMaroon
            ) {
              Text(
                text = currentReel.badge.ifBlank { "REELS 🎬" },
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
              )
            }
            Text(
              text = currentReel.title,
              color = Color.White,
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
              onClick = {
                isMuted = !isMuted
                try {
                  val vol = if (isMuted) 0f else 1f
                  mediaPlayerRef?.setVolume(vol, vol)
                } catch (_: Exception) {
                }
              },
              modifier = Modifier.minimumInteractiveComponentSize()
            ) {
              Icon(
                imageVector = if (isMuted) Icons.Default.VolumeOff else Icons.Default.VolumeUp,
                contentDescription = if (isMuted) "Unmute" else "Mute",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
              )
            }

            IconButton(
              onClick = onDismiss,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("close_reel_player_button")
            ) {
              Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "বন্ধ করুন",
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }
          }
        }

        // Original Size Uncropped Video Canvas (dynamically maintains true natural videoWidth/videoHeight ratio)
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 240.dp, max = 460.dp)
            .background(Color.Black),
          contentAlignment = Alignment.Center
        ) {
          // Poster fallback visible while video loads
          AppImage(
            model = currentReel.posterUrl.ifBlank { linkedProduct.imageUrl },
            contentDescription = currentReel.title,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
          )

          if (currentReel.videoUrl.isNotBlank()) {
            AndroidView(
              factory = { ctx ->
                VideoView(ctx).apply {
                  videoViewRef = this
                  setVideoURI(Uri.parse(currentReel.videoUrl))
                  setOnPreparedListener { mp ->
                    mediaPlayerRef = mp
                    isBuffering = false
                    mp.isLooping = true
                    val vol = if (isMuted) 0f else 1f
                    mp.setVolume(vol, vol)
                    if (mp.videoWidth > 0 && mp.videoHeight > 0) {
                      videoAspectRatio = (mp.videoWidth.toFloat() / mp.videoHeight.toFloat()).coerceIn(0.45f, 2.2f)
                    }
                    mp.setOnVideoSizeChangedListener { _, width, height ->
                      if (width > 0 && height > 0) {
                        videoAspectRatio = (width.toFloat() / height.toFloat()).coerceIn(0.45f, 2.2f)
                      }
                    }
                    if (isPlaying) start()
                  }
                  setOnErrorListener { _, _, _ ->
                    isBuffering = false
                    true
                  }
                }
              },
              update = { view ->
                val tagUrl = view.tag as? String
                if (tagUrl != currentReel.videoUrl) {
                  view.tag = currentReel.videoUrl
                  isBuffering = true
                  view.setVideoURI(Uri.parse(currentReel.videoUrl))
                  if (isPlaying) view.start()
                }
              },
              modifier = Modifier
                .aspectRatio(videoAspectRatio)
                .heightIn(max = 460.dp)
                .clickable {
                  val vv = videoViewRef
                  if (vv != null) {
                    if (vv.isPlaying) {
                      vv.pause()
                      isPlaying = false
                    } else {
                      vv.start()
                      isPlaying = true
                    }
                  }
                }
            )
          }

          if (isBuffering) {
            CircularProgressIndicator(
              color = AntiqueGold,
              modifier = Modifier.size(36.dp)
            )
          }

          if (!isPlaying && !isBuffering) {
            Box(
              modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.65f))
                .border(2.dp, Color.White, CircleShape)
                .clickable {
                  videoViewRef?.start()
                  isPlaying = true
                },
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play",
                tint = Color.White,
                modifier = Modifier.size(34.dp)
              )
            }
          }

          // Floating Overlay Controls: Like + Prev/Next + Play/Pause
          Column(
            modifier = Modifier
              .align(Alignment.BottomEnd)
              .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Surface(
              shape = CircleShape,
              color = Color.Black.copy(alpha = 0.6f),
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .clickable { onLikeReel(currentReel.id) }
            ) {
              Column(
                modifier = Modifier.padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
              ) {
                Icon(
                  imageVector = if (currentReel.userLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                  contentDescription = "Like",
                  tint = if (currentReel.userLiked) Color(0xFFEF4444) else Color.White,
                  modifier = Modifier.size(20.dp)
                )
                Text(
                  text = "${currentReel.likes}",
                  color = Color.White,
                  fontSize = 9.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }

            Surface(
              shape = CircleShape,
              color = Color.Black.copy(alpha = 0.6f),
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .clickable {
                  val vv = videoViewRef
                  if (vv != null) {
                    if (vv.isPlaying) {
                      vv.pause()
                      isPlaying = false
                    } else {
                      vv.start()
                      isPlaying = true
                    }
                  }
                }
            ) {
              Icon(
                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Pause" else "Play",
                tint = Color.White,
                modifier = Modifier.padding(10.dp).size(20.dp)
              )
            }
          }

          if (activeReels.size > 1) {
            Row(
              modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(10.dp),
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Surface(
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.6f),
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .clickable {
                    val prevIdx = (currentIndex - 1 + activeReels.size) % activeReels.size
                    currentReelId = activeReels[prevIdx].id
                  }
              ) {
                Icon(
                  imageVector = Icons.Default.SkipPrevious,
                  contentDescription = "আগের ভিডিও",
                  tint = Color.White,
                  modifier = Modifier.padding(8.dp).size(20.dp)
                )
              }

              Surface(
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.6f),
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .clickable {
                    val nextIdx = (currentIndex + 1) % activeReels.size
                    currentReelId = activeReels[nextIdx].id
                  }
              ) {
                Icon(
                  imageVector = Icons.Default.SkipNext,
                  contentDescription = "পরের ভিডিও",
                  tint = Color.White,
                  modifier = Modifier.padding(8.dp).size(20.dp)
                )
              }
            }
          }
        }

        // Bottom Shoppable Product Card (Price + Add to Cart + Quick Order)
        Surface(
          color = Color.White,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              AppImage(
                model = linkedProduct.imageUrl.ifBlank { currentReel.posterUrl },
                contentDescription = linkedProduct.name,
                modifier = Modifier
                  .size(54.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .border(1.dp, BorderGold, RoundedCornerShape(10.dp))
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = linkedProduct.name,
                  color = DarkEspresso,
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis
                )
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                  Text(
                    text = "৳${linkedProduct.price}",
                    color = RoyalMaroon,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black
                  )
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                      imageVector = Icons.Default.Star,
                      contentDescription = null,
                      tint = Color(0xFFFACC15),
                      modifier = Modifier.size(13.dp)
                    )
                    Text(
                      text = "${linkedProduct.rating}",
                      color = Color(0xFFB45309),
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold
                    )
                  }
                }
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Button(
                onClick = { onAddToCart(linkedProduct) },
                enabled = linkedProduct.stock > 0,
                colors = ButtonDefaults.buttonColors(containerColor = RoyalMaroon),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                  .weight(1f)
                  .height(44.dp)
                  .testTag("reel_modal_add_to_cart")
              ) {
                Icon(
                  imageVector = Icons.Default.AddShoppingCart,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (linkedProduct.stock > 0) "🛒 কার্টে নিন" else "স্টক শেষ",
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.Bold
                )
              }

              OutlinedButton(
                onClick = {
                  onDismiss()
                  onProductClick(linkedProduct)
                },
                border = BorderStroke(1.dp, RoyalMaroon),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                  .weight(1f)
                  .height(44.dp)
                  .testTag("reel_modal_view_product")
              ) {
                Text(
                  text = "⚡ বিস্তারিত / অর্ডার",
                  color = RoyalMaroon,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun FullSectionCollectionDialog(
  section: HomeSectionConfig,
  sectionProducts: List<Product>,
  onDismiss: () -> Unit,
  onProductClick: (Product) -> Unit,
  onAddToCart: (Product) -> Unit,
  design: StoreDesignConfig = StoreDesignConfig(),
  wishlistIds: Set<String> = emptySet(),
  onToggleWishlist: ((String) -> Unit)? = null,
  onMediaClick: ((Product) -> Unit)? = null
) {
  BackHandler { onDismiss() }

  var sortOption by remember(section.id) { mutableStateOf(ProductSortOption.DEFAULT) }
  val sortedProducts = remember(sectionProducts, sortOption) {
    sortStorefrontProducts(sectionProducts, sortOption)
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 8.dp, vertical = 16.dp)
        .testTag("full_collection_dialog_${section.id}"),
      shape = RoundedCornerShape(22.dp),
      color = CreamSurface,
      border = BorderStroke(1.5.dp, BorderGold)
    ) {
      Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 14.dp, vertical = 10.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
          ) {
            Text(text = section.icon.ifBlank { "🛍️" }, fontSize = 18.sp)
            Column {
              Text(
                text = section.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = RoyalMaroon,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = "মোট ${sortedProducts.size} টি পণ্য পাওয়া গেছে",
                fontSize = 11.sp,
                color = Color.Gray
              )
            }
          }

          IconButton(
            onClick = onDismiss,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("close_collection_dialog")
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "বন্ধ করুন",
              tint = RoyalMaroon
            )
          }
        }

        // Sort Dropdown Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 14.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "সাজানোর ধরন নির্বাচন করুন",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = DarkEspresso
          )
          ProductSortDropdown(
            selectedOption = sortOption,
            onOptionSelected = { sortOption = it },
            testTagPrefix = "collection_sort_${section.id}"
          )
        }

        HorizontalDivider(color = BorderGold.copy(alpha = 0.5f))

        LazyColumn(
          contentPadding = PaddingValues(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.fillMaxSize()
        ) {
          items(sortedProducts.chunked(3)) { rowProducts ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              rowProducts.forEach { prod ->
                CompactProductCard(
                  product = prod,
                  onProductClick = {
                    onDismiss()
                    onProductClick(it)
                  },
                  onAddToCart = onAddToCart,
                  design = design,
                  isWishlisted = wishlistIds.contains(prod.id),
                  onToggleWishlist = onToggleWishlist?.let { toggle -> { toggle(prod.id) } },
                  onMediaClick = onMediaClick,
                  modifier = Modifier.weight(1f)
                )
              }
              repeat(3 - rowProducts.size) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }
  }
}
