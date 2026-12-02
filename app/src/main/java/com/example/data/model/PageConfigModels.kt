package com.example.data.model

import org.json.JSONArray
import org.json.JSONObject

data class DetailPageConfig(
  val backdropColor: String = "#000000",
  val modalBgColor: String = "#FFFFFF",
  val headerBgColor: String = "#FFFFFF",
  val headerTextColor: String = "#111827",
  val skuTextColor: String = "#64748B",
  val priceColor: String = "#8D0D1D",
  val regularPriceColor: String = "#94A3B8",
  val stockInColor: String = "#15803D",
  val stockOutColor: String = "#8D0D1D",
  val descBlockBg: String = "#F8F9FA",
  val descBlockBorder: String = "#E5E7EB",
  val descHeadingColor: String = "#111827",
  val descTextColor: String = "#111827",
  val variantBlockBg: String = "#F8F9FA",
  val variantBlockBorder: String = "#E5E7EB",
  val variantLabelColor: String = "#111827",
  val variantChipBg: String = "#FFFFFF",
  val variantChipText: String = "#111827",
  val variantChipBorder: String = "#E5E7EB",
  val variantActiveBg: String = "#8D0D1D",
  val variantActiveText: String = "#FFFFFF",
  val variantSizeActiveBg: String = "#8D0D1D",
  val tableHeaderBg: String = "#111827",
  val tableHeaderText: String = "#FFFFFF",
  val tableBgColor: String = "#FFFFFF",
  val tableAltRowBg: String = "#F8F9FA",
  val tableTextColor: String = "#111827",
  val tableBorderColor: String = "#E5E7EB",
  val qtyBlockBg: String = "#FFFFFF",
  val qtyBlockBorder: String = "#E5E7EB",
  val qtyBtnBg: String = "#F8F9FA",
  val qtyBtnText: String = "#111827",
  val wishlistBtnBg: String = "#FDF2F2",
  val wishlistBtnText: String = "#8D0D1D",
  val wishlistBtnBorder: String = "#F2CFD3",
  val sizeGuideBtnBg: String = "#F8F9FA",
  val sizeGuideBtnText: String = "#111827",
  val sizeGuideBtnBorder: String = "#E5E7EB",
  val qrBtnBg: String = "#F8F9FA",
  val qrBtnText: String = "#111827",
  val qrBtnBorder: String = "#E5E7EB",
  val addToCartBtnBg: String = "#8D0D1D",
  val addToCartBtnBgEnd: String = "#730916",
  val addToCartBtnText: String = "#FFFFFF",
  val reviewSectionBg: String = "#F8F9FA",
  val reviewSectionBorder: String = "#E5E7EB",
  val reviewCardBg: String = "#FFFFFF",
  val reviewCardBorder: String = "#E5E7EB",
  val reviewHeadingColor: String = "#111827",
  val reviewTextColor: String = "#111827",
  val reviewBtnBg: String = "#FDF2F2",
  val reviewBtnText: String = "#8D0D1D",
  val reviewBtnBorder: String = "#8D0D1D",
  val cardRadiusPx: Int = 16,
  val buttonRadiusPx: Int = 24,
  val borderWidthPx: Int = 1,
  val cardShadow: String = "md",
  val fontFamily: String = "Sans Serif",
  val titleSize: Int = 20,
  val titleBold: Boolean = true,
  val titleItalic: Boolean = false,
  val descSize: Int = 14,
  val descBold: Boolean = false,
  val descItalic: Boolean = false,
  val headingSize: Int = 13,
  val headingBold: Boolean = true,
  val headingItalic: Boolean = false,
  val buttonSize: Int = 13,
  val buttonBold: Boolean = true,
  val buttonItalic: Boolean = false,
  val tableSize: Int = 12,
  val tableBold: Boolean = false,
  val tableItalic: Boolean = false,
  val descTitle: String = "বিবরণ",
  val specsTableTitle: String = "Product Attributes",
  val stockInLabel: String = "স্টক আছে",
  val stockOutLabel: String = "এই ভ্যারিয়েশনটি স্টক আউট",
  val colorLabel: String = "কালার নির্বাচন করুন (Color Family):",
  val sizeLabel: String = "সাইজ:",
  val sizeChartLabel: String = "চার্ট ↗",
  val qtyLabel: String = "পরিমাণ (Quantity):",
  val wishlistSaveLabel: String = "পরে কেনার জন্য সেভ করুন",
  val wishlistSavedLabel: String = "পছন্দের তালিকায় সংরক্ষিত",
  val sizeGuideBtnLabel: String = "📏 সাইজ গাইড",
  val qrBtnLabel: String = "📷 QR কোড",
  val addToCartLabel: String = "কার্টে যোগ করুন",
  val reviewsTitle: String = "গ্রাহক রিভিউ ও রেটিং (Customer Reviews)",
  val writeReviewBtnLabel: String = "একটি রিভিউ লিখুন",
  val sectionOrder: List<String> = listOf(
    "price", "offers", "description", "specs_table", "variants", "quantity", "actions", "reviews"
  ),
  val hiddenSections: List<String> = emptyList()
)

data class AddProductPageConfig(
  val pageBgColor: String = "#F8F9FA",
  val topBarBgColor: String = "#FFFFFF",
  val topBarTextColor: String = "#111827",
  val blockBgColor: String = "#FFFFFF",
  val blockBorderColor: String = "#E5E7EB",
  val accentColor: String = "#8D0D1D",
  val labelTextColor: String = "#111827",
  val subTextColor: String = "#64748B",
  val inputBgColor: String = "#F8F9FA",
  val inputBorderColor: String = "#E5E7EB",
  val inputTextColor: String = "#111827",
  val tableHeaderBg: String = "#111827",
  val tableHeaderText: String = "#FFFFFF",
  val tableBgColor: String = "#FFFFFF",
  val tableTextColor: String = "#111827",
  val tableBorderColor: String = "#E5E7EB",
  val publishBtnBg: String = "#8D0D1D",
  val publishBtnText: String = "#FFFFFF",
  val draftBtnBg: String = "#FFFFFF",
  val draftBtnText: String = "#8D0D1D",
  val draftBtnBorder: String = "#8D0D1D",
  val fontFamily: String = "Sans Serif",
  val apNormalFontV1: Boolean = true,
  val headingSize: Int = 17,
  val labelSize: Int = 14,
  val labelBold: Boolean = true,
  val labelItalic: Boolean = false,
  val inputSize: Int = 13,
  val inputBold: Boolean = false,
  val inputItalic: Boolean = false,
  val buttonSize: Int = 14,
  val buttonBold: Boolean = true,
  val cardRadiusPx: Int = 16,
  val borderWidthPx: Int = 1,
  val addTitle: String = "Add Product",
  val editTitle: String = "Edit Product",
  val imageLabel: String = "Product Image",
  val nameLabel: String = "প্রোডাক্টের নাম / Product Name",
  val categoryLabel: String = "Category",
  val videoLabel: String = "Video",
  val brandLabel: String = "Brand",
  val attributesLabel: String = "Attributes",
  val variantsLabel: String = "Variants",
  val priceLabel: String = "Price(BDT)",
  val stockLabel: String = "Stock",
  val availabilityLabel: String = "Availability",
  val specialPriceLabel: String = "Special Price",
  val shippingLabel: String = "Shipping Information",
  val warrantyLabel: String = "Warranty Information",
  val descriptionLabel: String = "পণ্যের বিবরণ (Description)",
  val highlightsLabel: String = "Highlights",
  val publishBtnLabel: String = "Publish Product",
  val draftBtnLabel: String = "Save as Draft",
  val blockOrder: List<String> = listOf(
    "media_identity", "details_specs", "variants_pricing", "shipping_warranty", "description_highlights"
  ),
  val hiddenBlocks: List<String> = emptyList(),
  val enableAiHelper: Boolean = true,
  val showChannelsStrip: Boolean = true,
  val aiSectionTitle: String = "কেন কিনবেন আমাদের থেকে?",
  val aiTrustPoints: String = "১০০% অরিজিনাল ও প্রিমিয়াম কোয়ালিটি নিশ্চিত\nছবির সাথে হুবহু মিল ও নিখুঁত ফিনিশিং\nসারা বাংলাদেশে দ্রুত ও নিরাপদ হোম ডেলিভারি\nক্যাশ অন ডেলিভারি (COD) ও সহজ এক্সচেঞ্জ সুবিধা",
  val aiToneStyle: String = "আকর্ষণীয় ও প্রফেশনাল",
  val aiClosingCta: String = "স্টক সীমিত — পছন্দ হলে দেরি না করে এখনই অর্ডার কনফার্ম করুন!",
  val aiExtraPrompt: String = ""
)

data class MasterPageConfig(
  val globalFontFamily: String = "Sans Serif",
  val highContrastMode: Boolean = false,
  val showSpecsTableOnDetails: Boolean = true,
  val showStockOnDetails: Boolean = true,
  val showWishlistOnDetails: Boolean = true,
  val showSizeGuideOnDetails: Boolean = true,
  val showQrOnDetails: Boolean = true,
  val showReviewsOnDetails: Boolean = true,
  val cardHoverScaleEnabled: Boolean = true,
  val currencySymbol: String = "৳"
)

data class ProfileCustomBlock(
  val id: String = "blk_1",
  val title: String = "✨ নতুন কাস্টম তথ্য ব্লক",
  val badge: String = "নতুন",
  val body: String = "এখানে আপনার কাস্টম ঘোষণা, শপিং গাইড বা বিশেষ তথ্য লিখুন।",
  val buttonText: String = "শপিং করুন →",
  val buttonAction: String = "shopping",
  val buttonUrl: String = "",
  val placement: String = "overview",
  val bgColor: String = "#FFFFFF",
  val borderColor: String = "#E5E7EB",
  val titleColor: String = "#111827",
  val textColor: String = "#64748B",
  val buttonBg: String = "#8D0D1D",
  val buttonTextColor: String = "#FFFFFF",
  val enabled: Boolean = true
)

data class ProfileCustomButton(
  val id: String = "btn_1",
  val icon: String = "🎁",
  val label: String = "অফার দেখুন",
  val actionType: String = "offers",
  val url: String = "",
  val bgColor: String = "#FFFFFF",
  val textColor: String = "#8D0D1D",
  val borderColor: String = "#E5E7EB",
  val enabled: Boolean = true
)

data class ProfilePageConfig(
  // 1. Colors & Backgrounds
  val pageBgColor: String = "#F8F9FA",
  val heroBgStart: String = "#8D0D1D",
  val heroBgEnd: String = "#730916",
  val heroBorderColor: String = "#8D0D1D",
  val heroTextColor: String = "#FFFFFF",
  val heroSubTextColor: String = "#FDF2F2",
  val kpiCardBg: String = "#730916",
  val kpiCardBorder: String = "#F2CFD3",
  val kpiLabelColor: String = "#FDF2F2",
  val kpiValueColor: String = "#FFFFFF",
  val cardBgColor: String = "#FFFFFF",
  val cardInnerBgColor: String = "#F8F9FA",
  val cardBorderColor: String = "#E5E7EB",
  val headingColor: String = "#111827",
  val bodyTextColor: String = "#64748B",
  val accentColor: String = "#8D0D1D",
  // 2. Buttons & Tabs
  val primaryBtnBg: String = "#8D0D1D",
  val primaryBtnText: String = "#FFFFFF",
  val secondaryBtnBg: String = "#FDF2F2",
  val secondaryBtnText: String = "#8D0D1D",
  val secondaryBtnBorder: String = "#F2CFD3",
  val tabActiveBg: String = "#8D0D1D",
  val tabActiveText: String = "#FFFFFF",
  val tabInactiveBg: String = "#FFFFFF",
  val tabInactiveText: String = "#64748B",
  // 3. Borders, Radius & Typography
  val cardRadiusPx: Int = 20,
  val buttonRadiusPx: Int = 24,
  val borderWidthPx: Int = 1,
  val fontFamily: String = "Hind Siliguri",
  val headingSize: Int = 18,
  val headingBold: Boolean = true,
  val bodySize: Int = 13,
  val buttonSize: Int = 12,
  val buttonBold: Boolean = true,
  // 4. Content & Editable Labels
  val pageBadgeTitle: String = "কাস্টমার প্রোফাইল ড্যাশবোর্ড",
  val backBtnLabel: String = "← স্টোরে ফিরুন",
  val guestTitle: String = "সাজগোজ কাস্টমার ড্যাশবোর্ড",
  val guestSubtitle: String = "লগইন করে আপনার অর্ডার হিস্ট্রি, সেভ করা ডেলিভারি ঠিকানা এবং ভিআইপি লয়্যালটি পয়েন্ট এক জায়গায় দেখুন।",
  val heroChatBtnLabel: String = "💬 লাইভ চ্যাট",
  val heroSettingsBtnLabel: String = "⚙️ সেটিংস",
  val heroLogoutBtnLabel: String = "🚪 লগআউট",
  val kpiWalletLabel: String = "💳 ওয়ালেট",
  val kpiPointsLabel: String = "👑 VIP পয়েন্ট",
  val kpiCashValueLabel: String = "💵 ক্যাশ ভ্যালু",
  val kpiOrdersLabel: String = "📦 মোট অর্ডার",
  val kpiAddressLabel: String = "📍 সেভড ঠিকানা",
  val tabOverviewLabel: String = "ড্যাশবোর্ড",
  val tabOrdersLabel: String = "অর্ডার হিস্ট্রি",
  val tabWalletLabel: String = "Wallet ও পাসওয়ার্ড",
  val tabAddressLabel: String = "সেভড ঠিকানা",
  val tabLoyaltyLabel: String = "VIP পয়েন্ট",
  val tabSpinLabel: String = "ভাগ্যচাকা",
  val tabSettingsLabel: String = "সেটিংস",
  val walletNoticeText: String = "Cancel / Return রিফান্ড এখানে জমা হয় এবং চেকআউটে পেমেন্ট করা যায়।",
  // 5. Announcement Banner
  val announcementEnabled: Boolean = false,
  val announcementTitle: String = "✨ বিশেষ মেম্বার নোটিশ",
  val announcementText: String = "সাজগোজ মেম্বারদের জন্য সবসময় দ্রুত ডেলিভারি, ওয়ালেট ক্যাশব্যাক ও সহজ রিটার্ন সুবিধা!",
  val announcementBg: String = "#FDF2F2",
  val announcementTextColor: String = "#8D0D1D",
  val announcementBorderColor: String = "#F2CFD3",
  // 6. Block Visibility, Order & Custom Items
  val showHeroBanner: Boolean = true,
  val showKpiStrip: Boolean = true,
  val showSpinTab: Boolean = true,
  val overviewBlockOrder: List<String> = listOf("announcement", "custom_blocks", "wallet_card", "vip_card", "address_order_grid"),
  val hiddenOverviewBlocks: List<String> = emptyList(),
  val customBlocks: List<ProfileCustomBlock> = emptyList(),
  val customButtons: List<ProfileCustomButton> = emptyList()
)

data class PageConfiguration(
  val detailPage: DetailPageConfig = DetailPageConfig(),
  val addProductPage: AddProductPageConfig = AddProductPageConfig(),
  val master: MasterPageConfig = MasterPageConfig(),
  val homePage: HomePageConfig = HomePageConfig(),
  val profilePage: ProfilePageConfig = ProfilePageConfig()
)

object PageConfigJson {
  fun toJsonObject(pc: PageConfiguration): JSONObject {
    val d = pc.detailPage
    val dObj = JSONObject().apply {
      put("backdropColor", d.backdropColor)
      put("modalBgColor", d.modalBgColor)
      put("headerBgColor", d.headerBgColor)
      put("headerTextColor", d.headerTextColor)
      put("skuTextColor", d.skuTextColor)
      put("priceColor", d.priceColor)
      put("regularPriceColor", d.regularPriceColor)
      put("stockInColor", d.stockInColor)
      put("stockOutColor", d.stockOutColor)
      put("descBlockBg", d.descBlockBg)
      put("descBlockBorder", d.descBlockBorder)
      put("descHeadingColor", d.descHeadingColor)
      put("descTextColor", d.descTextColor)
      put("variantBlockBg", d.variantBlockBg)
      put("variantBlockBorder", d.variantBlockBorder)
      put("variantLabelColor", d.variantLabelColor)
      put("variantChipBg", d.variantChipBg)
      put("variantChipText", d.variantChipText)
      put("variantChipBorder", d.variantChipBorder)
      put("variantActiveBg", d.variantActiveBg)
      put("variantActiveText", d.variantActiveText)
      put("variantSizeActiveBg", d.variantSizeActiveBg)
      put("tableHeaderBg", d.tableHeaderBg)
      put("tableHeaderText", d.tableHeaderText)
      put("tableBgColor", d.tableBgColor)
      put("tableAltRowBg", d.tableAltRowBg)
      put("tableTextColor", d.tableTextColor)
      put("tableBorderColor", d.tableBorderColor)
      put("qtyBlockBg", d.qtyBlockBg)
      put("qtyBlockBorder", d.qtyBlockBorder)
      put("qtyBtnBg", d.qtyBtnBg)
      put("qtyBtnText", d.qtyBtnText)
      put("wishlistBtnBg", d.wishlistBtnBg)
      put("wishlistBtnText", d.wishlistBtnText)
      put("wishlistBtnBorder", d.wishlistBtnBorder)
      put("sizeGuideBtnBg", d.sizeGuideBtnBg)
      put("sizeGuideBtnText", d.sizeGuideBtnText)
      put("sizeGuideBtnBorder", d.sizeGuideBtnBorder)
      put("qrBtnBg", d.qrBtnBg)
      put("qrBtnText", d.qrBtnText)
      put("qrBtnBorder", d.qrBtnBorder)
      put("addToCartBtnBg", d.addToCartBtnBg)
      put("addToCartBtnBgEnd", d.addToCartBtnBgEnd)
      put("addToCartBtnText", d.addToCartBtnText)
      put("reviewSectionBg", d.reviewSectionBg)
      put("reviewSectionBorder", d.reviewSectionBorder)
      put("reviewCardBg", d.reviewCardBg)
      put("reviewCardBorder", d.reviewCardBorder)
      put("reviewHeadingColor", d.reviewHeadingColor)
      put("reviewTextColor", d.reviewTextColor)
      put("reviewBtnBg", d.reviewBtnBg)
      put("reviewBtnText", d.reviewBtnText)
      put("reviewBtnBorder", d.reviewBtnBorder)
      put("cardRadiusPx", d.cardRadiusPx)
      put("buttonRadiusPx", d.buttonRadiusPx)
      put("borderWidthPx", d.borderWidthPx)
      put("cardShadow", d.cardShadow)
      put("fontFamily", d.fontFamily)
      put("titleSize", d.titleSize)
      put("titleBold", d.titleBold)
      put("titleItalic", d.titleItalic)
      put("descSize", d.descSize)
      put("descBold", d.descBold)
      put("descItalic", d.descItalic)
      put("headingSize", d.headingSize)
      put("headingBold", d.headingBold)
      put("headingItalic", d.headingItalic)
      put("buttonSize", d.buttonSize)
      put("buttonBold", d.buttonBold)
      put("buttonItalic", d.buttonItalic)
      put("tableSize", d.tableSize)
      put("tableBold", d.tableBold)
      put("tableItalic", d.tableItalic)
      put("descTitle", d.descTitle)
      put("specsTableTitle", d.specsTableTitle)
      put("stockInLabel", d.stockInLabel)
      put("stockOutLabel", d.stockOutLabel)
      put("colorLabel", d.colorLabel)
      put("sizeLabel", d.sizeLabel)
      put("sizeChartLabel", d.sizeChartLabel)
      put("qtyLabel", d.qtyLabel)
      put("wishlistSaveLabel", d.wishlistSaveLabel)
      put("wishlistSavedLabel", d.wishlistSavedLabel)
      put("sizeGuideBtnLabel", d.sizeGuideBtnLabel)
      put("qrBtnLabel", d.qrBtnLabel)
      put("addToCartLabel", d.addToCartLabel)
      put("reviewsTitle", d.reviewsTitle)
      put("writeReviewBtnLabel", d.writeReviewBtnLabel)
      put("sectionOrder", JSONArray(d.sectionOrder))
      put("hiddenSections", JSONArray(d.hiddenSections))
    }

    val a = pc.addProductPage
    val aObj = JSONObject().apply {
      put("pageBgColor", a.pageBgColor)
      put("topBarBgColor", a.topBarBgColor)
      put("topBarTextColor", a.topBarTextColor)
      put("blockBgColor", a.blockBgColor)
      put("blockBorderColor", a.blockBorderColor)
      put("accentColor", a.accentColor)
      put("labelTextColor", a.labelTextColor)
      put("subTextColor", a.subTextColor)
      put("inputBgColor", a.inputBgColor)
      put("inputBorderColor", a.inputBorderColor)
      put("inputTextColor", a.inputTextColor)
      put("tableHeaderBg", a.tableHeaderBg)
      put("tableHeaderText", a.tableHeaderText)
      put("tableBgColor", a.tableBgColor)
      put("tableTextColor", a.tableTextColor)
      put("tableBorderColor", a.tableBorderColor)
      put("publishBtnBg", a.publishBtnBg)
      put("publishBtnText", a.publishBtnText)
      put("draftBtnBg", a.draftBtnBg)
      put("draftBtnText", a.draftBtnText)
      put("draftBtnBorder", a.draftBtnBorder)
      put("fontFamily", a.fontFamily)
      put("apNormalFontV1", a.apNormalFontV1)
      put("headingSize", a.headingSize)
      put("labelSize", a.labelSize)
      put("labelBold", a.labelBold)
      put("labelItalic", a.labelItalic)
      put("inputSize", a.inputSize)
      put("inputBold", a.inputBold)
      put("inputItalic", a.inputItalic)
      put("buttonSize", a.buttonSize)
      put("buttonBold", a.buttonBold)
      put("cardRadiusPx", a.cardRadiusPx)
      put("borderWidthPx", a.borderWidthPx)
      put("addTitle", a.addTitle)
      put("editTitle", a.editTitle)
      put("imageLabel", a.imageLabel)
      put("nameLabel", a.nameLabel)
      put("categoryLabel", a.categoryLabel)
      put("videoLabel", a.videoLabel)
      put("brandLabel", a.brandLabel)
      put("attributesLabel", a.attributesLabel)
      put("variantsLabel", a.variantsLabel)
      put("priceLabel", a.priceLabel)
      put("stockLabel", a.stockLabel)
      put("availabilityLabel", a.availabilityLabel)
      put("specialPriceLabel", a.specialPriceLabel)
      put("shippingLabel", a.shippingLabel)
      put("warrantyLabel", a.warrantyLabel)
      put("descriptionLabel", a.descriptionLabel)
      put("highlightsLabel", a.highlightsLabel)
      put("publishBtnLabel", a.publishBtnLabel)
      put("draftBtnLabel", a.draftBtnLabel)
      put("blockOrder", JSONArray(a.blockOrder))
      put("hiddenBlocks", JSONArray(a.hiddenBlocks))
      put("enableAiHelper", a.enableAiHelper)
      put("showChannelsStrip", a.showChannelsStrip)
      put("aiSectionTitle", a.aiSectionTitle)
      put("aiTrustPoints", a.aiTrustPoints)
      put("aiToneStyle", a.aiToneStyle)
      put("aiClosingCta", a.aiClosingCta)
      put("aiExtraPrompt", a.aiExtraPrompt)
    }

    val m = pc.master
    val mObj = JSONObject().apply {
      put("globalFontFamily", m.globalFontFamily)
      put("highContrastMode", m.highContrastMode)
      put("showSpecsTableOnDetails", m.showSpecsTableOnDetails)
      put("showStockOnDetails", m.showStockOnDetails)
      put("showWishlistOnDetails", m.showWishlistOnDetails)
      put("showSizeGuideOnDetails", m.showSizeGuideOnDetails)
      put("showQrOnDetails", m.showQrOnDetails)
      put("showReviewsOnDetails", m.showReviewsOnDetails)
      put("cardHoverScaleEnabled", m.cardHoverScaleEnabled)
      put("currencySymbol", m.currencySymbol)
    }

    val pp = pc.profilePage
    val ppObj = JSONObject().apply {
      put("pageBgColor", pp.pageBgColor)
      put("heroBgStart", pp.heroBgStart)
      put("heroBgEnd", pp.heroBgEnd)
      put("heroBorderColor", pp.heroBorderColor)
      put("heroTextColor", pp.heroTextColor)
      put("heroSubTextColor", pp.heroSubTextColor)
      put("kpiCardBg", pp.kpiCardBg)
      put("kpiCardBorder", pp.kpiCardBorder)
      put("kpiLabelColor", pp.kpiLabelColor)
      put("kpiValueColor", pp.kpiValueColor)
      put("cardBgColor", pp.cardBgColor)
      put("cardInnerBgColor", pp.cardInnerBgColor)
      put("cardBorderColor", pp.cardBorderColor)
      put("headingColor", pp.headingColor)
      put("bodyTextColor", pp.bodyTextColor)
      put("accentColor", pp.accentColor)
      put("primaryBtnBg", pp.primaryBtnBg)
      put("primaryBtnText", pp.primaryBtnText)
      put("secondaryBtnBg", pp.secondaryBtnBg)
      put("secondaryBtnText", pp.secondaryBtnText)
      put("secondaryBtnBorder", pp.secondaryBtnBorder)
      put("tabActiveBg", pp.tabActiveBg)
      put("tabActiveText", pp.tabActiveText)
      put("tabInactiveBg", pp.tabInactiveBg)
      put("tabInactiveText", pp.tabInactiveText)
      put("cardRadiusPx", pp.cardRadiusPx)
      put("buttonRadiusPx", pp.buttonRadiusPx)
      put("borderWidthPx", pp.borderWidthPx)
      put("fontFamily", pp.fontFamily)
      put("headingSize", pp.headingSize)
      put("headingBold", pp.headingBold)
      put("bodySize", pp.bodySize)
      put("buttonSize", pp.buttonSize)
      put("buttonBold", pp.buttonBold)
      put("pageBadgeTitle", pp.pageBadgeTitle)
      put("backBtnLabel", pp.backBtnLabel)
      put("guestTitle", pp.guestTitle)
      put("guestSubtitle", pp.guestSubtitle)
      put("heroChatBtnLabel", pp.heroChatBtnLabel)
      put("heroSettingsBtnLabel", pp.heroSettingsBtnLabel)
      put("heroLogoutBtnLabel", pp.heroLogoutBtnLabel)
      put("kpiWalletLabel", pp.kpiWalletLabel)
      put("kpiPointsLabel", pp.kpiPointsLabel)
      put("kpiCashValueLabel", pp.kpiCashValueLabel)
      put("kpiOrdersLabel", pp.kpiOrdersLabel)
      put("kpiAddressLabel", pp.kpiAddressLabel)
      put("tabOverviewLabel", pp.tabOverviewLabel)
      put("tabOrdersLabel", pp.tabOrdersLabel)
      put("tabWalletLabel", pp.tabWalletLabel)
      put("tabAddressLabel", pp.tabAddressLabel)
      put("tabLoyaltyLabel", pp.tabLoyaltyLabel)
      put("tabSpinLabel", pp.tabSpinLabel)
      put("tabSettingsLabel", pp.tabSettingsLabel)
      put("walletNoticeText", pp.walletNoticeText)
      put("announcementEnabled", pp.announcementEnabled)
      put("announcementTitle", pp.announcementTitle)
      put("announcementText", pp.announcementText)
      put("announcementBg", pp.announcementBg)
      put("announcementTextColor", pp.announcementTextColor)
      put("announcementBorderColor", pp.announcementBorderColor)
      put("showHeroBanner", pp.showHeroBanner)
      put("showKpiStrip", pp.showKpiStrip)
      put("showSpinTab", pp.showSpinTab)
      put("overviewBlockOrder", JSONArray(pp.overviewBlockOrder))
      put("hiddenOverviewBlocks", JSONArray(pp.hiddenOverviewBlocks))
      put("customBlocks", JSONArray().apply {
        pp.customBlocks.forEach { b ->
          put(JSONObject().apply {
            put("id", b.id)
            put("title", b.title)
            put("badge", b.badge)
            put("body", b.body)
            put("buttonText", b.buttonText)
            put("buttonAction", b.buttonAction)
            put("buttonUrl", b.buttonUrl)
            put("placement", b.placement)
            put("bgColor", b.bgColor)
            put("borderColor", b.borderColor)
            put("titleColor", b.titleColor)
            put("textColor", b.textColor)
            put("buttonBg", b.buttonBg)
            put("buttonTextColor", b.buttonTextColor)
            put("enabled", b.enabled)
          })
        }
      })
      put("customButtons", JSONArray().apply {
        pp.customButtons.forEach { btn ->
          put(JSONObject().apply {
            put("id", btn.id)
            put("icon", btn.icon)
            put("label", btn.label)
            put("actionType", btn.actionType)
            put("url", btn.url)
            put("bgColor", btn.bgColor)
            put("textColor", btn.textColor)
            put("borderColor", btn.borderColor)
            put("enabled", btn.enabled)
          })
        }
      })
    }

    return JSONObject().apply {
      put("detailPage", dObj)
      put("addProductPage", aObj)
      put("master", mObj)
      put("homePage", HomePageConfigJson.toJsonObject(pc.homePage))
      put("profilePage", ppObj)
    }
  }

  private fun parseStringList(arr: JSONArray?, fallback: List<String>): List<String> {
    if (arr == null) return fallback
    val out = mutableListOf<String>()
    for (i in 0 until arr.length()) {
      val item = arr.optString(i).trim()
      if (item.isNotBlank() && !out.contains(item)) out.add(item)
    }
    return out
  }

  fun fromJsonObject(obj: JSONObject?): PageConfiguration {
    if (obj == null) return PageConfiguration()
    val defD = DetailPageConfig()
    val dObj = obj.optJSONObject("detailPage")
    val detail = if (dObj != null) {
      val rawOrder = parseStringList(dObj.optJSONArray("sectionOrder"), defD.sectionOrder)
      val mergedOrder = (rawOrder + defD.sectionOrder.filterNot { rawOrder.contains(it) }).distinct()
      DetailPageConfig(
        backdropColor = dObj.optString("backdropColor", defD.backdropColor),
        modalBgColor = dObj.optString("modalBgColor", defD.modalBgColor),
        headerBgColor = dObj.optString("headerBgColor", defD.headerBgColor),
        headerTextColor = dObj.optString("headerTextColor", defD.headerTextColor),
        skuTextColor = dObj.optString("skuTextColor", defD.skuTextColor),
        priceColor = dObj.optString("priceColor", defD.priceColor),
        regularPriceColor = dObj.optString("regularPriceColor", defD.regularPriceColor),
        stockInColor = dObj.optString("stockInColor", defD.stockInColor),
        stockOutColor = dObj.optString("stockOutColor", defD.stockOutColor),
        descBlockBg = dObj.optString("descBlockBg", defD.descBlockBg),
        descBlockBorder = dObj.optString("descBlockBorder", defD.descBlockBorder),
        descHeadingColor = dObj.optString("descHeadingColor", defD.descHeadingColor),
        descTextColor = dObj.optString("descTextColor", defD.descTextColor),
        variantBlockBg = dObj.optString("variantBlockBg", defD.variantBlockBg),
        variantBlockBorder = dObj.optString("variantBlockBorder", defD.variantBlockBorder),
        variantLabelColor = dObj.optString("variantLabelColor", defD.variantLabelColor),
        variantChipBg = dObj.optString("variantChipBg", defD.variantChipBg),
        variantChipText = dObj.optString("variantChipText", defD.variantChipText),
        variantChipBorder = dObj.optString("variantChipBorder", defD.variantChipBorder),
        variantActiveBg = dObj.optString("variantActiveBg", defD.variantActiveBg),
        variantActiveText = dObj.optString("variantActiveText", defD.variantActiveText),
        variantSizeActiveBg = dObj.optString("variantSizeActiveBg", defD.variantSizeActiveBg),
        tableHeaderBg = dObj.optString("tableHeaderBg", defD.tableHeaderBg),
        tableHeaderText = dObj.optString("tableHeaderText", defD.tableHeaderText),
        tableBgColor = dObj.optString("tableBgColor", defD.tableBgColor),
        tableAltRowBg = dObj.optString("tableAltRowBg", defD.tableAltRowBg),
        tableTextColor = dObj.optString("tableTextColor", defD.tableTextColor),
        tableBorderColor = dObj.optString("tableBorderColor", defD.tableBorderColor),
        qtyBlockBg = dObj.optString("qtyBlockBg", defD.qtyBlockBg),
        qtyBlockBorder = dObj.optString("qtyBlockBorder", defD.qtyBlockBorder),
        qtyBtnBg = dObj.optString("qtyBtnBg", defD.qtyBtnBg),
        qtyBtnText = dObj.optString("qtyBtnText", defD.qtyBtnText),
        wishlistBtnBg = dObj.optString("wishlistBtnBg", defD.wishlistBtnBg),
        wishlistBtnText = dObj.optString("wishlistBtnText", defD.wishlistBtnText),
        wishlistBtnBorder = dObj.optString("wishlistBtnBorder", defD.wishlistBtnBorder),
        sizeGuideBtnBg = dObj.optString("sizeGuideBtnBg", defD.sizeGuideBtnBg),
        sizeGuideBtnText = dObj.optString("sizeGuideBtnText", defD.sizeGuideBtnText),
        sizeGuideBtnBorder = dObj.optString("sizeGuideBtnBorder", defD.sizeGuideBtnBorder),
        qrBtnBg = dObj.optString("qrBtnBg", defD.qrBtnBg),
        qrBtnText = dObj.optString("qrBtnText", defD.qrBtnText),
        qrBtnBorder = dObj.optString("qrBtnBorder", defD.qrBtnBorder),
        addToCartBtnBg = dObj.optString("addToCartBtnBg", defD.addToCartBtnBg),
        addToCartBtnBgEnd = dObj.optString("addToCartBtnBgEnd", defD.addToCartBtnBgEnd),
        addToCartBtnText = dObj.optString("addToCartBtnText", defD.addToCartBtnText),
        reviewSectionBg = dObj.optString("reviewSectionBg", defD.reviewSectionBg),
        reviewSectionBorder = dObj.optString("reviewSectionBorder", defD.reviewSectionBorder),
        reviewCardBg = dObj.optString("reviewCardBg", defD.reviewCardBg),
        reviewCardBorder = dObj.optString("reviewCardBorder", defD.reviewCardBorder),
        reviewHeadingColor = dObj.optString("reviewHeadingColor", defD.reviewHeadingColor),
        reviewTextColor = dObj.optString("reviewTextColor", defD.reviewTextColor),
        reviewBtnBg = dObj.optString("reviewBtnBg", defD.reviewBtnBg),
        reviewBtnText = dObj.optString("reviewBtnText", defD.reviewBtnText),
        reviewBtnBorder = dObj.optString("reviewBtnBorder", defD.reviewBtnBorder),
        cardRadiusPx = dObj.optInt("cardRadiusPx", defD.cardRadiusPx).coerceIn(0, 32),
        buttonRadiusPx = dObj.optInt("buttonRadiusPx", defD.buttonRadiusPx).coerceIn(0, 50),
        borderWidthPx = dObj.optInt("borderWidthPx", defD.borderWidthPx).coerceIn(0, 4),
        cardShadow = dObj.optString("cardShadow", defD.cardShadow),
        fontFamily = dObj.optString("fontFamily", defD.fontFamily),
        titleSize = dObj.optInt("titleSize", defD.titleSize).coerceIn(12, 32),
        titleBold = dObj.optBoolean("titleBold", defD.titleBold),
        titleItalic = dObj.optBoolean("titleItalic", defD.titleItalic),
        descSize = dObj.optInt("descSize", defD.descSize).coerceIn(10, 24),
        descBold = dObj.optBoolean("descBold", defD.descBold),
        descItalic = dObj.optBoolean("descItalic", defD.descItalic),
        headingSize = dObj.optInt("headingSize", defD.headingSize).coerceIn(10, 24),
        headingBold = dObj.optBoolean("headingBold", defD.headingBold),
        headingItalic = dObj.optBoolean("headingItalic", defD.headingItalic),
        buttonSize = dObj.optInt("buttonSize", defD.buttonSize).coerceIn(10, 22),
        buttonBold = dObj.optBoolean("buttonBold", defD.buttonBold),
        buttonItalic = dObj.optBoolean("buttonItalic", defD.buttonItalic),
        tableSize = dObj.optInt("tableSize", defD.tableSize).coerceIn(9, 20),
        tableBold = dObj.optBoolean("tableBold", defD.tableBold),
        tableItalic = dObj.optBoolean("tableItalic", defD.tableItalic),
        descTitle = dObj.optString("descTitle", defD.descTitle),
        specsTableTitle = dObj.optString("specsTableTitle", defD.specsTableTitle),
        stockInLabel = dObj.optString("stockInLabel", defD.stockInLabel),
        stockOutLabel = dObj.optString("stockOutLabel", defD.stockOutLabel),
        colorLabel = dObj.optString("colorLabel", defD.colorLabel),
        sizeLabel = dObj.optString("sizeLabel", defD.sizeLabel),
        sizeChartLabel = dObj.optString("sizeChartLabel", defD.sizeChartLabel),
        qtyLabel = dObj.optString("qtyLabel", defD.qtyLabel),
        wishlistSaveLabel = dObj.optString("wishlistSaveLabel", defD.wishlistSaveLabel),
        wishlistSavedLabel = dObj.optString("wishlistSavedLabel", defD.wishlistSavedLabel),
        sizeGuideBtnLabel = dObj.optString("sizeGuideBtnLabel", defD.sizeGuideBtnLabel),
        qrBtnLabel = dObj.optString("qrBtnLabel", defD.qrBtnLabel),
        addToCartLabel = dObj.optString("addToCartLabel", defD.addToCartLabel),
        reviewsTitle = dObj.optString("reviewsTitle", defD.reviewsTitle),
        writeReviewBtnLabel = dObj.optString("writeReviewBtnLabel", defD.writeReviewBtnLabel),
        sectionOrder = mergedOrder,
        hiddenSections = parseStringList(dObj.optJSONArray("hiddenSections"), defD.hiddenSections)
      )
    } else defD

    val defA = AddProductPageConfig()
    val aObj = obj.optJSONObject("addProductPage")
    val addProd = if (aObj != null) {
      val rawBlocks = parseStringList(aObj.optJSONArray("blockOrder"), defA.blockOrder)
      val mergedBlocks = (rawBlocks + defA.blockOrder.filterNot { rawBlocks.contains(it) }).distinct()
      AddProductPageConfig(
        pageBgColor = aObj.optString("pageBgColor", defA.pageBgColor),
        topBarBgColor = aObj.optString("topBarBgColor", defA.topBarBgColor),
        topBarTextColor = aObj.optString("topBarTextColor", defA.topBarTextColor),
        blockBgColor = aObj.optString("blockBgColor", defA.blockBgColor),
        blockBorderColor = aObj.optString("blockBorderColor", defA.blockBorderColor),
        accentColor = aObj.optString("accentColor", defA.accentColor),
        labelTextColor = aObj.optString("labelTextColor", defA.labelTextColor),
        subTextColor = aObj.optString("subTextColor", defA.subTextColor),
        inputBgColor = aObj.optString("inputBgColor", defA.inputBgColor),
        inputBorderColor = aObj.optString("inputBorderColor", defA.inputBorderColor),
        inputTextColor = aObj.optString("inputTextColor", defA.inputTextColor),
        tableHeaderBg = aObj.optString("tableHeaderBg", defA.tableHeaderBg),
        tableHeaderText = aObj.optString("tableHeaderText", defA.tableHeaderText),
        tableBgColor = aObj.optString("tableBgColor", defA.tableBgColor),
        tableTextColor = aObj.optString("tableTextColor", defA.tableTextColor),
        tableBorderColor = aObj.optString("tableBorderColor", defA.tableBorderColor),
        publishBtnBg = aObj.optString("publishBtnBg", defA.publishBtnBg),
        publishBtnText = aObj.optString("publishBtnText", defA.publishBtnText),
        draftBtnBg = aObj.optString("draftBtnBg", defA.draftBtnBg),
        draftBtnText = aObj.optString("draftBtnText", defA.draftBtnText),
        draftBtnBorder = aObj.optString("draftBtnBorder", defA.draftBtnBorder),
        fontFamily = run {
          val rawF = aObj.optString("fontFamily", defA.fontFamily)
          val normDone = aObj.optBoolean("apNormalFontV1", false)
          val serifFonts = setOf("serif", "playfair display", "noto serif bengali", "tiro bangla")
          if (!normDone && serifFonts.contains(rawF.trim().lowercase())) defA.fontFamily else rawF
        },
        apNormalFontV1 = true,
        headingSize = aObj.optInt("headingSize", defA.headingSize).coerceIn(12, 26),
        labelSize = aObj.optInt("labelSize", defA.labelSize).coerceIn(10, 22),
        labelBold = aObj.optBoolean("labelBold", defA.labelBold),
        labelItalic = aObj.optBoolean("labelItalic", defA.labelItalic),
        inputSize = aObj.optInt("inputSize", defA.inputSize).coerceIn(10, 20),
        inputBold = aObj.optBoolean("inputBold", defA.inputBold),
        inputItalic = aObj.optBoolean("inputItalic", defA.inputItalic),
        buttonSize = aObj.optInt("buttonSize", defA.buttonSize).coerceIn(10, 22),
        buttonBold = aObj.optBoolean("buttonBold", defA.buttonBold),
        cardRadiusPx = aObj.optInt("cardRadiusPx", defA.cardRadiusPx).coerceIn(0, 32),
        borderWidthPx = aObj.optInt("borderWidthPx", defA.borderWidthPx).coerceIn(0, 4),
        addTitle = aObj.optString("addTitle", defA.addTitle),
        editTitle = aObj.optString("editTitle", defA.editTitle),
        imageLabel = aObj.optString("imageLabel", defA.imageLabel),
        nameLabel = aObj.optString("nameLabel", defA.nameLabel),
        categoryLabel = aObj.optString("categoryLabel", defA.categoryLabel),
        videoLabel = aObj.optString("videoLabel", defA.videoLabel),
        brandLabel = aObj.optString("brandLabel", defA.brandLabel),
        attributesLabel = aObj.optString("attributesLabel", defA.attributesLabel),
        variantsLabel = aObj.optString("variantsLabel", defA.variantsLabel),
        priceLabel = aObj.optString("priceLabel", defA.priceLabel),
        stockLabel = aObj.optString("stockLabel", defA.stockLabel),
        availabilityLabel = aObj.optString("availabilityLabel", defA.availabilityLabel),
        specialPriceLabel = aObj.optString("specialPriceLabel", defA.specialPriceLabel),
        shippingLabel = aObj.optString("shippingLabel", defA.shippingLabel),
        warrantyLabel = aObj.optString("warrantyLabel", defA.warrantyLabel),
        descriptionLabel = aObj.optString("descriptionLabel", defA.descriptionLabel),
        highlightsLabel = aObj.optString("highlightsLabel", defA.highlightsLabel),
        publishBtnLabel = aObj.optString("publishBtnLabel", defA.publishBtnLabel),
        draftBtnLabel = aObj.optString("draftBtnLabel", defA.draftBtnLabel),
        blockOrder = mergedBlocks,
        hiddenBlocks = parseStringList(aObj.optJSONArray("hiddenBlocks"), defA.hiddenBlocks),
        enableAiHelper = aObj.optBoolean("enableAiHelper", defA.enableAiHelper),
        showChannelsStrip = aObj.optBoolean("showChannelsStrip", defA.showChannelsStrip),
        aiSectionTitle = aObj.optString("aiSectionTitle", defA.aiSectionTitle).ifBlank { defA.aiSectionTitle },
        aiTrustPoints = aObj.optString("aiTrustPoints", defA.aiTrustPoints).ifBlank { defA.aiTrustPoints },
        aiToneStyle = aObj.optString("aiToneStyle", defA.aiToneStyle).ifBlank { defA.aiToneStyle },
        aiClosingCta = aObj.optString("aiClosingCta", defA.aiClosingCta),
        aiExtraPrompt = aObj.optString("aiExtraPrompt", defA.aiExtraPrompt)
      )
    } else defA

    val defM = MasterPageConfig()
    val mObj = obj.optJSONObject("master")
    val master = if (mObj != null) {
      MasterPageConfig(
        globalFontFamily = mObj.optString("globalFontFamily", defM.globalFontFamily),
        highContrastMode = mObj.optBoolean("highContrastMode", defM.highContrastMode),
        showSpecsTableOnDetails = mObj.optBoolean("showSpecsTableOnDetails", defM.showSpecsTableOnDetails),
        showStockOnDetails = mObj.optBoolean("showStockOnDetails", defM.showStockOnDetails),
        showWishlistOnDetails = mObj.optBoolean("showWishlistOnDetails", defM.showWishlistOnDetails),
        showSizeGuideOnDetails = mObj.optBoolean("showSizeGuideOnDetails", defM.showSizeGuideOnDetails),
        showQrOnDetails = mObj.optBoolean("showQrOnDetails", defM.showQrOnDetails),
        showReviewsOnDetails = mObj.optBoolean("showReviewsOnDetails", defM.showReviewsOnDetails),
        cardHoverScaleEnabled = mObj.optBoolean("cardHoverScaleEnabled", defM.cardHoverScaleEnabled),
        currencySymbol = mObj.optString("currencySymbol", defM.currencySymbol).ifBlank { "৳" }
      )
    } else defM

    val defPp = ProfilePageConfig()
    val ppObj = obj.optJSONObject("profilePage")
    val profilePage = if (ppObj != null) {
      val rawOrder = parseStringList(ppObj.optJSONArray("overviewBlockOrder"), defPp.overviewBlockOrder)
      val mergedOrder = (rawOrder + defPp.overviewBlockOrder.filterNot { rawOrder.contains(it) }).distinct()
      val customBlocksList = mutableListOf<ProfileCustomBlock>()
      val blkArr = ppObj.optJSONArray("customBlocks")
      if (blkArr != null) {
        for (i in 0 until blkArr.length()) {
          val bObj = blkArr.optJSONObject(i) ?: continue
          val defBlk = ProfileCustomBlock()
          customBlocksList.add(
            ProfileCustomBlock(
              id = bObj.optString("id", "blk_${i + 1}").ifBlank { "blk_${i + 1}" },
              title = bObj.optString("title", defBlk.title),
              badge = bObj.optString("badge", defBlk.badge),
              body = bObj.optString("body", defBlk.body),
              buttonText = bObj.optString("buttonText", defBlk.buttonText),
              buttonAction = bObj.optString("buttonAction", defBlk.buttonAction),
              buttonUrl = bObj.optString("buttonUrl", defBlk.buttonUrl),
              placement = bObj.optString("placement", defBlk.placement),
              bgColor = bObj.optString("bgColor", defBlk.bgColor),
              borderColor = bObj.optString("borderColor", defBlk.borderColor),
              titleColor = bObj.optString("titleColor", defBlk.titleColor),
              textColor = bObj.optString("textColor", defBlk.textColor),
              buttonBg = bObj.optString("buttonBg", defBlk.buttonBg),
              buttonTextColor = bObj.optString("buttonTextColor", defBlk.buttonTextColor),
              enabled = bObj.optBoolean("enabled", defBlk.enabled)
            )
          )
        }
      }
      val customBtnsList = mutableListOf<ProfileCustomButton>()
      val btnArr = ppObj.optJSONArray("customButtons")
      if (btnArr != null) {
        for (i in 0 until btnArr.length()) {
          val bObj = btnArr.optJSONObject(i) ?: continue
          val defBtn = ProfileCustomButton()
          customBtnsList.add(
            ProfileCustomButton(
              id = bObj.optString("id", "btn_${i + 1}").ifBlank { "btn_${i + 1}" },
              icon = bObj.optString("icon", defBtn.icon),
              label = bObj.optString("label", defBtn.label),
              actionType = bObj.optString("actionType", defBtn.actionType),
              url = bObj.optString("url", defBtn.url),
              bgColor = bObj.optString("bgColor", defBtn.bgColor),
              textColor = bObj.optString("textColor", defBtn.textColor),
              borderColor = bObj.optString("borderColor", defBtn.borderColor),
              enabled = bObj.optBoolean("enabled", defBtn.enabled)
            )
          )
        }
      }
      ProfilePageConfig(
        pageBgColor = ppObj.optString("pageBgColor", defPp.pageBgColor),
        heroBgStart = ppObj.optString("heroBgStart", defPp.heroBgStart),
        heroBgEnd = ppObj.optString("heroBgEnd", defPp.heroBgEnd),
        heroBorderColor = ppObj.optString("heroBorderColor", defPp.heroBorderColor),
        heroTextColor = ppObj.optString("heroTextColor", defPp.heroTextColor),
        heroSubTextColor = ppObj.optString("heroSubTextColor", defPp.heroSubTextColor),
        kpiCardBg = ppObj.optString("kpiCardBg", defPp.kpiCardBg),
        kpiCardBorder = ppObj.optString("kpiCardBorder", defPp.kpiCardBorder),
        kpiLabelColor = ppObj.optString("kpiLabelColor", defPp.kpiLabelColor),
        kpiValueColor = ppObj.optString("kpiValueColor", defPp.kpiValueColor),
        cardBgColor = ppObj.optString("cardBgColor", defPp.cardBgColor),
        cardInnerBgColor = ppObj.optString("cardInnerBgColor", defPp.cardInnerBgColor),
        cardBorderColor = ppObj.optString("cardBorderColor", defPp.cardBorderColor),
        headingColor = ppObj.optString("headingColor", defPp.headingColor),
        bodyTextColor = ppObj.optString("bodyTextColor", defPp.bodyTextColor),
        accentColor = ppObj.optString("accentColor", defPp.accentColor),
        primaryBtnBg = ppObj.optString("primaryBtnBg", defPp.primaryBtnBg),
        primaryBtnText = ppObj.optString("primaryBtnText", defPp.primaryBtnText),
        secondaryBtnBg = ppObj.optString("secondaryBtnBg", defPp.secondaryBtnBg),
        secondaryBtnText = ppObj.optString("secondaryBtnText", defPp.secondaryBtnText),
        secondaryBtnBorder = ppObj.optString("secondaryBtnBorder", defPp.secondaryBtnBorder),
        tabActiveBg = ppObj.optString("tabActiveBg", defPp.tabActiveBg),
        tabActiveText = ppObj.optString("tabActiveText", defPp.tabActiveText),
        tabInactiveBg = ppObj.optString("tabInactiveBg", defPp.tabInactiveBg),
        tabInactiveText = ppObj.optString("tabInactiveText", defPp.tabInactiveText),
        cardRadiusPx = ppObj.optInt("cardRadiusPx", defPp.cardRadiusPx).coerceIn(0, 32),
        buttonRadiusPx = ppObj.optInt("buttonRadiusPx", defPp.buttonRadiusPx).coerceIn(0, 32),
        borderWidthPx = ppObj.optInt("borderWidthPx", defPp.borderWidthPx).coerceIn(0, 4),
        fontFamily = ppObj.optString("fontFamily", defPp.fontFamily),
        headingSize = ppObj.optInt("headingSize", defPp.headingSize).coerceIn(13, 28),
        headingBold = ppObj.optBoolean("headingBold", defPp.headingBold),
        bodySize = ppObj.optInt("bodySize", defPp.bodySize).coerceIn(11, 18),
        buttonSize = ppObj.optInt("buttonSize", defPp.buttonSize).coerceIn(10, 18),
        buttonBold = ppObj.optBoolean("buttonBold", defPp.buttonBold),
        pageBadgeTitle = ppObj.optString("pageBadgeTitle", defPp.pageBadgeTitle),
        backBtnLabel = ppObj.optString("backBtnLabel", defPp.backBtnLabel),
        guestTitle = ppObj.optString("guestTitle", defPp.guestTitle),
        guestSubtitle = ppObj.optString("guestSubtitle", defPp.guestSubtitle),
        heroChatBtnLabel = ppObj.optString("heroChatBtnLabel", defPp.heroChatBtnLabel),
        heroSettingsBtnLabel = ppObj.optString("heroSettingsBtnLabel", defPp.heroSettingsBtnLabel),
        heroLogoutBtnLabel = ppObj.optString("heroLogoutBtnLabel", defPp.heroLogoutBtnLabel),
        kpiWalletLabel = ppObj.optString("kpiWalletLabel", defPp.kpiWalletLabel),
        kpiPointsLabel = ppObj.optString("kpiPointsLabel", defPp.kpiPointsLabel),
        kpiCashValueLabel = ppObj.optString("kpiCashValueLabel", defPp.kpiCashValueLabel),
        kpiOrdersLabel = ppObj.optString("kpiOrdersLabel", defPp.kpiOrdersLabel),
        kpiAddressLabel = ppObj.optString("kpiAddressLabel", defPp.kpiAddressLabel),
        tabOverviewLabel = ppObj.optString("tabOverviewLabel", defPp.tabOverviewLabel),
        tabOrdersLabel = ppObj.optString("tabOrdersLabel", defPp.tabOrdersLabel),
        tabWalletLabel = ppObj.optString("tabWalletLabel", defPp.tabWalletLabel),
        tabAddressLabel = ppObj.optString("tabAddressLabel", defPp.tabAddressLabel),
        tabLoyaltyLabel = ppObj.optString("tabLoyaltyLabel", defPp.tabLoyaltyLabel),
        tabSpinLabel = ppObj.optString("tabSpinLabel", defPp.tabSpinLabel),
        tabSettingsLabel = ppObj.optString("tabSettingsLabel", defPp.tabSettingsLabel),
        walletNoticeText = ppObj.optString("walletNoticeText", defPp.walletNoticeText),
        announcementEnabled = ppObj.optBoolean("announcementEnabled", defPp.announcementEnabled),
        announcementTitle = ppObj.optString("announcementTitle", defPp.announcementTitle),
        announcementText = ppObj.optString("announcementText", defPp.announcementText),
        announcementBg = ppObj.optString("announcementBg", defPp.announcementBg),
        announcementTextColor = ppObj.optString("announcementTextColor", defPp.announcementTextColor),
        announcementBorderColor = ppObj.optString("announcementBorderColor", defPp.announcementBorderColor),
        showHeroBanner = ppObj.optBoolean("showHeroBanner", defPp.showHeroBanner),
        showKpiStrip = ppObj.optBoolean("showKpiStrip", defPp.showKpiStrip),
        showSpinTab = ppObj.optBoolean("showSpinTab", defPp.showSpinTab),
        overviewBlockOrder = mergedOrder,
        hiddenOverviewBlocks = parseStringList(ppObj.optJSONArray("hiddenOverviewBlocks"), defPp.hiddenOverviewBlocks),
        customBlocks = customBlocksList,
        customButtons = customBtnsList
      )
    } else defPp

    return PageConfiguration(
      detailPage = detail,
      addProductPage = addProd,
      master = master,
      homePage = HomePageConfigJson.fromJsonObject(obj.optJSONObject("homePage")),
      profilePage = profilePage
    )
  }
}
