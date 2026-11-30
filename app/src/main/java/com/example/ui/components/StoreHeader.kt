package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ImageSearch
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Category
import com.example.data.model.StoreConfig
import com.example.firebase.AuthUserSummary
import com.example.ui.AppScreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AntiqueGoldDark
import com.example.ui.theme.BorderGold
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DarkEspresso
import com.example.ui.theme.RoyalMaroon
import com.example.ui.theme.parseColorHex

private fun parseOptColor(hex: String, fallback: Color): Color {
  val trimmed = hex.trim()
  if (trimmed.equals("transparent", ignoreCase = true)) return Color.Transparent
  return parseColorHex(trimmed, fallback)
}

private fun isTransparentHex(hex: String): Boolean {
  val t = hex.trim()
  return t.isEmpty() || t.equals("transparent", ignoreCase = true) || t.equals("none", ignoreCase = true)
}

@Composable
internal fun HeaderCartActionIcon(
  styleKey: String,
  customIcon: String,
  sizeDp: Dp,
  tint: Color
) {
  if (styleKey == "custom" && customIcon.isNotBlank()) {
    Text(
      text = customIcon,
      fontSize = sizeDp.value.sp,
      color = tint,
      lineHeight = sizeDp.value.sp
    )
    return
  }
  when (styleKey) {
    "bag_filled" -> Icon(
      imageVector = Icons.Filled.ShoppingBag,
      contentDescription = "শপিং কার্ট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    "cart_outline" -> Icon(
      imageVector = Icons.Outlined.ShoppingCart,
      contentDescription = "শপিং কার্ট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    "basket" -> Icon(
      imageVector = Icons.Filled.ShoppingBasket,
      contentDescription = "শপিং কার্ট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    else -> {
      // Exact footer-matched bold crisp shopping bag SVG (M6 2 3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4Z)
      Canvas(modifier = Modifier.size(sizeDp)) {
        val sx = size.width / 24f
        val sy = size.height / 24f
        val strokePx = 2.4f * sx
        val bagPath = Path().apply {
          moveTo(6f * sx, 2.5f * sy)
          lineTo(3f * sx, 6.5f * sy)
          lineTo(3f * sx, 19.5f * sy)
          quadraticTo(3f * sx, 21.5f * sy, 5f * sx, 21.5f * sy)
          lineTo(19f * sx, 21.5f * sy)
          quadraticTo(21f * sx, 21.5f * sy, 21f * sx, 19.5f * sy)
          lineTo(21f * sx, 6.5f * sy)
          lineTo(18f * sx, 2.5f * sy)
          close()
        }
        drawPath(
          path = bagPath,
          color = tint,
          style = Stroke(width = strokePx, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        drawLine(
          color = tint,
          start = Offset(3f * sx, 6.5f * sy),
          end = Offset(21f * sx, 6.5f * sy),
          strokeWidth = strokePx,
          cap = StrokeCap.Round
        )
        drawArc(
          color = tint,
          startAngle = 0f,
          sweepAngle = 180f,
          useCenter = false,
          topLeft = Offset(8f * sx, 6.5f * sy),
          size = Size(8f * sx, 7.5f * sy),
          style = Stroke(width = strokePx, cap = StrokeCap.Round)
        )
      }
    }
  }
}

@Composable
internal fun HeaderWishlistActionIcon(
  styleKey: String,
  customIcon: String,
  sizeDp: Dp,
  tint: Color
) {
  if (styleKey == "custom" && customIcon.isNotBlank()) {
    Text(
      text = customIcon,
      fontSize = sizeDp.value.sp,
      color = tint,
      lineHeight = sizeDp.value.sp
    )
    return
  }
  when (styleKey) {
    "heart_outline" -> Icon(
      imageVector = Icons.Filled.FavoriteBorder,
      contentDescription = "পছন্দের তালিকা",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    "star" -> Icon(
      imageVector = Icons.Filled.Star,
      contentDescription = "পছন্দের তালিকা",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    else -> Icon(
      imageVector = Icons.Filled.Favorite,
      contentDescription = "পছন্দের তালিকা",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
  }
}

@Composable
internal fun HeaderLogoutActionIcon(
  styleKey: String,
  customIcon: String,
  sizeDp: Dp,
  tint: Color
) {
  if (styleKey == "custom" && customIcon.isNotBlank()) {
    Text(
      text = customIcon,
      fontSize = sizeDp.value.sp,
      color = tint,
      lineHeight = sizeDp.value.sp
    )
    return
  }
  when (styleKey) {
    "power" -> Icon(
      imageVector = Icons.Default.PowerSettingsNew,
      contentDescription = "লগআউট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    "exit_circle" -> Icon(
      imageVector = Icons.AutoMirrored.Filled.ExitToApp,
      contentDescription = "লগআউট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
    else -> Icon(
      imageVector = Icons.AutoMirrored.Filled.Logout,
      contentDescription = "লগআউট",
      tint = tint,
      modifier = Modifier.size(sizeDp)
    )
  }
}

fun orderCategoriesByHomePage(categories: List<Category>, categoryOrder: List<String>): List<Category> {
  if (categoryOrder.isEmpty()) return categories
  val orderMap = categoryOrder.withIndex().associate { it.value to it.index }
  return categories.sortedWith(compareBy { cat ->
    orderMap[cat.id] ?: orderMap[cat.name] ?: Int.MAX_VALUE
  })
}

@Composable
fun StoreHeader(
  config: StoreConfig,
  currentScreen: AppScreen,
  cartItemCount: Int,
  searchQuery: String,
  onSearchChange: (String) -> Unit,
  onToggleScreen: () -> Unit,
  onOpenCart: () -> Unit,
  categories: List<Category>,
  selectedCategory: String,
  onCategorySelected: (String) -> Unit,
  onHomeReset: () -> Unit = {},
  onVoiceSearchClick: () -> Unit = {},
  onImageSearchClick: () -> Unit = {},
  onScanClick: () -> Unit = {},
  isImageSearchActive: Boolean = false,
  onClearAllSearch: () -> Unit = { onSearchChange("") },
  authUser: AuthUserSummary? = null,
  isAuthBusy: Boolean = false,
  onGoogleAuthClick: () -> Unit = {},
  onOpenProfile: () -> Unit = onGoogleAuthClick,
  wishlistCount: Int = 0,
  onOpenWishlist: (() -> Unit)? = null,
  unreadNotificationCount: Int = 0,
  onOpenNotifications: () -> Unit = {},
  showSearchStripInHeader: Boolean = true
) {
  val hp = config.pageConfig.homePage
  val orderedCategories = remember(categories, hp.categoryOrder) {
    orderCategoriesByHomePage(categories, hp.categoryOrder)
  }
  val d = config.design
  val customHdr = d.useCustomHeaderColors
  val headerSurfaceColor = if (customHdr) parseColorHex(d.headerBg, Color.White) else Color.White
  val announcementBgColor = if (customHdr) parseColorHex(d.announcementBg, RoyalMaroon) else RoyalMaroon
  val announcementText = if (customHdr) parseColorHex(d.announcementTextColor, CreamSurface) else CreamSurface
  val brandTitleColor = if (customHdr) parseColorHex(d.headerTextColor, RoyalMaroon) else RoyalMaroon
  val cartBtnBg = if (customHdr) parseColorHex(d.cartBg, RoyalMaroon) else RoyalMaroon
  val cartBtnText = if (customHdr) parseColorHex(d.cartTextColor, Color.White) else Color.White
  val cartBadgeBg = if (customHdr) parseColorHex(d.cartBadgeBg, AntiqueGold) else AntiqueGold
  val cartBadgeText = if (customHdr) parseColorHex(d.cartBadgeText, DarkEspresso) else DarkEspresso

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .background(headerSurfaceColor)
  ) {
    // 1. Announcement Bar
    if (config.isAnnouncementEnabled && config.announcementText.isNotBlank()) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(announcementBgColor)
          .padding(vertical = 6.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = config.announcementText,
          color = announcementText,
          fontSize = 12.sp,
          fontWeight = FontWeight.Medium,
          textAlign = TextAlign.Center,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }

    // 2. Main Title Row
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .weight(1f)
          .clickable { onHomeReset() }
      ) {
        Box(
          modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(CreamSurface),
          contentAlignment = Alignment.Center
        ) {
          Text(text = "👑", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
          Text(
            text = config.storeName,
            color = brandTitleColor,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            letterSpacing = 0.3.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = config.tagline,
            color = AntiqueGoldDark,
            fontSize = 9.5.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      // Actions: Clean User Name & Logout / Login, Notifications, Admin Toggle, Wishlist Heart & Shopping Bag Cart
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
      ) {
        if (authUser != null) {
          val uBg = parseOptColor(hp.headerUserBg, Color.Transparent)
          val uBrd = parseOptColor(hp.headerUserBorder, Color.Transparent)
          val uTxt = parseOptColor(hp.headerUserTextColor, Color(0xFF000000))
          val hasUBg = !isTransparentHex(hp.headerUserBg)
          val hasUBrd = !isTransparentHex(hp.headerUserBorder)
          val uShape = RoundedCornerShape(hp.headerUserRadiusPx.coerceIn(0, 24).dp)
          val firstName = authUser.displayName.trim().split(" ").firstOrNull().orEmpty().ifBlank { "প্রোফাইল" }

          Box(
            modifier = Modifier
              .defaultMinSize(minHeight = 48.dp)
              .clip(uShape)
              .then(if (hasUBg) Modifier.background(uBg) else Modifier)
              .then(if (hasUBrd) Modifier.border(1.dp, uBrd, uShape) else Modifier)
              .clickable(enabled = !isAuthBusy) { onOpenProfile() }
              .padding(horizontal = if (hasUBg || hasUBrd) 8.dp else 4.dp)
              .testTag("header_user_name_button"),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = if (isAuthBusy) "..." else firstName,
              color = uTxt,
              fontSize = hp.headerUserFontSizePx.coerceIn(10, 22).sp,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              softWrap = false,
              overflow = TextOverflow.Ellipsis
            )
          }

          val lBg = parseOptColor(hp.headerLogoutBg, Color.Transparent)
          val lBrd = parseOptColor(hp.headerLogoutBorder, Color.Transparent)
          val lClr = parseOptColor(hp.headerLogoutIconColor, Color(0xFF000000))
          val hasLBg = !isTransparentHex(hp.headerLogoutBg)
          val hasLBrd = !isTransparentHex(hp.headerLogoutBorder)
          Box(
            modifier = Modifier
              .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
              .clip(CircleShape)
              .then(if (hasLBg) Modifier.background(lBg) else Modifier)
              .then(if (hasLBrd) Modifier.border(1.dp, lBrd, CircleShape) else Modifier)
              .clickable(enabled = !isAuthBusy) { onGoogleAuthClick() }
              .padding(horizontal = 4.dp)
              .testTag("header_google_auth_button"),
            contentAlignment = Alignment.Center
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
              HeaderLogoutActionIcon(
                styleKey = hp.headerLogoutIconStyle,
                customIcon = hp.headerLogoutCustomIcon,
                sizeDp = hp.headerLogoutIconSizePx.coerceIn(14, 34).dp,
                tint = lClr
              )
              if (hp.headerLogoutShowLabel) {
                Text(
                  text = hp.headerLogoutLabel.ifBlank { "লগআউট" },
                  color = lClr,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 1
                )
              }
            }
          }
        } else {
          // Signed-out Google Sign-In Pill (styled via HomePageConfig)
          val loginStart = parseOptColor(hp.loginBtnBg, Color(0xFF0B0F19))
          val loginEnd = parseOptColor(hp.loginBtnBgEnd, loginStart)
          val loginTxt = parseOptColor(hp.loginBtnText, Color.White)
          val loginBrd = parseOptColor(hp.loginBtnBorder, Color.White)
          val loginShape = RoundedCornerShape(hp.loginBtnRadiusPx.coerceIn(0, 32).dp)
          Surface(
            shape = loginShape,
            color = Color.Transparent,
            border = BorderStroke(1.dp, loginBrd),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .clip(loginShape)
              .background(Brush.horizontalGradient(listOf(loginStart, loginEnd)))
              .clickable(enabled = !isAuthBusy) { onGoogleAuthClick() }
              .testTag("header_google_auth_button")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Google সাইন-ইন",
                tint = loginTxt,
                modifier = Modifier.size(16.dp)
              )
              Text(
                text = if (isAuthBusy) "..." else hp.loginBtnMobileLabel.ifBlank { "লগইন" },
                color = loginTxt,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        }

        // Order Status Notifications Bell Button
        if (currentScreen == AppScreen.STOREFRONT) {
          IconButton(
            onClick = onOpenNotifications,
            modifier = Modifier
              .size(48.dp)
              .testTag("header_notifications_button")
          ) {
            BadgedBox(
              badge = {
                if (unreadNotificationCount > 0) {
                  Badge(
                    containerColor = Color(0xFFEF4444),
                    contentColor = Color.White
                  ) {
                    Text(
                      text = if (unreadNotificationCount > 9) "9+" else unreadNotificationCount.toString(),
                      fontSize = 9.sp,
                      fontWeight = FontWeight.Bold
                    )
                  }
                }
              }
            ) {
              Box(
                modifier = Modifier
                  .size(34.dp)
                  .clip(CircleShape)
                  .background(CreamSurface),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = if (unreadNotificationCount > 0) Icons.Default.NotificationsActive else Icons.Default.Notifications,
                  contentDescription = "অর্ডার নোটিফিকেশন",
                  tint = brandTitleColor,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          }
        }

        // Toggle Admin / Store Button
        IconButton(
          onClick = onToggleScreen,
          modifier = Modifier
            .size(48.dp)
            .testTag("admin_toggle_button")
        ) {
          Box(
            modifier = Modifier
              .size(34.dp)
              .clip(CircleShape)
              .background(CreamSurface),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = if (currentScreen == AppScreen.STOREFRONT) Icons.Default.AdminPanelSettings else Icons.Default.Storefront,
              contentDescription = "Switch Panel",
              tint = brandTitleColor,
              modifier = Modifier.size(18.dp)
            )
          }
        }

        // Clean Wishlist Heart Button (no bg/border/pill by default, customizable via HomePageConfig)
        if (currentScreen == AppScreen.STOREFRONT && onOpenWishlist != null) {
          val wBg = parseOptColor(hp.headerWishlistBg, Color.Transparent)
          val wBrd = parseOptColor(hp.headerWishlistBorder, Color.Transparent)
          val wClr = parseOptColor(hp.headerWishlistIconColor, Color(0xFFDC2626))
          val wCountClr = parseOptColor(hp.headerWishlistCountColor, Color(0xFF000000))
          val wBadgeBg = parseOptColor(hp.headerWishlistBadgeBg, Color.Transparent)
          val hasWBg = !isTransparentHex(hp.headerWishlistBg)
          val hasWBrd = !isTransparentHex(hp.headerWishlistBorder)
          val hasWBadgeBg = !isTransparentHex(hp.headerWishlistBadgeBg)
          Box(
            modifier = Modifier
              .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
              .clip(CircleShape)
              .then(if (hasWBg) Modifier.background(wBg) else Modifier)
              .then(if (hasWBrd) Modifier.border(1.dp, wBrd, CircleShape) else Modifier)
              .clickable { onOpenWishlist() }
              .padding(horizontal = if (hasWBg || hasWBrd) 8.dp else 4.dp)
              .testTag("header_wishlist_button"),
            contentAlignment = Alignment.Center
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
              HeaderWishlistActionIcon(
                styleKey = hp.headerWishlistIconStyle,
                customIcon = hp.headerWishlistCustomIcon,
                sizeDp = hp.headerWishlistIconSizePx.coerceIn(14, 34).dp,
                tint = wClr
              )
              if (hp.headerWishlistShowLabel) {
                Text(
                  text = hp.headerWishlistLabel.ifBlank { "পছন্দ" },
                  color = wCountClr,
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 1
                )
              }
              if (wishlistCount > 0 && hp.headerWishlistShowCount) {
                Text(
                  text = wishlistCount.toString(),
                  color = wCountClr,
                  fontSize = if (hasWBadgeBg) 10.sp else 13.sp,
                  fontWeight = FontWeight.Black,
                  maxLines = 1,
                  modifier = if (hasWBadgeBg) {
                    Modifier
                      .clip(CircleShape)
                      .background(wBadgeBg)
                      .padding(horizontal = 5.dp, vertical = 1.dp)
                  } else {
                    Modifier
                  }
                )
              }
            }
          }
        }

        // Clean Footer-Style Bold Black Shopping Bag Cart Button (no bg/border/pill/badge by default)
        if (currentScreen == AppScreen.STOREFRONT) {
          val cBg = parseOptColor(hp.headerCartBg, Color.Transparent)
          val cBrd = parseOptColor(hp.headerCartBorder, Color.Transparent)
          val cClr = parseOptColor(hp.headerCartIconColor, Color(0xFF000000))
          val cCountClr = parseOptColor(hp.headerCartCountColor, Color(0xFF000000))
          val cBadgeBg = parseOptColor(hp.headerCartBadgeBg, Color.Transparent)
          val hasCBg = !isTransparentHex(hp.headerCartBg)
          val hasCBrd = !isTransparentHex(hp.headerCartBorder)
          val hasCBadgeBg = !isTransparentHex(hp.headerCartBadgeBg)
          Box(
            modifier = Modifier
              .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
              .clip(CircleShape)
              .then(if (hasCBg) Modifier.background(cBg) else Modifier)
              .then(if (hasCBrd) Modifier.border(1.dp, cBrd, CircleShape) else Modifier)
              .clickable { onOpenCart() }
              .padding(horizontal = if (hasCBg || hasCBrd) 8.dp else 4.dp)
              .testTag("cart_open_button"),
            contentAlignment = Alignment.Center
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
              HeaderCartActionIcon(
                styleKey = hp.headerCartIconStyle,
                customIcon = hp.headerCartCustomIcon,
                sizeDp = hp.headerCartIconSizePx.coerceIn(14, 34).dp,
                tint = cClr
              )
              if (hp.headerCartShowLabel) {
                Text(
                  text = hp.headerCartLabel.ifBlank { "কার্ট" },
                  color = cCountClr,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 1,
                  softWrap = false
                )
              }
              if (cartItemCount > 0) {
                Text(
                  text = cartItemCount.toString(),
                  color = cCountClr,
                  fontSize = if (hasCBadgeBg) 10.sp else 13.5.sp,
                  fontWeight = FontWeight.Black,
                  maxLines = 1,
                  modifier = if (hasCBadgeBg) {
                    Modifier
                      .clip(CircleShape)
                      .background(cBadgeBg)
                      .padding(horizontal = 5.dp, vertical = 1.dp)
                  } else {
                    Modifier
                  }
                )
              }
            }
          }
        }
      }
    }

    // 3. Compact Search Strip (when pinned in Header) + Horizontal Category Scroll Bar
    if (currentScreen == AppScreen.STOREFRONT) {
      if (showSearchStripInHeader && hp.showSearchBar) {
        StorefrontCompactSearchStrip(
          config = config,
          categories = orderedCategories,
          selectedCategory = selectedCategory,
          searchQuery = searchQuery,
          isImageSearchActive = isImageSearchActive,
          onSearchChange = onSearchChange,
          onCategorySelected = onCategorySelected,
          onHomeReset = onHomeReset,
          onVoiceSearchClick = onVoiceSearchClick,
          onImageSearchClick = onImageSearchClick,
          onScanClick = onScanClick,
          onClearAllSearch = onClearAllSearch
        )
      }

      // 4. Horizontal Category Scroll Bar
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState())
          .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // "All" Pill
        CategoryPill(
          label = "সকল কালেকশন",
          icon = "✨",
          isSelected = selectedCategory == "All",
          onClick = { onCategorySelected("All") }
        )

        orderedCategories.forEach { cat ->
          CategoryPill(
            label = cat.name,
            icon = cat.icon,
            isSelected = selectedCategory == cat.name,
            onClick = { onCategorySelected(cat.name) }
          )
        }
      }
    }

    // Divider line
    Spacer(
      modifier = Modifier
        .fillMaxWidth()
        .height(1.dp)
        .background(BorderGold)
    )
  }
}

@Composable
fun StorefrontCompactSearchStrip(
  config: StoreConfig,
  categories: List<Category>,
  selectedCategory: String,
  searchQuery: String,
  isImageSearchActive: Boolean,
  onSearchChange: (String) -> Unit,
  onCategorySelected: (String) -> Unit,
  onHomeReset: () -> Unit,
  onVoiceSearchClick: () -> Unit,
  onImageSearchClick: () -> Unit,
  onScanClick: () -> Unit,
  onClearAllSearch: () -> Unit,
  modifier: Modifier = Modifier
) {
  var isCategoryMenuExpanded by remember { mutableStateOf(false) }
  val hp = config.pageConfig.homePage
  if (!hp.showSearchBar) return

  val orderedCats = remember(categories, hp.categoryOrder) {
    orderCategoriesByHomePage(categories, hp.categoryOrder)
  }
  val containerBg = parseOptColor(hp.searchBarContainerBg, Color.Transparent)
  val containerBorder = parseOptColor(hp.searchBarContainerBorder, Color.Transparent)
  val radiusDp = hp.searchRadiusPx.coerceIn(0, 32).dp
  val borderW = hp.searchBorderWidthPx.coerceIn(0, 4).dp
  val barOrder = hp.searchBarOrder.ifEmpty { listOf("cat_menu", "home_btn", "search_input") }
  val toolsOrder = hp.searchToolsOrder.ifEmpty { listOf("voice", "image", "scan") }

  Row(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 10.dp, vertical = 4.dp)
      .clip(RoundedCornerShape(radiusDp))
      .background(containerBg)
      .then(
        if (containerBorder != Color.Transparent && borderW > 0.dp) {
          Modifier.border(borderW, containerBorder, RoundedCornerShape(radiusDp))
        } else {
          Modifier
        }
      )
      .padding(horizontal = if (containerBg != Color.Transparent) 6.dp else 0.dp, vertical = if (containerBg != Color.Transparent) 4.dp else 0.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(5.dp)
  ) {
    barOrder.forEach { slot ->
      when (slot) {
        "cat_menu" -> if (hp.showCatMenuBtn) {
          val catStart = parseOptColor(hp.searchCatBtnBg, Color(0xFFFCA5A5))
          val catEnd = parseOptColor(hp.searchCatBtnBgEnd, catStart)
          val catTxt = parseOptColor(hp.searchCatBtnText, Color.Black)
          val catBrd = parseOptColor(hp.searchCatBtnBorder, Color(0xFFDC2626))
          Box {
            Surface(
              shape = RoundedCornerShape(radiusDp),
              color = Color.Transparent,
              border = if (borderW > 0.dp) BorderStroke(borderW, catBrd) else null,
              shadowElevation = 2.dp,
              modifier = Modifier
                .heightIn(min = 40.dp)
                .clip(RoundedCornerShape(radiusDp))
                .background(Brush.horizontalGradient(listOf(catStart, catEnd)))
                .clickable { isCategoryMenuExpanded = true }
                .testTag("all_categories_menu_button")
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Menu,
                  contentDescription = "সকল ক্যাটাগরী মেনু",
                  tint = catTxt,
                  modifier = Modifier.size(15.dp)
                )
                Text(
                  text = if (selectedCategory == "All") hp.catMenuLabel.ifBlank { "সকল ক্যাটাগরী" } else selectedCategory,
                  color = catTxt,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.ExtraBold,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Icon(
                  imageVector = Icons.Default.ArrowDropDown,
                  contentDescription = null,
                  tint = catTxt,
                  modifier = Modifier.size(15.dp)
                )
              }
            }

            DropdownMenu(
              expanded = isCategoryMenuExpanded,
              onDismissRequest = { isCategoryMenuExpanded = false },
              modifier = Modifier
                .background(Color.White)
                .width(220.dp)
            ) {
              DropdownMenuItem(
                text = {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                  ) {
                    Text(text = "🌟", fontSize = 14.sp)
                    Text(
                      text = "সকল পণ্য (All)",
                      fontWeight = if (selectedCategory == "All") FontWeight.Black else FontWeight.SemiBold,
                      color = if (selectedCategory == "All") RoyalMaroon else DarkEspresso,
                      fontSize = 13.sp
                    )
                  }
                },
                onClick = {
                  onCategorySelected("All")
                  isCategoryMenuExpanded = false
                }
              )
              HorizontalDivider(color = BorderGold.copy(alpha = 0.4f))
              orderedCats.filter { it.type != "sub" }.forEach { cat ->
                DropdownMenuItem(
                  text = {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                      Text(text = cat.icon.ifBlank { "✨" }, fontSize = 14.sp)
                      Text(
                        text = cat.name,
                        fontWeight = if (selectedCategory == cat.name) FontWeight.Black else FontWeight.Medium,
                        color = if (selectedCategory == cat.name) RoyalMaroon else DarkEspresso,
                        fontSize = 13.sp
                      )
                    }
                  },
                  onClick = {
                    onCategorySelected(cat.name)
                    isCategoryMenuExpanded = false
                  }
                )
              }
            }
          }
        }

        "home_btn" -> if (hp.showHomeBtn) {
          val homeStart = parseOptColor(hp.searchHomeBtnBg, Color(0xFFFCA5A5))
          val homeEnd = parseOptColor(hp.searchHomeBtnBgEnd, homeStart)
          val homeTxt = parseOptColor(hp.searchHomeBtnText, Color.Black)
          val homeBrd = parseOptColor(hp.searchHomeBtnBorder, Color(0xFFDC2626))
          Surface(
            shape = CircleShape,
            color = Color.Transparent,
            border = if (borderW > 0.dp) BorderStroke(borderW, homeBrd) else null,
            shadowElevation = 2.dp,
            modifier = Modifier
              .size(40.dp)
              .clip(CircleShape)
              .background(Brush.horizontalGradient(listOf(homeStart, homeEnd)))
              .clickable { onHomeReset() }
              .testTag("home_reset_button")
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "হোম পেজ ও সব ফিল্টার রিসেট",
                tint = homeTxt,
                modifier = Modifier.size(19.dp)
              )
            }
          }
        }

        "search_input" -> {
          val inputBg = parseOptColor(hp.searchInputBg, CreamBackground)
          val inputTxt = parseOptColor(hp.searchInputText, DarkEspresso)
          val inputBrd = parseOptColor(hp.searchInputBorder, BorderGold)
          val toolBg = parseOptColor(hp.searchToolBtnBg, Color(0xFFFEF2F2))
          val toolTxt = parseOptColor(hp.searchToolBtnText, Color.Black)
          val toolBrd = parseOptColor(hp.searchToolBtnBorder, Color(0xFFFECACA))
          val scanStart = parseOptColor(hp.searchScanBtnBg, Color(0xFFFCA5A5))
          val scanEnd = parseOptColor(hp.searchScanBtnBgEnd, scanStart)
          val scanTxt = parseOptColor(hp.searchScanBtnText, Color.Black)
          val scanBrd = parseOptColor(hp.searchScanBtnBorder, Color(0xFFDC2626))

          Surface(
            shape = RoundedCornerShape(radiusDp),
            color = inputBg,
            border = if (borderW > 0.dp) BorderStroke(borderW, inputBrd) else null,
            shadowElevation = 1.dp,
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 42.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 4.dp, top = 3.dp, bottom = 3.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = inputTxt.copy(alpha = 0.7f),
                modifier = Modifier.size(16.dp)
              )

              Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
              ) {
                if (searchQuery.isEmpty()) {
                  Text(
                    text = hp.searchPlaceholder.ifBlank { "খুঁজুন..." },
                    fontSize = 11.5.sp,
                    color = inputTxt.copy(alpha = 0.55f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                BasicTextField(
                  value = searchQuery,
                  onValueChange = onSearchChange,
                  singleLine = true,
                  textStyle = TextStyle(
                    color = inputTxt,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                  ),
                  cursorBrush = SolidColor(RoyalMaroon),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input")
                )
              }

              if (searchQuery.isNotEmpty() || isImageSearchActive) {
                Box(
                  modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .clickable { onClearAllSearch() }
                    .testTag("search_clear_button"),
                  contentAlignment = Alignment.Center
                ) {
                  Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Clear search",
                    tint = Color.Gray,
                    modifier = Modifier.size(14.dp)
                  )
                }
              }

              toolsOrder.forEach { tool ->
                when (tool) {
                  "voice" -> if (hp.showVoiceBtn) {
                    Surface(
                      shape = CircleShape,
                      color = toolBg,
                      border = if (borderW > 0.dp) BorderStroke(borderW, toolBrd) else null,
                      modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .clickable { onVoiceSearchClick() }
                        .testTag("voice_search_button")
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = Icons.Default.Mic,
                          contentDescription = "ভয়েস সার্চ",
                          tint = toolTxt,
                          modifier = Modifier.size(16.dp)
                        )
                      }
                    }
                  }

                  "image" -> if (hp.showImageSearchBtn) {
                    Surface(
                      shape = CircleShape,
                      color = if (isImageSearchActive) Color(0xFFEF4444) else toolBg,
                      border = if (borderW > 0.dp) BorderStroke(borderW, if (isImageSearchActive) Color.Black else toolBrd) else null,
                      modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .clickable { onImageSearchClick() }
                        .testTag("image_search_button")
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = Icons.Default.ImageSearch,
                          contentDescription = "ছবি দিয়ে প্রোডাক্ট সার্চ",
                          tint = toolTxt,
                          modifier = Modifier.size(16.dp)
                        )
                      }
                    }
                  }

                  "scan" -> if (hp.showScanBtn) {
                    Surface(
                      shape = RoundedCornerShape(radiusDp),
                      color = Color.Transparent,
                      border = if (borderW > 0.dp) BorderStroke(borderW, scanBrd) else null,
                      modifier = Modifier
                        .clip(RoundedCornerShape(radiusDp))
                        .background(Brush.horizontalGradient(listOf(scanStart, scanEnd)))
                        .clickable { onScanClick() }
                        .testTag("scan_search_button")
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                      ) {
                        Icon(
                          imageVector = Icons.Default.QrCodeScanner,
                          contentDescription = "স্ক্যান করুন",
                          tint = scanTxt,
                          modifier = Modifier.size(13.dp)
                        )
                        Text(
                          text = hp.scanBtnLabel.ifBlank { "স্ক্যান" },
                          color = scanTxt,
                          fontSize = 9.5.sp,
                          fontWeight = FontWeight.Black,
                          maxLines = 1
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

@Composable
fun CategoryPill(
  label: String,
  icon: String,
  isSelected: Boolean,
  onClick: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = if (isSelected) RoyalMaroon else Color.White,
    border = androidx.compose.foundation.BorderStroke(
      width = 1.dp,
      color = if (isSelected) RoyalMaroon else BorderGold
    ),
    shadowElevation = if (isSelected) 2.dp else 0.dp,
    modifier = Modifier
      .clickable { onClick() }
      .testTag("cat_pill_$label")
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      Text(text = icon, fontSize = 13.sp)
      Text(
        text = label,
        color = if (isSelected) Color.White else DarkEspresso,
        fontSize = 12.sp,
        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
      )
    }
  }
}
