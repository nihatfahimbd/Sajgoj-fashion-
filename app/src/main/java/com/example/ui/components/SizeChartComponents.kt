package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.ProductSizeChart
import com.example.data.model.SizeChartCategoryTab
import com.example.data.model.SizeChartLibraryConfig
import com.example.data.model.SizeChartTemplatePreset
import com.example.util.ProductMediaHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class SizeChartThemePalette(
  val id: String,
  val label: String,
  val primary: Color,
  val primaryDark: Color,
  val gold: Color,
  val goldLight: Color,
  val bgStart: Color,
  val bgEnd: Color,
  val cardInner: Color,
  val rowLight: Color,
  val rowAlt: Color,
  val bannerStart: Color,
  val bannerEnd: Color,
  val ink: Color
)

object SizeChartDefaults {
  val themes: List<SizeChartThemePalette> = listOf(
    SizeChartThemePalette(
      id = "forest_gold",
      label = "সবুজ ও সোনালী",
      primary = Color(0xFF11422C),
      primaryDark = Color(0xFF0A2B1C),
      gold = Color(0xFFC59B43),
      goldLight = Color(0xFFE6C97A),
      bgStart = Color(0xFFFCF8EF),
      bgEnd = Color(0xFFF2E6CE),
      cardInner = Color(0xFFFCF8EC),
      rowLight = Color(0xFFFCF9F2),
      rowAlt = Color(0xFFF3E4C6),
      bannerStart = Color(0xFFF9F0DB),
      bannerEnd = Color(0xFFEEDCB6),
      ink = Color(0xFF231A10)
    ),
    SizeChartThemePalette(
      id = "maroon_gold",
      label = "মেরুন ও সোনালী",
      primary = Color(0xFF6D1325),
      primaryDark = Color(0xFF4B0A17),
      gold = Color(0xFFC89B3C),
      goldLight = Color(0xFFECCD7E),
      bgStart = Color(0xFFFDF7F5),
      bgEnd = Color(0xFFF5E4DE),
      cardInner = Color(0xFFFDF8F6),
      rowLight = Color(0xFFFEFAF9),
      rowAlt = Color(0xFFF6E3DD),
      bannerStart = Color(0xFFFAEDE8),
      bannerEnd = Color(0xFFF1D8CF),
      ink = Color(0xFF2B1217)
    ),
    SizeChartThemePalette(
      id = "navy_gold",
      label = "নেভি ব্লু ও সোনালী",
      primary = Color(0xFF122B4A),
      primaryDark = Color(0xFF0B1B30),
      gold = Color(0xFFC59B43),
      goldLight = Color(0xFFE5C878),
      bgStart = Color(0xFFF7F9FC),
      bgEnd = Color(0xFFE6ECF5),
      cardInner = Color(0xFFF9FBFE),
      rowLight = Color(0xFFFAFCFF),
      rowAlt = Color(0xFFE8EFF9),
      bannerStart = Color(0xFFEEF3FA),
      bannerEnd = Color(0xFFDCE6F4),
      ink = Color(0xFF132033)
    ),
    SizeChartThemePalette(
      id = "plum_gold",
      label = "প্লাম ও সোনালী",
      primary = Color(0xFF581C56),
      primaryDark = Color(0xFF3B103A),
      gold = Color(0xFFD4AF37),
      goldLight = Color(0xFFEED57B),
      bgStart = Color(0xFFFCF7FC),
      bgEnd = Color(0xFFF3E4F2),
      cardInner = Color(0xFFFDF9FD),
      rowLight = Color(0xFFFEFAFE),
      rowAlt = Color(0xFFF4E4F2),
      bannerStart = Color(0xFFF8ECF7),
      bannerEnd = Color(0xFFEDD8EB),
      ink = Color(0xFF2A1229)
    ),
    SizeChartThemePalette(
      id = "charcoal_gold",
      label = "চারকোল ও সোনালী",
      primary = Color(0xFF1F2937),
      primaryDark = Color(0xFF111827),
      gold = Color(0xFFD4AF37),
      goldLight = Color(0xFFF0D77B),
      bgStart = Color(0xFFFAF9F6),
      bgEnd = Color(0xFFECE9E2),
      cardInner = Color(0xFFFCFBF9),
      rowLight = Color(0xFFFDFCF9),
      rowAlt = Color(0xFFEFECE3),
      bannerStart = Color(0xFFF5F2EA),
      bannerEnd = Color(0xFFE6E1D3),
      ink = Color(0xFF18181B)
    )
  )

  fun themeFor(id: String): SizeChartThemePalette =
    themes.find { it.id == id } ?: themes.first()

  val builtInCategories: List<SizeChartCategoryTab> = listOf(
    SizeChartCategoryTab("mens", "Mens"),
    SizeChartCategoryTab("ladies", "Ladies"),
    SizeChartCategoryTab("kids_boy", "Kids Boy"),
    SizeChartCategoryTab("kids_girls", "Kids Girls")
  )

  val builtInTemplates: Map<String, List<SizeChartTemplatePreset>> = mapOf(
    "mens" to listOf(
      SizeChartTemplatePreset(
        id = "mens_ready",
        categoryKey = "mens",
        label = "Ready Template",
        title = "মেন্স সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "forest_gold",
        columns = listOf("সাইজ", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("S", "38", "16.5", "27", "24.5"),
          listOf("M", "40", "17", "28", "25"),
          listOf("L", "42", "17.5", "29", "25.5"),
          listOf("XL", "44", "18", "30", "26"),
          listOf("XXL", "46", "18.5", "31", "26.5")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "mens_shirt",
        categoryKey = "mens",
        label = "Shirt",
        title = "মেন্স শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "forest_gold",
        columns = listOf("সাইজ", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("S", "38", "16.5", "27", "24.5"),
          listOf("M", "40", "17", "28", "25"),
          listOf("L", "42", "17.5", "29", "25.5"),
          listOf("XL", "44", "18", "30", "26"),
          listOf("XXL", "46", "18.5", "31", "26.5")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "mens_pant",
        categoryKey = "mens",
        label = "Pant",
        title = "মেন্স প্যান্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "navy_gold",
        columns = listOf("সাইজ", "কোমর (ওয়েস্ট)", "হিপ", "থাই (উরু)", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("28", "28", "35", "21", "38"),
          listOf("30", "30", "37", "22", "39"),
          listOf("32", "32", "39", "23", "40"),
          listOf("34", "34", "41", "24", "40.5"),
          listOf("36", "36", "43", "25", "41"),
          listOf("38", "38", "45", "26", "41.5")
        ),
        note = "কোমর – নাভির নিচে যেখানে প্যান্ট পরা হয়, হিপ – সবচেয়ে প্রশস্ত অংশ, থাই – উরুর উপরের অংশ, লেংথ – কোমর থেকে নিচের গোড়ালি পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "mens_tshirt",
        categoryKey = "mens",
        label = "T-Shirt",
        title = "মেন্স টি-শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "charcoal_gold",
        columns = listOf("সাইজ", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("S", "36", "16", "26", "7.5"),
          listOf("M", "38", "17", "27", "8"),
          listOf("L", "40", "17.5", "28", "8.5"),
          listOf("XL", "42", "18", "29", "9"),
          listOf("XXL", "44", "19", "30", "9.5")
        ),
        note = "চেস্ট – বগলের ১ ইঞ্চি নিচ থেকে বুক বরাবর, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – ঘাড়ের পাশ থেকে নিচের বর্ডার পর্যন্ত, স্লিভ – কাঁধের সেলাই থেকে হাতার প্রান্ত"
      )
    ),
    "ladies" to listOf(
      SizeChartTemplatePreset(
        id = "ladies_ready",
        categoryKey = "ladies",
        label = "Ready Template",
        title = "লেডিস সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "maroon_gold",
        columns = listOf("সাইজ", "চেস্ট (বুক)", "কোমর (ওয়েস্ট)", "হিপ", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("S", "36", "30", "38", "38"),
          listOf("M", "38", "32", "40", "39"),
          listOf("L", "40", "34", "42", "40"),
          listOf("XL", "42", "36", "44", "41"),
          listOf("XXL", "44", "38", "46", "42")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, কোমর – পেটের সরু অংশ, হিপ – কোমরের ৭-৮ ইঞ্চি নিচে, লেংথ – কাঁধ থেকে নিচের প্রান্ত পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "ladies_bangle",
        categoryKey = "ladies",
        label = "চুড়ি",
        title = "লেডিস চুড়ি সাইজ চার্ট",
        tableTitle = "চুড়ির মাপ (ইঞ্চি ও মি.মি.)",
        themeColor = "maroon_gold",
        columns = listOf("সাইজ", "ভেতরের ব্যাস (ইঞ্চি)", "ভেতরের ব্যাস (মি.মি.)", "হাতের গড়ন"),
        rows = listOf(
          listOf("২.২ (2-2)", "2.125\"", "54 মি.মি.", "ছোট হাত (S)"),
          listOf("২.৪ (2-4)", "2.250\"", "57.2 মি.মি.", "স্ট্যান্ডার্ড (M)"),
          listOf("২.৬ (2-6)", "2.375\"", "60.3 মি.মি.", "মাঝারি-বড় (L)"),
          listOf("২.৮ (2-8)", "2.500\"", "63.5 মি.মি.", "বড় হাত (XL)"),
          listOf("২.১০ (2-10)", "2.625\"", "66.7 মি.মি.", "এক্সট্রা লার্জ")
        ),
        note = "হাত মুষ্টি করে বৃদ্ধাঙ্গুল ভেতরে রেখে সবচেয়ে চওড়া অংশ ফিতা দিয়ে মাপুন অথবা পুরনো চুড়ির ভেতরের ব্যাস স্কেলে মিলিয়ে নিন"
      ),
      SizeChartTemplatePreset(
        id = "ladies_inner",
        categoryKey = "ladies",
        label = "Inner",
        title = "লেডিস ইনার সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "plum_gold",
        columns = listOf("সাইজ", "আন্ডারবাস্ট (ইঞ্চি)", "ফুল বাস্ট (ইঞ্চি)", "কাপ সাইজ"),
        rows = listOf(
          listOf("32", "27 - 28\"", "31 - 33\"", "A / B"),
          listOf("34", "29 - 30\"", "33 - 35\"", "B / C"),
          listOf("36", "31 - 32\"", "35 - 37\"", "B / C"),
          listOf("38", "33 - 34\"", "37 - 39\"", "C / D"),
          listOf("40", "35 - 36\"", "39 - 41\"", "C / D")
        ),
        note = "আন্ডারবাস্ট – বুকের ঠিক নিচের মাপ, ফুল বাস্ট – বুকের মাঝের সবচেয়ে উঁচু অংশের মাপ; দুটির পার্থক্য অনুযায়ী কাপ সাইজ নির্ধারিত হয়"
      ),
      SizeChartTemplatePreset(
        id = "ladies_tshirt",
        categoryKey = "ladies",
        label = "T-Shirt",
        title = "লেডিস টি-শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "maroon_gold",
        columns = listOf("সাইজ", "চেস্ট (বুক)", "কোমর", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("S", "34", "30", "24", "6.5"),
          listOf("M", "36", "32", "25", "7"),
          listOf("L", "38", "34", "26", "7.5"),
          listOf("XL", "40", "36", "27", "8"),
          listOf("XXL", "42", "38", "28", "8.5")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, কোমর – পেটের মাঝের মাপ, লেংথ – কাঁধ থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত"
      )
    ),
    "kids_boy" to listOf(
      SizeChartTemplatePreset(
        id = "kids_boy_ready",
        categoryKey = "kids_boy",
        label = "Ready Template",
        title = "কিডস বয় সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "navy_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "24", "10.5", "16", "12.5"),
          listOf("22 (4-5 বছর)", "26", "11.5", "17.5", "14"),
          listOf("24 (6-7 বছর)", "28", "12.5", "19", "15.5"),
          listOf("26 (8-9 বছর)", "30", "13.5", "21", "17"),
          listOf("28 (10-11 বছর)", "32", "14.5", "23", "18.5")
        ),
        note = "বাচ্চার বয়স ও শরীরের গড়ন অনুযায়ী চেস্ট – বুকের চারপাশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচ পর্যন্ত মাপুন"
      ),
      SizeChartTemplatePreset(
        id = "kids_boy_shirt",
        categoryKey = "kids_boy",
        label = "Shirt",
        title = "কিডস বয় শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "forest_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "25", "11", "16.5", "13"),
          listOf("22 (4-5 বছর)", "27", "12", "18", "14.5"),
          listOf("24 (6-7 বছর)", "29", "13", "19.5", "16"),
          listOf("26 (8-9 বছর)", "31", "14", "21.5", "17.5"),
          listOf("28 (10-11 বছর)", "33", "15", "23.5", "19")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "kids_boy_pant",
        categoryKey = "kids_boy",
        label = "Pant",
        title = "কিডস বয় প্যান্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "navy_gold",
        columns = listOf("সাইজ / বয়স", "কোমর (ইঞ্চি)", "হিপ (ইঞ্চি)", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "19 - 20", "24", "20"),
          listOf("22 (4-5 বছর)", "21 - 22", "26", "23"),
          listOf("24 (6-7 বছর)", "23 - 24", "28", "26"),
          listOf("26 (8-9 বছর)", "25 - 26", "30", "29"),
          listOf("28 (10-11 বছর)", "27 - 28", "32", "32")
        ),
        note = "কোমর – ইলাস্টিক বরাবর স্বাভাবিক মাপ, হিপ – সবচেয়ে প্রশস্ত অংশ, লেংথ – কোমর থেকে পায়ের গোড়ালি পর্যন্ত মাপুন"
      ),
      SizeChartTemplatePreset(
        id = "kids_boy_tshirt",
        categoryKey = "kids_boy",
        label = "T-Shirt",
        title = "কিডস বয় টি-শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "charcoal_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "24", "10.5", "15.5"),
          listOf("22 (4-5 বছর)", "26", "11.5", "17"),
          listOf("24 (6-7 বছর)", "28", "12.5", "18.5"),
          listOf("26 (8-9 বছর)", "30", "13.5", "20.5"),
          listOf("28 (10-11 বছর)", "32", "14.5", "22.5")
        ),
        note = "চেস্ট – বুকের চারপাশের মাপ, শোল্ডার – এক কাঁধ থেকে অন্য কাঁধ, লেংথ – ঘাড়ের পাশ থেকে নিচের প্রান্ত পর্যন্ত"
      )
    ),
    "kids_girls" to listOf(
      SizeChartTemplatePreset(
        id = "kids_girls_ready",
        categoryKey = "kids_girls",
        label = "Ready Template",
        title = "কিডস গার্লস সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "plum_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "কোমর", "লেংথ (দৈর্ঘ্য)", "স্লিভ"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "23", "21", "19", "12"),
          listOf("22 (4-5 বছর)", "25", "22", "22", "13.5"),
          listOf("24 (6-7 বছর)", "27", "23.5", "25", "15"),
          listOf("26 (8-9 বছর)", "29", "25", "28", "16.5"),
          listOf("28 (10-11 বছর)", "31", "26.5", "31", "18")
        ),
        note = "চেস্ট – বুকের প্রশস্ত অংশ, কোমর – পেটের সরু অংশ, লেংথ – কাঁধ থেকে নিচের প্রান্ত পর্যন্ত ফিতা দিয়ে মাপুন"
      ),
      SizeChartTemplatePreset(
        id = "kids_girls_shirt",
        categoryKey = "kids_girls",
        label = "Shirt",
        title = "কিডস গার্লস শার্ট / টপস চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "maroon_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "24", "10.5", "16", "12"),
          listOf("22 (4-5 বছর)", "26", "11.5", "17.5", "13.5"),
          listOf("24 (6-7 বছর)", "28", "12.5", "19", "15"),
          listOf("26 (8-9 বছর)", "30", "13.5", "21", "16.5"),
          listOf("28 (10-11 বছর)", "32", "14.5", "23", "18")
        ),
        note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত"
      ),
      SizeChartTemplatePreset(
        id = "kids_girls_pant",
        categoryKey = "kids_girls",
        label = "Pant",
        title = "কিডস গার্লস প্যান্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "plum_gold",
        columns = listOf("সাইজ / বয়স", "কোমর (ইঞ্চি)", "হিপ (ইঞ্চি)", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "19", "24", "20"),
          listOf("22 (4-5 বছর)", "20.5", "26", "23"),
          listOf("24 (6-7 বছর)", "22", "28", "26"),
          listOf("26 (8-9 বছর)", "23.5", "30", "29"),
          listOf("28 (10-11 বছর)", "25", "32", "32")
        ),
        note = "কোমর – ইলাস্টিক বরাবর মাপ, হিপ – সবচেয়ে প্রশস্ত অংশ, লেংথ – কোমর থেকে পায়ের গোড়ালি পর্যন্ত মাপুন"
      ),
      SizeChartTemplatePreset(
        id = "kids_girls_tshirt",
        categoryKey = "kids_girls",
        label = "T-Shirt",
        title = "কিডস গার্লস টি-শার্ট সাইজ চার্ট",
        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
        themeColor = "maroon_gold",
        columns = listOf("সাইজ / বয়স", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)"),
        rows = listOf(
          listOf("20 (2-3 বছর)", "23.5", "10.5", "15.5"),
          listOf("22 (4-5 বছর)", "25.5", "11.5", "17"),
          listOf("24 (6-7 বছর)", "27.5", "12.5", "18.5"),
          listOf("26 (8-9 বছর)", "29.5", "13.5", "20"),
          listOf("28 (10-11 বছর)", "31.5", "14.5", "22")
        ),
        note = "চেস্ট – বুকের চারপাশের মাপ, শোল্ডার – এক কাঁধ থেকে অন্য কাঁধ, লেংথ – ঘাড়ের পাশ থেকে নিচের প্রান্ত পর্যন্ত"
      )
    )
  )

  fun templatesForCategory(
    categoryId: String,
    allCategories: List<SizeChartCategoryTab>,
    library: SizeChartLibraryConfig
  ): List<SizeChartTemplatePreset> {
    val builtIn = builtInTemplates[categoryId].orEmpty()
    val saved = library.customTemplates.filter { it.categoryKey == categoryId }
    if (builtIn.isNotEmpty()) return builtIn + saved
    val catLabel = allCategories.find { it.id == categoryId }?.label ?: categoryId
    val autoReady = SizeChartTemplatePreset(
      id = "${categoryId}_ready",
      categoryKey = categoryId,
      label = "Ready Template",
      title = "$catLabel সাইজ চার্ট",
      tableTitle = "সাইজ চার্ট (ইঞ্চি)",
      themeColor = "forest_gold",
      columns = listOf("সাইজ", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
      rows = listOf(
        listOf("S", "38", "16.5", "27", "24.5"),
        listOf("M", "40", "17", "28", "25"),
        listOf("L", "42", "17.5", "29", "25.5"),
        listOf("XL", "44", "18", "30", "26")
      ),
      note = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত"
    )
    return listOf(autoReady) + saved
  }
}

@Composable
private fun MeasuringTapeIcon(color: Color, modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val strokeW = (w * 0.075f).coerceAtLeast(1.8f)

    // Top oval loop
    drawOval(
      color = color,
      topLeft = Offset(w * 0.14f, h * 0.12f),
      size = Size(w * 0.44f, h * 0.30f),
      style = Stroke(width = strokeW)
    )
    // Inner swirl line
    drawOval(
      color = color,
      topLeft = Offset(w * 0.25f, h * 0.20f),
      size = Size(w * 0.22f, h * 0.14f),
      style = Stroke(width = strokeW * 0.85f)
    )
    // Lower unrolled strip
    drawRoundRect(
      color = color,
      topLeft = Offset(w * 0.14f, h * 0.27f),
      size = Size(w * 0.72f, h * 0.56f),
      cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
      style = Stroke(width = strokeW)
    )
    // Tick marks along bottom edge
    val tickTop = h * 0.65f
    val tickBot = h * 0.82f
    listOf(0.28f, 0.42f, 0.56f, 0.70f).forEach { rx ->
      drawLine(
        color = color,
        start = Offset(w * rx, tickTop),
        end = Offset(w * rx, tickBot),
        strokeWidth = strokeW * 0.85f
      )
    }
  }
}

@Composable
fun SizeChartVisualCard(
  sizeChart: ProductSizeChart,
  fallbackProductImage: String = "",
  editable: Boolean = false,
  onPickShowcaseImage: (() -> Unit)? = null,
  onClearShowcaseImage: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val theme = remember(sizeChart.themeColor) { SizeChartDefaults.themeFor(sizeChart.themeColor) }
  val showcaseImage = sizeChart.imageUrl.ifBlank { fallbackProductImage }
  val cols = sizeChart.columns.ifEmpty { listOf("সাইজ", "মাপ") }
  val rows = sizeChart.rows

  Box(
    modifier = modifier
      .fillMaxWidth()
      .shadow(3.dp, RoundedCornerShape(16.dp))
      .clip(RoundedCornerShape(16.dp))
      .background(Brush.verticalGradient(listOf(theme.bgStart, theme.bgEnd)))
      .border(1.2.dp, theme.gold.copy(alpha = 0.75f), RoundedCornerShape(16.dp))
  ) {
    // Diagonal Corner Ribbons matching the exact reference design
    Canvas(modifier = Modifier.matchParentSize()) {
      val w = size.width
      val h = size.height
      val spanW = (w * 0.17f).coerceIn(48f, 120f)
      val spanH = (h * 0.18f).coerceIn(46f, 96f)

      // Top-Left Primary Triangle
      val tlMain = Path().apply {
        moveTo(0f, 0f)
        lineTo(spanW, 0f)
        lineTo(0f, spanH)
        close()
      }
      drawPath(tlMain, color = theme.primary)

      // Top-Left Gold Accent Strip
      val tlGold = Path().apply {
        moveTo(spanW, 0f)
        lineTo(spanW + 10f, 0f)
        lineTo(0f, spanH + 10f)
        lineTo(0f, spanH)
        close()
      }
      drawPath(tlGold, color = theme.gold)

      // Top-Left Outer Thin Line
      drawLine(
        color = theme.primaryDark.copy(alpha = 0.75f),
        start = Offset(spanW + 22f, 0f),
        end = Offset(0f, spanH + 22f),
        strokeWidth = 3f
      )

      // Top-Right Primary Triangle
      val trMain = Path().apply {
        moveTo(w, 0f)
        lineTo(w - spanW, 0f)
        lineTo(w, spanH)
        close()
      }
      drawPath(trMain, color = theme.primary)

      // Top-Right Gold Accent Strip
      val trGold = Path().apply {
        moveTo(w - spanW, 0f)
        lineTo(w - spanW - 10f, 0f)
        lineTo(w, spanH + 10f)
        lineTo(w, spanH)
        close()
      }
      drawPath(trGold, color = theme.gold)

      drawLine(
        color = theme.primaryDark.copy(alpha = 0.75f),
        start = Offset(w - spanW - 22f, 0f),
        end = Offset(w, spanH + 22f),
        strokeWidth = 3f
      )
    }

    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Title + Gold Underline
      if (sizeChart.title.isNotBlank()) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.padding(horizontal = 24.dp)
        ) {
          Text(
            text = sizeChart.title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Black,
            color = theme.primaryDark,
            textAlign = TextAlign.Center
          )
          Spacer(modifier = Modifier.height(4.dp))
          Box(
            modifier = Modifier
              .width(120.dp)
              .height(2.5.dp)
              .clip(RoundedCornerShape(50))
              .background(
                Brush.horizontalGradient(
                  listOf(Color.Transparent, theme.gold, theme.goldLight, theme.gold, Color.Transparent)
                )
              )
          )
        }
      }

      if (sizeChart.mode == "upload") {
        if (sizeChart.uploadedChartUrl.isNotBlank()) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.2.dp, theme.gold),
            modifier = Modifier.fillMaxWidth()
          ) {
            AppImage(
              model = sizeChart.uploadedChartUrl,
              contentDescription = sizeChart.title.ifBlank { "সাইজ চার্ট" },
              contentScale = ContentScale.Fit,
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 140.dp, max = 380.dp)
                .padding(6.dp)
            )
          }
        } else {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.White.copy(alpha = 0.85f),
            border = BorderStroke(1.dp, theme.gold),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = "এখনও রেডি সাইজ চার্ট ছবি আপলোড করা হয়নি",
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              color = theme.ink.copy(alpha = 0.7f),
              textAlign = TextAlign.Center,
              modifier = Modifier.padding(vertical = 28.dp, horizontal = 14.dp)
            )
          }
        }
      } else {
        // 2-Column Body: Left = Product Photo Slot | Right = Double-Bordered Size Table
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val isCompact = maxWidth < 310.dp

          val showcaseSlot: @Composable (Modifier) -> Unit = { slotMod ->
            Column(
              modifier = slotMod,
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .aspectRatio(0.82f)
                  .clip(RoundedCornerShape(12.dp))
                  .background(Color.White.copy(alpha = 0.55f))
                  .border(1.dp, theme.gold.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
              ) {
                if (showcaseImage.isNotBlank()) {
                  AppImage(
                    model = showcaseImage,
                    contentDescription = sizeChart.title.ifBlank { "Product photo in size chart" },
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                      .fillMaxSize()
                      .padding(4.dp)
                  )
                } else {
                  Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                    modifier = Modifier.padding(8.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Default.AddPhotoAlternate,
                      contentDescription = null,
                      tint = theme.primary.copy(alpha = 0.65f),
                      modifier = Modifier.size(26.dp)
                    )
                    Text(
                      text = "প্রোডাক্ট ছবি",
                      fontSize = 10.sp,
                      fontWeight = FontWeight.Bold,
                      color = theme.ink.copy(alpha = 0.65f),
                      textAlign = TextAlign.Center
                    )
                  }
                }
              }

              if (editable && onPickShowcaseImage != null) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = theme.primary,
                    modifier = Modifier
                      .weight(1f)
                      .heightIn(min = 34.dp)
                      .clip(RoundedCornerShape(50))
                      .clickable { onPickShowcaseImage() }
                      .testTag("size_chart_showcase_upload_btn")
                  ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)) {
                      Text(
                        text = if (sizeChart.imageUrl.isNotBlank()) "📷 পরিবর্তন" else "📷 ছবি আপলোড",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                      )
                    }
                  }
                  if (sizeChart.imageUrl.isNotBlank() && onClearShowcaseImage != null) {
                    Surface(
                      shape = CircleShape,
                      color = Color(0xFFDC2626),
                      modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .clickable { onClearShowcaseImage() }
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = Icons.Default.Close,
                          contentDescription = "ছবি মুছুন",
                          tint = Color.White,
                          modifier = Modifier.size(14.dp)
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          val tableFrame: @Composable (Modifier) -> Unit = { frameMod ->
            // Outer dark frame + inner 1dp frame (exact double-border aesthetic)
            Box(
              modifier = frameMod
                .clip(RoundedCornerShape(14.dp))
                .background(theme.cardInner)
                .border(1.5.dp, theme.primaryDark, RoundedCornerShape(14.dp))
                .padding(3.dp)
            ) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .clip(RoundedCornerShape(11.dp))
                  .border(1.dp, theme.primaryDark.copy(alpha = 0.8f), RoundedCornerShape(11.dp))
                  .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                // Header: Measuring Tape Icon + Table Title
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  MeasuringTapeIcon(
                    color = theme.primaryDark,
                    modifier = Modifier.size(20.dp)
                  )
                  Text(
                    text = sizeChart.tableTitle.ifBlank { "সাইজ চার্ট (ইঞ্চি)" },
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Black,
                    color = theme.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }

                // Rounded Table
                Column(
                  modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(9.dp))
                    .border(1.dp, theme.gold, RoundedCornerShape(9.dp))
                ) {
                  // Header Row
                  Row(
                    modifier = Modifier
                      .fillMaxWidth()
                      .height(IntrinsicSize.Min)
                      .background(theme.primaryDark)
                  ) {
                    cols.forEachIndexed { colIdx, colLabel ->
                      if (colIdx > 0) {
                        Box(
                          modifier = Modifier
                            .width(0.8.dp)
                            .fillMaxHeight()
                            .background(theme.goldLight.copy(alpha = 0.35f))
                        )
                      }
                      Box(
                        modifier = Modifier
                          .weight(1f)
                          .padding(horizontal = 3.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center
                      ) {
                        Text(
                          text = colLabel,
                          fontSize = if (cols.size >= 5) 9.sp else 10.sp,
                          fontWeight = FontWeight.Bold,
                          color = Color.White,
                          textAlign = TextAlign.Center,
                          lineHeight = 11.sp
                        )
                      }
                    }
                  }

                  // Data Rows
                  rows.forEachIndexed { rowIdx, rowCells ->
                    Box(
                      modifier = Modifier
                        .fillMaxWidth()
                        .height(0.8.dp)
                        .background(theme.gold.copy(alpha = 0.6f))
                    )
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .background(if (rowIdx % 2 == 1) theme.rowAlt else theme.rowLight)
                    ) {
                      cols.indices.forEach { colIdx ->
                        if (colIdx > 0) {
                          Box(
                            modifier = Modifier
                              .width(0.8.dp)
                              .fillMaxHeight()
                              .background(theme.gold.copy(alpha = 0.55f))
                          )
                        }
                        val cellText = rowCells.getOrNull(colIdx).orEmpty().ifBlank { "-" }
                        Box(
                          modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 3.dp, vertical = 6.dp),
                          contentAlignment = Alignment.Center
                        ) {
                          Text(
                            text = cellText,
                            fontSize = if (cols.size >= 5) 9.5.sp else 10.5.sp,
                            fontWeight = if (colIdx == 0) FontWeight.ExtraBold else FontWeight.SemiBold,
                            color = theme.ink,
                            textAlign = TextAlign.Center,
                            lineHeight = 12.sp
                          )
                        }
                      }
                    }
                  }
                }
              }
            }
          }

          if (isCompact) {
            Column(
              modifier = Modifier.fillMaxWidth(),
              verticalArrangement = Arrangement.spacedBy(8.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              showcaseSlot(Modifier.width(120.dp))
              tableFrame(Modifier.fillMaxWidth())
            }
          } else {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              showcaseSlot(Modifier.weight(0.32f))
              tableFrame(Modifier.weight(0.68f))
            }
          }
        }
      }

      // Bottom Measurement Note Pill Banner
      if (sizeChart.note.isNotBlank()) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Brush.horizontalGradient(listOf(theme.bannerStart, theme.bannerEnd)))
            .border(1.dp, theme.primaryDark.copy(alpha = 0.7f), RoundedCornerShape(10.dp))
            .padding(horizontal = 10.dp, vertical = 7.dp)
        ) {
          Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text(
              text = "★",
              fontSize = 13.sp,
              color = theme.gold,
              fontWeight = FontWeight.Black
            )
            Text(
              text = "মাপ নেওয়ার পদ্ধতি: ${sizeChart.note}",
              fontSize = 10.5.sp,
              fontWeight = FontWeight.SemiBold,
              color = theme.ink,
              lineHeight = 15.sp
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SizeChartBuilderDialog(
  initialSizeChart: ProductSizeChart,
  fallbackProductImage: String,
  library: SizeChartLibraryConfig,
  onSaveLibrary: ((SizeChartLibraryConfig, String) -> Unit)? = null,
  onDismiss: () -> Unit,
  onDone: (ProductSizeChart) -> Unit
) {
  BackHandler { onDismiss() }

  val context = LocalContext.current
  val scope = rememberCoroutineScope()

  var sc by remember(initialSizeChart) { mutableStateOf(initialSizeChart) }
  var activeTab by remember {
    mutableStateOf(
      if (initialSizeChart.mode == "upload") "upload_file"
      else initialSizeChart.categoryKey.ifBlank { "mens" }
    )
  }
  var dropdownExpanded by remember { mutableStateOf(false) }
  var newCatLabel by remember { mutableStateOf("") }
  var newTplCategory by remember { mutableStateOf("mens") }
  var newTplName by remember { mutableStateOf("") }
  var isPickingShowcase by remember { mutableStateOf(false) }
  var isPickingReadyChart by remember { mutableStateOf(false) }
  var statusMsg by remember { mutableStateOf<String?>(null) }

  val allCategories = remember(library.customTabs) {
    SizeChartDefaults.builtInCategories + library.customTabs
  }

  val showcasePicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia()
  ) { uri ->
    if (uri != null) {
      isPickingShowcase = true
      scope.launch {
        val path = withContext(Dispatchers.IO) {
          ProductMediaHelper.copyPickedImageToInternalStorage(context, uri)
        }
        isPickingShowcase = false
        if (!path.isNullOrBlank()) {
          sc = sc.copy(mode = "template", imageUrl = path)
          statusMsg = "প্রোডাক্ট ছবি সাইজ চার্টে যুক্ত হয়েছে!"
        }
      }
    }
  }

  val readyChartPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia()
  ) { uri ->
    if (uri != null) {
      isPickingReadyChart = true
      scope.launch {
        val path = withContext(Dispatchers.IO) {
          ProductMediaHelper.copyPickedImageToInternalStorage(context, uri)
        }
        isPickingReadyChart = false
        if (!path.isNullOrBlank()) {
          sc = sc.copy(mode = "upload", uploadedChartUrl = path)
          statusMsg = "রেডি সাইজ চার্ট ছবি আপলোড হয়েছে!"
        }
      }
    }
  }

  fun applyTemplate(tpl: SizeChartTemplatePreset, catId: String) {
    val cols = tpl.columns.ifEmpty { listOf("সাইজ", "মাপ") }
    val cleanRows = tpl.rows.map { r ->
      val padded = r.toMutableList()
      while (padded.size < cols.size) padded.add("")
      padded.take(cols.size)
    }.ifEmpty { listOf(List(cols.size) { "" }) }

    sc = sc.copy(
      mode = "template",
      categoryKey = catId,
      templateId = tpl.id,
      title = tpl.title.ifBlank { tpl.label },
      tableTitle = tpl.tableTitle.ifBlank { "সাইজ চার্ট (ইঞ্চি)" },
      themeColor = tpl.themeColor.ifBlank { "forest_gold" },
      columns = cols,
      rows = cleanRows,
      note = tpl.note
    )
    statusMsg = null
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(22.dp),
      color = Color(0xFFF8FAFC),
      shadowElevation = 18.dp,
      modifier = Modifier
        .fillMaxWidth(0.96f)
        .widthIn(max = 640.dp)
        .heightIn(max = 840.dp)
        .testTag("size_chart_builder_dialog")
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        // Top Header Bar
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 8.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(48.dp)
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
              tint = Color(0xFF1E293B)
            )
          }
          Text(
            text = "Add Size Chart",
            fontSize = 17.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF1E293B),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
          )
          Button(
            onClick = { onDone(sc) },
            colors = ButtonDefaults.buttonColors(
              containerColor = Color(0xFF11422C),
              contentColor = Color.White
            ),
            shape = RoundedCornerShape(50),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
            modifier = Modifier
              .heightIn(min = 40.dp)
              .testTag("size_chart_done_button")
          ) {
            Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(15.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("সম্পন্ন", fontSize = 12.sp, fontWeight = FontWeight.Bold)
          }
        }

        HorizontalDivider(color = Color(0xFFE2E8F0))

        Column(
          modifier = Modifier
            .weight(1f, fill = false)
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          // 1. IMPORTANT CHECKBOX / TICK MARK VISIBILITY CARD
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            border = BorderStroke(
              width = 1.6.dp,
              color = if (sc.enabled) Color(0xFF11422C) else Color(0xFFD4A574)
            ),
            modifier = Modifier
              .fillMaxWidth()
              .clickable { sc = sc.copy(enabled = !sc.enabled) }
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Checkbox(
                checked = sc.enabled,
                onCheckedChange = { sc = sc.copy(enabled = it) },
                colors = CheckboxDefaults.colors(
                  checkedColor = Color(0xFF11422C),
                  uncheckedColor = Color(0xFF94A3B8)
                ),
                modifier = Modifier.testTag("size_chart_enabled_checkbox")
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "প্রোডাক্ট পেজে সাইজ চার্ট Show করুন (Tick Mark)",
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = Color(0xFF0F172A)
                )
                Text(
                  text = if (sc.enabled) {
                    "টিক দেওয়া আছে — ক্রেতা প্রোডাক্ট পেজে এই সাইজ চার্ট দেখতে পাবেন।"
                  } else {
                    "টিক দেওয়া নেই — প্রোডাক্ট পেজে কোনো সাইজ চার্ট দেখাবে না।"
                  },
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Medium,
                  color = if (sc.enabled) Color(0xFF15803D) else Color(0xFF64748B)
                )
              }
            }
          }

          if (!statusMsg.isNullOrBlank()) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color(0xFFECFDF5),
              border = BorderStroke(1.dp, Color(0xFFA7F3D0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Text(
                text = "✓ $statusMsg",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF065F46),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
              )
            }
          }

          // 2. TOP TABS: Mens | Ladies | Kids Boy | Kids Girls | [Custom] | Upload File | Add New
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(6.dp),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              allCategories.forEach { cat ->
                val selected = activeTab == cat.id
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = if (selected) Color(0xFF11422C) else Color(0xFFF1F5F9),
                  modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable {
                      activeTab = cat.id
                      val catTemplates = SizeChartDefaults.templatesForCategory(cat.id, allCategories, library)
                      val matchingCurrent = catTemplates.find { it.id == sc.templateId && sc.categoryKey == cat.id }
                      val target = matchingCurrent ?: catTemplates.firstOrNull()
                      if (target != null) {
                        applyTemplate(target, cat.id)
                      } else {
                        sc = sc.copy(mode = "template", categoryKey = cat.id)
                      }
                    }
                    .testTag("size_chart_tab_${cat.id}")
                ) {
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                  ) {
                    Text(
                      text = cat.label,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = if (selected) Color.White else Color(0xFF334155),
                      maxLines = 1
                    )
                  }
                }
              }

              val uploadSelected = activeTab == "upload_file"
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (uploadSelected) Color(0xFF7A1C2B) else Color(0xFFFFF1F2),
                border = BorderStroke(1.dp, if (uploadSelected) Color(0xFF7A1C2B) else Color(0xFFFECDD3)),
                modifier = Modifier
                  .heightIn(min = 48.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .clickable {
                    activeTab = "upload_file"
                    sc = sc.copy(mode = "upload")
                  }
                  .testTag("size_chart_tab_upload")
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.UploadFile,
                    contentDescription = null,
                    tint = if (uploadSelected) Color.White else Color(0xFF9F1239),
                    modifier = Modifier.size(16.dp)
                  )
                  Text(
                    text = "Upload File",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (uploadSelected) Color.White else Color(0xFF9F1239),
                    maxLines = 1
                  )
                }
              }

              val addNewSelected = activeTab == "add_new"
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (addNewSelected) Color(0xFFF97316) else Color(0xFFFFF7ED),
                border = BorderStroke(1.dp, if (addNewSelected) Color(0xFFF97316) else Color(0xFFFED7AA)),
                modifier = Modifier
                  .heightIn(min = 48.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .clickable { activeTab = "add_new" }
                  .testTag("size_chart_tab_add_new")
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = if (addNewSelected) Color.White else Color(0xFFEA580C),
                    modifier = Modifier.size(16.dp)
                  )
                  Text(
                    text = "Add New",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (addNewSelected) Color.White else Color(0xFFEA580C),
                    maxLines = 1
                  )
                }
              }
            }
          }

          // 3. TAB CONTENT
          val activeCategory = allCategories.find { it.id == activeTab }

          if (activeCategory != null) {
            val catTemplates = SizeChartDefaults.templatesForCategory(activeCategory.id, allCategories, library)
            val currentTemplateLabel = catTemplates.find { it.id == sc.templateId }?.label
              ?: catTemplates.firstOrNull()?.label
              ?: "Ready Template"

            // Dropdown Selector under Active Category Tab
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Text(
                  text = "${activeCategory.label} চার্ট ধরন নির্বাচন করুন (Dropdown):",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF1E293B)
                )
                Box(modifier = Modifier.fillMaxWidth()) {
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                    modifier = Modifier
                      .fillMaxWidth()
                      .heightIn(min = 48.dp)
                      .clip(RoundedCornerShape(10.dp))
                      .clickable { dropdownExpanded = true }
                      .testTag("size_chart_template_dropdown")
                  ) {
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                      horizontalArrangement = Arrangement.SpaceBetween,
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      Text(
                        text = currentTemplateLabel,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                      )
                      Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "টেমপ্লেট নির্বাচন করুন",
                        tint = Color(0xFF475569)
                      )
                    }
                  }

                  DropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                  ) {
                    catTemplates.forEach { tpl ->
                      DropdownMenuItem(
                        text = {
                          Text(
                            text = tpl.label,
                            fontWeight = if (tpl.id == sc.templateId) FontWeight.Bold else FontWeight.Medium
                          )
                        },
                        onClick = {
                          dropdownExpanded = false
                          applyTemplate(tpl, activeCategory.id)
                        }
                      )
                    }
                    HorizontalDivider()
                    DropdownMenuItem(
                      text = {
                        Text(
                          text = "+ Add New চার্ট",
                          fontWeight = FontWeight.ExtraBold,
                          color = Color(0xFFEA580C)
                        )
                      },
                      onClick = {
                        dropdownExpanded = false
                        newTplCategory = activeCategory.id
                        activeTab = "add_new"
                      }
                    )
                  }
                }

                // Theme Color Selector
                Text(
                  text = "কার্ডের কালার থিম:",
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF475569)
                )
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                  horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                  SizeChartDefaults.themes.forEach { th ->
                    val chosen = sc.themeColor == th.id
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = if (chosen) th.primary else Color(0xFFF8FAFC),
                      border = BorderStroke(1.5.dp, if (chosen) th.gold else Color(0xFFCBD5E1)),
                      modifier = Modifier
                        .heightIn(min = 40.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable { sc = sc.copy(themeColor = th.id) }
                    ) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                      ) {
                        Box(
                          modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(th.gold)
                        )
                        Text(
                          text = th.label,
                          fontSize = 11.sp,
                          fontWeight = FontWeight.Bold,
                          color = if (chosen) Color.White else Color(0xFF334155),
                          maxLines = 1
                        )
                      }
                    }
                  }
                }
              }
            }

            // Live Card Preview matching exact screenshot design
            SizeChartVisualCard(
              sizeChart = sc.copy(mode = "template"),
              fallbackProductImage = fallbackProductImage,
              editable = true,
              onPickShowcaseImage = {
                if (!isPickingShowcase) {
                  showcasePicker.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                  )
                }
              },
              onClearShowcaseImage = {
                sc = sc.copy(imageUrl = "")
              }
            )

            // Full Content Editor (Title, Table Title, Columns, Rows, Note)
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                Text(
                  text = "✏️ সাইজ চার্টের সকল লেখা ও মাপ এডিট করুন",
                  fontSize = 13.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = Color(0xFF0F172A)
                )

                OutlinedTextField(
                  value = sc.title,
                  onValueChange = { sc = sc.copy(title = it) },
                  label = { Text("চার্ট টাইটেল (যেমন: মেন্স শার্ট সাইজ চার্ট)") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                  value = sc.tableTitle,
                  onValueChange = { sc = sc.copy(tableTitle = it) },
                  label = { Text("টেবিল হেডিং (যেমন: সাইজ চার্ট (ইঞ্চি))") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                // Columns Editor
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    text = "কলাম শিরোনাম (${sc.columns.size}টি):",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF334155)
                  )
                  Text(
                    text = "+ কলাম যোগ",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF11422C),
                    modifier = Modifier
                      .clip(RoundedCornerShape(8.dp))
                      .clickable {
                        val nextCols = sc.columns + "নতুন কলাম"
                        val nextRows = sc.rows.map { it + "" }
                        sc = sc.copy(columns = nextCols, rows = nextRows)
                      }
                      .padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                  sc.columns.forEachIndexed { colIdx, colVal ->
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      OutlinedTextField(
                        value = colVal,
                        onValueChange = { v ->
                          val nextCols = sc.columns.toMutableList().apply { set(colIdx, v) }
                          sc = sc.copy(columns = nextCols)
                        },
                        label = { Text("কলাম ${colIdx + 1}", fontSize = 11.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                      )
                      if (sc.columns.size > 1) {
                        IconButton(
                          onClick = {
                            val nextCols = sc.columns.filterIndexed { i, _ -> i != colIdx }
                            val nextRows = sc.rows.map { r -> r.filterIndexed { i, _ -> i != colIdx } }
                            sc = sc.copy(columns = nextCols, rows = nextRows)
                          },
                          modifier = Modifier.size(48.dp)
                        ) {
                          Icon(Icons.Default.Delete, contentDescription = "কলাম মুছুন", tint = Color(0xFFDC2626))
                        }
                      }
                    }
                  }
                }

                // Rows Editor
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    text = "সাইজের মাপ ও সারি (${sc.rows.size}টি):",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF334155)
                  )
                  Text(
                    text = "+ নতুন সারি (Row)",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFEA580C),
                    modifier = Modifier
                      .clip(RoundedCornerShape(8.dp))
                      .clickable {
                        val emptyRow = List(sc.columns.size.coerceAtLeast(1)) { "" }
                        sc = sc.copy(rows = sc.rows + listOf(emptyRow))
                      }
                      .padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                  sc.rows.forEachIndexed { rIdx, rowCells ->
                    Surface(
                      shape = RoundedCornerShape(10.dp),
                      color = Color(0xFFF8FAFC),
                      border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                      modifier = Modifier.fillMaxWidth()
                    ) {
                      Column(
                        modifier = Modifier.padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                      ) {
                        Row(
                          modifier = Modifier.fillMaxWidth(),
                          horizontalArrangement = Arrangement.SpaceBetween,
                          verticalAlignment = Alignment.CenterVertically
                        ) {
                          Text(
                            text = "সারি #${rIdx + 1}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF475569)
                          )
                          if (sc.rows.size > 1) {
                            Text(
                              text = "মুছুন",
                              fontSize = 11.sp,
                              fontWeight = FontWeight.Bold,
                              color = Color(0xFFDC2626),
                              modifier = Modifier
                                .clickable {
                                  sc = sc.copy(rows = sc.rows.filterIndexed { i, _ -> i != rIdx })
                                }
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                          }
                        }
                        FlowRow(
                          horizontalArrangement = Arrangement.spacedBy(6.dp),
                          verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                          sc.columns.forEachIndexed { cIdx, cTitle ->
                            val cellVal = rowCells.getOrNull(cIdx).orEmpty()
                            Column(modifier = Modifier.widthIn(min = 84.dp, max = 140.dp)) {
                              Text(
                                text = cTitle.ifBlank { "কলাম ${cIdx + 1}" },
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF64748B),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                              )
                              BasicTextField(
                                value = cellVal,
                                onValueChange = { nextVal ->
                                  val updatedRows = sc.rows.mapIndexed { ri, rList ->
                                    if (ri != rIdx) rList
                                    else {
                                      val padded = rList.toMutableList()
                                      while (padded.size < sc.columns.size) padded.add("")
                                      padded[cIdx] = nextVal
                                      padded
                                    }
                                  }
                                  sc = sc.copy(rows = updatedRows)
                                },
                                singleLine = true,
                                textStyle = TextStyle(
                                  fontSize = 12.5.sp,
                                  fontWeight = FontWeight.Bold,
                                  color = Color(0xFF0F172A)
                                ),
                                cursorBrush = SolidColor(Color(0xFF11422C)),
                                modifier = Modifier
                                  .fillMaxWidth()
                                  .clip(RoundedCornerShape(8.dp))
                                  .background(Color.White)
                                  .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(8.dp))
                                  .padding(horizontal = 8.dp, vertical = 7.dp),
                                decorationBox = { inner ->
                                  if (cellVal.isEmpty()) {
                                    Text("লিখুন", fontSize = 11.sp, color = Color(0xFF94A3B8))
                                  }
                                  inner()
                                }
                              )
                            }
                          }
                        }
                      }
                    }
                  }
                }

                OutlinedTextField(
                  value = sc.note,
                  onValueChange = { sc = sc.copy(note = it) },
                  label = { Text("মাপ নেওয়ার পদ্ধতি (নিচের নোট)") },
                  minLines = 2,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                if (onSaveLibrary != null) {
                  OutlinedButton(
                    onClick = {
                      val tplLabel = sc.title.trim().ifBlank { "Custom চার্ট" }
                      val newTpl = SizeChartTemplatePreset(
                        id = "custom_tpl_${System.currentTimeMillis()}",
                        categoryKey = activeCategory.id,
                        label = tplLabel,
                        title = sc.title.ifBlank { tplLabel },
                        tableTitle = sc.tableTitle.ifBlank { "সাইজ চার্ট (ইঞ্চি)" },
                        themeColor = sc.themeColor,
                        columns = sc.columns,
                        rows = sc.rows,
                        note = sc.note
                      )
                      val nextLib = library.copy(customTemplates = library.customTemplates + newTpl)
                      onSaveLibrary(nextLib, "\"$tplLabel\" টেমপ্লেট হিসেবে সেভ হয়েছে!")
                      sc = sc.copy(templateId = newTpl.id)
                      statusMsg = "\"$tplLabel\" ${activeCategory.label} Dropdown-এ যুক্ত হয়েছে!"
                    },
                    border = BorderStroke(1.2.dp, Color(0xFF11422C)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                      .fillMaxWidth()
                      .heightIn(min = 48.dp)
                  ) {
                    Icon(Icons.Default.Save, contentDescription = null, tint = Color(0xFF11422C), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = "এই চার্টটি ${activeCategory.label} টেমপ্লেট হিসেবে সেভ করুন",
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color(0xFF11422C)
                    )
                  }
                }
              }
            }
          } else if (activeTab == "upload_file") {
            // UPLOAD FILE TAB
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                Text(
                  text = "📤 রেডি সাইজ চার্ট ছবি আপলোড করুন",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = Color(0xFF0F172A)
                )
                Text(
                  text = "আপনার ডিভাইসে থাকা তৈরি করা সাইজ চার্টের ছবি সরাসরি আপলোড করুন অথবা ছবির লিংক দিন।",
                  fontSize = 11.5.sp,
                  color = Color(0xFF64748B)
                )

                Button(
                  onClick = {
                    if (!isPickingReadyChart) {
                      readyChartPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                      )
                    }
                  },
                  enabled = !isPickingReadyChart,
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7A1C2B), contentColor = Color.White),
                  shape = RoundedCornerShape(12.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("size_chart_upload_file_button")
                ) {
                  if (isPickingReadyChart) {
                    CircularProgressIndicator(strokeWidth = 2.dp, color = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                  } else {
                    Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                  }
                  Text("গ্যালারি থেকে সাইজ চার্ট ছবি বেছে নিন", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }

                OutlinedTextField(
                  value = sc.uploadedChartUrl,
                  onValueChange = { sc = sc.copy(mode = "upload", uploadedChartUrl = it) },
                  label = { Text("অথবা সাইজ চার্ট ছবির URL (ঐচ্ছিক)") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                  value = sc.title,
                  onValueChange = { sc = sc.copy(title = it) },
                  label = { Text("উপরের টাইটেল (ঐচ্ছিক)") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                if (sc.uploadedChartUrl.isNotBlank()) {
                  OutlinedButton(
                    onClick = { sc = sc.copy(uploadedChartUrl = "") },
                    border = BorderStroke(1.dp, Color(0xFFDC2626)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.heightIn(min = 44.dp)
                  ) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("আপলোড করা ছবি সরান", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFDC2626))
                  }
                }
              }
            }

            SizeChartVisualCard(
              sizeChart = sc.copy(mode = "upload"),
              fallbackProductImage = fallbackProductImage
            )
          } else {
            // ADD NEW TAB (Future Categories + Future Templates)
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                Text(
                  text = "➕ নতুন Category Tab যুক্ত করুন",
                  fontSize = 13.5.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = Color(0xFF0F172A)
                )
                OutlinedTextField(
                  value = newCatLabel,
                  onValueChange = { newCatLabel = it },
                  label = { Text("নতুন ক্যাটাগরির নাম (যেমন: Baby Wear, Punjabi, Shoes)") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )
                Button(
                  onClick = {
                    val label = newCatLabel.trim()
                    if (label.isNotBlank()) {
                      val slug = label.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_').ifBlank { "cat" }
                      val newId = "cat_${slug}_${System.currentTimeMillis() % 10000}"
                      val newTab = SizeChartCategoryTab(id = newId, label = label)
                      val nextLib = library.copy(customTabs = library.customTabs + newTab)
                      onSaveLibrary?.invoke(nextLib, "নতুন ট্যাব \"$label\" যুক্ত হয়েছে!")
                      newCatLabel = ""
                      activeTab = newId
                      val freshTemplates = SizeChartDefaults.templatesForCategory(newId, allCategories + newTab, nextLib)
                      freshTemplates.firstOrNull()?.let { applyTemplate(it, newId) }
                      statusMsg = "নতুন ট্যাব \"$label\" তৈরি হয়েছে!"
                    }
                  },
                  enabled = newCatLabel.trim().isNotBlank(),
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEA580C), contentColor = Color.White),
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                ) {
                  Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("নতুন Category Tab তৈরি করুন", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                }
              }
            }

            Surface(
              shape = RoundedCornerShape(14.dp),
              color = Color.White,
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                Text(
                  text = "📋 নতুন Size Chart তৈরি করে Dropdown-এ যুক্ত করুন",
                  fontSize = 13.5.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = Color(0xFF0F172A)
                )
                Text(
                  text = "কোন Category Tab-এ যোগ করবেন:",
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF475569)
                )
                FlowRow(
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                  verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  allCategories.forEach { cat ->
                    val chosen = newTplCategory == cat.id
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = if (chosen) Color(0xFF11422C) else Color(0xFFF1F5F9),
                      modifier = Modifier
                        .heightIn(min = 38.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable { newTplCategory = cat.id }
                    ) {
                      Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                        Text(
                          text = cat.label,
                          fontSize = 11.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = if (chosen) Color.White else Color(0xFF334155)
                        )
                      }
                    }
                  }
                }

                OutlinedTextField(
                  value = newTplName,
                  onValueChange = { newTplName = it },
                  label = { Text("নতুন চার্টের নাম (যেমন: পাঞ্জাবি, থ্রি-পিস, ফতুয়া)") },
                  singleLine = true,
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier.fillMaxWidth()
                )

                Button(
                  onClick = {
                    val tplName = newTplName.trim()
                    if (tplName.isNotBlank()) {
                      val catLabel = allCategories.find { it.id == newTplCategory }?.label ?: ""
                      val created = SizeChartTemplatePreset(
                        id = "custom_tpl_${System.currentTimeMillis()}",
                        categoryKey = newTplCategory,
                        label = tplName,
                        title = if (catLabel.isNotBlank()) "$catLabel $tplName সাইজ চার্ট" else "$tplName সাইজ চার্ট",
                        tableTitle = "সাইজ চার্ট (ইঞ্চি)",
                        themeColor = sc.themeColor.ifBlank { "forest_gold" },
                        columns = sc.columns.ifEmpty { listOf("সাইজ", "চেস্ট (বুক)", "লেংথ (দৈর্ঘ্য)") },
                        rows = sc.rows.ifEmpty { listOf(listOf("M", "40", "28"), listOf("L", "42", "29")) },
                        note = sc.note
                      )
                      val nextLib = library.copy(customTemplates = library.customTemplates + created)
                      onSaveLibrary?.invoke(nextLib, "\"$tplName\" চার্ট যুক্ত হয়েছে!")
                      newTplName = ""
                      applyTemplate(created, newTplCategory)
                      activeTab = newTplCategory
                      statusMsg = "\"$tplName\" চার্ট তৈরি হয়েছে — এখন মাপ এডিট করুন!"
                    }
                  },
                  enabled = newTplName.trim().isNotBlank(),
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF11422C), contentColor = Color.White),
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                ) {
                  Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("নতুন Size Chart তৈরি ও এডিট করুন", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }
  }
}
