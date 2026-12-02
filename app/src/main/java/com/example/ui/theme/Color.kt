package com.example.ui.theme

import androidx.compose.ui.graphics.Color

val RoyalMaroon = Color(0xFF8D0D1D)
val RoyalMaroonDark = Color(0xFF730916)
val RoyalMaroonLight = Color(0xFFA91D2E)
val AntiqueGold = Color(0xFF64748B)
val AntiqueGoldDark = Color(0xFF475569)
val CreamBackground = Color(0xFFF8F9FA)
val CreamSurface = Color(0xFFFDF2F2)
val DarkEspresso = Color(0xFF111827)
val BorderGold = Color(0xFFE5E7EB)
val CardBorder = Color(0xFFE5E7EB)
val AccentGreen = Color(0xFF15803D)
val AccentRed = Color(0xFFB91C1C)
val NavyBlue = Color(0xFF8D0D1D)
val NavyBlueDark = Color(0xFF730916)
val NavyBlueCardEnd = Color(0xFF730916)
val CollectionRedStart = Color(0xFF8D0D1D)
val CollectionRedEnd = Color(0xFF730916)
val CollectionRedBorder = Color(0xFFE5E7EB)
val SideRosePillStart = Color(0xFF8D0D1D)
val SideRosePillEnd = Color(0xFF730916)
val ReelsRedBadge = Color(0xFF8D0D1D)
val SlateTextSecondary = Color(0xFF64748B)
val CreamPriceBorder = Color(0xFFE5E7EB)

fun parseColorHex(hex: String?, fallback: Color): Color {
  val trimmed = hex?.trim().orEmpty()
  if (trimmed.isEmpty()) return fallback
  return try {
    val normalized = if (trimmed.startsWith("#")) trimmed else "#$trimmed"
    Color(android.graphics.Color.parseColor(normalized))
  } catch (_: Exception) {
    fallback
  }
}
