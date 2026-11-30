package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.PointOfSale
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AdminTab
import java.util.Calendar

fun adminV2GreetingBn(): String {
  val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
  return when {
    hour in 5..11 -> "শুভ সকাল, অ্যাডমিন"
    hour in 12..17 -> "শুভ অপরাহ্ন, অ্যাডমিন"
    else -> "শুভ সন্ধ্যা, অ্যাডমিন"
  }
}

private fun adminTabIcon(tab: AdminTab): ImageVector = when (tab) {
  AdminTab.DASHBOARD -> Icons.Default.Dashboard
  AdminTab.HOME_PAGE_SETTING -> Icons.Default.Home
  AdminTab.PAGE_CONFIG -> Icons.Default.Tune
  AdminTab.PRODUCTS -> Icons.Default.Inventory2
  AdminTab.ORDERS -> Icons.Default.LocalShipping
  AdminTab.USER_MANAGEMENT -> Icons.Default.ManageAccounts
  AdminTab.QA -> Icons.Default.QuestionAnswer
  AdminTab.SUPPORT_CHAT -> Icons.Default.Forum
  AdminTab.SHIPPING_INFO -> Icons.Default.LocalShipping
  AdminTab.MARKETING -> Icons.Default.Campaign
  AdminTab.SMS_GATEWAY -> Icons.Default.Sms
  AdminTab.SETTINGS -> Icons.Default.Settings
}

@Composable
fun AdminV2SidebarContent(
  currentTab: AdminTab,
  pendingOrdersCount: Int,
  productsCount: Int,
  unreadSupportCount: Int = 0,
  managedUsersCount: Int = 0,
  pendingQaCount: Int = 0,
  onSelectTab: (AdminTab) -> Unit,
  onLogout: () -> Unit,
  modifier: Modifier = Modifier
) {
  val overviewTabs = listOf(AdminTab.DASHBOARD, AdminTab.HOME_PAGE_SETTING, AdminTab.PAGE_CONFIG)
  val managementTabs = listOf(
    AdminTab.PRODUCTS,
    AdminTab.ORDERS,
    AdminTab.USER_MANAGEMENT,
    AdminTab.QA,
    AdminTab.SUPPORT_CHAT,
    AdminTab.SHIPPING_INFO,
    AdminTab.MARKETING,
    AdminTab.SMS_GATEWAY,
    AdminTab.SETTINGS
  )

  Column(
    modifier = modifier
      .fillMaxHeight()
      .background(Color.White)
  ) {
    // Crimson Brand Header
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(AdminV2CyanDeep)
        .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Box(
          modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.16f))
            .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(10.dp)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Checkroom,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(21.dp)
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "SAJGOJ FASHION",
            fontSize = 14.sp,
            fontWeight = FontWeight.Black,
            color = Color.White,
            letterSpacing = 0.5.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = "অ্যাডমিন কন্ট্রোল প্যানেল",
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White.copy(alpha = 0.88f)
          )
        }
      }
    }

    Column(
      modifier = Modifier
        .weight(1f)
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 12.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
      Text(
        text = "OVERVIEW",
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraBold,
        color = AdminInkMuted,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
      )

      overviewTabs.forEach { tab ->
        AdminV2SidebarNavItem(
          tab = tab,
          selected = currentTab == tab,
          badgeCount = null,
          onClick = { onSelectTab(tab) }
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = "MANAGEMENT",
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraBold,
        color = AdminInkMuted,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
      )

      managementTabs.forEach { tab ->
        val badge = when (tab) {
          AdminTab.ORDERS -> if (pendingOrdersCount > 0) pendingOrdersCount else null
          AdminTab.USER_MANAGEMENT -> if (managedUsersCount > 0) managedUsersCount else null
          AdminTab.QA -> if (pendingQaCount > 0) pendingQaCount else null
          AdminTab.SUPPORT_CHAT -> if (unreadSupportCount > 0) unreadSupportCount else null
          AdminTab.PRODUCTS -> productsCount
          else -> null
        }
        AdminV2SidebarNavItem(
          tab = tab,
          selected = currentTab == tab,
          badgeCount = badge,
          onClick = { onSelectTab(tab) }
        )
      }
    }

    HorizontalDivider(color = AdminCardBorderSoft)

    // Admin Profile Footer + Logout
    Surface(
      color = AdminV2IceSurface,
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp)
      ) {
        Box(
          modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(AdminV2CyanDeep),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "NF",
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            color = Color.White
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "Store Owner",
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = AdminInkPrimary,
            maxLines = 1
          )
          Text(
            text = "nihatfahimbd@gmail.com",
            fontSize = 9.5.sp,
            color = AdminInkMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
        IconButton(
          onClick = onLogout,
          modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(AdminV2SkySoft)
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
            contentDescription = "লগআউট",
            tint = AdminV2CyanDeep,
            modifier = Modifier.size(18.dp)
          )
        }
      }
    }
  }
}

@Composable
private fun AdminV2SidebarNavItem(
  tab: AdminTab,
  selected: Boolean,
  badgeCount: Int?,
  onClick: () -> Unit
) {
  val shape = RoundedCornerShape(12.dp)
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 48.dp)
      .clip(shape)
      .background(if (selected) AdminV2CyanDeep else Color.White)
      .border(1.dp, if (selected) AdminV2CyanDeep else AdminCardBorderSoft, shape)
      .clickable(onClick = onClick)
      .padding(horizontal = 12.dp, vertical = 10.dp)
      .testTag("admin_sidebar_${tab.name}"),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    Icon(
      imageVector = adminTabIcon(tab),
      contentDescription = tab.title,
      tint = if (selected) Color.White else AdminV2CyanDeep,
      modifier = Modifier.size(18.dp)
    )
    Text(
      text = tab.title,
      fontSize = 12.5.sp,
      fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
      color = if (selected) Color.White else AdminInkPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f)
    )
    if (badgeCount != null) {
      Surface(
        shape = RoundedCornerShape(8.dp),
        color = when {
          selected -> Color.White.copy(alpha = 0.22f)
          tab == AdminTab.ORDERS || tab == AdminTab.SUPPORT_CHAT -> AdminV2SkySoft
          else -> AdminV2IceSurface
        }
      ) {
        Text(
          text = badgeCount.toString(),
          fontSize = 10.sp,
          fontWeight = FontWeight.ExtraBold,
          color = if (selected) Color.White else AdminV2CyanDeep,
          modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
      }
    }
  }
}

@Composable
fun AdminV2TopBar(
  productsCount: Int,
  ordersCount: Int,
  activeBlocksCount: Int,
  showMenuButton: Boolean,
  onOpenDrawer: () -> Unit,
  onOpenQrScanner: () -> Unit = {},
  onLogout: () -> Unit,
  modifier: Modifier = Modifier,
  pendingOrdersCount: Int = 0,
  onNotificationsClick: () -> Unit = {}
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .background(AdminV2CyanDeep)
      .padding(horizontal = 12.dp, vertical = 10.dp)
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
            .size(38.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.16f))
            .border(1.dp, Color.White.copy(alpha = 0.30f), RoundedCornerShape(10.dp)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Checkroom,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(20.dp)
          )
        }

        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "SAJGOJ FASHION",
            fontSize = 15.5.sp,
            fontWeight = FontWeight.Black,
            color = Color.White,
            letterSpacing = 0.5.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = "$productsCount পণ্য • $ordersCount অর্ডার • $activeBlocksCount ব্লক",
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White.copy(alpha = 0.86f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        IconButton(
          onClick = onOpenQrScanner,
          modifier = Modifier
            .size(48.dp)
            .testTag("admin_topbar_qr_scanner_button")
        ) {
          Icon(
            imageVector = Icons.Default.QrCodeScanner,
            contentDescription = "QR ও বারকোড স্ক্যানার খুলুন",
            tint = Color.White,
            modifier = Modifier.size(21.dp)
          )
        }

        Box {
          IconButton(
            onClick = onNotificationsClick,
            modifier = Modifier
              .size(48.dp)
              .testTag("admin_topbar_notifications_button")
          ) {
            Icon(
              imageVector = Icons.Default.Notifications,
              contentDescription = "পেন্ডিং অর্ডার নোটিফিকেশন",
              tint = Color.White,
              modifier = Modifier.size(22.dp)
            )
          }
          if (pendingOrdersCount > 0) {
            Box(
              modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 10.dp, end = 10.dp)
                .size(9.dp)
                .clip(CircleShape)
                .background(Color(0xFFFCA5A5))
                .border(1.5.dp, AdminV2CyanDeep, CircleShape)
            )
          }
        }

        if (showMenuButton) {
          IconButton(
            onClick = onOpenDrawer,
            modifier = Modifier
              .size(48.dp)
              .testTag("admin_drawer_toggle")
          ) {
            Icon(
              imageVector = Icons.Default.Menu,
              contentDescription = "মেনু খুলুন",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
            )
          }
        } else {
          IconButton(
            onClick = onLogout,
            modifier = Modifier
              .size(48.dp)
              .testTag("admin_logout_button")
          ) {
            Icon(
              imageVector = Icons.Default.PowerSettingsNew,
              contentDescription = "অ্যাডমিন থেকে লগআউট করুন",
              tint = Color.White,
              modifier = Modifier.size(21.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
fun AdminBottomNavBar(
  selectedKey: String,
  onSelectKey: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  val items = listOf(
    Triple("DASHBOARD", "ড্যাশবোর্ড", Icons.Filled.Home to Icons.Outlined.Home),
    Triple("PRODUCTS", "প্রোডাক্টস", Icons.Filled.Inventory2 to Icons.Outlined.Inventory2),
    Triple("ORDERS", "অর্ডারস", Icons.Filled.ReceiptLong to Icons.Outlined.ReceiptLong),
    Triple("POS", "POS", Icons.Filled.PointOfSale to Icons.Outlined.PointOfSale)
  )

  Surface(
    color = Color.White,
    shadowElevation = 8.dp,
    border = BorderStroke(1.dp, AdminCardBorderSoft),
    modifier = modifier
      .fillMaxWidth()
      .testTag("admin_bottom_nav_bar")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .navigationBarsPadding()
        .padding(horizontal = 4.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceEvenly,
      verticalAlignment = Alignment.CenterVertically
    ) {
      items.forEach { (key, label, iconPair) ->
        val selected = selectedKey == key
        Column(
          modifier = Modifier
            .weight(1f)
            .heightIn(min = 54.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onSelectKey(key) }
            .padding(vertical = 6.dp)
            .testTag("admin_bottom_nav_$key"),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center
        ) {
          Icon(
            imageVector = if (selected) iconPair.first else iconPair.second,
            contentDescription = label,
            tint = if (selected) AdminV2CyanDeep else AdminInkMuted,
            modifier = Modifier.size(22.dp)
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
            color = if (selected) AdminV2CyanDeep else AdminInkMuted,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
          )
        }
      }
    }
  }
}
