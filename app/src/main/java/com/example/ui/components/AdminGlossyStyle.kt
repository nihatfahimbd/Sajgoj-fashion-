package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ============================================================================
// Admin Dashboard Unified Theme — Deep Crimson (#8D0D1D) + Alabaster (#F8F9FA)
// ============================================================================

val AdminV2DeepOcean = Color(0xFF1A1D23)
val AdminV2OceanMid = Color(0xFF8D0D1D)
val AdminV2OceanLight = Color(0xFFA91D2E)
val AdminV2Cyan = Color(0xFFA91D2E)
val AdminV2CyanDeep = Color(0xFF8D0D1D)
val AdminV2SkySoft = Color(0xFFFDF2F2)
val AdminV2IceSurface = Color(0xFFF8F9FA)
val AdminV2Emerald = Color(0xFF15803D)
val AdminV2EmeraldSoft = Color(0xFFDCFCE7)
val AdminV2Amber = Color(0xFFB45309)
val AdminV2AmberSoft = Color(0xFFFEF3C7)
val AdminV2Rose = Color(0xFF8D0D1D)

// High-Contrast Ink Palette on White / Alabaster Surfaces
val AdminInkPrimary = Color(0xFF1A1D23)
val AdminInkSecondary = Color(0xFF475569)
val AdminInkMuted = Color(0xFF64748B)

// Canvas & Neutral Surface Tokens — Crisp Alabaster #F8F9FA
val AdminGlossCanvasTop = Color(0xFFF8F9FA)
val AdminGlossCanvasMid = Color(0xFFF8F9FA)
val AdminGlossCanvasBot = Color(0xFFF3F4F6)

val AdminRoyalGradStart = Color(0xFF8D0D1D)
val AdminRoyalGradEnd = Color(0xFF8D0D1D)
val AdminNavyGradStart = Color(0xFF8D0D1D)
val AdminNavyGradEnd = Color(0xFFA91D2E)
val AdminEmeraldGradStart = Color(0xFF15803D)
val AdminEmeraldGradEnd = Color(0xFF16A34A)
val AdminAmberGradStart = Color(0xFFB45309)
val AdminAmberGradEnd = Color(0xFFD97706)

val AdminCardBorderWarm = Color(0xFFE5E7EB)
val AdminCardBorderSoft = Color(0xFFECEEF2)

fun adminCanvasBrush(): Brush = Brush.verticalGradient(
  colors = listOf(
    AdminGlossCanvasTop,
    AdminGlossCanvasMid,
    AdminGlossCanvasBot
  )
)

fun adminSidebarBrush(): Brush = Brush.verticalGradient(
  colors = listOf(
    Color.White,
    Color.White
  )
)

fun adminRoyalGlossBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF8D0D1D),
    Color(0xFF8D0D1D)
  )
)

fun adminIndigoSkyBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF8D0D1D),
    Color(0xFFA91D2E)
  )
)

fun adminEmeraldTealBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF15803D),
    Color(0xFF16A34A)
  )
)

fun adminVioletCyanBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF8D0D1D),
    Color(0xFF740A17)
  )
)

fun adminWarmCoralAmberBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF8D0D1D),
    Color(0xFFB45309)
  )
)

fun adminAccentGlossBrush(
  start: Color = AdminV2CyanDeep,
  end: Color = AdminV2CyanDeep
): Brush = Brush.horizontalGradient(listOf(start, end))

@Composable
fun AdminVibrantHeroCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  modifier: Modifier = Modifier,
  brush: Brush = adminIndigoSkyBrush(),
  trailingContent: (@Composable () -> Unit)? = null,
  bottomContent: (@Composable () -> Unit)? = null
) {
  val shape = RoundedCornerShape(18.dp)
  Box(
    modifier = modifier
      .fillMaxWidth()
      .shadow(
        elevation = 4.dp,
        shape = shape,
        ambientColor = AdminV2CyanDeep.copy(alpha = 0.16f),
        spotColor = AdminV2CyanDeep.copy(alpha = 0.20f)
      )
      .clip(shape)
      .background(brush)
      .border(1.dp, Color(0xFF740A17), shape)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(Color.White.copy(alpha = 0.18f))
              .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = icon,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(22.dp)
            )
          }

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = title,
              fontSize = 16.sp,
              fontWeight = FontWeight.Black,
              color = Color.White,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Text(
              text = subtitle,
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Medium,
              color = Color.White.copy(alpha = 0.90f),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
        }

        if (trailingContent != null) {
          Spacer(modifier = Modifier.size(8.dp))
          trailingContent()
        }
      }

      if (bottomContent != null) {
        bottomContent()
      }
    }
  }
}

@Composable
fun AdminHeroGlassChip(
  text: String,
  dotColor: Color = Color(0xFF86EFAC),
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = Color.White.copy(alpha = 0.18f),
    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
    modifier = modifier
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      Box(
        modifier = Modifier
          .size(7.dp)
          .clip(CircleShape)
          .background(dotColor)
      )
      Text(
        text = text,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        maxLines = 1
      )
    }
  }
}

@Composable
fun adminOutlinedTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
  focusedTextColor = AdminInkPrimary,
  unfocusedTextColor = AdminInkPrimary,
  disabledTextColor = AdminInkMuted,
  focusedContainerColor = Color.White,
  unfocusedContainerColor = Color.White,
  disabledContainerColor = AdminV2IceSurface,
  focusedBorderColor = AdminV2CyanDeep,
  unfocusedBorderColor = AdminCardBorderWarm,
  focusedLabelColor = AdminV2CyanDeep,
  unfocusedLabelColor = AdminInkSecondary,
  focusedPlaceholderColor = AdminInkMuted,
  unfocusedPlaceholderColor = AdminInkMuted,
  focusedLeadingIconColor = AdminV2CyanDeep,
  unfocusedLeadingIconColor = AdminInkSecondary,
  focusedTrailingIconColor = AdminV2CyanDeep,
  unfocusedTrailingIconColor = AdminInkSecondary,
  cursorColor = AdminV2CyanDeep
)

@Composable
fun GlossyAdminCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 18.dp,
  accentBorderColor: Color = AdminCardBorderWarm,
  containerTintTop: Color = Color.White,
  containerTintBottom: Color = Color.White,
  elevation: Dp = 2.dp,
  contentPadding: Dp = 15.dp,
  content: @Composable ColumnScope.() -> Unit
) {
  val shape = RoundedCornerShape(cornerRadius)
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = shape,
    color = containerTintTop,
    border = BorderStroke(1.dp, accentBorderColor),
    shadowElevation = elevation
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(contentPadding),
      content = content
    )
  }
}

@Composable
fun GlossySegmentPill(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  selectedBrush: Brush = adminAccentGlossBrush(AdminV2CyanDeep, AdminV2CyanDeep),
  badgeText: String? = null
) {
  val shape = RoundedCornerShape(12.dp)
  Box(
    modifier = modifier
      .heightIn(min = 44.dp)
      .clip(shape)
      .then(
        if (selected) {
          Modifier
            .background(selectedBrush)
            .border(1.dp, AdminV2CyanDeep, shape)
        } else {
          Modifier
            .background(Color.White)
            .border(1.dp, AdminCardBorderWarm, shape)
        }
      )
      .clickable(onClick = onClick)
      .padding(horizontal = 12.dp, vertical = 9.dp),
    contentAlignment = Alignment.Center
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      Text(
        text = label,
        fontSize = 11.5.sp,
        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Bold,
        color = if (selected) Color.White else AdminInkPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      if (!badgeText.isNullOrBlank()) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (selected) Color.White.copy(alpha = 0.22f) else AdminV2SkySoft
        ) {
          Text(
            text = badgeText,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (selected) Color.White else AdminV2CyanDeep,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
          )
        }
      }
    }
  }
}

@Composable
fun GlossyActionPillButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  brush: Brush = adminAccentGlossBrush(AdminV2CyanDeep, AdminV2CyanDeep),
  textColor: Color = Color.White,
  borderColor: Color = AdminV2CyanDeep
) {
  val shape = RoundedCornerShape(50)
  Box(
    modifier = modifier
      .heightIn(min = 44.dp)
      .clip(shape)
      .background(brush)
      .border(BorderStroke(1.dp, borderColor), shape)
      .clickable(onClick = onClick)
      .padding(horizontal = 16.dp, vertical = 10.dp),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = text,
      fontSize = 12.sp,
      fontWeight = FontWeight.ExtraBold,
      color = textColor,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )
  }
}

@Composable
fun GlossyGradientButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  brush: Brush = adminIndigoSkyBrush(),
  cornerRadius: Dp = 12.dp,
  textColor: Color = Color.White
) {
  val shape = RoundedCornerShape(cornerRadius)
  Box(
    modifier = modifier
      .heightIn(min = 48.dp)
      .clip(shape)
      .background(brush)
      .clickable(onClick = onClick)
      .padding(horizontal = 14.dp, vertical = 10.dp),
    contentAlignment = Alignment.Center
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = textColor,
          modifier = Modifier.size(18.dp)
        )
      }
      Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.ExtraBold,
        color = textColor,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}

@Composable
fun AdminV2BentoStatCard(
  title: String,
  value: String,
  trendText: String,
  trendColor: Color,
  icon: ImageVector,
  iconTint: Color = AdminV2CyanDeep,
  iconBg: Color = AdminV2SkySoft,
  accentBorderColor: Color = AdminCardBorderWarm,
  containerColor: Color = Color.White,
  modifier: Modifier = Modifier
) {
  GlossyAdminCard(
    modifier = modifier,
    cornerRadius = 18.dp,
    accentBorderColor = accentBorderColor,
    containerTintTop = containerColor,
    containerTintBottom = containerColor,
    elevation = 0.dp,
    contentPadding = 14.dp
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(34.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(iconBg),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = title,
          tint = iconTint,
          modifier = Modifier.size(18.dp)
        )
      }
      Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = AdminInkSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.weight(1f)
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    Text(
      text = value,
      fontSize = 21.sp,
      fontWeight = FontWeight.Black,
      color = AdminInkPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )

    Spacer(modifier = Modifier.height(4.dp))

    Text(
      text = trendText,
      fontSize = 10.5.sp,
      fontWeight = FontWeight.Bold,
      color = trendColor,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )
  }
}

@Composable
fun AdminV2FulfillmentRingCard(
  title: String,
  subtitle: String,
  progressRatio: Float,
  centerText: String,
  centerSubText: String,
  leftLabel: String,
  leftValue: String,
  rightLabel: String,
  rightValue: String,
  modifier: Modifier = Modifier
) {
  val clamped = progressRatio.coerceIn(0f, 1f)
  GlossyAdminCard(
    modifier = modifier,
    cornerRadius = 18.dp,
    accentBorderColor = AdminCardBorderWarm,
    contentPadding = 15.dp
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Column {
        Text(
          text = title,
          fontSize = 14.sp,
          fontWeight = FontWeight.Black,
          color = AdminInkPrimary
        )
        Text(
          text = subtitle,
          fontSize = 11.sp,
          fontWeight = FontWeight.Medium,
          color = AdminInkMuted
        )
      }

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(124.dp),
        contentAlignment = Alignment.Center
      ) {
        Box(
          modifier = Modifier.size(116.dp),
          contentAlignment = Alignment.Center
        ) {
          Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 13.dp.toPx()
            drawArc(
              color = Color(0xFFF3E4E6),
              startAngle = 0f,
              sweepAngle = 360f,
              useCenter = false,
              style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            if (clamped > 0f) {
              drawArc(
                brush = Brush.sweepGradient(
                  listOf(
                    AdminV2CyanDeep,
                    AdminV2Cyan,
                    AdminV2CyanDeep
                  )
                ),
                startAngle = -90f,
                sweepAngle = 360f * clamped,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
              )
            }
          }
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
              text = centerText,
              fontSize = 21.sp,
              fontWeight = FontWeight.Black,
              color = AdminInkPrimary
            )
            Text(
              text = centerSubText,
              fontSize = 10.sp,
              fontWeight = FontWeight.SemiBold,
              color = AdminInkMuted
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Surface(
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(12.dp),
          color = AdminV2IceSurface,
          border = BorderStroke(1.dp, AdminCardBorderSoft)
        ) {
          Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Text(text = leftValue, fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminV2CyanDeep)
            Text(text = leftLabel, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = AdminInkMuted)
          }
        }

        Surface(
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(12.dp),
          color = AdminV2IceSurface,
          border = BorderStroke(1.dp, AdminCardBorderSoft)
        ) {
          Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Text(text = rightValue, fontSize = 13.5.sp, fontWeight = FontWeight.Black, color = AdminV2Emerald)
            Text(text = rightLabel, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = AdminInkMuted)
          }
        }
      }
    }
  }
}

// ============================================================================
// Unified Hub Design System — Crisp White Cards + Alabaster + Deep Crimson
// ============================================================================

val AdminHubCreamBg = Color.White
val AdminHubCreamNested = Color(0xFFF8F9FA)
val AdminHubCreamChip = Color(0xFFFDF2F2)
val AdminHubRedBorder = Color(0xFFE5E7EB)
val AdminHubRedBorderSoft = Color(0xFFE5E7EB)
val AdminHubPrimaryRed = Color(0xFF8D0D1D)
val AdminHubBlackText = Color(0xFF1A1D23)
val AdminHubBlackSubtle = Color(0xFF64748B)

@Composable
fun creamOutlinedTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
  focusedTextColor = AdminHubBlackText,
  unfocusedTextColor = AdminHubBlackText,
  disabledTextColor = AdminHubBlackSubtle,
  focusedContainerColor = Color.White,
  unfocusedContainerColor = Color.White,
  disabledContainerColor = AdminHubCreamNested,
  focusedBorderColor = AdminHubPrimaryRed,
  unfocusedBorderColor = AdminHubRedBorder,
  focusedLabelColor = AdminHubPrimaryRed,
  unfocusedLabelColor = AdminHubBlackSubtle,
  focusedPlaceholderColor = AdminHubBlackSubtle,
  unfocusedPlaceholderColor = AdminHubBlackSubtle,
  focusedLeadingIconColor = AdminHubPrimaryRed,
  unfocusedLeadingIconColor = AdminHubBlackSubtle,
  focusedTrailingIconColor = AdminHubPrimaryRed,
  unfocusedTrailingIconColor = AdminHubBlackSubtle,
  cursorColor = AdminHubPrimaryRed
)

@Composable
fun CreamRedHubCard(
  modifier: Modifier = Modifier,
  containerColor: Color = AdminHubCreamBg,
  borderColor: Color = AdminHubRedBorder,
  borderWidth: Dp = 1.dp,
  cornerRadius: Dp = 16.dp,
  elevation: Dp = 1.dp,
  contentPadding: Dp = 14.dp,
  content: @Composable ColumnScope.() -> Unit
) {
  Surface(
    shape = RoundedCornerShape(cornerRadius),
    color = containerColor,
    border = BorderStroke(borderWidth, borderColor),
    shadowElevation = elevation,
    modifier = modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(contentPadding),
      content = content
    )
  }
}

@Composable
fun CreamRedHeroCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  modifier: Modifier = Modifier,
  trailingContent: (@Composable () -> Unit)? = null,
  bottomContent: (@Composable () -> Unit)? = null
) {
  CreamRedHubCard(
    modifier = modifier,
    containerColor = AdminHubCreamBg,
    borderColor = AdminHubRedBorder,
    borderWidth = 1.dp,
    cornerRadius = 18.dp,
    elevation = 2.dp,
    contentPadding = 14.dp
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(AdminHubCreamChip)
              .border(1.dp, Color(0xFFF4C6CC), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = icon,
              contentDescription = null,
              tint = AdminHubPrimaryRed,
              modifier = Modifier.size(22.dp)
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = title,
              fontSize = 16.sp,
              fontWeight = FontWeight.Black,
              color = AdminHubBlackText,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
            Text(
              text = subtitle,
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Medium,
              color = AdminHubBlackSubtle,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
        if (trailingContent != null) {
          Spacer(modifier = Modifier.size(8.dp))
          trailingContent()
        }
      }
      if (bottomContent != null) {
        bottomContent()
      }
    }
  }
}

@Composable
fun CreamRedHeroChip(
  text: String,
  dotColor: Color = Color(0xFF15803D),
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = AdminHubCreamNested,
    border = BorderStroke(1.dp, AdminHubRedBorder),
    modifier = modifier
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      Box(
        modifier = Modifier
          .size(7.dp)
          .clip(CircleShape)
          .background(dotColor)
      )
      Text(
        text = text,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Bold,
        color = AdminHubBlackText,
        maxLines = 1
      )
    }
  }
}

@Composable
fun CreamRedSubTabPill(
  label: String,
  icon: ImageVector? = null,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = if (selected) AdminHubPrimaryRed else Color.White,
    border = BorderStroke(1.dp, if (selected) AdminHubPrimaryRed else AdminHubRedBorder),
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier
      .heightIn(min = 42.dp)
      .clip(RoundedCornerShape(12.dp))
      .clickable(onClick = onClick)
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = if (selected) Color.White else AdminHubPrimaryRed,
          modifier = Modifier.size(15.dp)
        )
      }
      Text(
        text = label,
        fontSize = 11.5.sp,
        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Bold,
        color = if (selected) Color.White else AdminHubBlackText,
        maxLines = 1
      )
    }
  }
}

@Composable
fun CreamRedChoiceChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(10.dp),
    color = if (selected) AdminHubPrimaryRed else Color.White,
    border = BorderStroke(1.dp, if (selected) AdminHubPrimaryRed else AdminHubRedBorder),
    modifier = modifier
      .heightIn(min = 38.dp)
      .clip(RoundedCornerShape(10.dp))
      .clickable(onClick = onClick)
  ) {
    Box(
      contentAlignment = Alignment.Center,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
      Text(
        text = label,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Bold,
        color = if (selected) Color.White else AdminHubBlackText,
        maxLines = 1
      )
    }
  }
}

@Composable
fun CreamRedPrimaryButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  containerColor: Color = AdminHubPrimaryRed
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = containerColor,
    shadowElevation = 1.dp,
    modifier = modifier
      .heightIn(min = 48.dp)
      .clip(RoundedCornerShape(12.dp))
      .clickable(onClick = onClick)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.size(7.dp))
      }
      Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.ExtraBold,
        color = Color.White,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}

