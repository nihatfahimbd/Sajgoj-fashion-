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
// Admin Dashboard V2 — Frosted Ocean Slate + Sky Cyan + White Ice Glass Theme
// ============================================================================

val AdminV2DeepOcean = Color(0xFF133446)
val AdminV2OceanMid = Color(0xFF1E4E68)
val AdminV2OceanLight = Color(0xFF2B6784)
val AdminV2Cyan = Color(0xFF0EA5E9)
val AdminV2CyanDeep = Color(0xFF0284C7)
val AdminV2SkySoft = Color(0xFFE0F2FE)
val AdminV2IceSurface = Color(0xFFF0F9FF)
val AdminV2Emerald = Color(0xFF059669)
val AdminV2EmeraldSoft = Color(0xFFD1FAE5)
val AdminV2Amber = Color(0xFFD97706)
val AdminV2AmberSoft = Color(0xFFFEF3C7)
val AdminV2Rose = Color(0xFFDC2626)

// High-Contrast Ink Palette on Frosted White-Ice Glass
val AdminInkPrimary = Color(0xFF0F2430)
val AdminInkSecondary = Color(0xFF2D495A)
val AdminInkMuted = Color(0xFF4B6476)

// Canvas & Glass Gradient Tokens — Airy Luminous Sky-White
val AdminGlossCanvasTop = Color(0xFFE8F5FC)
val AdminGlossCanvasMid = Color(0xFFF5FAFE)
val AdminGlossCanvasBot = Color(0xFFE4F2FA)

val AdminRoyalGradStart = AdminV2CyanDeep
val AdminRoyalGradEnd = AdminV2Cyan
val AdminNavyGradStart = AdminV2CyanDeep
val AdminNavyGradEnd = Color(0xFF38BDF8)
val AdminEmeraldGradStart = Color(0xFF047857)
val AdminEmeraldGradEnd = Color(0xFF10B981)
val AdminAmberGradStart = Color(0xFFB45309)
val AdminAmberGradEnd = Color(0xFFD97706)

val AdminCardBorderWarm = Color(0xFFC7E3F4)
val AdminCardBorderSoft = Color(0xFFDDECF5)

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
    Color(0xFFF3FAFF),
    Color(0xFFE6F4FD)
  )
)

fun adminRoyalGlossBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF0284C7),
    Color(0xFF0EA5E9),
    Color(0xFF38BDF8)
  )
)

fun adminIndigoSkyBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF2563EB),
    Color(0xFF0284C7),
    Color(0xFF06B6D4)
  )
)

fun adminEmeraldTealBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF059669),
    Color(0xFF10B981),
    Color(0xFF0D9488)
  )
)

fun adminVioletCyanBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFF4F46E5),
    Color(0xFF2563EB),
    Color(0xFF0EA5E9)
  )
)

fun adminWarmCoralAmberBrush(): Brush = Brush.linearGradient(
  colors = listOf(
    Color(0xFFEA580C),
    Color(0xFFF59E0B)
  )
)

fun adminAccentGlossBrush(
  start: Color = AdminV2CyanDeep,
  end: Color = AdminV2Cyan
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
  val shape = RoundedCornerShape(22.dp)
  Box(
    modifier = modifier
      .fillMaxWidth()
      .shadow(
        elevation = 8.dp,
        shape = shape,
        ambientColor = AdminV2CyanDeep.copy(alpha = 0.22f),
        spotColor = AdminV2Cyan.copy(alpha = 0.30f)
      )
      .clip(shape)
      .background(brush)
      .border(1.2.dp, Color.White.copy(alpha = 0.48f), shape)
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
              .size(46.dp)
              .clip(RoundedCornerShape(14.dp))
              .background(Color.White.copy(alpha = 0.22f))
              .border(1.dp, Color.White.copy(alpha = 0.55f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = icon,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(23.dp)
            )
          }

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = title,
              fontSize = 16.5.sp,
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
  dotColor: Color = Color(0xFF6EE7B7),
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = Color.White.copy(alpha = 0.20f),
    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.45f)),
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
  disabledContainerColor = Color(0xFFF4F9FD),
  focusedBorderColor = AdminV2CyanDeep,
  unfocusedBorderColor = Color(0xFFBAE6FD),
  focusedLabelColor = AdminV2CyanDeep,
  unfocusedLabelColor = AdminInkSecondary,
  focusedPlaceholderColor = Color(0xFF64748B),
  unfocusedPlaceholderColor = Color(0xFF64748B),
  focusedLeadingIconColor = AdminV2CyanDeep,
  unfocusedLeadingIconColor = AdminInkSecondary,
  focusedTrailingIconColor = AdminV2CyanDeep,
  unfocusedTrailingIconColor = AdminInkSecondary,
  cursorColor = AdminV2CyanDeep
)

@Composable
fun GlossyAdminCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 20.dp,
  accentBorderColor: Color = AdminCardBorderWarm,
  containerTintTop: Color = Color.White,
  containerTintBottom: Color = Color(0xFFF6FBFF),
  elevation: Dp = 5.dp,
  contentPadding: Dp = 15.dp,
  content: @Composable ColumnScope.() -> Unit
) {
  val shape = RoundedCornerShape(cornerRadius)
  Box(
    modifier = modifier
      .fillMaxWidth()
      .shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = AdminV2CyanDeep.copy(alpha = 0.12f),
        spotColor = AdminV2Cyan.copy(alpha = 0.18f)
      )
      .clip(shape)
      .background(
        Brush.verticalGradient(
          colors = listOf(containerTintTop, containerTintBottom)
        )
      )
      .border(
        width = 1.25.dp,
        brush = Brush.verticalGradient(
          colors = listOf(
            Color.White,
            accentBorderColor,
            accentBorderColor.copy(alpha = 0.80f)
          )
        ),
        shape = shape
      )
  ) {
    // Crisp frosted top specular highlight rim
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(2.5.dp)
        .background(
          Brush.horizontalGradient(
            listOf(
              Color.White.copy(alpha = 0.65f),
              Color(0xFFE0F2FE),
              Color.White.copy(alpha = 0.65f)
            )
          )
        )
    )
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
  selectedBrush: Brush = adminAccentGlossBrush(AdminV2CyanDeep, AdminV2Cyan),
  badgeText: String? = null
) {
  val shape = RoundedCornerShape(14.dp)
  Box(
    modifier = modifier
      .heightIn(min = 44.dp)
      .shadow(
        elevation = if (selected) 4.dp else 1.dp,
        shape = shape,
        ambientColor = AdminV2CyanDeep.copy(alpha = 0.12f),
        spotColor = AdminV2Cyan.copy(alpha = 0.24f)
      )
      .clip(shape)
      .then(
        if (selected) {
          Modifier
            .background(selectedBrush)
            .border(1.dp, Color(0xFF7DD3FC).copy(alpha = 0.75f), shape)
        } else {
          Modifier
            .background(
              Brush.verticalGradient(
                listOf(Color.White, Color(0xFFF4FAFF))
              )
            )
            .border(1.dp, Color(0xFFBAE6FD), shape)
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
        fontWeight = FontWeight.Bold,
        color = if (selected) Color.White else AdminInkPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      if (!badgeText.isNullOrBlank()) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (selected) Color.White.copy(alpha = 0.25f) else AdminV2SkySoft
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
  brush: Brush = adminAccentGlossBrush(AdminV2CyanDeep, AdminV2Cyan),
  textColor: Color = Color.White,
  borderColor: Color = Color.White.copy(alpha = 0.55f)
) {
  val shape = RoundedCornerShape(50)
  Box(
    modifier = modifier
      .heightIn(min = 44.dp)
      .shadow(
        elevation = 4.dp,
        shape = shape,
        spotColor = AdminV2CyanDeep.copy(alpha = 0.25f)
      )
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
  cornerRadius: Dp = 14.dp,
  textColor: Color = Color.White
) {
  val shape = RoundedCornerShape(cornerRadius)
  Box(
    modifier = modifier
      .heightIn(min = 48.dp)
      .shadow(
        elevation = 5.dp,
        shape = shape,
        ambientColor = AdminV2CyanDeep.copy(alpha = 0.18f),
        spotColor = AdminV2CyanDeep.copy(alpha = 0.28f)
      )
      .clip(shape)
      .background(brush)
      .border(1.dp, Color.White.copy(alpha = 0.45f), shape)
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
  modifier: Modifier = Modifier
) {
  GlossyAdminCard(
    modifier = modifier,
    cornerRadius = 18.dp,
    accentBorderColor = accentBorderColor,
    contentPadding = 13.dp
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = title,
        fontSize = 11.5.sp,
        fontWeight = FontWeight.SemiBold,
        color = AdminInkSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.weight(1f)
      )
      Box(
        modifier = Modifier
          .size(30.dp)
          .clip(CircleShape)
          .background(iconBg),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = title,
          tint = iconTint,
          modifier = Modifier.size(16.dp)
        )
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    Text(
      text = value,
      fontSize = 20.sp,
      fontWeight = FontWeight.Black,
      color = AdminInkPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )

    Spacer(modifier = Modifier.height(3.dp))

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
    cornerRadius = 20.dp,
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
              color = Color(0xFFD9EEF9),
              startAngle = 0f,
              sweepAngle = 360f,
              useCenter = false,
              style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            if (clamped > 0f) {
              drawArc(
                brush = Brush.sweepGradient(
                  listOf(
                    AdminV2Cyan,
                    AdminV2CyanDeep,
                    Color(0xFF38BDF8),
                    AdminV2Cyan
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
// Admin Design System for 4 Configuration Hubs:
// Cream Background (#FFFAF5 / #FFF3E4) + Black Text (#000000) + Red Border (#DC2626)
// ============================================================================

val AdminHubCreamBg = Color(0xFFFFFAF5)
val AdminHubCreamNested = Color(0xFFFFF3E4)
val AdminHubCreamChip = Color(0xFFFFEFE0)
val AdminHubRedBorder = Color(0xFFDC2626)
val AdminHubRedBorderSoft = Color(0xFFEF4444)
val AdminHubPrimaryRed = Color(0xFFDC2626)
val AdminHubBlackText = Color(0xFF000000)
val AdminHubBlackSubtle = Color(0xFF1A1A1A)

@Composable
fun creamOutlinedTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
  focusedTextColor = AdminHubBlackText,
  unfocusedTextColor = AdminHubBlackText,
  disabledTextColor = AdminHubBlackSubtle,
  focusedContainerColor = Color.White,
  unfocusedContainerColor = Color.White,
  disabledContainerColor = AdminHubCreamNested,
  focusedBorderColor = AdminHubRedBorder,
  unfocusedBorderColor = AdminHubRedBorderSoft,
  focusedLabelColor = AdminHubBlackText,
  unfocusedLabelColor = AdminHubBlackText,
  focusedPlaceholderColor = Color(0xFF525252),
  unfocusedPlaceholderColor = Color(0xFF525252),
  focusedLeadingIconColor = AdminHubPrimaryRed,
  unfocusedLeadingIconColor = AdminHubBlackText,
  focusedTrailingIconColor = AdminHubPrimaryRed,
  unfocusedTrailingIconColor = AdminHubBlackText,
  cursorColor = AdminHubPrimaryRed
)

@Composable
fun CreamRedHubCard(
  modifier: Modifier = Modifier,
  containerColor: Color = AdminHubCreamBg,
  borderColor: Color = AdminHubRedBorder,
  borderWidth: Dp = 1.5.dp,
  cornerRadius: Dp = 18.dp,
  elevation: Dp = 2.dp,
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
    borderWidth = 1.8.dp,
    cornerRadius = 20.dp,
    elevation = 3.dp,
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
              .background(AdminHubCreamNested)
              .border(1.5.dp, AdminHubRedBorder, RoundedCornerShape(12.dp)),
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
              fontWeight = FontWeight.SemiBold,
              color = AdminHubBlackText,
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
  dotColor: Color = Color(0xFF16A34A),
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = AdminHubCreamNested,
    border = BorderStroke(1.2.dp, AdminHubRedBorder),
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
    color = if (selected) AdminHubPrimaryRed else AdminHubCreamNested,
    border = BorderStroke(1.5.dp, AdminHubRedBorder),
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier
      .heightIn(min = 40.dp)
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
          tint = if (selected) Color.White else AdminHubBlackText,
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
    border = BorderStroke(1.2.dp, AdminHubRedBorder),
    modifier = modifier
      .heightIn(min = 36.dp)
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
    border = BorderStroke(1.5.dp, AdminHubRedBorder),
    shadowElevation = 2.dp,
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

