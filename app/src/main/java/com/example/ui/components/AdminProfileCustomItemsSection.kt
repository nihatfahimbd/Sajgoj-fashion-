package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ProfileCustomBlock
import com.example.data.model.ProfileCustomButton
import com.example.data.model.ProfilePageConfig

private val PROFILE_ACTION_CHOICES = listOf(
  "offers" to "অফার",
  "shopping" to "শপিং",
  "orders" to "অর্ডার",
  "wallet" to "ওয়ালেট",
  "addresses" to "ঠিকানা",
  "loyalty" to "VIP",
  "chat" to "লাইভ চ্যাট",
  "url" to "ওয়েব লিংক",
  "none" to "বাটন নেই"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminProfileCustomItemsSection(
  pp: ProfilePageConfig,
  onUpdatePp: (ProfilePageConfig) -> Unit,
  onShowToast: (String) -> Unit
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    // 1. Custom Content Blocks Card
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
          text = "➕ নতুন কাস্টম কনটেন্ট ব্লক (${pp.customBlocks.size}টি)",
          fontSize = 14.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubBlackText
        )
        Text(
          text = "প্রোফাইল পেজে নিজের মতো নতুন তথ্য, অফার, নোটিশ বা বাটনসহ কার্ড যুক্ত করুন",
          fontSize = 11.5.sp,
          color = AdminHubBlackSubtle
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Button(
            onClick = {
              val blk = ProfileCustomBlock(
                id = "blk_${System.currentTimeMillis()}",
                title = "🎁 মেম্বার স্পেশাল অফার",
                badge = "VIP Offer",
                body = "সাজগোজ মেম্বার হিসেবে কম্বো প্যাক ও Buy 2 Get 1 Free অফারে বিশেষ সুবিধা উপভোগ করুন!",
                buttonText = "অফার দেখুন →",
                buttonAction = "offers",
                bgColor = "#FFFBEB",
                borderColor = "#F59E0B",
                titleColor = "#7A1C2B",
                textColor = "#451A03"
              )
              onUpdatePp(pp.copy(customBlocks = pp.customBlocks + blk))
              onShowToast("➕ অফার কাস্টম ব্লক যুক্ত হয়েছে!")
            },
            colors = ButtonDefaults.buttonColors(containerColor = AdminHubPrimaryRed, contentColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .testTag("profile_add_offer_block_btn")
          ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("+ অফার ব্লক", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
          }

          OutlinedButton(
            onClick = {
              val blk = ProfileCustomBlock(id = "blk_${System.currentTimeMillis()}")
              onUpdatePp(pp.copy(customBlocks = pp.customBlocks + blk))
              onShowToast("➕ নতুন কাস্টম ব্লক যুক্ত হয়েছে!")
            },
            border = BorderStroke(1.2.dp, AdminHubRedBorder),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .testTag("profile_add_blank_block_btn")
          ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = AdminHubBlackText, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("+ নতুন ব্লক", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText, maxLines = 1, softWrap = false)
          }
        }

        if (pp.customBlocks.isEmpty()) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.dp, AdminHubRedBorderSoft),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = "এখনো কোনো কাস্টম ব্লক নেই। উপরের বাটনে ক্লিক করে নতুন ব্লক যুক্ত করুন।",
              fontSize = 11.5.sp,
              color = AdminHubBlackSubtle,
              modifier = Modifier.padding(14.dp)
            )
          }
        } else {
          pp.customBlocks.forEachIndexed { idx, blk ->
            CustomBlockEditorCard(
              index = idx,
              totalCount = pp.customBlocks.size,
              blk = blk,
              onChange = { updated ->
                val next = pp.customBlocks.map { if (it.id == blk.id) updated else it }
                onUpdatePp(pp.copy(customBlocks = next))
              },
              onMoveUp = {
                if (idx > 0) {
                  val mut = pp.customBlocks.toMutableList()
                  val tmp = mut[idx - 1]
                  mut[idx - 1] = mut[idx]
                  mut[idx] = tmp
                  onUpdatePp(pp.copy(customBlocks = mut))
                }
              },
              onMoveDown = {
                if (idx < pp.customBlocks.lastIndex) {
                  val mut = pp.customBlocks.toMutableList()
                  val tmp = mut[idx + 1]
                  mut[idx + 1] = mut[idx]
                  mut[idx] = tmp
                  onUpdatePp(pp.copy(customBlocks = mut))
                }
              },
              onDelete = {
                onUpdatePp(pp.copy(customBlocks = pp.customBlocks.filterNot { it.id == blk.id }))
              }
            )
          }
        }
      }
    }

    // 2. Custom Hero Quick Action Buttons Card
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
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
            Text(
              text = "🔘 নতুন হিরো কুইক বাটন (${pp.customButtons.size}টি)",
              fontSize = 14.sp,
              fontWeight = FontWeight.Black,
              color = AdminHubBlackText
            )
            Text(
              text = "প্রোফাইলের উপরের অংশে শর্টকাট বাটন যোগ করুন",
              fontSize = 11.sp,
              color = AdminHubBlackSubtle
            )
          }
          Button(
            onClick = {
              val btn = ProfileCustomButton(id = "btn_${System.currentTimeMillis()}")
              onUpdatePp(pp.copy(customButtons = pp.customButtons + btn))
              onShowToast("➕ নতুন হিরো বাটন যুক্ত হয়েছে!")
            },
            colors = ButtonDefaults.buttonColors(containerColor = AdminHubPrimaryRed, contentColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("profile_add_hero_button_btn")
          ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("+ বাটন", fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
          }
        }

        if (pp.customButtons.isEmpty()) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.dp, AdminHubRedBorderSoft),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = "কোনো কাস্টম হিরো বাটন নেই। '+ বাটন' এ ক্লিক করে শর্টকাট যুক্ত করুন।",
              fontSize = 11.5.sp,
              color = AdminHubBlackSubtle,
              modifier = Modifier.padding(14.dp)
            )
          }
        } else {
          pp.customButtons.forEachIndexed { idx, btn ->
            CustomButtonEditorCard(
              index = idx,
              totalCount = pp.customButtons.size,
              btn = btn,
              onChange = { updated ->
                val next = pp.customButtons.map { if (it.id == btn.id) updated else it }
                onUpdatePp(pp.copy(customButtons = next))
              },
              onDelete = {
                onUpdatePp(pp.copy(customButtons = pp.customButtons.filterNot { it.id == btn.id }))
              }
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CustomBlockEditorCard(
  index: Int,
  totalCount: Int,
  blk: ProfileCustomBlock,
  onChange: (ProfileCustomBlock) -> Unit,
  onMoveUp: () -> Unit,
  onMoveDown: () -> Unit,
  onDelete: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = Color.White,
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
        Text(
          text = "ব্লক #${index + 1}: ${blk.title.ifBlank { "শিরোনামহীন" }}",
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubBlackText,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Switch(
            checked = blk.enabled,
            onCheckedChange = { onChange(blk.copy(enabled = it)) },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF16A34A))
          )
          IconButton(onClick = onMoveUp, enabled = index > 0, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.ArrowUpward, contentDescription = "উপরে", tint = if (index > 0) AdminHubBlackText else Color.Gray, modifier = Modifier.size(18.dp))
          }
          IconButton(onClick = onMoveDown, enabled = index < totalCount - 1, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.ArrowDownward, contentDescription = "নিচে", tint = if (index < totalCount - 1) AdminHubBlackText else Color.Gray, modifier = Modifier.size(18.dp))
          }
          IconButton(onClick = onDelete, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.Delete, contentDescription = "মুছুন", tint = AdminHubPrimaryRed, modifier = Modifier.size(18.dp))
          }
        }
      }

      HorizontalDivider(color = AdminHubCreamNested)

      PageRenameInputRow("ব্লক শিরোনাম", blk.title) { onChange(blk.copy(title = it)) }
      PageRenameInputRow("ব্যাজ / ট্যাগ", blk.badge) { onChange(blk.copy(badge = it)) }

      OutlinedTextField(
        value = blk.body,
        onValueChange = { onChange(blk.copy(body = it)) },
        label = { Text("ব্লক বিবরণ (Content)", fontSize = 11.sp, color = AdminHubBlackText) },
        minLines = 2,
        shape = RoundedCornerShape(10.dp),
        colors = creamOutlinedTextFieldColors(),
        modifier = Modifier.fillMaxWidth()
      )

      Text("কোথায় দেখাবে?", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("overview" to "শুধু ওভারভিউ", "all_tabs" to "সকল ট্যাবে").forEach { (key, lbl) ->
          val sel = blk.placement == key
          OutlinedButton(
            onClick = { onChange(blk.copy(placement = key)) },
            border = BorderStroke(1.2.dp, if (sel) AdminHubPrimaryRed else AdminHubRedBorderSoft),
            colors = ButtonDefaults.outlinedButtonColors(
              containerColor = if (sel) AdminHubPrimaryRed else AdminHubCreamNested,
              contentColor = if (sel) Color.White else AdminHubBlackText
            ),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
          ) {
            Text(lbl, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
          }
        }
      }

      PageRenameInputRow("বাটন লেখা (খালি রাখলে বাটন নেই)", blk.buttonText) { onChange(blk.copy(buttonText = it)) }

      Text("বাটন অ্যাকশন:", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        PROFILE_ACTION_CHOICES.forEach { (actKey, actLbl) ->
          val sel = blk.buttonAction == actKey
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = if (sel) AdminHubPrimaryRed else AdminHubCreamNested,
            border = BorderStroke(1.dp, AdminHubRedBorder),
            onClick = { onChange(blk.copy(buttonAction = actKey)) },
            modifier = Modifier.heightIn(min = 40.dp)
          ) {
            Text(
              text = actLbl,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = if (sel) Color.White else AdminHubBlackText,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
          }
        }
      }

      if (blk.buttonAction == "url") {
        PageRenameInputRow("কাস্টম লিংক (URL)", blk.buttonUrl) { onChange(blk.copy(buttonUrl = it)) }
      }

      PageColorHexPickerRow("ব্লক BG", blk.bgColor, "blk_bg_${blk.id}") { onChange(blk.copy(bgColor = it)) }
      PageColorHexPickerRow("ব্লক বর্ডার", blk.borderColor, "blk_brd_${blk.id}") { onChange(blk.copy(borderColor = it)) }
      PageColorHexPickerRow("শিরোনাম কালার", blk.titleColor, "blk_ttl_${blk.id}") { onChange(blk.copy(titleColor = it)) }
      PageColorHexPickerRow("টেক্সট কালার", blk.textColor, "blk_txt_${blk.id}") { onChange(blk.copy(textColor = it)) }
      PageColorHexPickerRow("বাটন BG", blk.buttonBg, "blk_bbg_${blk.id}") { onChange(blk.copy(buttonBg = it)) }
      PageColorHexPickerRow("বাটন টেক্সট", blk.buttonTextColor, "blk_btx_${blk.id}") { onChange(blk.copy(buttonTextColor = it)) }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CustomButtonEditorCard(
  index: Int,
  totalCount: Int,
  btn: ProfileCustomButton,
  onChange: (ProfileCustomButton) -> Unit,
  onDelete: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = Color.White,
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
        Text(
          text = "বাটন #${index + 1}: ${btn.icon} ${btn.label}",
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Black,
          color = AdminHubBlackText,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Switch(
            checked = btn.enabled,
            onCheckedChange = { onChange(btn.copy(enabled = it)) },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF16A34A))
          )
          IconButton(onClick = onDelete, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.Delete, contentDescription = "মুছুন", tint = AdminHubPrimaryRed, modifier = Modifier.size(18.dp))
          }
        }
      }

      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
          value = btn.icon,
          onValueChange = { onChange(btn.copy(icon = it)) },
          label = { Text("আইকন", fontSize = 11.sp, color = AdminHubBlackText) },
          singleLine = true,
          shape = RoundedCornerShape(10.dp),
          colors = creamOutlinedTextFieldColors(),
          modifier = Modifier.width(88.dp)
        )
        OutlinedTextField(
          value = btn.label,
          onValueChange = { onChange(btn.copy(label = it)) },
          label = { Text("বাটন নাম", fontSize = 11.sp, color = AdminHubBlackText) },
          singleLine = true,
          shape = RoundedCornerShape(10.dp),
          colors = creamOutlinedTextFieldColors(),
          modifier = Modifier.weight(1f)
        )
      }

      Text("ক্লিক অ্যাকশন:", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AdminHubBlackText)
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        PROFILE_ACTION_CHOICES.filter { it.first != "none" }.forEach { (actKey, actLbl) ->
          val sel = btn.actionType == actKey
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = if (sel) AdminHubPrimaryRed else AdminHubCreamNested,
            border = BorderStroke(1.dp, AdminHubRedBorder),
            onClick = { onChange(btn.copy(actionType = actKey)) },
            modifier = Modifier.heightIn(min = 40.dp)
          ) {
            Text(
              text = actLbl,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = if (sel) Color.White else AdminHubBlackText,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
          }
        }
      }

      if (btn.actionType == "url") {
        PageRenameInputRow("কাস্টম লিংক (URL)", btn.url) { onChange(btn.copy(url = it)) }
      }

      PageColorHexPickerRow("বাটন BG", btn.bgColor, "pbtn_bg_${btn.id}") { onChange(btn.copy(bgColor = it)) }
      PageColorHexPickerRow("বাটন টেক্সট", btn.textColor, "pbtn_txt_${btn.id}") { onChange(btn.copy(textColor = it)) }
      PageColorHexPickerRow("বাটন বর্ডার", btn.borderColor, "pbtn_brd_${btn.id}") { onChange(btn.copy(borderColor = it)) }
    }
  }
}
