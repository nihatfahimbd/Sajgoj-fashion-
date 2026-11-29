package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.WalletTransaction
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class WalletHistoryVariant {
  ADMIN,
  CUSTOMER
}

private data class WalletTxTypeStyle(
  val label: String,
  val isPlus: Boolean,
  val icon: ImageVector,
  val badgeInk: Color,
  val badgeBg: Color,
  val badgeBorder: Color
)

private fun resolveTxStyle(rawType: String): WalletTxTypeStyle {
  return when (rawType.trim().lowercase()) {
    "refund" -> WalletTxTypeStyle(
      label = "Refund • রিফান্ড",
      isPlus = true,
      icon = Icons.Default.Refresh,
      badgeInk = Color(0xFF0369A1),
      badgeBg = Color(0xFFE0F2FE),
      badgeBorder = Color(0xFF7DD3FC)
    )
    "debit" -> WalletTxTypeStyle(
      label = "Debit • বাদ/পেমেন্ট",
      isPlus = false,
      icon = Icons.Default.RemoveCircleOutline,
      badgeInk = AdminV2Rose,
      badgeBg = Color(0xFFFEF2F2),
      badgeBorder = Color(0xFFFCA5A5)
    )
    else -> WalletTxTypeStyle(
      label = "Credit • যোগ",
      isPlus = true,
      icon = Icons.Default.AddCircleOutline,
      badgeInk = AdminV2Emerald,
      badgeBg = Color(0xFFECFDF5),
      badgeBorder = Color(0xFF6EE7B7)
    )
  }
}

private fun formatWalletTimestamp(ms: Long): String {
  if (ms <= 0L) return "তারিখ নেই"
  return try {
    SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(ms))
  } catch (_: Exception) {
    "তারিখ নেই"
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WalletHistoryView(
  transactions: List<WalletTransaction>,
  variant: WalletHistoryVariant = WalletHistoryVariant.ADMIN,
  emptyMessage: String = "এখনও কোনো Wallet লেনদেন হয়নি।",
  onOrderClick: ((String) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  var typeFilter by remember { mutableStateOf("ALL") } // ALL, CREDIT, DEBIT
  val isCustomer = variant == WalletHistoryVariant.CUSTOMER

  val headingColor = if (isCustomer) Color(0xFF7A1C2B) else AdminInkPrimary
  val cardSurface = if (isCustomer) Color(0xFFFFFAF5) else Color.White
  val cardBorder = if (isCustomer) Color(0xFFECD9C6) else Color(0xFFE2E8F0)
  val activeChipBg = if (isCustomer) Color(0xFF7A1C2B) else AdminV2CyanDeep

  val totalCredits = remember(transactions) {
    transactions
      .filter { !it.type.equals("debit", ignoreCase = true) }
      .sumOf { it.amount }
  }
  val totalDebits = remember(transactions) {
    transactions
      .filter { it.type.equals("debit", ignoreCase = true) }
      .sumOf { it.amount }
  }

  val filteredTransactions = remember(transactions, typeFilter) {
    when (typeFilter) {
      "CREDIT" -> transactions.filter { !it.type.equals("debit", ignoreCase = true) }
      "DEBIT" -> transactions.filter { it.type.equals("debit", ignoreCase = true) }
      else -> transactions
    }
  }

  Column(
    modifier = modifier
      .fillMaxWidth()
      .testTag("wallet_history_view"),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    // Title + Summary Badges
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "📜 Wallet লেনদেনের ইতিহাস (${transactions.size})",
        fontSize = if (isCustomer) 14.sp else 13.sp,
        fontWeight = FontWeight.Black,
        color = headingColor
      )
    }

    if (transactions.isNotEmpty()) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Surface(
          shape = RoundedCornerShape(999.dp),
          color = Color(0xFFECFDF5),
          border = BorderStroke(1.dp, Color(0xFFA7F3D0))
        ) {
          Text(
            text = "+৳$totalCredits Credit",
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            fontFamily = FontFamily.Monospace,
            color = AdminV2Emerald,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
          )
        }
        Surface(
          shape = RoundedCornerShape(999.dp),
          color = Color(0xFFFEF2F2),
          border = BorderStroke(1.dp, Color(0xFFFECACA))
        ) {
          Text(
            text = "-৳$totalDebits Debit",
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            fontFamily = FontFamily.Monospace,
            color = AdminV2Rose,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
          )
        }
      }

      // Filter Chips
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        listOf(
          "ALL" to "সব (${transactions.size})",
          "CREDIT" to "➕ Credit / Refund",
          "DEBIT" to "➖ Debit"
        ).forEach { (key, label) ->
          val active = typeFilter == key
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = if (active) activeChipBg else cardSurface,
            border = BorderStroke(1.dp, if (active) activeChipBg else cardBorder),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .clickable { typeFilter = key }
              .testTag("wallet_filter_${key.lowercase()}")
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
              Text(
                text = label,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (active) Color.White else headingColor
              )
            }
          }
        }
      }
    }

    AnimatedContent(
      targetState = Triple(typeFilter, filteredTransactions.size, transactions.isEmpty()),
      transitionSpec = {
        fadeIn(tween(180)) togetherWith fadeOut(tween(120))
      },
      label = "wallet_history_content"
    ) { (_, _, isCompletelyEmpty) ->
      if (isCompletelyEmpty) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = cardSurface,
          border = BorderStroke(1.dp, cardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = emptyMessage,
            fontSize = 12.sp,
            color = AdminInkMuted,
            modifier = Modifier.padding(16.dp)
          )
        }
      } else if (filteredTransactions.isEmpty()) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = cardSurface,
          border = BorderStroke(1.dp, cardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = "নির্বাচিত ফিল্টারে কোনো লেনদেন পাওয়া যায়নি।",
            fontSize = 12.sp,
            color = AdminInkMuted,
            modifier = Modifier.padding(16.dp)
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          filteredTransactions.forEachIndexed { index, tx ->
            WalletTransactionRowCard(
              tx = tx,
              index = index,
              isCustomer = isCustomer,
              cardSurface = cardSurface,
              cardBorder = cardBorder,
              onOrderClick = onOrderClick
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WalletTransactionRowCard(
  tx: WalletTransaction,
  index: Int,
  isCustomer: Boolean,
  cardSurface: Color,
  cardBorder: Color,
  onOrderClick: ((String) -> Unit)?
) {
  val style = resolveTxStyle(tx.type)
  val txKey = tx.id.ifBlank { "${tx.timestampMs}_${tx.amount}_$index" }

  val alphaAnim = remember(txKey) { Animatable(0f) }
  val offsetAnim = remember(txKey) { Animatable(18f) }

  LaunchedEffect(txKey) {
    delay((index.coerceAtMost(8) * 28L))
    launch { alphaAnim.animateTo(1f, tween(240, easing = FastOutSlowInEasing)) }
    launch { offsetAnim.animateTo(0f, tween(260, easing = FastOutSlowInEasing)) }
  }

  val cleanOrderId = tx.orderId.trim()

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = cardSurface,
    border = BorderStroke(1.dp, cardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .graphicsLayer {
        alpha = alphaAnim.value
        translationY = offsetAnim.value
      }
      .testTag("wallet_tx_$txKey")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(38.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(style.badgeBg)
          .border(1.dp, style.badgeBorder, RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = style.icon,
          contentDescription = style.label,
          tint = style.badgeInk,
          modifier = Modifier.size(20.dp)
        )
      }

      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = style.badgeBg,
            border = BorderStroke(0.8.dp, style.badgeBorder)
          ) {
            Text(
              text = style.label,
              fontSize = 10.sp,
              fontWeight = FontWeight.Black,
              color = style.badgeInk,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
            )
          }

          if (cleanOrderId.isNotBlank()) {
            val orderTagBg = if (isCustomer) Color(0xFFFEF3C7) else Color(0xFFF3E8FF)
            val orderTagInk = if (isCustomer) Color(0xFF7A1C2B) else Color(0xFF6B21A8)
            val orderTagBorder = if (isCustomer) Color(0xFFD4A574) else Color(0xFFD8B4FE)
            Surface(
              shape = RoundedCornerShape(999.dp),
              color = orderTagBg,
              border = BorderStroke(0.8.dp, orderTagBorder),
              modifier = if (onOrderClick != null) {
                Modifier.clickable { onOrderClick(cleanOrderId) }
              } else Modifier
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.ReceiptLong,
                  contentDescription = "Order ID",
                  tint = orderTagInk,
                  modifier = Modifier.size(11.dp)
                )
                Text(
                  text = "অর্ডার #$cleanOrderId",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Black,
                  fontFamily = FontFamily.Monospace,
                  color = orderTagInk
                )
              }
            }
          } else {
            Surface(
              shape = RoundedCornerShape(999.dp),
              color = Color(0xFFF1F5F9),
              border = BorderStroke(0.8.dp, Color(0xFFCBD5E1))
            ) {
              Text(
                text = "সরাসরি সমন্বয়",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = AdminInkMuted,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
              )
            }
          }
        }

        Text(
          text = tx.note.ifBlank { style.label },
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Bold,
          color = if (isCustomer) Color(0xFF2C1810) else AdminInkPrimary
        )

        Text(
          text = "🕒 ${formatWalletTimestamp(tx.timestampMs)}",
          fontSize = 10.5.sp,
          color = AdminInkMuted
        )
      }

      Text(
        text = "${if (style.isPlus) "+" else "-"}৳${tx.amount}",
        fontSize = 14.5.sp,
        fontWeight = FontWeight.Black,
        fontFamily = FontFamily.Monospace,
        color = if (style.isPlus) AdminV2Emerald else AdminV2Rose
      )
    }
  }
}
