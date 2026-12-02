package com.example.data.model

data class ProductVariation(
  val id: String = "",
  val size: String = "",
  val color: String = "",
  val ageGroup: String = "",
  val price: Int = 0,
  val specialPrice: Int = 0,
  val specialPriceStart: String = "",
  val specialPriceEnd: String = "",
  val stock: Int = 0,
  val enabled: Boolean = true,
  val sku: String = ""
)

data class Product(
  val id: String,
  val name: String,
  val price: Int,
  val stock: Int,
  val category: String,
  val imageUrl: String,
  val sku: String,
  val description: String,
  val rating: Float = 4.8f,
  val reviewsCount: Int = 18,
  val sourceUrl: String = "",
  val colors: List<String> = emptyList(),
  val sizes: List<String> = emptyList(),
  val ageGroups: List<String> = emptyList(),
  val stockUpdatedAt: Long = 0L,
  val lastSyncSource: String = "",
  val isHotSale: Boolean = false,
  val isBestDeal: Boolean = false,
  val isB2G1: Boolean = false,
  val createdAt: Long = 0L,
  val regularPrice: Int = 0,
  val offerPrice: Int = 0,
  val videoEnabled: Boolean = false,
  val videoType: String = "upload", // "upload", "youtube", "facebook_reels"
  val videoUrl: String = "",
  val videoThumbUrl: String = "",
  val additionalImages: List<String> = emptyList(),
  val brand: String = "No Brand",
  val attributes: Map<String, String> = emptyMap(),
  val isAvailable: Boolean = true,
  val isDraft: Boolean = false,
  val specialPriceEnabled: Boolean = false,
  val specialPriceStart: String = "",
  val specialPriceEnd: String = "",
  val shippingWeightKg: String = "",
  val shippingDimensions: String = "",
  val shippingDangerousGoods: String = "None",
  val shippingExpressChandpur: Boolean = true,
  val shippingNote: String = "",
  val warrantyType: String = "No Warranty",
  val warrantyPeriod: String = "",
  val warrantyPolicy: String = "",
  val highlights: List<String> = emptyList(),
  val enabledForWeb: Boolean = true,
  val enabledForPos: Boolean = true,
  val variations: List<ProductVariation> = emptyList(),
  val variantImages: Map<String, String> = emptyMap(),
  val variantOrder: List<String> = listOf("Size", "Color Family"),
  val variantImageType: String = "Color Family",
  val sizeChart: ProductSizeChart = ProductSizeChart()
)

object ProductDiscountHelper {
  const val ATTR_DISCOUNT_MODE = "__discountMode"
  const val ATTR_DISCOUNT_PERCENT = "__discountPercent"

  fun effectiveDiscountPercent(product: Product): Int {
    val explicit = product.attributes[ATTR_DISCOUNT_PERCENT]?.toIntOrNull() ?: 0
    if (explicit in 1..99) return explicit
    if (product.regularPrice > product.price && product.regularPrice > 0) {
      return (((product.regularPrice - product.price) * 100) / product.regularPrice).coerceIn(1, 99)
    }
    return 0
  }

  fun isPercentDiscountMode(product: Product): Boolean {
    return product.attributes[ATTR_DISCOUNT_MODE] == "percent" && effectiveDiscountPercent(product) > 0
  }
}

data class BlockCustomStyle(
  val bgColor: String = "",
  val borderColor: String = "",
  val borderWidthPx: Int = -1,
  val radiusPx: Int = -1,
  val fontFamily: String = "",
  val titleSizePx: Int = 0,
  val textSizePx: Int = 0,
  val titleColor: String = "",
  val textColor: String = "",
  val titleBgColor: String = "",
  val accentColor: String = ""
)

data class HomeSectionConfig(
  val id: String,
  val type: String, // top_banner, voucher_strip, category_slider, new_products, hot_sale, combo_packs, b2g1_offers, best_deals, reels_showcase, all_products, category_products, promo_banner, custom_products
  val title: String,
  val subtitle: String = "",
  val icon: String = "✨",
  val badge: String = "",
  val layout: String = "slider3", // slider3, grid3x2, grid3x3, banner, strip
  val columnsPerRow: Int = 3, // 2, 3, 4 cards per row
  val rowCount: Int = 1, // 1..4 rows/lines
  val displayStyle: String = "slider", // "slider" or "grid"
  val enabled: Boolean = true,
  val isCustom: Boolean = false,
  val categoryName: String = "",
  val productIds: List<String> = emptyList(),
  val imageUrl: String = "",
  val bannerButtonText: String = "অফার দেখুন",
  val bannerLinkCategory: String = "All",
  val maxItems: Int = 12,
  val customStyle: BlockCustomStyle = BlockCustomStyle()
)

data class ReelItem(
  val id: String,
  val title: String,
  val caption: String = "",
  val videoUrl: String = "",
  val posterUrl: String = "",
  val productId: String = "",
  val views: String = "1.5k",
  val likes: Int = 0,
  val badge: String = "হট ট্রেন্ডিং 🔥",
  val price: Int = 1490,
  val active: Boolean = true,
  val userLiked: Boolean = false
)

data class Category(
  val id: String,
  val name: String,
  val icon: String = "✨",
  val imageUrl: String = "",
  val type: String = "main", // "parent", "main", "sub"
  val parentId: String = "",
  val badge: String = "",
  val showInSlider: Boolean = true
)

data class CartItem(
  val product: Product,
  val quantity: Int,
  val selectedColor: String = "",
  val selectedSize: String = "",
  val selectedAgeGroup: String = "",
  val isFreeGift: Boolean = false,
  val freeGiftOriginId: String = "",
  val originalPrice: Int = 0,
  val variantPrice: Int = 0,
  val variantImageUrl: String = ""
) {
  val itemKey: String
    get() = if (isFreeGift) {
      "FREE_GIFT_${product.id}"
    } else {
      "${product.id}_${selectedColor}_${selectedSize}_${selectedAgeGroup}"
    }

  val effectiveUnitPrice: Int
    get() = when {
      isFreeGift -> 0
      variantPrice > 0 -> variantPrice
      else -> product.price
    }

  val effectiveImageUrl: String
    get() = variantImageUrl.ifBlank { product.imageUrl }
}

data class VariantSummaryResult(
  val totalStock: Int,
  val minRegularPrice: Int,
  val minOfferPrice: Int,
  val effectiveSellingPrice: Int,
  val specialPriceEnabled: Boolean,
  val specialPriceStart: String,
  val specialPriceEnd: String
)

object ProductVariantHelper {
  fun findVariation(
    product: Product,
    color: String,
    size: String,
    ageGroup: String = ""
  ): ProductVariation? {
    if (product.variations.isEmpty()) return null
    val normC = color.trim()
    val normS = size.trim()
    val normA = ageGroup.trim()
    return product.variations.firstOrNull { v ->
      (v.color.isBlank() || normC.isBlank() || v.color.equals(normC, ignoreCase = true)) &&
        (v.size.isBlank() || normS.isBlank() || v.size.equals(normS, ignoreCase = true)) &&
        (v.ageGroup.isBlank() || normA.isBlank() || v.ageGroup.equals(normA, ignoreCase = true)) &&
        (v.color.equals(normC, ignoreCase = true) || (v.color.isBlank() && normC.isBlank())) &&
        (v.size.equals(normS, ignoreCase = true) || (v.size.isBlank() && normS.isBlank()))
    } ?: product.variations.firstOrNull { v ->
      val cMatch = normC.isBlank() || v.color.equals(normC, ignoreCase = true)
      val sMatch = normS.isBlank() || v.size.equals(normS, ignoreCase = true)
      cMatch && sMatch
    }
  }

  fun isWithinDatePeriod(start: String, end: String, todayIso: String = ""): Boolean {
    val s = start.trim()
    val e = end.trim()
    if (s.isBlank() && e.isBlank()) return true
    val refDate = todayIso.ifBlank {
      try {
        java.time.LocalDate.now().toString()
      } catch (_: Exception) {
        ""
      }
    }
    if (refDate.isBlank()) return true
    if (s.isNotBlank() && refDate < s) return false
    if (e.isNotBlank() && refDate > e) return false
    return true
  }

  fun resolvePricing(
    product: Product,
    color: String,
    size: String,
    ageGroup: String = "",
    todayIso: String = ""
  ): Pair<Int, Int> {
    val matched = findVariation(product, color, size, ageGroup)
    if (matched != null && matched.price > 0) {
      val reg = matched.price
      val start = matched.specialPriceStart.ifBlank { product.specialPriceStart }
      val end = matched.specialPriceEnd.ifBlank { product.specialPriceEnd }
      val validSpecial = matched.specialPrice in 1 until reg && isWithinDatePeriod(start, end, todayIso)
      val sell = if (validSpecial) matched.specialPrice else reg
      return sell to reg
    }
    val reg = if (product.regularPrice > product.price) product.regularPrice else product.price
    val periodOk = isWithinDatePeriod(product.specialPriceStart, product.specialPriceEnd, todayIso)
    val offer = if (product.specialPriceEnabled && product.offerPrice in 1 until reg && periodOk) {
      product.offerPrice
    } else {
      0
    }
    val sell = if (offer > 0) offer else product.price
    return sell to reg
  }

  fun resolveStock(
    product: Product,
    color: String,
    size: String,
    ageGroup: String = ""
  ): Int {
    if (product.variations.isEmpty()) return product.stock.coerceAtLeast(0)
    val matched = findVariation(product, color, size, ageGroup)
    return if (matched != null) {
      if (matched.enabled) matched.stock.coerceAtLeast(0) else 0
    } else {
      product.stock.coerceAtLeast(0)
    }
  }

  fun resolveImage(product: Product, color: String, size: String = ""): String {
    if (color.isNotBlank()) {
      product.variantImages[color]?.takeIf { it.isNotBlank() }?.let { return it }
    }
    if (size.isNotBlank()) {
      product.variantImages[size]?.takeIf { it.isNotBlank() }?.let { return it }
    }
    return product.imageUrl
  }

  fun summarizeVariations(variations: List<ProductVariation>): VariantSummaryResult {
    val active = variations.filter { it.enabled }
    val totalStock = active.sumOf { it.stock.coerceAtLeast(0) }
    val positivePrices = active.mapNotNull { it.price.takeIf { p -> p > 0 } }
    val minReg = positivePrices.minOrNull() ?: 0
    val validSpecials = active.filter { it.price > 0 && it.specialPrice in 1 until it.price }
    val minOffer = validSpecials.minOfOrNull { it.specialPrice } ?: 0
    val firstStart = validSpecials.firstOrNull { it.specialPriceStart.isNotBlank() }?.specialPriceStart ?: ""
    val firstEnd = validSpecials.firstOrNull { it.specialPriceEnd.isNotBlank() }?.specialPriceEnd ?: ""
    val effSelling = if (minOffer > 0) minOffer else minReg
    return VariantSummaryResult(
      totalStock = totalStock,
      minRegularPrice = minReg,
      minOfferPrice = minOffer,
      effectiveSellingPrice = effSelling,
      specialPriceEnabled = minOffer > 0,
      specialPriceStart = firstStart,
      specialPriceEnd = firstEnd
    )
  }

  fun applyVariantStockDeltas(
    product: Product,
    variantDeltas: List<Triple<String, String, Int>>,
    fallbackTotalDelta: Int
  ): Product {
    if (product.variations.isEmpty()) {
      return product.copy(stock = (product.stock + fallbackTotalDelta).coerceAtLeast(0))
    }
    val hasSpecificVariants = variantDeltas.any { it.first.isNotBlank() || it.second.isNotBlank() }
    if (!hasSpecificVariants) {
      return product.copy(stock = (product.stock + fallbackTotalDelta).coerceAtLeast(0))
    }
    var remainingList = product.variations.toMutableList()
    var appliedAny = false
    variantDeltas.forEach { (col, sz, d) ->
      if (d == 0) return@forEach
      val idx = remainingList.indexOfFirst { v ->
        (col.isBlank() || v.color.equals(col, ignoreCase = true)) &&
          (sz.isBlank() || v.size.equals(sz, ignoreCase = true) || v.ageGroup.equals(sz, ignoreCase = true))
      }
      if (idx >= 0) {
        val current = remainingList[idx]
        remainingList[idx] = current.copy(stock = (current.stock + d).coerceAtLeast(0))
        appliedAny = true
      }
    }
    if (!appliedAny) {
      return product.copy(stock = (product.stock + fallbackTotalDelta).coerceAtLeast(0))
    }
    val recalculatedTotal = remainingList.filter { it.enabled }.sumOf { it.stock.coerceAtLeast(0) }
    return product.copy(
      variations = remainingList,
      stock = recalculatedTotal
    )
  }

  fun variationToMap(v: ProductVariation): Map<String, Any> = mapOf(
    "id" to v.id,
    "size" to v.size,
    "color" to v.color,
    "ageGroup" to v.ageGroup,
    "price" to v.price,
    "specialPrice" to v.specialPrice,
    "specialPriceStart" to v.specialPriceStart,
    "specialPriceEnd" to v.specialPriceEnd,
    "stock" to v.stock,
    "enabled" to v.enabled,
    "sku" to v.sku
  )

  fun parseVariations(raw: Any?): List<ProductVariation> {
    val list = raw as? List<*> ?: return emptyList()
    return list.mapIndexedNotNull { idx, item ->
      val m = item as? Map<*, *> ?: return@mapIndexedNotNull null
      ProductVariation(
        id = m["id"]?.toString()?.ifBlank { "var_$idx" } ?: "var_$idx",
        size = m["size"]?.toString() ?: "",
        color = m["color"]?.toString() ?: "",
        ageGroup = m["ageGroup"]?.toString() ?: "",
        price = (m["price"] as? Number)?.toInt() ?: m["price"]?.toString()?.toIntOrNull() ?: 0,
        specialPrice = (m["specialPrice"] as? Number)?.toInt() ?: m["specialPrice"]?.toString()?.toIntOrNull() ?: 0,
        specialPriceStart = m["specialPriceStart"]?.toString() ?: "",
        specialPriceEnd = m["specialPriceEnd"]?.toString() ?: "",
        stock = ((m["stock"] as? Number)?.toInt() ?: m["stock"]?.toString()?.toIntOrNull() ?: 0).coerceAtLeast(0),
        enabled = (m["enabled"] as? Boolean) ?: true,
        sku = m["sku"]?.toString() ?: ""
      )
    }
  }
}

data class OrderItem(
  val productId: String,
  val name: String,
  val quantity: Int,
  val price: Int,
  val color: String = "",
  val size: String = "",
  val ageGroup: String = "",
  val isFreeGift: Boolean = false,
  val freeGiftOriginId: String = ""
)

data class Order(
  val id: String,
  val customerName: String,
  val phone: String,
  val district: String,
  val thana: String,
  val address: String,
  val items: List<OrderItem>,
  val subtotal: Int,
  val deliveryCharge: Int,
  val discount: Int,
  val couponCode: String = "",
  val total: Int,
  val paymentMethod: String,
  val status: String, // Pending, Confirmed, Processing, To Ship, Shipped, Shipping, Delivered, Failed Delivered, Cancelled, Cancellation
  val date: String,
  val trackingId: String = "",
  val stockRestockedOnCancel: Boolean = false,
  val orderType: String = "Normal", // "Normal", "Custom"
  val deliveryType: String = "Standard", // "Standard", "Express" (Express Chandpur exclusive)
  val deliveredBy: String = "", // "", "Pathao", "SteadFast", "Digital"
  val landmark: String = "",
  val addressCategory: String = "Home", // "Home", "Office"
  val defaultShippingAddress: Boolean = false,
  val createdAt: Long = 0L,
  val walletPaidAmount: Int = 0,
  val walletRefunded: Boolean = false
)

data class Coupon(
  val id: String,
  val code: String,
  val type: String, // "%" or "Flat"
  val value: Int,
  val minOrder: Int,
  val expiry: String,
  val isActive: Boolean = true
)

data class BannerItem(
  val id: String,
  val title: String = "",
  val subtitle: String = "",
  val buttonText: String = "",
  val link: String = "",
  val imageUrl: String = "",
  val showOverlay: Boolean = true,
  val isActive: Boolean = true
)

data class StoreDesignConfig(
  val useCustomPageBg: Boolean = false,
  val pageBgStart: String = "#F8F9FA",
  val pageBgEnd: String = "#F8F9FA",
  val useCustomBlockBg: Boolean = false,
  val blockBgColor: String = "#FFFFFF",
  val blockBorderColor: String = "#E5E7EB",
  val blockTitleBg: String = "#8D0D1D",
  val blockTitleText: String = "#FFFFFF",
  val seeMoreBg: String = "#8D0D1D",
  val seeMoreText: String = "#FFFFFF",
  val reelsCaptionBg: String = "#8D0D1D",
  val reelsCaptionText: String = "#FFFFFF",
  val reelsCaptionLabel: String = "পন্যের ভিডিও দেখে অর্ডার করুন",
  val cardBodyBg: String = "#FFFFFF",
  val cardBodyBgEnd: String = "#FFFFFF",
  val cardBorderColor: String = "#E5E7EB",
  val cardTitleBg: String = "#FFFFFF",
  val cardTitleBgEnd: String = "#FFFFFF",
  val cardTitleText: String = "#111827",
  val cardPriceBg: String = "#FFFFFF",
  val cardPriceBorder: String = "#E5E7EB",
  val cardRegularPriceColor: String = "#64748B",
  val cardOfferPriceColor: String = "#8D0D1D",
  val cardPriceDiscountStyle: String = "auto", // "auto", "percent", "crossed"
  val cardBtnStyle: String = "pill", // "pill", "rounded", "square", "outline"
  val cardBtnBg: String = "#8D0D1D",
  val cardBtnBgEnd: String = "#730916",
  val cardBtnText: String = "#FFFFFF",
  val cardActionLabel: String = "পন্যটি দেখুন",
  val cardWishlistCircleBg: String = "#FFFFFF",
  val cardWishlistActiveBg: String = "#8D0D1D",
  val cardWishlistIcon: String = "❤️",
  val useCustomHeaderColors: Boolean = false,
  val announcementBg: String = "#8D0D1D",
  val announcementTextColor: String = "#FFFFFF",
  val headerBg: String = "#FFFFFF",
  val headerTextColor: String = "#111827",
  val cartBg: String = "#FFFFFF",
  val cartTextColor: String = "#111827",
  val cartBadgeBg: String = "#8D0D1D",
  val cartBadgeText: String = "#FFFFFF",
  val wishlistBg: String = "#FDF2F2",
  val wishlistTextColor: String = "#8D0D1D"
)

data class ShippingOptionItem(
  val id: String,
  val title: String,
  val subtitle: String = "",
  val badge: String = "",
  val fee: Int = 60,
  val freeAbove: Int = 2000,
  val estimatedDays: String = "২-৪ কার্যদিবস",
  val deliveryType: String = "Standard", // "Standard", "Express"
  val districtRule: String = "ALL", // "ALL", "CHANDPUR_ONLY", "CUSTOM"
  val customDistricts: List<String> = emptyList(),
  val enabled: Boolean = true
)

data class ShippingInfoConfig(
  val sectionTitle: String = "Delivery Type & Shipping Info",
  val chandpurExpressNotice: String = "⚡ Express Delivery শুধুমাত্র চাঁদপুর জেলার জন্য প্রযোজ্য",
  val chandpurStandardFee: Int = 60,
  val sectionBgColor: String = "#F8F9FA",
  val blockBgColor: String = "#FFFFFF",
  val borderColor: String = "#E5E7EB",
  val textColor: String = "#111827",
  val buttonBgColor: String = "#8D0D1D",
  val buttonTextColor: String = "#FFFFFF",
  val options: List<ShippingOptionItem> = defaultShippingOptions()
)

fun defaultShippingOptions(): List<ShippingOptionItem> = listOf(
  ShippingOptionItem(
    id = "ship-std",
    title = "Standard Delivery",
    subtitle = "সারা বাংলাদেশে ৬৪ জেলায় বিশ্বস্ত হোম ডেলিভারি (২০০০৳+ ফ্রি)",
    badge = "সারা বাংলাদেশ",
    fee = 120,
    freeAbove = 2000,
    estimatedDays = "২-৪ কার্যদিবস",
    deliveryType = "Standard",
    districtRule = "ALL",
    enabled = true
  ),
  ShippingOptionItem(
    id = "ship-exp",
    title = "Express Delivery (Fast)",
    subtitle = "সুপার ফাস্ট একই দিনে / ২৪ ঘন্টায় ডেলিভারি (শুধুমাত্র চাঁদপুর জেলা)",
    badge = "শুধুমাত্র চাঁদপুর",
    fee = 200,
    freeAbove = 0,
    estimatedDays = "২৪ ঘন্টা / একই দিন",
    deliveryType = "Express",
    districtRule = "CHANDPUR_ONLY",
    enabled = true
  )
)

data class B2G1Config(
  val enabled: Boolean = true,
  val title: String = "Buy 2 Get 1 Free অফার",
  val subtitle: String = "নির্বাচিত ২টি পণ্য কার্টে নিলেই পাচ্ছেন ১টি প্রিমিয়াম উপহার একদম ফ্রি!",
  val minItems: Int = 2,
  val freeProductId: String = "p4",
  val eligibleProductIds: List<String> = emptyList()
)

data class OfferPageConfig(
  val pageTitle: String = "🎁 স্পেশাল অফার ও কম্বো কালেকশন",
  val pageSubtitle: String = "কম্বো প্যাক, Buy 2 Get 1 Free এবং বিশেষ অফার প্রোডাক্ট",
  val showComboBlock: Boolean = true,
  val showB2G1Block: Boolean = true,
  val showCustomProductsBlock: Boolean = true,
  val comboBlockTitle: String = "কম্বো প্যাক",
  val comboBlockIcon: String = "🎁",
  val b2g1BlockTitle: String = "Buy 2 Get 1 Free",
  val b2g1BlockIcon: String = "🎉",
  val customBlockTitle: String = "স্পেশাল অফার প্রোডাক্ট",
  val customBlockIcon: String = "🔥",
  val customProductIds: List<String> = emptyList(),
  val customColumnsPerRow: Int = 3,
  val customRowCount: Int = 2,
  val customDisplayStyle: String = "grid",
  val customStyle: BlockCustomStyle = BlockCustomStyle()
)

data class StoreConfig(
  val storeName: String = "SAJGOJ FASHION",
  val tagline: String = "ঐতিহ্যবাহী আভিজাত্য, আধুনিক সাজ",
  val announcementText: String = "🔥 Eid Special: ২০০০ টাকার অর্ডারে সারা দেশে ডেলিভারি সম্পূর্ণ ফ্রি!",
  val isAnnouncementEnabled: Boolean = true,
  val phone: String = "+8809697489330",
  val whatsapp: String = "+8801805119888",
  val email: String = "nihatfahimbd@gmail.com",
  val websiteUrl: String = "https://sajgoj.nfbd.workers.dev",
  val address: String = "Shop 12, Eastern Plaza, Hatirpool, Dhaka-1205",
  val showGoogleMap: Boolean = true,
  val googleMapQuery: String = "Eastern Plaza, Hatirpool, Dhaka-1205",
  val googleMapUrl: String = "https://www.google.com/maps/search/?api=1&query=Eastern+Plaza%2C+Hatirpool%2C+Dhaka-1205",
  val bkashEnabled: Boolean = true,
  val nagadEnabled: Boolean = true,
  val rocketEnabled: Boolean = true,
  val codEnabled: Boolean = true,
  val visaEnabled: Boolean = true,
  val returnPolicyDays: Int = 7,
  val smsGatewayDeviceEnabled: Boolean = false,
  val smsAutoSendOnOrderStatus: Boolean = false,
  val smsDelaySeconds: Int = 4,
  val design: StoreDesignConfig = StoreDesignConfig(),
  val shippingInfo: ShippingInfoConfig = ShippingInfoConfig(),
  val b2g1: B2G1Config = B2G1Config(),
  val offerPage: OfferPageConfig = OfferPageConfig(),
  val pageConfig: PageConfiguration = PageConfiguration(),
  val sizeChartLibrary: SizeChartLibraryConfig = SizeChartLibraryConfig(),
  val designThemeVersion: Int = 2
)

data class CourierConfig(
  val steadfastApiKey: String = "st_live_983204928340",
  val steadfastSecret: String = "••••••••••••••••",
  val pathaoClientId: String = "pathao_user_883",
  val pathaoClientSecret: String = "••••••••••••"
)

data class PixelConfig(
  val isEnabled: Boolean = true,
  val pixelId: String = "123456789012345",
  val pageView: Boolean = true,
  val addToCart: Boolean = true,
  val purchase: Boolean = true
)

data class ProductReview(
  val id: String = "",
  val productId: String = "",
  val customerName: String = "",
  val customerPhone: String = "",
  val orderId: String = "",
  val rating: Int = 5,
  val comment: String = "",
  val image: String = "",
  val date: String = "",
  val createdAt: Long = System.currentTimeMillis(),
  val verified: Boolean = true
)

data class ProductQuestion(
  val id: String = "",
  val productId: String = "",
  val productName: String = "",
  val productImage: String = "",
  val customerName: String = "",
  val customerPhone: String = "",
  val question: String = "",
  val answer: String = "",
  val answeredBy: String = "",
  val status: String = "pending", // "pending" | "answered"
  val isVisible: Boolean = true,
  val askedAt: String = "",
  val answeredAt: String = "",
  val createdAt: Long = System.currentTimeMillis(),
  val answeredAtMs: Long = 0L
)

data class ComboPack(
  val id: String = "",
  val title: String = "",
  val subtitle: String = "",
  val description: String = "",
  val badge: String = "স্পেশাল কম্বো",
  val imageUrl: String = "",
  val productIds: List<String> = emptyList(),
  val regularPrice: Int = 0,
  val comboPrice: Int = 0,
  val savings: Int = 0,
  val isActive: Boolean = true,
  val stock: Int = 5
)

data class ReturnItem(
  val productId: String,
  val name: String,
  val price: Int,
  val quantity: Int,
  val condition: String = "ভালো (বিক্রিযোগ্য)",
  val restock: Boolean = true,
  val color: String = "",
  val size: String = ""
)

data class ExchangeItem(
  val productId: String,
  val name: String,
  val price: Int,
  val quantity: Int,
  val color: String = "",
  val size: String = "",
  val sku: String = ""
)

data class ReturnRecord(
  val id: String,
  val orderId: String,
  val customerName: String,
  val phone: String,
  val date: String,
  val returnedItems: List<ReturnItem>,
  val totalReturnValue: Int,
  val isExchange: Boolean,
  val exchangeItems: List<ExchangeItem> = emptyList(),
  val totalExchangeValue: Int = 0,
  val deliveryFee: Int = 0,
  val priceDifference: Int = 0, // (totalExchangeValue + deliveryFee) - totalReturnValue
  val differenceType: String = "even_exchange", // customer_paid_extra, customer_refunded_balance, even_exchange, full_refund
  val settlementMethod: String = "Cash",
  val settlementTrxId: String = "",
  val settlementStatus: String = "paid",
  val reason: String = "পণ্য পরিবর্তন / অপছন্দ",
  val note: String = ""
)

data class PosInventoryItem(
  val productId: String = "",
  val name: String = "",
  val sku: String = "",
  val stock: Int = 0,
  val price: Int = 0,
  val updatedAt: Long = 0L,
  val lastSource: String = "STOREFRONT_SYNC",
  val lastOrigin: String = "",
  val lastReferenceId: String = ""
)

data class InventorySyncEvent(
  val id: String = "",
  val productId: String = "",
  val productName: String = "",
  val sku: String = "",
  val previousStock: Int = 0,
  val newStock: Int = 0,
  val delta: Int = 0,
  val source: String = "", // STOREFRONT_SALE, POS_SALE, RETURN_RESTOCK, RETURN_EXCHANGE, ORDER_CANCELLED_RESTOCK, RECONCILE
  val reason: String = "",
  val referenceId: String = "",
  val timestamp: Long = System.currentTimeMillis()
)

data class SyncErrorLog(
  val id: String = "",
  val timestamp: Long = System.currentTimeMillis(),
  val source: String = "FIRESTORE_SYNC", // LOCAL_POS_STORAGE, FIRESTORE_POS_LISTENER, FIRESTORE_EVENTS_LISTENER, FIRESTORE_PRODUCTS_LISTENER, FIRESTORE_WRITE, RECONCILE
  val severity: String = "ERROR", // ERROR, WARNING
  val code: String = "",
  val message: String = "",
  val details: String = ""
)

data class SyncHealthState(
  val status: String = "CONNECTED", // CONNECTED, SYNCING, LOCAL_ONLY, ERROR
  val lastSyncTimestamp: Long = System.currentTimeMillis(),
  val lastLocalSyncTimestamp: Long = lastSyncTimestamp,
  val lastFirestoreSyncTimestamp: Long = 0L,
  val firestoreConnected: Boolean = false,
  val errorCount: Int = 0,
  val totalSyncedEvents: Int = 0,
  val storefrontProductCount: Int = 0,
  val posProductCount: Int = 0,
  val inSyncCount: Int = 0,
  val driftCount: Int = 0
)

data class SmsQueueItem(
  val id: String,
  val phone: String,
  val customerName: String = "",
  val message: String,
  val orderId: String = "",
  val type: String = "custom", // order_alert, status_update, bulk_promo, custom
  val status: String = "pending", // pending, sending, sent, failed, cancelled
  val channel: String = "sim_gateway", // sim_gateway, intent_manual
  val createdAt: Long = System.currentTimeMillis(),
  val updatedAt: Long = System.currentTimeMillis(),
  val sentAt: Long = 0L,
  val sentByDevice: String = "",
  val errorReason: String = ""
)

data class SmsTemplate(
  val id: String,
  val title: String,
  val type: String,
  val body: String
)

data class OrderStatusNotification(
  val id: String = "",
  val orderId: String = "",
  val userId: String = "",
  val customerName: String = "",
  val previousStatus: String = "",
  val newStatus: String = "",
  val title: String = "",
  val message: String = "",
  val trackingId: String = "",
  val deliveredBy: String = "",
  val channel: String = "in_app", // in_app, fcm, firestore
  val read: Boolean = false,
  val createdAtMs: Long = System.currentTimeMillis()
)

data class SizeChartCategoryTab(
  val id: String = "",
  val label: String = ""
)

data class SizeChartTemplatePreset(
  val id: String = "",
  val categoryKey: String = "mens",
  val label: String = "",
  val title: String = "",
  val tableTitle: String = "সাইজ চার্ট (ইঞ্চি)",
  val themeColor: String = "forest_gold",
  val columns: List<String> = emptyList(),
  val rows: List<List<String>> = emptyList(),
  val note: String = ""
)

data class SizeChartLibraryConfig(
  val customTabs: List<SizeChartCategoryTab> = emptyList(),
  val customTemplates: List<SizeChartTemplatePreset> = emptyList()
)

data class ProductSizeChart(
  val enabled: Boolean = false,
  val mode: String = "template", // "template" or "upload"
  val categoryKey: String = "mens",
  val templateId: String = "mens_shirt",
  val title: String = "মেন্স শার্ট সাইজ চার্ট",
  val tableTitle: String = "সাইজ চার্ট (ইঞ্চি)",
  val themeColor: String = "forest_gold",
  val columns: List<String> = listOf("সাইজ", "চেস্ট (বুক)", "শোল্ডার", "লেংথ (দৈর্ঘ্য)", "স্লিভ (হাতা)"),
  val rows: List<List<String>> = listOf(
    listOf("S", "38", "16.5", "27", "24.5"),
    listOf("M", "40", "17", "28", "25"),
    listOf("L", "42", "17.5", "29", "25.5"),
    listOf("XL", "44", "18", "30", "26"),
    listOf("XXL", "46", "18.5", "31", "26.5")
  ),
  val note: String = "চেস্ট – বুকের সবচেয়ে প্রশস্ত অংশ, শোল্ডার – কাঁধ থেকে কাঁধ, লেংথ – কলার থেকে নিচের প্রান্ত পর্যন্ত, স্লিভ – কাঁধ থেকে হাতার শেষ পর্যন্ত",
  val imageUrl: String = "",
  val uploadedChartUrl: String = ""
)

object ProductSizeChartHelper {
  private val validThemes = setOf("forest_gold", "maroon_gold", "navy_gold", "plum_gold", "charcoal_gold")

  private fun parseRowsFromAny(raw: Any?, colCount: Int): List<List<String>> {
    val list = raw as? List<*> ?: return emptyList()
    return list.mapNotNull { rowRaw ->
      val cellsRaw: List<*>? = when (rowRaw) {
        is List<*> -> rowRaw
        is Map<*, *> -> rowRaw["cells"] as? List<*>
        else -> null
      }
      if (cellsRaw == null) {
        null
      } else {
        val clean = cellsRaw.map { it?.toString() ?: "" }.toMutableList()
        while (clean.size < colCount) clean.add("")
        clean.take(colCount.coerceAtLeast(1))
      }
    }
  }

  private fun parseRowsFromJson(arr: org.json.JSONArray?, colCount: Int): List<List<String>> {
    if (arr == null) return emptyList()
    return buildList {
      for (i in 0 until arr.length()) {
        val item = arr.opt(i)
        val rowArr: org.json.JSONArray? = when (item) {
          is org.json.JSONArray -> item
          is org.json.JSONObject -> item.optJSONArray("cells")
          else -> null
        }
        if (rowArr != null) {
          val cells = MutableList(0) { "" }
          for (j in 0 until rowArr.length()) {
            cells.add(rowArr.optString(j, ""))
          }
          while (cells.size < colCount) cells.add("")
          add(cells.take(colCount.coerceAtLeast(1)))
        }
      }
    }
  }

  fun fromAny(raw: Any?): ProductSizeChart {
    val def = ProductSizeChart()
    val map = raw as? Map<*, *> ?: return def
    val cols = (map["columns"] as? List<*>)
      ?.map { it?.toString() ?: "" }
      ?.ifEmpty { null }
      ?: def.columns
    val rows = parseRowsFromAny(map["rows"], cols.size).ifEmpty { def.rows }
    val rawTheme = map["themeColor"]?.toString() ?: def.themeColor
    return ProductSizeChart(
      enabled = when (val en = map["enabled"]) {
        is Boolean -> en
        is String -> en.equals("true", ignoreCase = true)
        else -> false
      },
      mode = if (map["mode"]?.toString() == "upload") "upload" else "template",
      categoryKey = map["categoryKey"]?.toString()?.ifBlank { def.categoryKey } ?: def.categoryKey,
      templateId = map["templateId"]?.toString()?.ifBlank { def.templateId } ?: def.templateId,
      title = map["title"]?.toString() ?: def.title,
      tableTitle = map["tableTitle"]?.toString() ?: def.tableTitle,
      themeColor = if (rawTheme in validThemes) rawTheme else def.themeColor,
      columns = cols,
      rows = rows,
      note = map["note"]?.toString() ?: def.note,
      imageUrl = map["imageUrl"]?.toString() ?: "",
      uploadedChartUrl = map["uploadedChartUrl"]?.toString() ?: ""
    )
  }

  fun toFirestoreMap(sc: ProductSizeChart): Map<String, Any> {
    val cols = sc.columns.ifEmpty { ProductSizeChart().columns }
    val safeRows = sc.rows.map { r ->
      val padded = r.toMutableList()
      while (padded.size < cols.size) padded.add("")
      mapOf("cells" to padded.take(cols.size))
    }
    return mapOf(
      "enabled" to sc.enabled,
      "mode" to if (sc.mode == "upload") "upload" else "template",
      "categoryKey" to sc.categoryKey,
      "templateId" to sc.templateId,
      "title" to sc.title,
      "tableTitle" to sc.tableTitle,
      "themeColor" to if (sc.themeColor in validThemes) sc.themeColor else "forest_gold",
      "columns" to cols,
      "rows" to safeRows,
      "note" to sc.note,
      "imageUrl" to sc.imageUrl,
      "uploadedChartUrl" to sc.uploadedChartUrl
    )
  }

  fun fromJsonObject(obj: org.json.JSONObject?): ProductSizeChart {
    val def = ProductSizeChart()
    if (obj == null) return def
    val colsArr = obj.optJSONArray("columns")
    val cols = buildList {
      if (colsArr != null) {
        for (i in 0 until colsArr.length()) {
          add(colsArr.optString(i, ""))
        }
      }
    }.ifEmpty { def.columns }
    val rows = parseRowsFromJson(obj.optJSONArray("rows"), cols.size).ifEmpty { def.rows }
    val rawTheme = obj.optString("themeColor", def.themeColor)
    return ProductSizeChart(
      enabled = obj.optBoolean("enabled", false),
      mode = if (obj.optString("mode", "template") == "upload") "upload" else "template",
      categoryKey = obj.optString("categoryKey", def.categoryKey).ifBlank { def.categoryKey },
      templateId = obj.optString("templateId", def.templateId).ifBlank { def.templateId },
      title = obj.optString("title", def.title),
      tableTitle = obj.optString("tableTitle", def.tableTitle),
      themeColor = if (rawTheme in validThemes) rawTheme else def.themeColor,
      columns = cols,
      rows = rows,
      note = obj.optString("note", def.note),
      imageUrl = obj.optString("imageUrl", ""),
      uploadedChartUrl = obj.optString("uploadedChartUrl", "")
    )
  }

  fun toJsonObject(sc: ProductSizeChart): org.json.JSONObject {
    val cols = sc.columns.ifEmpty { ProductSizeChart().columns }
    val rowsArr = org.json.JSONArray()
    sc.rows.forEach { r ->
      val padded = r.toMutableList()
      while (padded.size < cols.size) padded.add("")
      rowsArr.put(org.json.JSONArray(padded.take(cols.size)))
    }
    return org.json.JSONObject().apply {
      put("enabled", sc.enabled)
      put("mode", if (sc.mode == "upload") "upload" else "template")
      put("categoryKey", sc.categoryKey)
      put("templateId", sc.templateId)
      put("title", sc.title)
      put("tableTitle", sc.tableTitle)
      put("themeColor", if (sc.themeColor in validThemes) sc.themeColor else "forest_gold")
      put("columns", org.json.JSONArray(cols))
      put("rows", rowsArr)
      put("note", sc.note)
      put("imageUrl", sc.imageUrl)
      put("uploadedChartUrl", sc.uploadedChartUrl)
    }
  }

  fun libraryFromJsonObject(obj: org.json.JSONObject?): SizeChartLibraryConfig {
    if (obj == null) return SizeChartLibraryConfig()
    val tabsArr = obj.optJSONArray("customTabs")
    val tabs = buildList {
      if (tabsArr != null) {
        for (i in 0 until tabsArr.length()) {
          val t = tabsArr.optJSONObject(i) ?: continue
          val id = t.optString("id", "").trim()
          val label = t.optString("label", "").trim()
          if (id.isNotBlank() && label.isNotBlank()) {
            add(SizeChartCategoryTab(id = id, label = label))
          }
        }
      }
    }
    val tplArr = obj.optJSONArray("customTemplates")
    val tpls = buildList {
      if (tplArr != null) {
        for (i in 0 until tplArr.length()) {
          val t = tplArr.optJSONObject(i) ?: continue
          val id = t.optString("id", "").trim()
          val label = t.optString("label", "").trim()
          if (id.isBlank() || label.isBlank()) continue
          val colsArr = t.optJSONArray("columns")
          val cols = buildList {
            if (colsArr != null) {
              for (j in 0 until colsArr.length()) add(colsArr.optString(j, ""))
            }
          }.ifEmpty { listOf("সাইজ", "মাপ") }
          val rows = parseRowsFromJson(t.optJSONArray("rows"), cols.size)
          val rawTheme = t.optString("themeColor", "forest_gold")
          add(
            SizeChartTemplatePreset(
              id = id,
              categoryKey = t.optString("categoryKey", "mens").ifBlank { "mens" },
              label = label,
              title = t.optString("title", label),
              tableTitle = t.optString("tableTitle", "সাইজ চার্ট (ইঞ্চি)"),
              themeColor = if (rawTheme in validThemes) rawTheme else "forest_gold",
              columns = cols,
              rows = rows,
              note = t.optString("note", "")
            )
          )
        }
      }
    }
    return SizeChartLibraryConfig(customTabs = tabs, customTemplates = tpls)
  }

  fun libraryToJsonObject(lib: SizeChartLibraryConfig): org.json.JSONObject {
    val tabsArr = org.json.JSONArray()
    lib.customTabs.forEach { t ->
      if (t.id.isNotBlank() && t.label.isNotBlank()) {
        tabsArr.put(org.json.JSONObject().apply {
          put("id", t.id)
          put("label", t.label)
        })
      }
    }
    val tplArr = org.json.JSONArray()
    lib.customTemplates.forEach { tpl ->
      val cols = tpl.columns.ifEmpty { listOf("সাইজ", "মাপ") }
      val rowsArr = org.json.JSONArray()
      tpl.rows.forEach { r ->
        val padded = r.toMutableList()
        while (padded.size < cols.size) padded.add("")
        rowsArr.put(org.json.JSONArray(padded.take(cols.size)))
      }
      tplArr.put(org.json.JSONObject().apply {
        put("id", tpl.id)
        put("categoryKey", tpl.categoryKey)
        put("label", tpl.label)
        put("title", tpl.title)
        put("tableTitle", tpl.tableTitle)
        put("themeColor", if (tpl.themeColor in validThemes) tpl.themeColor else "forest_gold")
        put("columns", org.json.JSONArray(cols))
        put("rows", rowsArr)
        put("note", tpl.note)
      })
    }
    return org.json.JSONObject().apply {
      put("customTabs", tabsArr)
      put("customTemplates", tplArr)
    }
  }
}

