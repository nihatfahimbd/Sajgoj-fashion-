package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BlockCustomStyle
import com.example.data.model.HomeSectionConfig
import com.example.ui.theme.parseColorHex
import kotlin.math.roundToInt

private data class BlockStylePreset(
  val label: String,
  val style: BlockCustomStyle
)

private val BLOCK_STYLE_PRESETS = listOf(
  BlockStylePreset(
    label = "ডিফল্ট",
    style = BlockCustomStyle()
  ),
  BlockStylePreset(
    label = "ক্রিম ও লাল",
    style = BlockCustomStyle(
      bgColor = "#FFFAF5",
      borderColor = "#DC2626",
      borderWidthPx = 2,
      radiusPx = 18,
      titleBgColor = "#DC2626",
      titleColor = "#FFFFFF",
      textColor = "#000000",
      accentColor = "#DC2626"
    )
  ),
  BlockStylePreset(
    label = "রয়েল নেভি",
    style = BlockCustomStyle(
      bgColor = "#F0F4FF",
      borderColor = "#1E3A8A",
      borderWidthPx = 2,
      radiusPx = 18,
      titleBgColor = "#1E3A8A",
      titleColor = "#FFFFFF",
      textColor = "#0F172A",
      accentColor = "#1D4ED8"
    )
  ),
  BlockStylePreset(
    label = "গোল্ড লাক্স",
    style = BlockCustomStyle(
      bgColor = "#FFFBF0",
      borderColor = "#B8956A",
      borderWidthPx = 2,
      radiusPx = 16,
      titleBgColor = "#7A1C2B",
      titleColor = "#FFFFFF",
      textColor = "#1C1917",
      accentColor = "#7A1C2B"
    )
  ),
  BlockStylePreset(
    label = "মিন্ট ফ্রেশ",
    style = BlockCustomStyle(
      bgColor = "#ECFDF5",
      borderColor = "#059669",
      borderWidthPx = 2,
      radiusPx = 18,
      titleBgColor = "#047857",
      titleColor = "#FFFFFF",
      textColor = "#064E3B",
      accentColor = "#059669"
    )
  ),
  BlockStylePreset(
    label = "ডার্ক গ্ল্যাম",
    style = BlockCustomStyle(
      bgColor = "#111827",
      borderColor = "#F59E0B",
      borderWidthPx = 2,
      radiusPx = 18,
      titleBgColor = "#F59E0B",
      titleColor = "#000000",
      textColor = "#F9FAFB",
      accentColor = "#EF4444"
    )
  )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BlockDesignCustomizerPanel(
  section: HomeSectionConfig,
  onUpdateStyle: (BlockCustomStyle) -> Unit,
  onResetStyle: () -> Unit,
  modifier: Modifier = Modifier
) {
  val cs = section.customStyle
  val previewBg = if (cs.bgColor.isNotBlank()) parseColorHex(cs.bgColor, Color.White) else Color.White
  val previewBorder = if (cs.borderColor.isNotBlank()) parseColorHex(cs.borderColor, AdminHubRedBorder) else AdminHubRedBorder
  val previewBorderW = (if (cs.borderWidthPx >= 0) cs.borderWidthPx else 1).coerceIn(0, 6).dp
  val previewRadius = (if (cs.radiusPx >= 0) cs.radiusPx else 14).coerceIn(0, 32).dp
  val previewTitleBg = if (cs.titleBgColor.isNotBlank()) parseColorHex(cs.titleBgColor, Color(0xFF0B1F3A)) else Color(0xFF0B1F3A)
  val previewTitleText = if (cs.titleColor.isNotBlank()) parseColorHex(cs.titleColor, Color.White) else Color.White
  val previewBodyText = if (cs.textColor.isNotBlank()) parseColorHex(cs.textColor, Color.Black) else Color.Black
  val previewAccent = if (cs.accentColor.isNotBlank()) parseColorHex(cs.accentColor, Color(0xFFDC2626)) else Color(0xFFDC2626)
  val previewFont = resolvePageFontFamily(cs.fontFamily.ifBlank { "Sans Serif" })
  val previewTitleSize = (if (cs.titleSizePx > 0) cs.titleSizePx else 14).coerceIn(10, 28).sp
  val previewTextSize = (if (cs.textSizePx > 0) cs.textSizePx else 11).coerceIn(8, 22).sp

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = AdminHubCreamNested,
    border = BorderStroke(1.5.dp, AdminHubRedBorder),
    modifier = modifier
      .fillMaxWidth()
      .testTag("block_design_customizer_${section.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          modifier = Modifier.weight(1f)
        ) {
          Icon(
            imageVector = Icons.Default.Palette,
            contentDescription = null,
            tint = AdminHubPrimaryRed,
            modifier = Modifier.size(18.dp)
          )
          Text(
            text = "ব্লক ডিজাইন কাস্টমাইজ (${section.title})",
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Black,
            color = AdminHubBlackText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
        OutlinedButton(
          onClick = onResetStyle,
          shape = RoundedCornerShape(10.dp),
          border = BorderStroke(1.2.dp, AdminHubRedBorder),
          modifier = Modifier
            .heightIn(min = 36.dp)
            .testTag("reset_block_custom_style_${section.id}")
        ) {
          Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "রিসেট",
            tint = AdminHubBlackText,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text("রিসেট", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
        }
      }

      // Live Mini Preview of Block Styling
      Surface(
        shape = RoundedCornerShape(previewRadius),
        color = previewBg,
        border = if (previewBorderW > 0.dp) BorderStroke(previewBorderW, previewBorder) else null,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(10.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Surface(
              shape = RoundedCornerShape(50),
              color = previewTitleBg
            ) {
              Text(
                text = "${section.icon} ${section.title}",
                fontFamily = previewFont,
                fontSize = previewTitleSize,
                fontWeight = FontWeight.Black,
                color = previewTitleText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
              )
            }
            Surface(
              shape = RoundedCornerShape(50),
              color = previewAccent
            ) {
              Text(
                text = "আরো দেখুন ›",
                fontFamily = previewFont,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
              )
            }
          }
          if (section.subtitle.isNotBlank()) {
            Text(
              text = section.subtitle,
              fontFamily = previewFont,
              fontSize = previewTextSize,
              color = previewBodyText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }

      // Quick Presets
      Text(
        text = "কুইক ডিজাইন প্রিসেট:",
        fontSize = 11.5.sp,
        fontWeight = FontWeight.ExtraBold,
        color = AdminHubBlackText
      )
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        BLOCK_STYLE_PRESETS.forEach { preset ->
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            border = BorderStroke(1.2.dp, AdminHubRedBorder),
            modifier = Modifier
              .heightIn(min = 36.dp)
              .clip(RoundedCornerShape(10.dp))
              .clickable { onUpdateStyle(preset.style) }
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Text(
                text = preset.label,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = AdminHubBlackText
              )
            }
          }
        }
      }

      HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

      // Color Pickers
      PageColorHexPickerRow(
        label = "ব্লক ব্যাকগ্রাউন্ড কালার",
        hexValue = cs.bgColor.ifBlank { "#FFFFFF" },
        testTag = "blk_cs_bg_${section.id}"
      ) { onUpdateStyle(cs.copy(bgColor = it)) }

      PageColorHexPickerRow(
        label = "ব্লক বর্ডার কালার",
        hexValue = cs.borderColor.ifBlank { "#DC2626" },
        testTag = "blk_cs_brd_${section.id}"
      ) { onUpdateStyle(cs.copy(borderColor = it)) }

      PageColorHexPickerRow(
        label = "টাইটেল পিল ব্যাকগ্রাউন্ড",
        hexValue = cs.titleBgColor.ifBlank { "#0B1F3A" },
        testTag = "blk_cs_titlebg_${section.id}"
      ) { onUpdateStyle(cs.copy(titleBgColor = it)) }

      PageColorHexPickerRow(
        label = "শিরোনাম ফন্ট কালার",
        hexValue = cs.titleColor.ifBlank { "#FFFFFF" },
        testTag = "blk_cs_titlecol_${section.id}"
      ) { onUpdateStyle(cs.copy(titleColor = it)) }

      PageColorHexPickerRow(
        label = "সাবটাইটেল/বডি ফন্ট কালার",
        hexValue = cs.textColor.ifBlank { "#000000" },
        testTag = "blk_cs_txtcol_${section.id}"
      ) { onUpdateStyle(cs.copy(textColor = it)) }

      PageColorHexPickerRow(
        label = "বাটন / অ্যাক্সেন্ট কালার",
        hexValue = cs.accentColor.ifBlank { "#DC2626" },
        testTag = "blk_cs_accent_${section.id}"
      ) { onUpdateStyle(cs.copy(accentColor = it)) }

      HorizontalDivider(color = AdminHubRedBorder.copy(alpha = 0.35f))

      // Font Family Selector
      Text(
        text = "ব্লক ফন্ট ফ্যামিলি:",
        fontSize = 11.5.sp,
        fontWeight = FontWeight.ExtraBold,
        color = AdminHubBlackText
      )
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        val fontChoices = listOf("" to "ডিফল্ট") + PAGE_FONT_CHOICES
        fontChoices.forEach { (key, label) ->
          CreamRedChoiceChip(
            label = label,
            selected = cs.fontFamily.equals(key, ignoreCase = true),
            onClick = { onUpdateStyle(cs.copy(fontFamily = key)) }
          )
        }
      }

      // Typography & Geometry Sliders
      BlockSliderControl(
        label = "শিরোনাম ফন্ট সাইজ",
        displayValue = if (cs.titleSizePx <= 0) "Auto" else "${cs.titleSizePx}sp",
        value = cs.titleSizePx.coerceIn(0, 28),
        range = 0..28,
        onValueChange = { onUpdateStyle(cs.copy(titleSizePx = it)) }
      )
      BlockSliderControl(
        label = "সাবটাইটেল / টেক্সট সাইজ",
        displayValue = if (cs.textSizePx <= 0) "Auto" else "${cs.textSizePx}sp",
        value = cs.textSizePx.coerceIn(0, 22),
        range = 0..22,
        onValueChange = { onUpdateStyle(cs.copy(textSizePx = it)) }
      )
      BlockSliderControl(
        label = "বর্ডার প্রস্থ (Border Width)",
        displayValue = if (cs.borderWidthPx < 0) "Auto" else "${cs.borderWidthPx}px",
        value = cs.borderWidthPx.coerceIn(-1, 6),
        range = -1..6,
        onValueChange = { onUpdateStyle(cs.copy(borderWidthPx = it)) }
      )
      BlockSliderControl(
        label = "কর্নার রেডিয়াস (Corner Radius)",
        displayValue = if (cs.radiusPx < 0) "Auto" else "${cs.radiusPx}px",
        value = cs.radiusPx.coerceIn(-1, 32),
        range = -1..32,
        onValueChange = { onUpdateStyle(cs.copy(radiusPx = it)) }
      )
    }
  }
}

@Composable
private fun BlockSliderControl(
  label: String,
  displayValue: String,
  value: Int,
  range: IntRange,
  onValueChange: (Int) -> Unit
) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Text(label, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
      Text(displayValue, fontSize = 11.5.sp, fontWeight = FontWeight.Black, color = AdminHubBlackText)
    }
    Slider(
      value = value.toFloat(),
      onValueChange = { onValueChange(it.roundToInt().coerceIn(range.first, range.last)) },
      valueRange = range.first.toFloat()..range.last.toFloat(),
      colors = SliderDefaults.colors(
        thumbColor = AdminHubPrimaryRed,
        activeTrackColor = AdminHubPrimaryRed,
        inactiveTrackColor = AdminHubRedBorder.copy(alpha = 0.25f)
      )
    )
  }
}
