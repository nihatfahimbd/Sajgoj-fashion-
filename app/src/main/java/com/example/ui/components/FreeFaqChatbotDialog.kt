package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.ComboPack
import com.example.data.model.Coupon
import com.example.data.model.Order
import com.example.data.model.Product
import com.example.data.model.ProductDiscountHelper
import com.example.data.model.ProductQuestion
import com.example.data.model.StoreConfig
import com.example.data.model.SupportChatFeedState
import com.example.data.model.SupportChatMessage
import com.example.data.model.SupportChatThread
import com.example.firebase.AuthUserSummary
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BorderGold
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DarkEspresso
import com.example.ui.theme.NavyBlue
import com.example.ui.theme.NavyBlueCardEnd
import com.example.ui.theme.RoyalMaroon
import com.example.ui.theme.SlateTextSecondary
import java.net.URLEncoder
import java.util.UUID

data class FaqQuickTopic(
  val label: String,
  val query: String
)

data class FaqChatMessage(
  val id: String = UUID.randomUUID().toString(),
  val isFromUser: Boolean,
  val text: String,
  val coupons: List<Coupon> = emptyList(),
  val matchedOrders: List<Order> = emptyList(),
  val matchedProducts: List<Product> = emptyList(),
  val showSupportActions: Boolean = false,
  val showMapAction: Boolean = false,
  val handoffQuery: String = "",
  val followUps: List<String> = emptyList()
)

object FaqBotEngine {

  val quickTopics = listOf(
    FaqQuickTopic("🛍️ কীভাবে অর্ডার করব?", "কীভাবে অর্ডার করব?"),
    FaqQuickTopic("🚚 ডেলিভারি চার্জ", "ডেলিভারি চার্জ ও সময় কত?"),
    FaqQuickTopic("🔄 রিটার্ন ও রিফান্ড", "রিটার্ন ও রিফান্ড পলিসি কী?"),
    FaqQuickTopic("📦 অর্ডার ট্র্যাকিং", "আমার অর্ডার ট্র্যাক করতে চাই"),
    FaqQuickTopic("💳 পেমেন্ট ও COD", "পেমেন্ট মাধ্যম ও ক্যাশ অন ডেলিভারি"),
    FaqQuickTopic("🎁 কুপন ও কম্বো", "কুপন কোড, কম্বো ও বিশেষ অফার কী আছে?"),
    FaqQuickTopic("📏 সাইজ ও কোয়ালিটি", "সাইজ গাইড ও পণ্যের কোয়ালিটি কেমন?"),
    FaqQuickTopic("📞 যোগাযোগ ও ঠিকানা", "শোরুম ঠিকানা ও যোগাযোগ নম্বর")
  )

  private val banglishProductSynonyms = mapOf(
    "shari" to listOf("শাড়ি", "শাড়ি", "কাতান", "জামদানি", "সিল্ক"),
    "sharee" to listOf("শাড়ি", "শাড়ি", "কাতান", "জামদানি", "সিল্ক"),
    "saree" to listOf("শাড়ি", "শাড়ি", "কাতান", "জামদানি", "সিল্ক"),
    "sari" to listOf("শাড়ি", "শাড়ি"),
    "katan" to listOf("কাতান", "শাড়ি"),
    "jamdani" to listOf("জামদানি", "শাড়ি"),
    "silk" to listOf("সিল্ক"),
    "tussar" to listOf("তসর"),
    "jama" to listOf("থ্রি পিস", "কুর্তি", "জামা", "ড্রেস"),
    "kamiz" to listOf("থ্রি পিস", "কামিজ", "কুর্তি"),
    "kameez" to listOf("থ্রি পিস", "কামিজ", "কুর্তি"),
    "kurti" to listOf("কুর্তি", "থ্রি পিস"),
    "threepiece" to listOf("থ্রি পিস"),
    "3piece" to listOf("থ্রি পিস"),
    "dress" to listOf("ড্রেস", "থ্রি পিস", "গাউন"),
    "gown" to listOf("গাউন", "ড্রেস"),
    "churi" to listOf("চুড়ি", "চুরি", "বালা"),
    "choori" to listOf("চুড়ি", "চুরি", "বালা"),
    "bala" to listOf("বালা", "চুড়ি"),
    "bangle" to listOf("চুড়ি", "বালা", "ব্রেসলেট"),
    "bangles" to listOf("চুড়ি", "বালা"),
    "bracelet" to listOf("ব্রেসলেট", "চুড়ি"),
    "jhumka" to listOf("ঝুমকা", "কানের দুল", "দুল"),
    "dul" to listOf("কানের দুল", "দুল", "ঝুমকা"),
    "kaner" to listOf("কানের দুল"),
    "earring" to listOf("কানের দুল", "দুল", "ঝুমকা"),
    "earrings" to listOf("কানের দুল", "দুল", "ঝুমকা"),
    "angti" to listOf("আংটি", "রিং"),
    "ring" to listOf("আংটি", "রিং"),
    "har" to listOf("হার", "নেকলেস", "চোকার"),
    "haar" to listOf("হার", "নেকলেস", "চোকার"),
    "necklace" to listOf("নেকলেস", "হার", "চোকার"),
    "choker" to listOf("চোকার", "নেকলেস"),
    "locket" to listOf("লকেট", "পেন্ডেন্ট"),
    "jewelry" to listOf("জুয়েলারি", "গয়না"),
    "jewellery" to listOf("জুয়েলারি", "গয়না"),
    "goyna" to listOf("গয়না", "জুয়েলারি"),
    "goina" to listOf("গয়না", "জুয়েলারি"),
    "hijab" to listOf("হিজাব", "ওড়না"),
    "orna" to listOf("ওড়না", "দোপাট্টা", "হিজাব"),
    "dupatta" to listOf("ওড়না", "দোপাট্টা"),
    "borka" to listOf("বোরকা", "হিজাব"),
    "bag" to listOf("ব্যাগ", "পার্স"),
    "purse" to listOf("পার্স", "ব্যাগ"),
    "handbag" to listOf("হ্যান্ডব্যাগ", "ব্যাগ"),
    "makeup" to listOf("মেকআপ", "কসমেটিক", "লিপস্টিক"),
    "cosmetic" to listOf("কসমেটিক", "মেকআপ"),
    "cosmetics" to listOf("কসমেটিক", "মেকআপ"),
    "lipstick" to listOf("লিপস্টিক", "মেকআপ"),
    "cream" to listOf("ক্রিম", "স্কিনকেয়ার"),
    "watch" to listOf("ঘড়ি", "ওয়াচ"),
    "ghori" to listOf("ঘড়ি"),
    "kid" to listOf("বাচ্চা", "কিডস", "বেবি"),
    "kids" to listOf("বাচ্চা", "কিডস", "বেবি"),
    "baby" to listOf("বেবি", "বাচ্চা", "কিডস"),
    "bacha" to listOf("বাচ্চা", "কিডস"),
    "baccha" to listOf("বাচ্চা", "কিডস"),
    "frock" to listOf("ফ্রক", "বাচ্চা"),
    "panjabi" to listOf("পাঞ্জাবি"),
    "punjabi" to listOf("পাঞ্জাবি"),
    "shoe" to listOf("জুতা", "স্যান্ডেল"),
    "shoes" to listOf("জুতা", "স্যান্ডেল"),
    "sandal" to listOf("স্যান্ডেল", "জুতা"),
    "juta" to listOf("জুতা"),
    "lal" to listOf("লাল", "red"),
    "kalo" to listOf("কালো", "black"),
    "shada" to listOf("সাদা", "white"),
    "sada" to listOf("সাদা", "white"),
    "nil" to listOf("নীল", "blue"),
    "sobuj" to listOf("সবুজ", "green"),
    "holud" to listOf("হলুদ", "yellow"),
    "golapi" to listOf("গোলাপি", "pink"),
    "beguni" to listOf("বেগুনি", "purple"),
    "komola" to listOf("কমলা", "orange"),
    "sonali" to listOf("গোল্ডেন", "gold", "golden")
  )

  private val stopWords = setOf(
    "ami", "amar", "amader", "apni", "apnar", "apnader", "tumi", "tomar", "ei", "eta", "ota", "shei", "aita", "oita",
    "er", "tar", "ta", "ti", "gulo", "gulor", "koto", "kt", "dam", "daam", "price", "rate", "taka", "tk", "ki", "k",
    "ace", "ache", "ase", "naki", "na", "lagbe", "chai", "cay", "nite", "kinte", "kinbo", "korte", "korbo", "dibo",
    "order", "kivabe", "kemon", "details", "detail", "bistarito", "dekhao", "dekhau", "dekhte", "bolo", "bolen",
    "size", "color", "colour", "stock", "available", "please", "pls", "vai", "bhai", "apu", "bro", "sis", "about",
    "for", "the", "is", "in", "on", "of", "with", "this", "that", "want", "buy", "get", "how", "much", "have", "any",
    "আমি", "আমার", "আমাদের", "আপনি", "আপনার", "আপনাদের", "এই", "এটা", "ওটা", "সেই", "এর", "টার", "টা", "টি", "গুলো",
    "কত", "দাম", "মূল্য", "টাকা", "কি", "কী", "আছে", "নাকি", "না", "লাগবে", "চাই", "নিতে", "কিনতে", "কিনব", "করতে",
    "করব", "দেব", "দিব", "অর্ডার", "কীভাবে", "কেমন", "বিস্তারিত", "দেখান", "দেখুন", "বলুন", "বলেন", "সাইজ", "কালার",
    "রঙ", "স্টক", "সম্পর্কে", "জানতে", "পণ্য", "প্রোডাক্ট", "কালেকশন", "দেওয়া", "যাবে", "হবে", "নেন", "দিন"
  )

  private val policyGuardWords = listOf(
    "রিটার্ন", "রিফান্ড", "ফেরত", "এক্সচেঞ্জ", "বদল", "ভাঙা", "নষ্ট", "ত্রুটি",
    "বাতিল", "ক্যানসেল", "ট্র্যাক", "পার্সেল", "ডেলিভারি", "চার্জ", "কুরিয়ার", "শিপিং",
    "পেমেন্ট", "বিকাশ", "নগদ", "রকেট", "ক্যাশ", "কুপন", "ভাউচার", "ছাড়", "কম্বো",
    "যোগাযোগ", "ঠিকানা", "শোরুম", "ম্যাপ", "হটলাইন", "লগইন", "অ্যাকাউন্ট", "পাসওয়ার্ড",
    "return", "refund", "exchange", "damage", "broken", "cancel", "track", "tracking",
    "parcel", "delivery", "shipping", "courier", "payment", "bkash", "nagad", "rocket",
    "cod", "coupon", "voucher", "discount", "combo", "contact", "address", "showroom",
    "map", "helpline", "whatsapp", "login", "account", "password"
  )

  fun welcomeMessage(config: StoreConfig): FaqChatMessage {
    return FaqChatMessage(
      isFromUser = false,
      text = "আসসালামু আলাইকুম! আমি ${config.storeName}-এর ১০০% ফ্রি স্মার্ট সহায়িকা 🤖\n" +
        "বাংলা বা Banglish-এ যেকোনো প্রশ্ন লিখতে পারেন—যেমন: \"শাড়ির দাম কত?\", \"delivary charge koto\", \"kivabe order korbo\" অথবা আপনার অর্ডার ID (ORD-...)। সরাসরি কথা বলতে উপরের \"💬 লাইভ অ্যাডমিন চ্যাট\" ট্যাবে যান।",
      followUps = listOf("কীভাবে অর্ডার করব?", "ডেলিভারি চার্জ কত?", "কুপন ও কম্বো অফার", "অর্ডার ট্র্যাকিং")
    )
  }

  fun reply(
    rawQuery: String,
    config: StoreConfig,
    orders: List<Order>,
    coupons: List<Coupon>,
    products: List<Product>,
    combos: List<ComboPack> = emptyList(),
    productQuestions: List<ProductQuestion> = emptyList()
  ): FaqChatMessage {
    val q = rawQuery.trim()
    val lower = q.lowercase()

    if (q.isEmpty()) {
      return FaqChatMessage(
        isFromUser = false,
        text = "অনুগ্রহ করে বাংলা বা Banglish-এ আপনার প্রশ্নটি লিখুন অথবা উপরের দ্রুত বাটনগুলো থেকে একটি বিষয় বেছে নিন।"
      )
    }

    val norm = lower
      .replace(Regex("[^\\u0980-\\u09FFa-z0-9\\s#-]"), " ")
      .replace(Regex("\\s+"), " ")
      .trim()
      .replace(Regex("\\b(delivary|deliveri|dilivery|delevary|dilivary)\\b"), "delivery")
      .replace(Regex("\\b(cupon|copon|kupn|kupon)\\b"), "coupon")
      .replace(Regex("\\b(cansel|kancel|cencel|cancle)\\b"), "cancel")
      .replace(Regex("\\b(trak|traking|treck)\\b"), "track")
      .replace(Regex("\\b(pyment|peyment|peiment)\\b"), "payment")
      .replace(Regex("\\b(charj|chrg|crg)\\b"), "charge")
      .replace(Regex("\\b(kivabe|kibhabe|kemne|ki vabe)\\b"), "kivabe")
      .replace(Regex("\\b(ofar|offar|ofr)\\b"), "offer")

    // 1. Direct Order ID / Tracking Code / Phone Lookup (ignore prices/sizes)
    val normalizedDigits = q.replace(Regex("[^0-9]"), "")
    val hasPriceOrSizeUnit = matchesAny(norm, listOf("টাকা", "দাম", "taka", "tk", "size", "সাইজ", "বছর", "yrs", "age"))
    val looksLikeOrderLookup = norm.contains("ord-") ||
      norm.contains("trk") ||
      (normalizedDigits.length >= 6 && !hasPriceOrSizeUnit)

    if (looksLikeOrderLookup) {
      val matched = orders.filter { ord ->
        ord.id.lowercase().contains(lower) ||
          ord.trackingId.lowercase().contains(lower) ||
          (normalizedDigits.length >= 6 && ord.phone.replace(Regex("[^0-9]"), "").contains(normalizedDigits))
      }.take(4)

      if (matched.isNotEmpty()) {
        return FaqChatMessage(
          isFromUser = false,
          text = "আপনার তথ্যের সাথে মিলে যাওয়া ${matched.size}টি অর্ডারের বর্তমান অবস্থান নিচে দেওয়া হলো:",
          matchedOrders = matched,
          showSupportActions = true,
          handoffQuery = "আমার অর্ডার #${matched.first().id} সম্পর্কে জানতে চাই।",
          followUps = listOf("অর্ডার বাতিলের নিয়ম", "রিটার্ন ও রিফান্ড পলিসি")
        )
      }
      return FaqChatMessage(
        isFromUser = false,
        text = "\"$q\" দিয়ে কোনো অর্ডার পাওয়া যায়নি। সঠিক অর্ডার ID (যেমন ORD-1002) অথবা অর্ডার করার মোবাইল নম্বরটি আবার যাচাই করুন কিংবা লাইভ চ্যাটে আমাদের জানান।",
        showSupportActions = true,
        handoffQuery = "হ্যালো, আমি আমার অর্ডার ($q) ট্র্যাক করতে চাই।",
        followUps = listOf("ডেলিভারি সময় কত?", "যোগাযোগ ও ঠিকানা")
      )
    }

    // 2. Bilingual Catalog & Q&A Intelligence (check product intent BEFORE order prompt so "ei sharee order korbo" shows product)
    val isPolicyExplicit = matchesAny(norm, policyGuardWords)
    val rawTokens = norm.split(Regex("\\s+")).filter { it.length >= 2 && !stopWords.contains(it) && !policyGuardWords.contains(it) }
    val expandedTokens = buildSet {
      rawTokens.forEach { tok ->
        add(tok)
        banglishProductSynonyms[tok]?.forEach { syn -> add(syn.lowercase()) }
      }
    }

    val activeProducts = products.filter { !it.isDraft && it.enabledForWeb }
    val answeredQas = productQuestions.filter { it.isVisible && it.answer.isNotBlank() }

    data class ScoredProduct(val product: Product, val score: Int, val qas: List<ProductQuestion>)

    val scoredProducts = if (expandedTokens.isNotEmpty()) {
      activeProducts.map { p ->
        val pName = p.name.lowercase()
        val pCat = p.category.lowercase()
        val pBrand = p.brand.lowercase()
        val pSku = p.sku.lowercase()
        val pDesc = p.description.lowercase()
        val pHigh = p.highlights.joinToString(" ").lowercase()
        val pVars = (p.colors + p.sizes + p.ageGroups).joinToString(" ").lowercase()
        val pQas = answeredQas.filter { it.productId == p.id }
        val qaBlob = pQas.joinToString(" ") { "${it.question} ${it.answer}" }.lowercase()

        var score = 0
        expandedTokens.forEach { t ->
          if (pName.contains(t)) score += 10
          if (pCat.contains(t)) score += 6
          if (pBrand.contains(t) || pSku.contains(t)) score += 5
          if (pVars.contains(t)) score += 4
          if (qaBlob.contains(t)) score += 4
          if (pDesc.contains(t) || pHigh.contains(t)) score += 2
        }
        if (p.stock > 0 && score > 0) score += 1
        ScoredProduct(p, score, pQas)
      }
        .filter { it.score > 0 }
        .sortedByDescending { it.score }
    } else emptyList()

    if (scoredProducts.isNotEmpty() && (!isPolicyExplicit || scoredProducts.first().score >= 10)) {
      val top = scoredProducts.first().product
      val topQa = scoredProducts.first().qas.firstOrNull()
      val discPct = ProductDiscountHelper.effectiveDiscountPercent(top)
      val colorsStr = top.colors.joinToString(", ")
      val sizesStr = top.sizes.joinToString(", ")
      val agesStr = top.ageGroups.joinToString(", ")
      val sizeAgeLine = listOf(sizesStr, agesStr).filter { it.isNotBlank() }.joinToString(" | ")

      val lines = buildList {
        add("🛍️ \"${top.name}\" সম্পর্কে বিস্তারিত তথ্য:")
        add("• দাম: ৳${top.price}${if (discPct > 0 && top.regularPrice > top.price) " (আগের দাম ৳${top.regularPrice} · $discPct% ছাড়!)" else ""}")
        add("• স্টক: ${if (top.stock > 0) "✅ স্টকে ${top.stock}টি আছে" else "❌ বর্তমানে স্টক শেষ"}")
        if (colorsStr.isNotBlank()) add("• 🎨 কালার: $colorsStr")
        if (sizeAgeLine.isNotBlank()) add("• 📏 সাইজ/বয়স: $sizeAgeLine")
        if (top.warrantyType.isNotBlank() && top.warrantyType != "No Warranty") {
          add("• 🛡️ ওয়ারেন্টি: ${top.warrantyType}${if (top.warrantyPeriod.isNotBlank()) " (${top.warrantyPeriod})" else ""}")
        }
        if (topQa != null) {
          add("\n❓ ক্রেতার প্রশ্নোত্তর:\nপ্র: ${topQa.question}\nউ: ${topQa.answer}")
        }
      }.joinToString("\n")

      return FaqChatMessage(
        isFromUser = false,
        text = "$lines\n\nনিচের কার্ডে ট্যাপ করে ছবি, বিস্তারিত ও সরাসরি অর্ডার করুন:",
        matchedProducts = scoredProducts.take(3).map { it.product },
        followUps = listOf("কীভাবে অর্ডার করব?", "ডেলিভারি চার্জ কত?", "কুপন ও কম্বো অফার"),
        showSupportActions = top.stock <= 0,
        handoffQuery = "হ্যালো, আমি \"${top.name}\" পণ্যটি সম্পর্কে বিস্তারিত জানতে চাই।"
      )
    }

    // 3. How to Order / Checkout Guide (BEFORE Order Tracking prompt)
    val isAskingHowToOrder = matchesAny(
      norm,
      listOf(
        "কীভাবে অর্ডার", "কিভাবে অর্ডার", "অর্ডার করব", "অর্ডার দিতে", "অর্ডার করতে", "অর্ডার নিয়ম",
        "কিনতে চাই", "কিনব", "নিতে চাই", "কার্ট", "চেকআউট",
        "how to order", "kivabe order", "order korbo", "order dibo", "order nite", "kinte chai", "kinbo", "checkout", "add to cart", "buy now"
      )
    ) && !matchesAny(norm, listOf("ট্র্যাক", "কোথায়", "অবস্থা", "track", "status", "kothay"))

    if (isAskingHowToOrder) {
      return FaqChatMessage(
        isFromUser = false,
        text = "🛒 ${config.storeName}-এ মাত্র ৪টি সহজ ধাপে অর্ডার করুন:\n\n" +
          "১️⃣ পছন্দের প্রোডাক্টে ট্যাপ করে কালার, সাইজ ও পরিমাণ (QTY) বেছে নিন।\n" +
          "২️⃣ সরাসরি অর্ডার করতে \"Buy Now\" অথবা একাধিক পণ্য নিতে \"Add To Cart\" চাপুন।\n" +
          "৩️⃣ চেকআউট পেজে আপনার নাম, সচল মোবাইল নম্বর ও ডেলিভারি ঠিকানা লিখুন।\n" +
          "৪️⃣ Cash on Delivery (হাতে পেয়ে টাকা) বা bKash/Nagad বেছে \"Confirm Order\" চাপুন—সাথে সাথেই অর্ডার ID পেয়ে যাবেন!",
        followUps = listOf("ডেলিভারি চার্জ কত?", "পেমেন্ট মাধ্যমসমূহ", "কুপন ও কম্বো অফার")
      )
    }

    // 4. Return, Refund & Exchange
    if (matchesAny(norm, listOf("রিটার্ন", "রিফান্ড", "ফেরত", "এক্সচেঞ্জ", "বদল", "পরিবর্তন", "ভাঙা", "নষ্ট", "ত্রুটি", "ভুল পণ্য", "ছেঁড়া", "ফাটা", "return", "refund", "exchange", "ferot", "bodol", "poriborton", "damage", "faulty", "broken", "wrong", "fata", "noshto", "vanga"))) {
      val days = if (config.returnPolicyDays > 0) config.returnPolicyDays else 7
      return FaqChatMessage(
        isFromUser = false,
        text = "🔄 রিটার্ন, এক্সচেঞ্জ ও রিফান্ড নীতিমালা (${days} দিন):\n\n" +
          "• ডেলিভারি পাওয়ার ${days} দিনের মধ্যে ত্রুটিপূর্ণ, ভুল বা ক্ষতিগ্রস্ত পণ্য ১০০% রিটার্ন/রিফান্ড সুবিধা পাবেন।\n" +
          "• পণ্যটি অবশ্যই অব্যবহৃত থাকতে হবে এবং অরিজিনাল ট্যাগ ও প্যাকেজিং অক্ষত থাকতে হবে।\n" +
          "• সাইজ বা কালার পরিবর্তনের (Exchange) ক্ষেত্রে আমাদের ভুল হলে ডেলিভারি চার্জ সম্পূর্ণ ফ্রি।\n" +
          "• রিটার্ন যাচাইয়ের ২-৩ কর্মদিবসের মধ্যে bKash, Nagad বা ব্যাংক অ্যাকাউন্টে রিফান্ড পাঠানো হয়।",
        showSupportActions = true,
        handoffQuery = "হ্যালো, আমার একটি অর্ডারের রিটার্ন/এক্সচেঞ্জ সম্পর্কে সাহায্য প্রয়োজন।",
        followUps = listOf("অর্ডার বাতিলের নিয়ম", "যোগাযোগ ও ঠিকানা")
      )
    }

    // 5. Order Cancellation
    if (matchesAny(norm, listOf("বাতিল", "ক্যানসেল", "অর্ডার অফ", "cancel", "cancellation", "batil"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "✖️ অর্ডার বাতিলের নিয়ম:\n\n" +
          "• পার্সেল কুরিয়ারে হস্তান্তরের (Shipped) আগে যেকোনো সময় আপনার অর্ডারটি বাতিল করা যাবে।\n" +
          "• দ্রুত অর্ডার বাতিল করতে আপনার অর্ডার ID সহ লাইভ চ্যাটে মেসেজ দিন অথবা হটলাইনে (${config.phone}) যোগাযোগ করুন।",
        showSupportActions = true,
        handoffQuery = "হ্যালো, আমি আমার একটি অর্ডার বাতিল (Cancel) করতে চাচ্ছি।"
      )
    }

    // 6. Order Tracking Prompt (targeted phrases only)
    if (matchesAny(norm, listOf("ট্র্যাক", "পার্সেল", "কোথায় আছে", "কবে পাব", "অর্ডার অবস্থা", "অর্ডারের অবস্থা", "আমার অর্ডার", "track", "tracking", "status", "parcel", "kothay", "kobe pabo", "obostha", "amar order", "my order"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "📦 লাইভ অর্ডার ট্র্যাকিং:\n\n" +
          "আপনার অর্ডার ID (যেমন: ORD-1002), কুরিয়ার ট্র্যাকিং কোড অথবা অর্ডারের মোবাইল নম্বরটি নিচে লিখে পাঠান—আমি সাথে সাথে অর্ডারের অবস্থা দেখিয়ে দেব!",
        showSupportActions = true,
        handoffQuery = "হ্যালো সাজগোজ, আমি আমার অর্ডারের বর্তমান অবস্থা জানতে চাই।",
        followUps = listOf("ডেলিভারি সময় কত?", "অর্ডার বাতিলের নিয়ম")
      )
    }

    // 7. Shipping & Delivery Charges
    if (matchesAny(norm, listOf("ডেলিভারি", "চার্জ", "কুরিয়ার", "শিপিং", "চাঁদপুর", "ঢাকা", "কতদিন", "কত দিন", "সময় লাগে", "ফ্রি ডেলিভারি", "delivery", "shipping", "courier", "fee", "charge", "express", "standard", "steadfast", "pathao", "kotodin", "koto din", "chandpur", "dhaka", "home delivery"))) {
      val stdOpt = config.shippingInfo.options.firstOrNull { it.deliveryType.equals("Standard", ignoreCase = true) }
      val expOpt = config.shippingInfo.options.firstOrNull { it.deliveryType.equals("Express", ignoreCase = true) }
      val chandpurStdFee = config.shippingInfo.chandpurStandardFee
      val outsideFee = stdOpt?.fee ?: 120
      val freeAbove = stdOpt?.freeAbove ?: 2000
      val expFee = expOpt?.fee ?: 200
      val expDays = expOpt?.estimatedDays?.ifBlank { "২৪ ঘন্টা / একই দিন" } ?: "২৪ ঘন্টা / একই দিন"
      val stdDays = stdOpt?.estimatedDays?.ifBlank { "২-৪ কার্যদিবস" } ?: "২-৪ কার্যদিবস"

      return FaqChatMessage(
        isFromUser = false,
        text = "🚚 ডেলিভারি চার্জ ও সময়সূচি:\n\n" +
          "• চাঁদপুর জেলা: Standard ৳$chandpurStdFee · Express ৳$expFee ($expDays)\n" +
          "• সারা বাংলাদেশে ৬৪ জেলা (Standard): ৳$outsideFee ($stdDays)\n" +
          (if (freeAbove > 0) "• 🎁 ফ্রি ডেলিভারি: ৳$freeAbove+ টাকার Standard অর্ডারে ডেলিভারি চার্জ সম্পূর্ণ ফ্রি!\n" else "") +
          "• ডেলিভারি ম্যানের সামনে প্যাকেট খুলে পণ্য যাচাই করার সুবিধা রয়েছে।",
        followUps = listOf("পেমেন্ট মাধ্যমসমূহ", "কীভাবে অর্ডার করব?", "রিটার্ন ও রিফান্ড পলিসি")
      )
    }

    // 8. Payment, COD, Wallet & VIP Points
    if (matchesAny(norm, listOf("পেমেন্ট", "বিকাশ", "নগদ", "রকেট", "ক্যাশ", "কার্ড", "অগ্রিম", "ওয়ালেট", "পয়েন্ট", "ভিআইপি", "payment", "pay", "bkash", "nagad", "rocket", "cod", "cash", "hate peye", "advance", "ogrim", "wallet", "vip", "point", "visa", "mastercard"))) {
      val methods = listOfNotNull(
        if (config.codEnabled) "Cash on Delivery (COD - হাতে পেয়ে টাকা)" else null,
        if (config.bkashEnabled) "bKash" else null,
        if (config.nagadEnabled) "Nagad" else null,
        if (config.rocketEnabled) "Rocket" else null,
        if (config.visaEnabled) "Visa / Mastercard" else null
      ).joinToString(", ")

      return FaqChatMessage(
        isFromUser = false,
        text = "💳 পেমেন্ট ও ক্যাশ অন ডেলিভারি (COD) সুবিধা:\n\n" +
          "• আমাদের স্টোরে উপলব্ধ মাধ্যম: ${methods.ifBlank { "Cash on Delivery, bKash, Nagad" }}\n" +
          "• সারা দেশে পণ্য হাতে পেয়ে ও চেক করে সম্পূর্ণ Cash on Delivery-তে মূল্য পরিশোধ করতে পারবেন।\n" +
          "• এছাড়া রেজিস্টার্ড ক্রেতারা প্রোফাইলে সাজগোজ ওয়ালেট ও VIP রিওয়ার্ড পয়েন্ট ব্যবহার করতে পারবেন।",
        followUps = listOf("কীভাবে অর্ডার করব?", "ডেলিভারি চার্জ কত?", "কুপন ও কম্বো অফার")
      )
    }

    // 9. Coupons, Combos, B2G1 & Discounts
    if (matchesAny(norm, listOf("কুপন", "ছাড়", "ডিসকাউন্ট", "ভাউচার", "অফার", "কম্বো", "ফ্রি গিফট", "ভাগ্যচাকা", "স্পিন", "b2g1", "coupon", "discount", "char", "voucher", "promo", "offer", "combo", "spin", "free gift"))) {
      val activeCoupons = coupons.filter { it.isActive }.take(5)
      val activeCombos = combos.filter { it.isActive }.take(3)
      val b2g1Line = if (config.b2g1.enabled) {
        "\n🎁 ${config.b2g1.title}: ${config.b2g1.subtitle}"
      } else ""
      val comboLines = if (activeCombos.isNotEmpty()) {
        "\n\n🎀 জনপ্রিয় কম্বো প্যাক (আলাদা কেনার চেয়ে সাশ্রয়ী):\n" +
          activeCombos.joinToString("\n") { cb ->
            "• ${cb.title} — ৳${cb.comboPrice}${if (cb.savings > 0) " (৳${cb.savings} সাশ্রয়!)" else ""}"
          }
      } else ""

      val text = if (activeCoupons.isNotEmpty()) {
        "🏷️ বর্তমানে সক্রিয় কুপন ও বিশেষ অফারসমূহ (চেকআউটে \"কপি\" করে ব্যবহার করুন):$b2g1Line$comboLines"
      } else {
        "🎁 আমাদের স্টোরের চলমান অফার:$b2g1Line$comboLines\n• ডিসকাউন্ট ভাউচার সেন্টার ও ভাগ্যচাকা (Spin Wheel) থেকে নিয়মিত স্পেশাল ছাড় ও কুপন সংগ্রহ করতে পারবেন!"
      }
      return FaqChatMessage(
        isFromUser = false,
        text = text,
        coupons = activeCoupons,
        followUps = listOf("কীভাবে অর্ডার করব?", "জনপ্রিয় প্রোডাক্ট দেখুন", "ডেলিভারি চার্জ কত?")
      )
    }

    // 10. Size Guide & Quality / Authenticity
    if (matchesAny(norm, listOf("সাইজ", "মাপ", "চার্ট", "ফিট", "কোয়ালিটি", "অরিজিনাল", "আসল", "নকল", "কাপড়", "রঙ উঠবে", "মান কেমন", "size", "chart", "fit", "map", "quality", "original", "authentic", "nokhol", "copy", "kapor", "fabric", "color fade"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "📏 সাইজ গাইড ও পণ্যের কোয়ালিটি নিশ্চয়তা:\n\n" +
          "• প্রতিটি প্রোডাক্ট পেজে কালার/সাইজ বাছাইয়ের ঠিক নিচে \"📏 সাইজ গাইড\" বাটন রয়েছে—সেখান থেকে বুকের মাপ, লম্বা ও বয়স অনুযায়ী সঠিক সাইজ দেখে নিতে পারবেন।\n" +
          "• আমাদের সকল শাড়ি, ড্রেস ও জুয়েলারি কোয়ালিটি চেক করে প্যাক করা হয় এবং ডেলিভারি ম্যানের সামনে দেখে নেওয়ার সুযোগ থাকে।\n" +
          "• নির্দিষ্ট কোনো প্রোডাক্টের সাইজ বা কাপড় নিয়ে সন্দেহ থাকলে \"লাইভ চ্যাট\"-এ মেসেজ দিন।",
        showSupportActions = true,
        handoffQuery = "আসসালামু আলাইকুম, আমি পণ্যের সাইজ ও কোয়ালিটি সম্পর্কে জানতে চাই।",
        followUps = listOf("রিটার্ন ও রিফান্ড পলিসি", "জনপ্রিয় প্রোডাক্ট দেখুন")
      )
    }

    // 11. Account / Login / Profile
    if (matchesAny(norm, listOf("লগইন", "অ্যাকাউন্ট", "একাউন্ট", "সাইন ইন", "পাসওয়ার্ড", "প্রোফাইল", "login", "sign in", "signup", "account", "profile", "password"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "👤 অ্যাকাউন্ট ও প্রোফাইল তথ্য:\n\n" +
          "• আপনি কোনো অ্যাকাউন্ট ছাড়াই সরাসরি অর্ডার করতে পারবেন।\n" +
          "• অর্ডার হিস্ট্রি, সেভড ঠিকানা, ওয়ালেট, VIP পয়েন্ট ও সরাসরি অ্যাডমিন লাইভ চ্যাট ব্যবহার করতে নিচের বারের \"একাউন্ট\" ট্যাবে ১-ক্লিকে Google দিয়ে সাইন ইন করুন।",
        followUps = listOf("কীভাবে অর্ডার করব?", "অর্ডার ট্র্যাকিং")
      )
    }

    // 12. Contact, Showroom Address & Map
    if (matchesAny(norm, listOf("যোগাযোগ", "ঠিকানা", "শোরুম", "দোকান", "ম্যাপ", "নম্বর", "নাম্বার", "ফোন", "হটলাইন", "হোয়াটসঅ্যাপ", "ইমেইল", "কথা বলব", "অ্যাডমিন", "এডমিন", "সাপোর্ট", "contact", "jogajog", "thikana", "address", "location", "map", "phone", "number", "whatsapp", "email", "helpline", "showroom", "dokan", "shop", "admin", "support", "kotha"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "📞 যোগাযোগ ও শোরুম ঠিকানা:\n\n" +
          "• হটলাইন: ${config.phone}\n" +
          "• WhatsApp: ${config.whatsapp}\n" +
          "• ইমেইল: ${config.email}\n" +
          "• শোরুম ঠিকানা: ${config.address}\n\n" +
          "হোয়াটসঅ্যাপ ছাড়াই সরাসরি চ্যাট করতে নিচের \"💬 লাইভ চ্যাট\" বাটনে ট্যাপ করুন।",
        showSupportActions = true,
        showMapAction = config.showGoogleMap,
        handoffQuery = "আসসালামু আলাইকুম, আমি ${config.storeName} সম্পর্কে জানতে চাই।"
      )
    }

    // 13. Greeting & Gratitude
    if (matchesAny(norm, listOf("ধন্যবাদ", "থ্যাংকস", "থ্যাঙ্ক", "ওকে", "ঠিক আছে", "বুঝেছি", "ভালো", "thanks", "thank you", "tnx", "thnx", "ok", "okay", "thik ache", "bujhlam", "valoi"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "আপনাকেও অসংখ্য ধন্যবাদ! 😊 ${config.storeName}-এর সাথে থাকার জন্য কৃতজ্ঞতা। আর কোনো সাহায্য লাগলে যেকোনো সময় জিজ্ঞাসা করুন।",
        followUps = listOf("জনপ্রিয় প্রোডাক্ট দেখুন", "কুপন ও কম্বো অফার")
      )
    }

    if (matchesAny(norm, listOf("হাই", "হ্যালো", "সালাম", "আসসালামু", "নমস্কার", "কেমন আছেন", "hi", "hello", "hlw", "helo", "hey", "salam", "slm", "assalam", "kemon achen", "vai", "apu"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "ওয়ালাইকুম আসসালাম! ${config.storeName}-এ স্বাগতম 😊 আজকে আপনাকে কীভাবে সাহায্য করতে পারি?\n" +
          "আপনি পণ্যের নাম লিখে দাম/সাইজ/স্টক জানতে পারেন, অথবা নিচের যেকোনো টপিক বেছে নিন:",
        followUps = listOf("কীভাবে অর্ডার করব?", "ডেলিভারি চার্জ কত?", "কুপন ও কম্বো অফার", "জনপ্রিয় প্রোডাক্ট দেখুন")
      )
    }

    // 14. Generic Product Browse
    if (matchesAny(norm, listOf("দাম", "প্রাইস", "স্টক", "পণ্য", "প্রোডাক্ট", "কালেকশন", "নতুন", "দেখান", "সব", "price", "stock", "product", "products", "collection", "new arrival", "hot sale", "item", "items"))) {
      return FaqChatMessage(
        isFromUser = false,
        text = "🛍️ নির্দিষ্ট পণ্যের দাম, কালার, সাইজ ও স্টক জানতে পণ্যের নাম লিখুন (যেমন: \"কাতান শাড়ি\", \"churi\", \"kids frock\")।\nআমাদের কিছু জনপ্রিয় কালেকশন:",
        matchedProducts = activeProducts.take(4),
        followUps = listOf("কীভাবে অর্ডার করব?", "কুপন ও কম্বো অফার")
      )
    }

    // 15. Smart Helpful Fallback
    return FaqChatMessage(
      isFromUser = false,
      text = "আমি আপনার বার্তাটি (\"$q\") বুঝতে চেষ্টা করেছি, কিন্তু সরাসরি মিল পাইনি।\n\n" +
        "আপনি চাইলে বাংলা বা Banglish-এ এভাবে লিখতে পারেন:\n" +
        "• পণ্যের নাম: যেমন \"sharee er dam koto\" বা \"চুড়ি আছে?\"\n" +
        "• তথ্য: \"ডেলিভারি চার্জ\", \"কীভাবে অর্ডার করব\", \"রিটার্ন পলিসি\"\n" +
        "• ট্র্যাকিং: অর্ডার ID (ORD-...) বা মোবাইল নম্বর\n\n" +
        "অথবা সরাসরি আমাদের অ্যাডমিনের সাথে কথা বলুন:",
      showSupportActions = true,
      handoffQuery = q,
      followUps = listOf("কীভাবে অর্ডার করব?", "ডেলিভারি চার্জ কত?", "জনপ্রিয় প্রোডাক্ট দেখুন")
    )
  }

  private fun matchesAny(text: String, keywords: List<String>): Boolean {
    return keywords.any { kw -> text.contains(kw) }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FreeFaqChatbotDialog(
  config: StoreConfig,
  orders: List<Order>,
  coupons: List<Coupon>,
  products: List<Product>,
  onProductClick: (Product) -> Unit,
  onOpenStoreMap: () -> Unit,
  onOpenShopping: () -> Unit = {},
  combos: List<ComboPack> = emptyList(),
  productQuestions: List<ProductQuestion> = emptyList(),
  authUser: AuthUserSummary? = null,
  isAuthBusy: Boolean = false,
  supportThreadState: SupportChatFeedState<SupportChatThread?> = SupportChatFeedState.Idle,
  supportMessagesState: SupportChatFeedState<List<SupportChatMessage>> = SupportChatFeedState.Idle,
  customerUnreadSupportCount: Int = 0,
  isSendingSupportChat: Boolean = false,
  onGoogleSignIn: () -> Unit = {},
  onSendSupportMessage: (String, String) -> Unit = { _, _ -> },
  onMarkSupportRead: () -> Unit = {},
  onDismiss: () -> Unit
) {
  val context = LocalContext.current
  val messages = remember {
    mutableStateListOf(FaqBotEngine.welcomeMessage(config))
  }
  var inputText by remember { mutableStateOf("") }
  var activeChatMode by remember { mutableStateOf("faq") }
  val listState = rememberLazyListState()

  LaunchedEffect(messages.size) {
    if (messages.isNotEmpty()) {
      listState.animateScrollToItem(messages.size - 1)
    }
  }

  fun sendQuery(queryText: String) {
    val clean = queryText.trim()
    if (clean.isEmpty()) return
    messages.add(FaqChatMessage(isFromUser = true, text = clean))
    val botReply = FaqBotEngine.reply(
      rawQuery = clean,
      config = config,
      orders = orders,
      coupons = coupons,
      products = products,
      combos = combos,
      productQuestions = productQuestions
    )
    messages.add(botReply)
    inputText = ""
  }

  fun openWhatsAppWithText(customMsg: String) {
    val cleanDigits = config.whatsapp.ifBlank { config.phone }.replace(Regex("[^0-9]"), "")
    val encoded = try {
      URLEncoder.encode(customMsg.ifBlank { "আসসালামু আলাইকুম, আমি ${config.storeName} সম্পর্কে জানতে চাই।" }, "UTF-8")
    } catch (_: Exception) {
      ""
    }
    try {
      val uri = Uri.parse("https://wa.me/$cleanDigits?text=$encoded")
      context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (_: Exception) {
      val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${config.phone}"))
      context.startActivity(dial)
    }
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = Color.White,
      border = BorderStroke(1.dp, BorderGold),
      tonalElevation = 6.dp,
      modifier = Modifier
        .padding(horizontal = 12.dp, vertical = 20.dp)
        .fillMaxWidth()
        .widthIn(max = 560.dp)
        .fillMaxHeight(0.88f)
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        // Header
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .background(
              Brush.horizontalGradient(listOf(NavyBlue, NavyBlueCardEnd))
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.weight(1f)
            ) {
              Box(
                modifier = Modifier
                  .size(40.dp)
                  .clip(CircleShape)
                  .background(Color.White.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.SupportAgent,
                  contentDescription = "সাজগোজ ফ্রি সহায়িকা",
                  tint = AntiqueGold,
                  modifier = Modifier.size(22.dp)
                )
              }
              Column {
                Text(
                  text = "সাজগোজ স্মার্ট সহায়িকা",
                  fontSize = 15.sp,
                  fontWeight = FontWeight.Black,
                  color = Color.White,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = AccentGreen
                  ) {
                    Text(
                      text = "১০০% আজীবন ফ্রি",
                      fontSize = 10.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White,
                      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                  }
                  Text(
                    text = "• তাৎক্ষণিক উত্তর",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.88f)
                  )
                }
              }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
              IconButton(
                onClick = {
                  messages.clear()
                  messages.add(FaqBotEngine.welcomeMessage(config))
                },
                modifier = Modifier
                  .size(48.dp)
                  .testTag("faq_chatbot_reset_btn")
              ) {
                Icon(
                  imageVector = Icons.Default.Refresh,
                  contentDescription = "চ্যাট রিসেট করুন",
                  tint = Color.White
                )
              }
              IconButton(
                onClick = onDismiss,
                modifier = Modifier
                  .size(48.dp)
                  .testTag("faq_chatbot_close_btn")
              ) {
                Icon(
                  imageVector = Icons.Default.Close,
                  contentDescription = "চ্যাটবট বন্ধ করুন",
                  tint = Color.White
                )
              }
            }
          }
        }

        // Mode Switcher: Free FAQ Bot vs Real-Time Admin Live Support Chat
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFEFF3F8))
            .padding(horizontal = 12.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          val isFaq = activeChatMode == "faq"
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (isFaq) NavyBlue else Color.White,
            border = BorderStroke(1.dp, if (isFaq) NavyBlue else BorderGold),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .clip(RoundedCornerShape(14.dp))
              .clickable { activeChatMode = "faq" }
              .testTag("support_mode_faq_tab")
          ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
              Text(
                text = "🤖 স্মার্ট সহায়িকা",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (isFaq) Color.White else NavyBlue,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (!isFaq) RoyalMaroon else Color.White,
            border = BorderStroke(1.dp, if (!isFaq) RoyalMaroon else BorderGold),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .clip(RoundedCornerShape(14.dp))
              .clickable { activeChatMode = "live" }
              .testTag("support_mode_live_tab")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.Center
            ) {
              Text(
                text = "💬 লাইভ অ্যাডমিন চ্যাট",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (!isFaq) Color.White else RoyalMaroon,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              if (customerUnreadSupportCount > 0) {
                Spacer(modifier = Modifier.width(5.dp))
                Surface(
                  shape = CircleShape,
                  color = if (!isFaq) Color.White else RoyalMaroon
                ) {
                  Text(
                    text = customerUnreadSupportCount.toString(),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = if (!isFaq) RoyalMaroon else Color.White,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                  )
                }
              }
            }
          }
        }

        if (activeChatMode == "live") {
          CustomerLiveSupportChatPane(
            authUser = authUser,
            isAuthBusy = isAuthBusy,
            orders = orders,
            threadState = supportThreadState,
            messagesState = supportMessagesState,
            isSending = isSendingSupportChat,
            onGoogleSignIn = onGoogleSignIn,
            onSendMessage = onSendSupportMessage,
            onMarkRead = onMarkSupportRead,
            modifier = Modifier.weight(1f)
          )
        } else {
        // Persistent Direct Call & WhatsApp Bar inside Chatbot
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF3F6FA))
            .padding(horizontal = 12.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Button(
            onClick = {
              val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${config.phone}"))
              context.startActivity(dial)
            },
            colors = ButtonDefaults.buttonColors(containerColor = RoyalMaroon),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .testTag("faq_chatbot_header_call_btn")
          ) {
            Icon(
              imageVector = Icons.Default.Phone,
              contentDescription = "সরাসরি কল করুন",
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "কল করুন",
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }

          Button(
            onClick = { openWhatsAppWithText("") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
              .testTag("faq_chatbot_header_whatsapp_btn")
          ) {
            Icon(
              imageVector = Icons.Default.Chat,
              contentDescription = "WhatsApp-এ যোগাযোগ",
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
              text = "WhatsApp",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }

          Button(
            onClick = {
              onDismiss()
              onOpenShopping()
            },
            colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("faq_chatbot_header_shopping_btn")
          ) {
            Icon(
              imageVector = Icons.Default.ShoppingBag,
              contentDescription = "শপিং",
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "শপিং",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              softWrap = false
            )
          }
        }

        HorizontalDivider(color = BorderGold.copy(alpha = 0.6f))

        // Quick Topic Chips Strip
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(CreamBackground)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 10.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          FaqBotEngine.quickTopics.forEach { topic ->
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = Color.White,
              border = BorderStroke(1.dp, BorderGold),
              modifier = Modifier
                .heightIn(min = 38.dp)
                .clip(RoundedCornerShape(18.dp))
                .clickable { sendQuery(topic.query) }
            ) {
              Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
              ) {
                Text(
                  text = topic.label,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = RoyalMaroon
                )
              }
            }
          }
        }

        HorizontalDivider(color = BorderGold)

        // Messages List
        LazyColumn(
          state = listState,
          modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .background(Color(0xFFFAFBFD)),
          contentPadding = PaddingValues(12.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          items(messages, key = { it.id }) { msg ->
            Column(
              modifier = Modifier.fillMaxWidth(),
              horizontalAlignment = if (msg.isFromUser) Alignment.End else Alignment.Start
            ) {
              Surface(
                shape = RoundedCornerShape(
                  topStart = 18.dp,
                  topEnd = 18.dp,
                  bottomStart = if (msg.isFromUser) 18.dp else 4.dp,
                  bottomEnd = if (msg.isFromUser) 4.dp else 18.dp
                ),
                color = if (msg.isFromUser) RoyalMaroon else CreamSurface,
                border = if (msg.isFromUser) null else BorderStroke(1.dp, BorderGold),
                modifier = Modifier.widthIn(max = 360.dp)
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                  Text(
                    text = msg.text,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    color = if (msg.isFromUser) Color.White else DarkEspresso
                  )

                  // Inline Matched Orders
                  msg.matchedOrders.forEach { ord ->
                    Surface(
                      shape = RoundedCornerShape(12.dp),
                      color = Color.White,
                      border = BorderStroke(1.dp, BorderGold),
                      modifier = Modifier.fillMaxWidth()
                    ) {
                      Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                      ) {
                        Row(
                          modifier = Modifier.fillMaxWidth(),
                          horizontalArrangement = Arrangement.SpaceBetween,
                          verticalAlignment = Alignment.CenterVertically
                        ) {
                          Text(
                            text = "#${ord.id}",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Black,
                            color = RoyalMaroon
                          )
                          Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = AccentGreen.copy(alpha = 0.12f)
                          ) {
                            Text(
                              text = ord.status,
                              fontSize = 11.sp,
                              fontWeight = FontWeight.Bold,
                              color = AccentGreen,
                              modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                          }
                        }
                        Text(
                          text = "ক্রেতা: ${ord.customerName} • মোট: ৳${ord.total}",
                          fontSize = 11.5.sp,
                          color = SlateTextSecondary
                        )
                        if (ord.trackingId.isNotBlank()) {
                          Text(
                            text = "🚚 ট্র্যাকিং কোড: ${ord.trackingId}",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = NavyBlue
                          )
                        }
                      }
                    }
                  }

                  // Inline Active Coupons
                  msg.coupons.forEach { cp ->
                    Surface(
                      shape = RoundedCornerShape(12.dp),
                      color = Color.White,
                      border = BorderStroke(1.dp, BorderGold),
                      modifier = Modifier.fillMaxWidth()
                    ) {
                      Row(
                        modifier = Modifier
                          .fillMaxWidth()
                          .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                      ) {
                        Column(modifier = Modifier.weight(1f)) {
                          Text(
                            text = cp.code,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = RoyalMaroon
                          )
                          val discLabel = if (cp.type == "%") "${cp.value}% ছাড়" else "৳${cp.value} ছাড়"
                          Text(
                            text = "$discLabel • ন্যূনতম ৳${cp.minOrder}",
                            fontSize = 11.sp,
                            color = SlateTextSecondary
                          )
                        }
                        OutlinedButton(
                          onClick = {
                            val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            cb.setPrimaryClip(ClipData.newPlainText("Coupon", cp.code))
                            Toast.makeText(context, "কুপন \"${cp.code}\" কপি হয়েছে!", Toast.LENGTH_SHORT).show()
                          },
                          contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                          modifier = Modifier.heightIn(min = 36.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "কপি করুন",
                            modifier = Modifier.size(14.dp),
                            tint = RoyalMaroon
                          )
                          Spacer(modifier = Modifier.width(4.dp))
                          Text("কপি", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = RoyalMaroon)
                        }
                      }
                    }
                  }

                  // Inline Matched Products
                  msg.matchedProducts.forEach { prod ->
                    Surface(
                      shape = RoundedCornerShape(12.dp),
                      color = Color.White,
                      border = BorderStroke(1.dp, BorderGold),
                      modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                          onDismiss()
                          onProductClick(prod)
                        }
                    ) {
                      Row(
                        modifier = Modifier
                          .fillMaxWidth()
                          .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                      ) {
                        Column(modifier = Modifier.weight(1f)) {
                          Text(
                            text = prod.name,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkEspresso,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                          )
                          val discPct = ProductDiscountHelper.effectiveDiscountPercent(prod)
                          Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                          ) {
                            Text(
                              text = "৳${prod.price}",
                              fontSize = 11.5.sp,
                              fontWeight = FontWeight.SemiBold,
                              color = if (prod.stock > 0) AccentGreen else RoyalMaroon
                            )
                            if (discPct > 0 && prod.regularPrice > prod.price) {
                              Text(
                                text = "৳${prod.regularPrice}",
                                fontSize = 10.5.sp,
                                textDecoration = TextDecoration.LineThrough,
                                color = SlateTextSecondary
                              )
                              Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = Color(0xFFFFE4E6)
                              ) {
                                Text(
                                  text = "-$discPct%",
                                  fontSize = 9.5.sp,
                                  fontWeight = FontWeight.Black,
                                  color = Color(0xFFBE123C),
                                  modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                )
                              }
                            }
                            Text(
                              text = "• ${if (prod.stock > 0) "স্টকে (${prod.stock})" else "স্টক শেষ"}",
                              fontSize = 11.sp,
                              fontWeight = FontWeight.SemiBold,
                              color = if (prod.stock > 0) AccentGreen else RoyalMaroon
                            )
                          }
                        }
                        Text(
                          text = "দেখুন →",
                          fontSize = 11.5.sp,
                          fontWeight = FontWeight.Black,
                          color = NavyBlue
                        )
                      }
                    }
                  }

                  // Follow-up suggestion chips
                  if (msg.followUps.isNotEmpty()) {
                    FlowRow(
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                      verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                      msg.followUps.forEach { suggestion ->
                        Surface(
                          shape = RoundedCornerShape(14.dp),
                          color = Color.White,
                          border = BorderStroke(1.dp, NavyBlue.copy(alpha = 0.28f)),
                          modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { sendQuery(suggestion) }
                        ) {
                          Text(
                            text = suggestion,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = NavyBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                          )
                        }
                      }
                    }
                  }

                  // Support Actions (WhatsApp, Phone, Google Map)
                  if (msg.showSupportActions || msg.showMapAction) {
                    FlowRow(
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                      verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                      if (msg.showSupportActions) {
                        Button(
                          onClick = { activeChatMode = "live" },
                          colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
                          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                          modifier = Modifier.heightIn(min = 40.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Default.Forum,
                            contentDescription = "লাইভ চ্যাট",
                            modifier = Modifier.size(15.dp)
                          )
                          Spacer(modifier = Modifier.width(5.dp))
                          Text("লাইভ চ্যাট", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                        }
                        Button(
                          onClick = { openWhatsAppWithText(msg.handoffQuery) },
                          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
                          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                          modifier = Modifier.heightIn(min = 40.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Default.Chat,
                            contentDescription = "WhatsApp",
                            modifier = Modifier.size(15.dp)
                          )
                          Spacer(modifier = Modifier.width(5.dp))
                          Text("WhatsApp", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                        }
                        Button(
                          onClick = {
                            val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${config.phone}"))
                            context.startActivity(dial)
                          },
                          colors = ButtonDefaults.buttonColors(containerColor = RoyalMaroon),
                          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                          modifier = Modifier.heightIn(min = 40.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "কল করুন",
                            modifier = Modifier.size(15.dp)
                          )
                          Spacer(modifier = Modifier.width(5.dp))
                          Text("কল করুন", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                        }
                      }
                      if (msg.showMapAction) {
                        Button(
                          onClick = {
                            onDismiss()
                            onOpenStoreMap()
                          },
                          colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
                          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                          modifier = Modifier.heightIn(min = 40.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = "ম্যাপ দেখুন",
                            modifier = Modifier.size(15.dp)
                          )
                          Spacer(modifier = Modifier.width(5.dp))
                          Text("ম্যাপ দেখুন", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }

        HorizontalDivider(color = BorderGold)

        // Input Composer
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            placeholder = {
              Text(
                text = "বাংলা বা Banglish-এ প্রশ্ন / অর্ডার ID লিখুন...",
                fontSize = 12.5.sp,
                color = SlateTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            },
            singleLine = true,
            shape = RoundedCornerShape(22.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = NavyBlue,
              unfocusedBorderColor = BorderGold,
              focusedContainerColor = CreamBackground,
              unfocusedContainerColor = CreamBackground
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { sendQuery(inputText) }),
            modifier = Modifier
              .weight(1f)
              .testTag("faq_chatbot_input")
          )

          Surface(
            shape = CircleShape,
            color = if (inputText.isNotBlank()) NavyBlue else NavyBlue.copy(alpha = 0.4f),
            modifier = Modifier
              .size(48.dp)
              .clip(CircleShape)
              .clickable(enabled = inputText.isNotBlank()) { sendQuery(inputText) }
              .testTag("faq_chatbot_send_btn")
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "পাঠান",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
              )
            }
          }
        }
        }
      }
    }
  }
}
