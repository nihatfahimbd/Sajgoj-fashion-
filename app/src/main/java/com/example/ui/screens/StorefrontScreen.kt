package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.foundation.horizontalScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.data.model.BannerItem
import com.example.data.model.BlockCustomStyle
import com.example.data.model.CartItem
import com.example.data.model.Category
import com.example.data.model.ComboPack
import com.example.data.model.Coupon
import com.example.data.model.HomePageConfig
import com.example.data.model.HomeSectionConfig
import com.example.data.model.Order
import com.example.data.model.Product
import com.example.data.model.ProductQuestion
import com.example.data.model.ReelItem
import com.example.data.model.StoreConfig
import com.example.data.model.StoreDesignConfig
import com.example.data.model.SupportChatFeedState
import com.example.data.model.SupportChatMessage
import com.example.data.model.SupportChatThread
import com.example.firebase.AuthUserSummary
import com.example.ui.ImageSearchState
import com.example.ui.ProductSortOption
import com.example.ui.components.AppImage
import com.example.ui.components.BannerCarousel
import com.example.ui.components.CompactProductCard
import com.example.ui.components.FreeFaqChatbotDialog
import com.example.ui.components.FullSectionCollectionDialog
import com.example.ui.components.ProductCard
import com.example.ui.components.ProductSortDropdown
import com.example.ui.components.ReelVideoPlayerDialog
import com.example.ui.components.StorefrontComboBlockCard
import com.example.ui.components.StorefrontCompactSearchStrip
import com.example.ui.components.StorefrontReelsBlockCard
import com.example.ui.components.VoucherCenterDialog
import com.example.ui.components.orderCategoriesByHomePage
import com.example.ui.components.resolveBlockCustomStyle
import com.example.ui.components.resolveBlockGridConfig
import com.example.ui.components.resolvePageFontFamily
import com.example.ui.sortStorefrontProducts
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AntiqueGoldDark
import com.example.ui.theme.BorderGold
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DarkEspresso
import com.example.ui.theme.NavyBlue
import com.example.ui.theme.RoyalMaroon
import com.example.ui.theme.parseColorHex

private val fallbackDefaultSections = listOf(
  HomeSectionConfig(id = "search_bar", type = "search_bar", title = "সার্চ ও ক্যাটাগরি বার", layout = "strip", displayStyle = "strip", columnsPerRow = 1, rowCount = 1, enabled = true),
  HomeSectionConfig(id = "top_banner", type = "top_banner", title = "হিরো ব্যানার ও স্লাইডার", layout = "banner", displayStyle = "banner", columnsPerRow = 1, rowCount = 1, enabled = true),
  HomeSectionConfig(id = "voucher_strip", type = "voucher_strip", title = "ভাউচার ডিসকাউন্ট কার্ড", layout = "strip", displayStyle = "strip", columnsPerRow = 1, rowCount = 1, enabled = true),
  HomeSectionConfig(id = "category_slider", type = "category_slider", title = "স্লাইডিং ক্যাটাগরি কার্ড", layout = "strip", displayStyle = "strip", columnsPerRow = 1, rowCount = 1, enabled = true),
  HomeSectionConfig(id = "new_products", type = "new_products", title = "নতুন প্রোডাক্ট", icon = "✨", badge = "NEW", layout = "slider3", columnsPerRow = 3, rowCount = 1, displayStyle = "slider", enabled = true, maxItems = 12),
  HomeSectionConfig(id = "hot_sale", type = "hot_sale", title = "Hot Sale", icon = "🔥", badge = "HOT 🔥", layout = "slider3", columnsPerRow = 3, rowCount = 1, displayStyle = "slider", enabled = true, maxItems = 12),
  HomeSectionConfig(id = "combo_packs", type = "combo_packs", title = "কম্বো প্যাক", icon = "🎁", badge = "COMBO", layout = "slider3", columnsPerRow = 3, rowCount = 1, displayStyle = "slider", enabled = true, maxItems = 12),
  HomeSectionConfig(id = "b2g1_offers", type = "b2g1_offers", title = "Buy 2 Get 1", icon = "🎉", badge = "BUY 2 GET 1", layout = "slider3", columnsPerRow = 3, rowCount = 1, displayStyle = "slider", enabled = true, maxItems = 12),
  HomeSectionConfig(id = "best_deals", type = "best_deals", title = "সেরা ডিল", icon = "⭐", badge = "সেরা ডিল", layout = "grid3x2", columnsPerRow = 3, rowCount = 2, displayStyle = "grid", enabled = true, maxItems = 6),
  HomeSectionConfig(id = "reels_showcase", type = "reels_showcase", title = "Product Reels", subtitle = "পন্যের ভিডিও দেখে অর্ডার করুন", icon = "🎬", badge = "", layout = "slider3", columnsPerRow = 3, rowCount = 1, displayStyle = "slider", enabled = true, maxItems = 3),
  HomeSectionConfig(id = "all_products", type = "all_products", title = "সব প্রোডাক্ট", icon = "🛍️", badge = "সকল পণ্য", layout = "grid3x3", columnsPerRow = 3, rowCount = 3, displayStyle = "grid", enabled = true, maxItems = 9),
  HomeSectionConfig(id = "google_map", type = "google_map", title = "স্টোর লোকেশন ম্যাপ", layout = "strip", displayStyle = "strip", columnsPerRow = 1, rowCount = 1, enabled = true),
  HomeSectionConfig(id = "footer_block", type = "footer_block", title = "ফুটার, ট্রাস্ট ব্যাজ ও কপিরাইট", layout = "strip", displayStyle = "strip", columnsPerRow = 1, rowCount = 1, enabled = true)
)

@Composable
fun StorefrontScreen(
  products: List<Product>,
  banners: List<BannerItem>,
  config: StoreConfig,
  categories: List<Category> = emptyList(),
  homeSections: List<HomeSectionConfig> = emptyList(),
  reels: List<ReelItem> = emptyList(),
  combos: List<ComboPack> = emptyList(),
  orders: List<Order> = emptyList(),
  coupons: List<Coupon> = emptyList(),
  productQuestions: List<ProductQuestion> = emptyList(),
  cartItemCount: Int = 0,
  cartItems: List<CartItem> = emptyList(),
  selectedCategory: String = "All",
  searchQuery: String = "",
  sortOption: ProductSortOption = ProductSortOption.DEFAULT,
  onCategorySelected: (String) -> Unit = {},
  onSortOptionSelected: (ProductSortOption) -> Unit = {},
  onResetFilters: () -> Unit = {},
  imageSearchState: ImageSearchState? = null,
  onClearImageSearch: () -> Unit = {},
  onSearchChange: (String) -> Unit = {},
  onVoiceSearchClick: () -> Unit = {},
  onImageSearchClick: () -> Unit = {},
  onScanClick: () -> Unit = {},
  scrollToTopTrigger: Int = 0,
  onProductClick: (Product) -> Unit,
  onAddToCart: (Product) -> Unit,
  onAddComboToCart: (ComboPack) -> Unit = {},
  onLikeReel: (String) -> Unit = {},
  onBannerClick: (BannerItem) -> Unit,
  onOpenAiStylist: () -> Unit = {},
  isShoppingAllMode: Boolean = false,
  onExitShoppingAllMode: () -> Unit = {},
  isOffersMode: Boolean = false,
  onExitOffersMode: () -> Unit = {},
  onOpenShopping: () -> Unit = {},
  openOffersTrigger: Int = 0,
  onOffersVisibilityChange: (Boolean) -> Unit = {},
  authUser: AuthUserSummary? = null,
  isAuthBusy: Boolean = false,
  supportThreadState: SupportChatFeedState<SupportChatThread?> = SupportChatFeedState.Idle,
  supportMessagesState: SupportChatFeedState<List<SupportChatMessage>> = SupportChatFeedState.Idle,
  customerUnreadSupportCount: Int = 0,
  isSendingSupportChat: Boolean = false,
  onGoogleSignIn: () -> Unit = {},
  onSendSupportMessage: (String, String) -> Unit = { _, _ -> },
  onMarkSupportRead: () -> Unit = {},
  incomingPolicyTopic: String? = null,
  onClearIncomingPolicyTopic: () -> Unit = {},
  onOpenFooterTopic: (String) -> Unit = {},
  wishlistIdsOverride: Set<String>? = null,
  onToggleWishlistOverride: ((String) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val listState = rememberLazyListState()
  var showVoucherCenter by remember { mutableStateOf(false) }
  var voucherCenterTab by remember { mutableStateOf("all") }
  var collectedVoucherIds by remember { mutableStateOf(setOf<String>()) }
  var expandedSectionIds by remember { mutableStateOf(setOf<String>()) }
  var collectionDialogSection by remember { mutableStateOf<HomeSectionConfig?>(null) }
  var activeReelForPlayback by remember { mutableStateOf<ReelItem?>(null) }
  var allProductsInlineCat by remember { mutableStateOf("All") }
  var shoppingInlineCat by remember { mutableStateOf("All") }
  var localWishlistIds by remember { mutableStateOf(setOf<String>()) }
  val wishlistIds = wishlistIdsOverride ?: localWishlistIds
  var showFaqChatbot by remember { mutableStateOf(false) }
  val design = config.design
  val hp = config.pageConfig.homePage

  LaunchedEffect(openOffersTrigger) {
    if (openOffersTrigger > 0) {
      voucherCenterTab = "all"
      showVoucherCenter = true
    }
  }

  LaunchedEffect(incomingPolicyTopic) {
    if (!incomingPolicyTopic.isNullOrBlank()) {
      onOpenFooterTopic(incomingPolicyTopic)
      onClearIncomingPolicyTopic()
    }
  }

  LaunchedEffect(showVoucherCenter) {
    onOffersVisibilityChange(showVoucherCenter)
  }

  BackHandler(enabled = showFaqChatbot) {
    showFaqChatbot = false
  }
  BackHandler(enabled = (isShoppingAllMode || isOffersMode) && !showFaqChatbot && !showVoucherCenter) {
    if (isOffersMode) onExitOffersMode() else onExitShoppingAllMode()
  }
  val toggleWishlist: (String) -> Unit = { pid ->
    if (onToggleWishlistOverride != null) {
      onToggleWishlistOverride(pid)
    } else {
      localWishlistIds = if (localWishlistIds.contains(pid)) localWishlistIds - pid else localWishlistIds + pid
    }
  }

  val isFilteredMode = selectedCategory != "All" ||
    searchQuery.isNotBlank() ||
    imageSearchState != null ||
    sortOption != ProductSortOption.DEFAULT
  val activeStorefrontProducts = remember(products) {
    products.filter { !it.isDraft && it.enabledForWeb }
  }
  val sortedDisplayProducts = remember(activeStorefrontProducts, sortOption) {
    sortStorefrontProducts(activeStorefrontProducts, sortOption)
  }
  val allSections = remember(homeSections) {
    if (homeSections.isNotEmpty()) homeSections else fallbackDefaultSections
  }
  val activeSections = remember(allSections) {
    allSections.filter { it.enabled }
  }
  val hasSearchBarSection = remember(allSections) {
    allSections.any { it.type == "search_bar" }
  }
  val hasMapSection = remember(allSections) {
    allSections.any { it.type == "google_map" }
  }
  val hasFooterSection = remember(allSections) {
    allSections.any { it.type == "footer_block" }
  }
  val mapSectionEnabled = remember(allSections) {
    allSections.find { it.type == "google_map" }?.enabled ?: true
  }
  val footerSectionEnabled = remember(allSections) {
    allSections.find { it.type == "footer_block" }?.enabled ?: true
  }
  val mapRenderedInFooter = footerSectionEnabled && (hp.showFooterMain || hp.showTrustBadges || hp.showCopyrightBar)
  val searchBarIsPinnedTop = activeSections.firstOrNull()?.type == "search_bar"

  // Group top hero blocks so Banner -> Voucher -> Category keep their tight 4.dp vertical spacing
  val groupedBlocks = remember(activeSections) {
    val result = mutableListOf<List<HomeSectionConfig>>()
    val heroTypes = setOf("top_banner", "voucher_strip", "category_slider")
    var i = 0
    while (i < activeSections.size) {
      if (activeSections[i].type in heroTypes) {
        val group = mutableListOf<HomeSectionConfig>()
        while (i < activeSections.size && activeSections[i].type in heroTypes) {
          group.add(activeSections[i])
          i++
        }
        result.add(group)
      } else {
        result.add(listOf(activeSections[i]))
        i++
      }
    }
    result
  }

  LaunchedEffect(scrollToTopTrigger, isShoppingAllMode, isOffersMode) {
    if (scrollToTopTrigger > 0 || isShoppingAllMode || isOffersMode) {
      expandedSectionIds = emptySet()
      if (isShoppingAllMode) {
        shoppingInlineCat = "All"
      }
      listState.animateScrollToItem(0)
    }
  }

  LaunchedEffect(imageSearchState) {
    if (imageSearchState != null) {
      listState.animateScrollToItem(0)
    }
  }

  fun openWhatsApp() {
    try {
      val cleanNumber = config.whatsapp.replace("+", "").replace("-", "")
      val uri = Uri.parse("https://api.whatsapp.com/send?phone=$cleanNumber&text=আসসালামু%20আলাইকুম,%20আমি%20সজগোজ%20ফ্যাশন%20থেকে%20অর্ডার%20করতে%20চাই।")
      context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (_: Exception) {
      val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${config.phone}"))
      context.startActivity(dialIntent)
    }
  }

  fun resolveSectionProducts(section: HomeSectionConfig): List<Product> {
    val activeProducts = products.filter { !it.isDraft && it.enabledForWeb }
    return when (section.type) {
      "new_products" -> {
        val pinned = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        val rest = activeProducts
          .filter { p -> section.productIds.none { it == p.id } }
          .sortedByDescending { it.createdAt }
        (pinned + rest)
      }
      "hot_sale" -> {
        val idSet = section.productIds.toSet()
        val picked = activeProducts.filter { it.isHotSale || idSet.contains(it.id) }
        if (picked.isNotEmpty()) picked else activeProducts.take(6)
      }
      "b2g1_offers" -> {
        val b2g1 = config.b2g1
        if (!b2g1.enabled || b2g1.eligibleProductIds.isEmpty()) {
          emptyList()
        } else {
          b2g1.eligibleProductIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        }
      }
      "best_deals" -> {
        val idSet = section.productIds.toSet()
        val pinned = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        val dealMarked = activeProducts.filter { it.isBestDeal && !idSet.contains(it.id) }
        val chosenIds = (pinned + dealMarked).map { it.id }.toSet()
        val extras = activeProducts.filterNot { chosenIds.contains(it.id) }.sortedByDescending { it.rating }
        val combined = pinned + dealMarked + extras
        if (combined.isNotEmpty()) combined else activeProducts
      }
      "all_products" -> {
        // Round-robin interleave across ALL categories so every category appears on first view
        val baseList = if (section.productIds.isNotEmpty()) {
          val idSet = section.productIds.toSet()
          val pinned = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
          pinned + activeProducts.filterNot { idSet.contains(it.id) }
        } else {
          val byCategory = activeProducts.groupBy { it.category.trim().ifBlank { "অন্যান্য" } }
          val buckets = byCategory.values.map { it.toMutableList() }
          buildList {
            var remaining = true
            while (remaining) {
              remaining = false
              buckets.forEach { bucket ->
                if (bucket.isNotEmpty()) {
                  add(bucket.removeAt(0))
                  remaining = true
                }
              }
            }
          }
        }
        if (allProductsInlineCat == "All") baseList
        else baseList.filter { it.category.equals(allProductsInlineCat, ignoreCase = true) }
      }
      "category_products" -> {
        val cat = section.categoryName.trim()
        val byCat = if (cat.isBlank() || cat == "All") {
          activeProducts
        } else {
          activeProducts.filter {
            it.category.equals(cat, ignoreCase = true) ||
              it.category.contains(cat, ignoreCase = true) ||
              cat.contains(it.category, ignoreCase = true)
          }
        }
        val extra = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        (extra + byCat).distinctBy { it.id }
      }
      "offer_custom_products" -> {
        val pinned = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        if (pinned.isNotEmpty()) pinned
        else {
          val discounted = activeProducts.filter { (it.regularPrice > it.price && it.price > 0) || it.offerPrice > 0 || it.isBestDeal }
          if (discounted.isNotEmpty()) discounted else activeProducts.take(6)
        }
      }
      "custom_products" -> {
        val pinned = section.productIds.mapNotNull { pid -> activeProducts.find { it.id == pid } }
        if (pinned.isNotEmpty()) pinned else activeProducts.take(6)
      }
      else -> activeProducts
    }
  }

  val pageModifier = if (design.useCustomPageBg) {
    val startCol = parseColorHex(design.pageBgStart, CreamBackground)
    val endCol = parseColorHex(design.pageBgEnd, CreamSurface)
    modifier
      .fillMaxSize()
      .background(Brush.verticalGradient(listOf(startCol, endCol)))
  } else {
    modifier.fillMaxSize()
  }

  Box(modifier = pageModifier) {
    LazyColumn(
      state = listState,
      contentPadding = PaddingValues(start = 10.dp, end = 10.dp, top = 4.dp, bottom = 152.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
      modifier = Modifier
        .fillMaxSize()
        .testTag("storefront_grid")
    ) {
      if (isFilteredMode) {
        // Show Hero / Categories concisely at top when browsing category or searching
        if (imageSearchState != null) {
          item {
            ImageSearchResultBanner(
              imageSearchState = imageSearchState,
              matchCount = products.size,
              onClearImageSearch = onClearImageSearch
            )
          }
        }

        if (categories.isNotEmpty() && hp.showCategorySlider) {
          item {
            CategorySliderCard(
              categories = categories,
              selectedCategory = selectedCategory,
              homePage = hp,
              onCategorySelected = onCategorySelected
            )
          }
        }

        item {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 2.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = when {
                    imageSearchState != null -> "🖼️ ছবির সাথে মিল পাওয়া পণ্য"
                    searchQuery.isNotBlank() -> "🔍 \"$searchQuery\" এর ফলাফল"
                    selectedCategory != "All" -> "🏷️ $selectedCategory কালেকশন"
                    else -> "✨ ${sortOption.label}"
                  },
                  fontSize = 16.sp,
                  fontWeight = FontWeight.Bold,
                  color = RoyalMaroon,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = "মোট ${sortedDisplayProducts.size} টি প্রিমিয়াম পণ্য পাওয়া গেছে",
                  fontSize = 11.sp,
                  color = AntiqueGoldDark
                )
              }

              Surface(
                shape = RoundedCornerShape(12.dp),
                color = CreamSurface,
                border = BorderStroke(1.dp, BorderGold),
                modifier = Modifier
                  .clickable { onResetFilters() }
                  .testTag("reset_filter_pill")
              ) {
                Text(
                  text = "✕ সব দেখুন",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = RoyalMaroon,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
              }
            }

            StorefrontCatalogSortBar(
              productCount = sortedDisplayProducts.size,
              sortOption = sortOption,
              onSortOptionSelected = onSortOptionSelected
            )
          }
        }

        if (sortedDisplayProducts.isEmpty()) {
          item {
            EmptySearchResultBox()
          }
        } else {
          items(sortedDisplayProducts.chunked(2)) { rowItems ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              rowItems.forEach { product ->
                ProductCard(
                  product = product,
                  onProductClick = onProductClick,
                  onAddToCart = onAddToCart,
                  design = design,
                  isWishlisted = wishlistIds.contains(product.id),
                  onToggleWishlist = { toggleWishlist(product.id) },
                  onMediaClick = onProductClick,
                  modifier = Modifier.weight(1f)
                )
              }
              if (rowItems.size == 1) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      } else if (isShoppingAllMode) {
        val shoppingBase = if (shoppingInlineCat == "All") {
          sortedDisplayProducts
        } else {
          sortedDisplayProducts.filter { it.category.equals(shoppingInlineCat, ignoreCase = true) }
        }

        item(key = "shopping_header_card") {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = CreamSurface,
            border = BorderStroke(1.dp, BorderGold),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "🛍️ শপিং — সকল প্রোডাক্ট",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black,
                    color = RoyalMaroon
                  )
                  Text(
                    text = "স্টোরের সব প্রোডাক্ট (${shoppingBase.size} টি)",
                    fontSize = 11.sp,
                    color = AntiqueGoldDark,
                    fontWeight = FontWeight.SemiBold
                  )
                }
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = Color.White,
                  border = BorderStroke(1.dp, BorderGold),
                  modifier = Modifier
                    .clickable { onExitShoppingAllMode() }
                    .testTag("shopping_back_home_button")
                ) {
                  Text(
                    text = "🏠 হোম",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalMaroon,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                  )
                }
              }

              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                val allSelected = shoppingInlineCat == "All"
                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (allSelected) RoyalMaroon else Color.White,
                  border = BorderStroke(1.dp, if (allSelected) RoyalMaroon else BorderGold),
                  modifier = Modifier.clickable { shoppingInlineCat = "All" }
                ) {
                  Text(
                    text = "সব (${sortedDisplayProducts.size})",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (allSelected) Color.White else RoyalMaroon,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                  )
                }
                categories.forEach { cat ->
                  val count = sortedDisplayProducts.count { it.category.equals(cat.name, ignoreCase = true) }
                  if (count > 0) {
                    val isSelected = shoppingInlineCat.equals(cat.name, ignoreCase = true)
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = if (isSelected) RoyalMaroon else Color.White,
                      border = BorderStroke(1.dp, if (isSelected) RoyalMaroon else BorderGold),
                      modifier = Modifier.clickable { shoppingInlineCat = cat.name }
                    ) {
                      Text(
                        text = "${cat.icon.ifBlank { "✨" }} ${cat.name} ($count)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else RoyalMaroon,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                      )
                    }
                  }
                }
              }

              StorefrontCatalogSortBar(
                productCount = shoppingBase.size,
                sortOption = sortOption,
                onSortOptionSelected = onSortOptionSelected
              )
            }
          }
        }

        if (shoppingBase.isEmpty()) {
          item {
            EmptySearchResultBox()
          }
        } else {
          items(shoppingBase.chunked(2)) { rowItems ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              rowItems.forEach { product ->
                ProductCard(
                  product = product,
                  onProductClick = onProductClick,
                  onAddToCart = onAddToCart,
                  design = design,
                  isWishlisted = wishlistIds.contains(product.id),
                  onToggleWishlist = { toggleWishlist(product.id) },
                  onMediaClick = onProductClick,
                  modifier = Modifier.weight(1f)
                )
              }
              if (rowItems.size == 1) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      } else if (isOffersMode) {
        val op = config.offerPage
        val activeCombos = combos.filter { it.isActive }
        val homeComboSec = allSections.find { it.type == "combo_packs" } ?: HomeSectionConfig(
          id = "combo_packs",
          type = "combo_packs",
          title = "কম্বো প্যাক",
          icon = "🎁",
          layout = "slider3",
          columnsPerRow = 3,
          rowCount = 1,
          displayStyle = "slider"
        )
        val offerComboSection = homeComboSec.copy(
          id = "offers_tab_combo_packs",
          title = op.comboBlockTitle.ifBlank { homeComboSec.title.ifBlank { "কম্বো প্যাক" } },
          icon = op.comboBlockIcon.ifBlank { homeComboSec.icon.ifBlank { "🎁" } }
        )

        val homeB2g1Sec = allSections.find { it.type == "b2g1_offers" } ?: HomeSectionConfig(
          id = "b2g1_offers",
          type = "b2g1_offers",
          title = "Buy 2 Get 1 Free",
          icon = "🎉",
          layout = "slider3",
          columnsPerRow = 3,
          rowCount = 1,
          displayStyle = "slider"
        )
        val offerB2g1Section = homeB2g1Sec.copy(
          id = "offers_tab_b2g1_offers",
          title = op.b2g1BlockTitle.ifBlank { homeB2g1Sec.title.ifBlank { "Buy 2 Get 1 Free" } },
          icon = op.b2g1BlockIcon.ifBlank { homeB2g1Sec.icon.ifBlank { "🎉" } }
        )
        val b2g1ProductsForOffers = run {
          val eligible = config.b2g1.eligibleProductIds.mapNotNull { pid -> activeStorefrontProducts.find { it.id == pid } }
          if (eligible.isNotEmpty()) eligible
          else {
            val secPinned = homeB2g1Sec.productIds.mapNotNull { pid -> activeStorefrontProducts.find { it.id == pid } }
            val flagged = activeStorefrontProducts.filter { it.isB2G1 && secPinned.none { sp -> sp.id == it.id } }
            secPinned + flagged
          }
        }

        val offerCustomSection = HomeSectionConfig(
          id = "offers_tab_custom_products",
          type = "offer_custom_products",
          title = op.customBlockTitle.ifBlank { "স্পেশাল অফার প্রোডাক্ট" },
          icon = op.customBlockIcon.ifBlank { "🔥" },
          layout = if (op.customDisplayStyle == "slider") "slider3" else "grid",
          displayStyle = op.customDisplayStyle.ifBlank { "grid" },
          columnsPerRow = op.customColumnsPerRow.coerceIn(2, 4),
          rowCount = op.customRowCount.coerceIn(1, 4),
          productIds = op.customProductIds,
          maxItems = op.customColumnsPerRow.coerceIn(2, 4) * op.customRowCount.coerceIn(1, 4),
          customStyle = op.customStyle
        )
        val customOfferProducts = resolveSectionProducts(offerCustomSection)

        val showComboBlock = op.showComboBlock && activeCombos.isNotEmpty()
        val showB2g1Block = op.showB2G1Block && config.b2g1.enabled && b2g1ProductsForOffers.isNotEmpty()
        val showCustomBlock = op.showCustomProductsBlock && customOfferProducts.isNotEmpty()

        item(key = "offers_header_card") {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = CreamSurface,
            border = BorderStroke(1.dp, BorderGold),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("offers_header_card")
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
              ) {
                Surface(
                  shape = RoundedCornerShape(50),
                  color = Color(0xFFDC2626)
                ) {
                  Text(
                    text = "স্পেশাল অফার হাব",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                  )
                }
                Text(
                  text = op.pageTitle.ifBlank { "🎁 স্পেশাল অফার ও কম্বো কালেকশন" },
                  fontSize = 17.sp,
                  fontWeight = FontWeight.Black,
                  color = RoyalMaroon
                )
                if (op.pageSubtitle.isNotBlank()) {
                  Text(
                    text = op.pageSubtitle,
                    fontSize = 11.sp,
                    color = AntiqueGoldDark,
                    fontWeight = FontWeight.SemiBold
                  )
                }
              }
              Spacer(modifier = Modifier.width(8.dp))
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.White,
                border = BorderStroke(1.dp, BorderGold),
                modifier = Modifier
                  .heightIn(min = 42.dp)
                  .clickable { onExitOffersMode() }
                  .testTag("offers_back_home_button")
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                  Text(
                    text = "🏠 হোম",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalMaroon
                  )
                }
              }
            }
          }
        }

        if (!showComboBlock && !showB2g1Block && !showCustomBlock) {
          item(key = "offers_empty_box") {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = CreamSurface,
              border = BorderStroke(1.dp, BorderGold),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Text(text = "🎁", fontSize = 32.sp)
                Text(
                  text = "এই মুহূর্তে কোনো অফার ব্লক চালু নেই",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.Bold,
                  color = RoyalMaroon
                )
                Text(
                  text = "অ্যাডমিন প্যানেলের \"অফার পেজ\" থেকে কম্বো প্যাক, Buy 2 Get 1 বা কাস্টম অফার প্রোডাক্ট চালু করুন।",
                  fontSize = 11.sp,
                  color = DarkEspresso
                )
              }
            }
          }
        } else {
          if (showComboBlock) {
            item(key = "offers_combo_block") {
              val isExpanded = expandedSectionIds.contains(offerComboSection.id)
              StorefrontComboBlockCard(
                section = offerComboSection,
                combos = combos,
                isExpanded = isExpanded,
                onSeeMoreClick = {
                  expandedSectionIds = if (isExpanded) {
                    expandedSectionIds - offerComboSection.id
                  } else {
                    expandedSectionIds + offerComboSection.id
                  }
                },
                onAddComboToCart = onAddComboToCart,
                onComboClick = { combo ->
                  onProductClick(
                    Product(
                      id = "combo_${combo.id}",
                      name = "🎁 ${combo.title}",
                      price = combo.comboPrice,
                      regularPrice = combo.regularPrice,
                      offerPrice = combo.comboPrice,
                      stock = combo.stock,
                      category = "কম্বো প্যাক",
                      imageUrl = combo.imageUrl,
                      sku = combo.id.uppercase(),
                      description = combo.description,
                      rating = 4.9f,
                      reviewsCount = 24
                    )
                  )
                },
                design = design,
                homePage = hp
              )
            }
          }

          if (showB2g1Block) {
            item(key = "offers_b2g1_block") {
              val isExpanded = expandedSectionIds.contains(offerB2g1Section.id)
              val eligibleSet = remember(b2g1ProductsForOffers) { b2g1ProductsForOffers.map { it.id }.toSet() }
              val b2g1CartCount = remember(cartItems, eligibleSet) {
                cartItems.filter { !it.isFreeGift && eligibleSet.contains(it.product.id) }.sumOf { it.quantity }
              }
              val freeGiftName = remember(products, config.b2g1.freeProductId) {
                products.find { it.id == config.b2g1.freeProductId }?.name.orEmpty()
              }
              StorefrontProductBlockCard(
                section = offerB2g1Section,
                products = b2g1ProductsForOffers,
                isExpanded = isExpanded,
                cartItemCount = b2g1CartCount,
                b2g1MinItems = config.b2g1.minItems.coerceAtLeast(1),
                b2g1FreeGiftName = freeGiftName,
                onToggleExpand = { defaultLimit ->
                  if (!isExpanded && b2g1ProductsForOffers.size <= defaultLimit) {
                    collectionDialogSection = offerB2g1Section
                  } else {
                    expandedSectionIds = if (isExpanded) {
                      expandedSectionIds - offerB2g1Section.id
                    } else {
                      expandedSectionIds + offerB2g1Section.id
                    }
                  }
                },
                onOpenFullCollection = { collectionDialogSection = offerB2g1Section },
                onProductClick = onProductClick,
                onAddToCart = onAddToCart,
                design = design,
                homePage = hp,
                wishlistIds = wishlistIds,
                onToggleWishlist = toggleWishlist,
                onMediaClick = onProductClick
              )
            }
          }

          if (showCustomBlock) {
            item(key = "offers_custom_block") {
              val isExpanded = expandedSectionIds.contains(offerCustomSection.id)
              StorefrontProductBlockCard(
                section = offerCustomSection,
                products = customOfferProducts,
                isExpanded = isExpanded,
                onToggleExpand = { defaultLimit ->
                  if (!isExpanded && customOfferProducts.size <= defaultLimit) {
                    collectionDialogSection = offerCustomSection
                  } else {
                    expandedSectionIds = if (isExpanded) {
                      expandedSectionIds - offerCustomSection.id
                    } else {
                      expandedSectionIds + offerCustomSection.id
                    }
                  }
                },
                onOpenFullCollection = { collectionDialogSection = offerCustomSection },
                onProductClick = onProductClick,
                onAddToCart = onAddToCart,
                design = design,
                homePage = hp,
                wishlistIds = wishlistIds,
                onToggleWishlist = toggleWishlist,
                onMediaClick = onProductClick
              )
            }
          }
        }
      } else {
        // Modular Admin-Controlled Storefront Sections
        var sortBarInserted = false
        groupedBlocks.forEach { blockGroup ->
          val isHeroStack = blockGroup.size > 1 ||
            blockGroup.first().type in setOf("top_banner", "voucher_strip", "category_slider")
          val firstType = blockGroup.first().type
          val isStructuralStrip = firstType in setOf("search_bar", "google_map", "footer_block")

          if (!isHeroStack && !isStructuralStrip && !sortBarInserted) {
            sortBarInserted = true
            item(key = "storefront_sort_bar") {
              StorefrontCatalogSortBar(
                productCount = activeStorefrontProducts.size,
                sortOption = sortOption,
                onSortOptionSelected = onSortOptionSelected
              )
            }
          }

          if (isHeroStack) {
            item(key = "hero_${blockGroup.joinToString("_") { it.id }}") {
              Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                blockGroup.forEach { sec ->
                  when (sec.type) {
                    "top_banner" -> {
                      BannerCarousel(
                        banners = banners,
                        onBannerClick = onBannerClick,
                        bannerOverlayEnabled = hp.bannerOverlayEnabled
                      )
                    }
                    "voucher_strip" -> {
                      if (hp.showVoucherStrip) {
                        VoucherStripCard(
                          homePage = hp,
                          customStyle = sec.customStyle,
                          onOpenVoucher = { tab ->
                            voucherCenterTab = tab
                            showVoucherCenter = true
                          }
                        )
                      }
                    }
                    "category_slider" -> {
                      if (categories.isNotEmpty() && hp.showCategorySlider) {
                        CategorySliderCard(
                          categories = categories,
                          selectedCategory = selectedCategory,
                          homePage = hp,
                          customStyle = sec.customStyle,
                          onCategorySelected = onCategorySelected
                        )
                      }
                    }
                  }
                }
              }
            }
            if (!sortBarInserted) {
              sortBarInserted = true
              item(key = "storefront_sort_bar") {
                StorefrontCatalogSortBar(
                  productCount = activeStorefrontProducts.size,
                  sortOption = sortOption,
                  onSortOptionSelected = onSortOptionSelected
                )
              }
            }
          } else {
            val section = blockGroup.first()
            if (section.type == "search_bar") {
              if (!searchBarIsPinnedTop && hp.showSearchBar) {
                item(key = "sec_${section.id}") {
                  StorefrontCompactSearchStrip(
                    config = config,
                    categories = categories,
                    selectedCategory = selectedCategory,
                    searchQuery = searchQuery,
                    isImageSearchActive = imageSearchState != null,
                    onSearchChange = onSearchChange,
                    onCategorySelected = onCategorySelected,
                    onHomeReset = onResetFilters,
                    onVoiceSearchClick = onVoiceSearchClick,
                    onImageSearchClick = onImageSearchClick,
                    onScanClick = onScanClick,
                    onClearAllSearch = {
                      onSearchChange("")
                      onClearImageSearch()
                    }
                  )
                }
              }
            } else if (section.type == "google_map") {
              if (config.showGoogleMap && !mapRenderedInFooter) {
                item(key = "sec_${section.id}") {
                  StorefrontGoogleMapCard(config = config, customStyle = section.customStyle)
                }
              }
            } else if (section.type == "footer_block") {
              item(key = "sec_${section.id}") {
                val mapCustomStyle = homeSections.find { it.type == "google_map" }?.customStyle ?: BlockCustomStyle()
                StorefrontFooterCard(
                  config = config,
                  showGoogleMapAboveCopyright = config.showGoogleMap && mapSectionEnabled,
                  customStyle = section.customStyle,
                  mapCustomStyle = mapCustomStyle,
                  onOpenTopic = { topic -> onOpenFooterTopic(topic) },
                  onOpenWhatsApp = { openWhatsApp() }
                )
              }
            } else if (section.type == "promo_banner") {
              item(key = "sec_${section.id}") {
                PromoBannerSectionCard(
                  section = section,
                  onClick = {
                    if (section.bannerLinkCategory.isNotBlank() && section.bannerLinkCategory != "All") {
                      onCategorySelected(section.bannerLinkCategory)
                    } else {
                      Toast.makeText(context, "${section.title} অফার চালু আছে!", Toast.LENGTH_SHORT).show()
                    }
                  }
                )
              }
            } else if (section.type == "reels_showcase") {
              item(key = "sec_${section.id}") {
                val isExpanded = expandedSectionIds.contains(section.id)
                StorefrontReelsBlockCard(
                  section = section,
                  reels = reels,
                  products = products,
                  isExpanded = isExpanded,
                  onSeeMoreClick = {
                    expandedSectionIds = if (isExpanded) {
                      expandedSectionIds - section.id
                    } else {
                      expandedSectionIds + section.id
                    }
                  },
                  onReelClick = { reel -> activeReelForPlayback = reel },
                  onAddToCart = onAddToCart,
                  design = design,
                  homePage = hp
                )
              }
            } else if (section.type == "combo_packs") {
              item(key = "sec_${section.id}") {
                val isExpanded = expandedSectionIds.contains(section.id)
                StorefrontComboBlockCard(
                  section = section,
                  combos = combos,
                  isExpanded = isExpanded,
                  onSeeMoreClick = {
                    expandedSectionIds = if (isExpanded) {
                      expandedSectionIds - section.id
                    } else {
                      expandedSectionIds + section.id
                    }
                  },
                  onAddComboToCart = onAddComboToCart,
                  onComboClick = { combo ->
                    onProductClick(
                      Product(
                        id = "combo_${combo.id}",
                        name = "🎁 ${combo.title}",
                        price = combo.comboPrice,
                        regularPrice = combo.regularPrice,
                        offerPrice = combo.comboPrice,
                        stock = combo.stock,
                        category = "কম্বো প্যাক",
                        imageUrl = combo.imageUrl,
                        sku = combo.id.uppercase(),
                        description = combo.description,
                        rating = 4.9f,
                        reviewsCount = 24
                      )
                    )
                  },
                  design = design,
                  homePage = hp
                )
              }
            } else if (section.type == "b2g1_offers" && (!config.b2g1.enabled || config.b2g1.eligibleProductIds.isEmpty())) {
              // Hide Buy 2 Get 1 section when disabled or no eligible products are selected by Admin
            } else {
              item(key = "sec_${section.id}") {
                val sectionProducts = remember(products, section, allProductsInlineCat, config.b2g1) { resolveSectionProducts(section) }
                val isExpanded = expandedSectionIds.contains(section.id)
                val allProductCategories = remember(products) {
                  products.map { it.category.trim() }.filter { it.isNotBlank() }.distinct()
                }
                val eligibleSet = remember(config.b2g1.eligibleProductIds) { config.b2g1.eligibleProductIds.toSet() }
                val b2g1CartCount = remember(cartItems, eligibleSet) {
                  cartItems.filter { !it.isFreeGift && eligibleSet.contains(it.product.id) }.sumOf { it.quantity }
                }
                val freeGiftName = remember(products, config.b2g1.freeProductId) {
                  products.find { it.id == config.b2g1.freeProductId }?.name.orEmpty()
                }
                StorefrontProductBlockCard(
                  section = section,
                  products = sectionProducts,
                  isExpanded = isExpanded,
                  cartItemCount = if (section.type == "b2g1_offers") b2g1CartCount else cartItemCount,
                  b2g1MinItems = config.b2g1.minItems.coerceAtLeast(1),
                  b2g1FreeGiftName = freeGiftName,
                  allCategoriesList = if (section.type == "all_products") allProductCategories else emptyList(),
                  selectedInlineCategory = allProductsInlineCat,
                  onSelectInlineCategory = { allProductsInlineCat = it },
                  onToggleExpand = { defaultLimit ->
                    if (!isExpanded && sectionProducts.size <= defaultLimit) {
                      collectionDialogSection = section
                    } else {
                      expandedSectionIds = if (isExpanded) {
                        expandedSectionIds - section.id
                      } else {
                        expandedSectionIds + section.id
                      }
                    }
                  },
                  onOpenFullCollection = { collectionDialogSection = section },
                  onProductClick = onProductClick,
                  onAddToCart = onAddToCart,
                  design = design,
                  homePage = hp,
                  wishlistIds = wishlistIds,
                  onToggleWishlist = toggleWishlist,
                  onMediaClick = onProductClick
                )
              }
            }
          }
        }
      }

      // Fallback Map & Footer when in filtered/shopping/offers mode or if structural entries are absent
      if (isFilteredMode || isShoppingAllMode || isOffersMode || !hasMapSection) {
        if (config.showGoogleMap && !mapRenderedInFooter) {
          item(key = "storefront_google_map_fallback") {
            StorefrontGoogleMapCard(config = config)
          }
        }
      }

      if (isFilteredMode || isShoppingAllMode || isOffersMode || !hasFooterSection) {
        item(key = "storefront_footer_fallback") {
          StorefrontFooterCard(
            config = config,
            showGoogleMapAboveCopyright = config.showGoogleMap && mapSectionEnabled,
            onOpenTopic = { topic -> onOpenFooterTopic(topic) },
            onOpenWhatsApp = { openWhatsApp() }
          )
        }
      }
    }

    // Floating Action Stack: AI Fashion Stylist + WhatsApp Order Help
    Column(
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(16.dp),
      horizontalAlignment = Alignment.End,
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      FloatingActionButton(
        onClick = onOpenAiStylist,
        containerColor = RoyalMaroon,
        contentColor = Color.White,
        shape = CircleShape,
        modifier = Modifier.testTag("ai_stylist_fab")
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = "AI স্টাইলিস্ট", tint = AntiqueGold, modifier = Modifier.size(18.dp))
          Text(text = "স্টাইলিস্ট", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
      }

      FloatingActionButton(
        onClick = { showFaqChatbot = true },
        containerColor = NavyBlue,
        contentColor = Color.White,
        shape = CircleShape,
        modifier = Modifier.testTag("faq_chatbot_fab")
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Icon(
            imageVector = Icons.Default.SupportAgent,
            contentDescription = "Help",
            tint = AntiqueGold,
            modifier = Modifier.size(20.dp)
          )
          Text(text = "Help", fontSize = 12.sp, fontWeight = FontWeight.Bold)
          if (customerUnreadSupportCount > 0) {
            Surface(
              shape = CircleShape,
              color = RoyalMaroon
            ) {
              Text(
                text = customerUnreadSupportCount.toString(),
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
              )
            }
          }
        }
      }
    }

    if (showVoucherCenter) {
      VoucherCenterDialog(
        collectedVoucherIds = collectedVoucherIds,
        initialTab = voucherCenterTab,
        onCollectVoucher = { id ->
          if (collectedVoucherIds.contains(id)) {
            collectedVoucherIds = collectedVoucherIds - id
            Toast.makeText(context, "ভাউচার আনসিলেক্ট করা হয়েছে", Toast.LENGTH_SHORT).show()
          } else {
            collectedVoucherIds = collectedVoucherIds + id
            Toast.makeText(context, "ভাউচার কালেক্ট করা হয়েছে! ✓ (আবার ট্যাপ করলে আনসিলেক্ট হবে)", Toast.LENGTH_SHORT).show()
          }
        },
        onCollectAll = { ids ->
          val allAlready = ids.isNotEmpty() && ids.all { collectedVoucherIds.contains(it) }
          if (allAlready) {
            collectedVoucherIds = collectedVoucherIds - ids.toSet()
            Toast.makeText(context, "সেকশনের ভাউচারগুলো আনসিলেক্ট করা হয়েছে", Toast.LENGTH_SHORT).show()
          } else {
            collectedVoucherIds = collectedVoucherIds + ids.toSet()
            Toast.makeText(context, "সকল ভাউচার সফলভাবে কালেক্ট করা হয়েছে! 🎟️", Toast.LENGTH_SHORT).show()
          }
        },
        onDismiss = { showVoucherCenter = false }
      )
    }
    if (collectionDialogSection != null) {
      val modalSec = collectionDialogSection!!
      val modalProducts = remember(products, modalSec) { resolveSectionProducts(modalSec) }
      FullSectionCollectionDialog(
        section = modalSec,
        sectionProducts = modalProducts,
        onDismiss = { collectionDialogSection = null },
        onProductClick = onProductClick,
        onAddToCart = onAddToCart,
        design = design,
        wishlistIds = wishlistIds,
        onToggleWishlist = toggleWishlist,
        onMediaClick = {
          collectionDialogSection = null
          onProductClick(it)
        }
      )
    }

    if (activeReelForPlayback != null) {
      ReelVideoPlayerDialog(
        initialReel = activeReelForPlayback!!,
        allReels = reels,
        products = products,
        onDismiss = { activeReelForPlayback = null },
        onLikeReel = onLikeReel,
        onAddToCart = onAddToCart,
        onProductClick = onProductClick
      )
    }

    if (showFaqChatbot) {
      FreeFaqChatbotDialog(
        config = config,
        orders = orders,
        coupons = coupons,
        products = products,
        combos = combos,
        productQuestions = productQuestions,
        onProductClick = { prod ->
          showFaqChatbot = false
          onProductClick(prod)
        },
        onOpenStoreMap = {
          showFaqChatbot = false
          onOpenFooterTopic("contact")
        },
        onOpenShopping = {
          showFaqChatbot = false
          onOpenShopping()
        },
        authUser = authUser,
        isAuthBusy = isAuthBusy,
        supportThreadState = supportThreadState,
        supportMessagesState = supportMessagesState,
        customerUnreadSupportCount = customerUnreadSupportCount,
        isSendingSupportChat = isSendingSupportChat,
        onGoogleSignIn = onGoogleSignIn,
        onSendSupportMessage = onSendSupportMessage,
        onMarkSupportRead = onMarkSupportRead,
        onDismiss = { showFaqChatbot = false }
      )
    }
  }
}

@Composable
private fun StorefrontProductBlockCard(
  section: HomeSectionConfig,
  products: List<Product>,
  isExpanded: Boolean,
  cartItemCount: Int = 0,
  b2g1MinItems: Int = 2,
  b2g1FreeGiftName: String = "",
  allCategoriesList: List<String> = emptyList(),
  selectedInlineCategory: String = "All",
  onSelectInlineCategory: (String) -> Unit = {},
  onToggleExpand: (Int) -> Unit,
  onOpenFullCollection: () -> Unit,
  onProductClick: (Product) -> Unit,
  onAddToCart: (Product) -> Unit,
  design: StoreDesignConfig = StoreDesignConfig(),
  homePage: HomePageConfig = HomePageConfig(),
  wishlistIds: Set<String> = emptySet(),
  onToggleWishlist: ((String) -> Unit)? = null,
  onMediaClick: ((Product) -> Unit)? = null
) {
  val cfg = remember(section) { resolveBlockGridConfig(section) }
  val defaultLimit = cfg.defaultLimit
  val displayProducts = remember(products, isExpanded, cfg) {
    if (isExpanded) products
    else if (cfg.isSlider) products.take(cfg.defaultLimit)
    else products.take(cfg.cols * cfg.rows)
  }

  val cardBadge = when (section.type) {
    "new_products" -> "NEW"
    "hot_sale" -> "HOT"
    "b2g1_offers" -> "B2G1"
    "best_deals" -> "DEAL"
    else -> null
  }
  val bs = remember(section.customStyle, design, homePage) {
    resolveBlockCustomStyle(section.customStyle, design, homePage)
  }
  val headerPillShape = RoundedCornerShape(homePage.blockHeaderRadiusPx.coerceIn(0, 32).dp)

  Surface(
    shape = RoundedCornerShape(bs.radius),
    color = bs.bgColor,
    border = if (bs.borderWidth > 0.dp) BorderStroke(bs.borderWidth, bs.borderColor) else null,
    shadowElevation = 1.dp,
    modifier = Modifier
      .fillMaxWidth()
      .testTag("home_section_${section.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      val titlePill: @Composable () -> Unit = {
        Surface(
          shape = headerPillShape,
          color = bs.titleBgColor,
          shadowElevation = 2.dp
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp)
          ) {
            Text(text = section.icon.ifBlank { "✨" }, fontSize = bs.titleSize, color = bs.titleColor)
            Text(
              text = section.title,
              fontFamily = bs.fontFamily,
              fontSize = bs.titleSize,
              fontWeight = FontWeight.Black,
              color = bs.titleColor,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }
      val actionsRow: @Composable () -> Unit = {
        if (products.isNotEmpty() || selectedInlineCategory != "All") {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            if (isExpanded) {
              Surface(
                shape = headerPillShape,
                color = CreamSurface,
                border = BorderStroke(1.dp, bs.accentColor.copy(alpha = 0.45f)),
                modifier = Modifier
                  .clip(headerPillShape)
                  .clickable { onOpenFullCollection() }
                  .testTag("collection_modal_btn_${section.id}")
              ) {
                Text(
                  text = "সকল ফিল্টার ›",
                  fontFamily = bs.fontFamily,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = bs.accentColor,
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                )
              }
            }
            Surface(
              shape = headerPillShape,
              color = bs.accentColor,
              shadowElevation = 2.dp,
              modifier = Modifier
                .clip(headerPillShape)
                .clickable { onToggleExpand(defaultLimit) }
                .testTag("see_more_${section.id}")
            ) {
              Text(
                text = if (isExpanded) "কম দেখুন ▴" else "আরো দেখুন ›",
                fontFamily = bs.fontFamily,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Black,
                color = bs.seeMoreTextColor,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
              )
            }
          }
        }
      }
      // Unified Pill Title Header + Matching "আরো দেখুন ›" Action (supports blockHeaderReversed)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (homePage.blockHeaderReversed) {
          actionsRow()
          Spacer(modifier = Modifier.width(8.dp))
          Box(modifier = Modifier.weight(1f, fill = false), contentAlignment = Alignment.CenterEnd) { titlePill() }
        } else {
          Box(modifier = Modifier.weight(1f, fill = false)) { titlePill() }
          Spacer(modifier = Modifier.width(8.dp))
          actionsRow()
        }
      }

      if (section.subtitle.isNotBlank()) {
        Text(
          text = section.subtitle,
          fontFamily = bs.fontFamily,
          fontSize = bs.textSize,
          color = bs.textColor,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }

      // Live B2G1 cart progress pill (counts strictly Admin-selected eligible items)
      if (section.type == "b2g1_offers") {
        val unlocked = cartItemCount >= b2g1MinItems
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = if (unlocked) Color(0xFFECFDF5) else Color(0xFFFFF8E1),
          border = BorderStroke(1.dp, if (unlocked) AccentGreen else BorderGold),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 8.dp, vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = if (unlocked) {
                if (b2g1FreeGiftName.isNotBlank()) "🎉 আনলকড! ফ্রি উপহার: $b2g1FreeGiftName" else "🎉 অভিনন্দন! Buy 2 Get 1 অফার আনলক হয়েছে!"
              } else {
                if (b2g1FreeGiftName.isNotBlank()) "🎁 নির্বাচিত ${b2g1MinItems}টি পণ্য নিলে ফ্রি: $b2g1FreeGiftName" else "🎁 নির্বাচিত ${b2g1MinItems}টি পণ্য নিলেই ১টি ফ্রি!"
              },
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = if (unlocked) Color(0xFF047857) else DarkEspresso,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = if (unlocked) AccentGreen else RoyalMaroon
            ) {
              Text(
                text = if (unlocked) "✓ ফ্রি আনলকড" else "${cartItemCount.coerceAtMost(b2g1MinItems)}/${b2g1MinItems}টি কার্টে",
                fontSize = 9.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }
          }
        }
      }

      // Inline Category Filter Chips for "সব প্রোডাক্ট" showcasing ALL categories
      if (section.type == "all_products" && allCategoriesList.isNotEmpty()) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .testTag("all_products_category_chips"),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          val chipList = listOf("All" to "🌟 সব ক্যাটাগরি (${products.size})") +
            allCategoriesList.map { it to it }
          chipList.forEach { (catKey, catLabel) ->
            val selected = selectedInlineCategory == catKey
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = if (selected) RoyalMaroon else CreamSurface,
              border = BorderStroke(1.dp, if (selected) RoyalMaroon else BorderGold),
              modifier = Modifier
                .clickable { onSelectInlineCategory(catKey) }
                .testTag("all_prod_chip_$catKey")
            ) {
              Text(
                text = if (catKey == "All") "🌟 সব ক্যাটাগরি" else catLabel,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = if (selected) Color.White else DarkEspresso,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
              )
            }
          }
        }
      }

      if (displayProducts.isEmpty()) {
        Text(
          text = "এই ব্লকে এখনো কোনো প্রোডাক্ট যুক্ত করা হয়নি। অ্যাডমিন Home Page Setting থেকে প্রোডাক্ট সিলেক্ট করুন।",
          fontSize = 11.sp,
          color = Color.Gray,
          modifier = Modifier.padding(vertical = 8.dp)
        )
      } else if (!isExpanded && cfg.isSlider) {
        // Horizontal slider matching exact configured columnsPerRow (2, 3, or 4 cards visible)
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val cardWidth = (maxWidth - (8.dp * (cfg.cols - 1))) / cfg.cols.toFloat()
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            items(displayProducts, key = { "${section.id}_${it.id}" }) { prod ->
              CompactProductCard(
                product = prod,
                onProductClick = onProductClick,
                onAddToCart = onAddToCart,
                badgeText = cardBadge,
                design = design,
                isWishlisted = wishlistIds.contains(prod.id),
                onToggleWishlist = onToggleWishlist?.let { toggle -> { toggle(prod.id) } },
                onMediaClick = onMediaClick,
                modifier = Modifier.width(cardWidth)
              )
            }
          }
        }
      } else {
        // Dynamic 2 / 3 / 4-Column Multi-Row Grid
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          displayProducts.chunked(cfg.cols).forEach { rowProducts ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              rowProducts.forEach { prod ->
                CompactProductCard(
                  product = prod,
                  onProductClick = onProductClick,
                  onAddToCart = onAddToCart,
                  badgeText = cardBadge,
                  design = design,
                  isWishlisted = wishlistIds.contains(prod.id),
                  onToggleWishlist = onToggleWishlist?.let { toggle -> { toggle(prod.id) } },
                  onMediaClick = onMediaClick,
                  modifier = Modifier.weight(1f)
                )
              }
              repeat(cfg.cols - rowProducts.size) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun PromoBannerSectionCard(
  section: HomeSectionConfig,
  onClick: () -> Unit
) {
  CardShapePromo(section = section, onClick = onClick)
}

@Composable
private fun CardShapePromo(
  section: HomeSectionConfig,
  onClick: () -> Unit
) {
  val cs = section.customStyle
  val promoShape = RoundedCornerShape((if (cs.radiusPx >= 0) cs.radiusPx else 16).coerceIn(0, 36).dp)
  val promoBorderW = (if (cs.borderWidthPx >= 0) cs.borderWidthPx else 2).coerceIn(0, 8).dp
  val promoBorderCol = cs.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, AntiqueGold) } ?: AntiqueGold
  val customBg = cs.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, RoyalMaroon) }
  val promoFont = if (cs.fontFamily.isNotBlank()) resolvePageFontFamily(cs.fontFamily) else null
  val titleCol = cs.titleColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) } ?: Color.White
  val textCol = cs.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, CreamSurface) } ?: CreamSurface
  val accentCol = cs.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, AntiqueGold) } ?: AntiqueGold
  val titleSz = (if (cs.titleSizePx in 10..32) cs.titleSizePx else 15).sp
  val textSz = (if (cs.textSizePx in 9..24) cs.textSizePx else 11).sp

  Box(
    modifier = Modifier
      .fillMaxWidth()
      .clip(promoShape)
      .then(
        if (customBg != null) Modifier.background(customBg)
        else Modifier.background(Brush.horizontalGradient(listOf(RoyalMaroon, DarkEspresso, Color(0xFF4A0E0E))))
      )
      .then(if (promoBorderW > 0.dp) Modifier.border(promoBorderW, promoBorderCol, promoShape) else Modifier)
      .clickable { onClick() }
      .padding(14.dp)
      .testTag("promo_banner_${section.id}")
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        if (section.badge.isNotBlank()) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = accentCol
          ) {
            Text(
              text = section.badge,
              fontFamily = promoFont,
              fontSize = 9.sp,
              fontWeight = FontWeight.Black,
              color = if (cs.accentColor.isNotBlank()) Color.White else DarkEspresso,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
        Text(
          text = "${section.icon} ${section.title}",
          fontFamily = promoFont,
          fontSize = titleSz,
          fontWeight = FontWeight.Black,
          color = titleCol
        )
        if (section.subtitle.isNotBlank()) {
          Text(
            text = section.subtitle,
            fontFamily = promoFont,
            fontSize = textSz,
            color = textCol,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Spacer(modifier = Modifier.width(10.dp))

      Surface(
        shape = RoundedCornerShape(12.dp),
        color = accentCol
      ) {
        Text(
          text = "${section.bannerButtonText.ifBlank { "অফার দেখুন" }} →",
          fontFamily = promoFont,
          fontSize = 11.sp,
          fontWeight = FontWeight.Black,
          color = if (cs.accentColor.isNotBlank()) Color.White else DarkEspresso,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
        )
      }
    }
  }
}

@Composable
private fun VoucherStripCard(
  homePage: HomePageConfig = HomePageConfig(),
  customStyle: BlockCustomStyle = BlockCustomStyle(),
  onOpenVoucher: (String) -> Unit
) {
  if (!homePage.showVoucherStrip) return

  val borderW = (if (customStyle.borderWidthPx >= 0) customStyle.borderWidthPx else homePage.voucherBorderWidthPx).coerceIn(0, 8).dp
  val blockRadius = (if (customStyle.radiusPx >= 0) customStyle.radiusPx else homePage.voucherRadiusPx).coerceIn(0, 36).dp
  val innerBg = customStyle.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFFFDF2F2)) }
    ?: parseColorHex(homePage.voucherInnerBg, Color(0xFFFDF2F2))
  val innerBorder = customStyle.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFFF2CFD3)) }
    ?: parseColorHex(homePage.voucherInnerBorder, Color(0xFFF2CFD3))
  val amtCol = customStyle.titleColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF8D0D1D)) }
    ?: parseColorHex(homePage.voucherAmountColor, Color(0xFF8D0D1D))
  val subCol = customStyle.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF64748B)) }
    ?: parseColorHex(homePage.voucherSubColor, Color(0xFF64748B))
  val ctaStart = customStyle.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF8D0D1D)) }
    ?: parseColorHex(homePage.voucherCtaBg, Color(0xFF8D0D1D))
  val ctaEnd = if (customStyle.accentColor.isNotBlank()) ctaStart else parseColorHex(homePage.voucherCtaBgEnd, ctaStart)
  val ctaText = parseColorHex(homePage.voucherCtaText, Color.White)
  val ctaBorder = parseColorHex(homePage.voucherCtaBorder, Color.White)
  val ctaRadius = homePage.voucherCtaRadiusPx.coerceIn(0, 32).dp
  val slotsOrder = homePage.voucherSlotsOrder.ifEmpty { listOf("v1", "v2", "cta") }

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(blockRadius))
      .background(innerBg)
      .then(if (borderW > 0.dp) Modifier.border(borderW, innerBorder, RoundedCornerShape(blockRadius)) else Modifier)
      .padding(horizontal = 12.dp, vertical = 8.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    slotsOrder.forEachIndexed { idx, slot ->
      when (slot) {
        "v1" -> {
          Column(
            modifier = Modifier
              .weight(1f)
              .clickable { onOpenVoucher("max") }
          ) {
            Text(
              text = homePage.voucher1Amount.ifBlank { "৳২,২৫০" },
              fontSize = 13.5.sp,
              fontWeight = FontWeight.Black,
              color = amtCol
            )
            Text(
              text = homePage.voucher1Sub.ifBlank { "Voucher Max" },
              fontSize = 9.5.sp,
              fontWeight = FontWeight.Medium,
              color = subCol
            )
          }
          if (idx < slotsOrder.lastIndex && slotsOrder[idx + 1] != "cta") {
            Box(modifier = Modifier.width(1.dp).height(24.dp).background(innerBorder.copy(alpha = 0.45f)))
          }
        }
        "v2" -> {
          Column(
            modifier = Modifier
              .weight(1f)
              .clickable { onOpenVoucher("shipping") }
          ) {
            Text(
              text = homePage.voucher2Amount.ifBlank { "৳৪৫" },
              fontSize = 13.5.sp,
              fontWeight = FontWeight.Black,
              color = amtCol
            )
            Text(
              text = homePage.voucher2Sub.ifBlank { "Free shipping" },
              fontSize = 9.5.sp,
              fontWeight = FontWeight.Medium,
              color = subCol
            )
          }
          if (idx < slotsOrder.lastIndex && slotsOrder[idx + 1] != "cta") {
            Box(modifier = Modifier.width(1.dp).height(24.dp).background(innerBorder.copy(alpha = 0.45f)))
          }
        }
        "cta" -> if (homePage.showCollectAllBtn) {
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(ctaRadius))
              .background(Brush.horizontalGradient(listOf(ctaStart, ctaEnd)))
              .border(1.dp, ctaBorder, RoundedCornerShape(ctaRadius))
              .clickable { onOpenVoucher("all") }
              .padding(horizontal = 12.dp, vertical = 6.dp)
          ) {
            Text(
              text = "${homePage.voucherCollectLabel.ifBlank { "Collect All" }} ›",
              fontSize = 10.5.sp,
              fontWeight = FontWeight.Black,
              color = ctaText
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CategorySliderCard(
  categories: List<Category>,
  selectedCategory: String,
  homePage: HomePageConfig = HomePageConfig(),
  customStyle: BlockCustomStyle = BlockCustomStyle(),
  onCategorySelected: (String) -> Unit
) {
  if (!homePage.showCategorySlider) return

  val customBlockBg = customStyle.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) }
  val blockStart = customBlockBg ?: parseColorHex(homePage.catSliderBlockBg, Color.White)
  val blockEnd = customBlockBg ?: parseColorHex(homePage.catSliderBlockBgEnd, blockStart)
  val blockBorder = customStyle.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) }
    ?: parseColorHex(homePage.catSliderBlockBorder, Color.White)
  val blockRadius = (if (customStyle.radiusPx >= 0) customStyle.radiusPx else homePage.catSliderBlockRadiusPx).coerceIn(0, 36).dp
  val blockBorderW = (if (customStyle.borderWidthPx >= 0) customStyle.borderWidthPx else homePage.catSliderBorderWidthPx).coerceIn(0, 8).dp
  val cardStart = parseColorHex(homePage.catCardBg, Color.White)
  val cardEnd = parseColorHex(homePage.catCardBgEnd, Color(0xFFF8F9FA))
  val cardBorder = parseColorHex(homePage.catCardBorder, Color(0xFFE5E7EB))
  val cardRadius = homePage.catCardRadiusPx.coerceIn(0, 32).dp
  val iconBoxBg = parseColorHex(homePage.catIconBoxBg, Color(0xFFFDF2F2))
  val iconBoxBorder = parseColorHex(homePage.catIconBoxBorder, Color(0xFFF2CFD3))
  val labelBg = parseColorHex(homePage.catLabelBg, Color.White)
  val textColor = customStyle.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF111827)) }
    ?: parseColorHex(homePage.catTextColor, Color(0xFF111827))
  val badgeBg = customStyle.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF8D0D1D)) }
    ?: parseColorHex(homePage.catBadgeBg, Color(0xFF8D0D1D))
  val badgeText = parseColorHex(homePage.catBadgeText, Color.White)
  val activeBorder = parseColorHex(homePage.catActiveBorderColor, Color(0xFF8D0D1D))

  val displayCats = remember(categories, homePage.categoryOrder) {
    val base = categories.filter { it.type != "sub" && it.type != "parent" }.ifEmpty { categories }
    orderCategoriesByHomePage(base, homePage.categoryOrder)
  }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(blockRadius))
      .background(Brush.horizontalGradient(listOf(blockStart, blockEnd)))
      .then(if (blockBorderW > 0.dp) Modifier.border(blockBorderW, blockBorder, RoundedCornerShape(blockRadius)) else Modifier)
      .padding(vertical = 6.dp, horizontal = 4.dp)
  ) {
    LazyRow(
      contentPadding = PaddingValues(horizontal = 6.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      if (homePage.showAllCatTile) {
        item {
          val isSelected = selectedCategory == "All"
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
              .width(66.dp)
              .clip(RoundedCornerShape(cardRadius))
              .background(Brush.verticalGradient(listOf(cardStart, cardEnd)))
              .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) activeBorder else cardBorder,
                shape = RoundedCornerShape(cardRadius)
              )
              .clickable { onCategorySelected("All") }
              .padding(vertical = 5.dp, horizontal = 4.dp)
          ) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(iconBoxBg)
                .border(1.dp, iconBoxBorder, RoundedCornerShape(10.dp)),
              contentAlignment = Alignment.Center
            ) {
              Text(text = homePage.allCatTileIcon.ifBlank { "🌟" }, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(6.dp))
                .background(labelBg)
                .padding(horizontal = 2.dp, vertical = 2.dp),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = homePage.allCatTileLabel.ifBlank { "সকল পণ্য" },
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        }
      }

      items(displayCats, key = { it.id.ifBlank { it.name } }) { cat ->
        val isSelected = selectedCategory == cat.name
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier
            .width(66.dp)
            .clip(RoundedCornerShape(cardRadius))
            .background(Brush.verticalGradient(listOf(cardStart, cardEnd)))
            .border(
              width = if (isSelected) 2.dp else 1.dp,
              color = if (isSelected) activeBorder else cardBorder,
              shape = RoundedCornerShape(cardRadius)
            )
            .clickable { onCategorySelected(cat.name) }
            .padding(vertical = 5.dp, horizontal = 4.dp)
        ) {
          Box(
            modifier = Modifier
              .size(40.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(iconBoxBg)
              .border(1.dp, iconBoxBorder, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
          ) {
            if (cat.imageUrl.isNotBlank()) {
              AppImage(
                model = cat.imageUrl,
                contentDescription = cat.name,
                modifier = Modifier
                  .fillMaxSize()
                  .clip(RoundedCornerShape(9.dp))
              )
            } else {
              Text(
                text = cat.icon.ifBlank { "✨" },
                fontSize = 18.sp
              )
            }

            if (cat.badge.isNotBlank()) {
              Surface(
                color = badgeBg,
                shape = RoundedCornerShape(bottomStart = 6.dp),
                modifier = Modifier.align(Alignment.TopEnd)
              ) {
                Text(
                  text = cat.badge,
                  color = badgeText,
                  fontSize = 7.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(4.dp))
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(6.dp))
              .background(labelBg)
              .padding(horizontal = 2.dp, vertical = 2.dp),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = cat.name,
              fontSize = 9.sp,
              fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
              color = textColor,
              textAlign = TextAlign.Center,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ImageSearchResultBanner(
  imageSearchState: ImageSearchState,
  matchCount: Int,
  onClearImageSearch: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = Color(0xFFFFEBEE),
    border = BorderStroke(1.dp, Color(0xFFEF4444)),
    shadowElevation = 2.dp,
    modifier = Modifier
      .fillMaxWidth()
      .testTag("visual_image_search_banner")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.weight(1f)
      ) {
        AsyncImage(
          model = Uri.parse(imageSearchState.imageUri),
          contentDescription = "নির্বাচিত ছবির প্রিভিউ",
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(1.5.dp, Color.White, RoundedCornerShape(10.dp))
        )
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text(
              text = "🖼️ ইমেজ সার্চ সক্রিয়",
              fontSize = 12.sp,
              fontWeight = FontWeight.Black,
              color = Color.Black
            )
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color.White
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Box(
                  modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color(imageSearchState.colorHex))
                )
                Text(
                  text = imageSearchState.colorLabelBn,
                  fontSize = 9.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.Black
                )
              }
            }
          }
          Text(
            text = "${imageSearchState.fileName} • $matchCount টি মিল পাওয়া গেছে",
            fontSize = 10.5.sp,
            color = Color.Black,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.Black,
        modifier = Modifier
          .clickable { onClearImageSearch() }
          .testTag("clear_image_search_button")
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "ইমেজ সার্চ মুছুন",
            tint = Color.White,
            modifier = Modifier.size(13.dp)
          )
          Text(
            text = "মুছুন",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

@Composable
private fun EmptySearchResultBox() {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .padding(40.dp),
    contentAlignment = Alignment.Center
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Text(text = "🔍", fontSize = 36.sp)
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "কোনো পণ্য খুঁজে পাওয়া যায়নি!",
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = DarkEspresso
      )
      Text(
        text = "অন্য কোনো নাম বা ক্যাটাগরি দিয়ে চেষ্টা করুন।",
        fontSize = 12.sp,
        color = Color.Gray
      )
    }
  }
}

@Composable
private fun StorefrontFooterCard(
  config: StoreConfig,
  showGoogleMapAboveCopyright: Boolean = false,
  customStyle: BlockCustomStyle = BlockCustomStyle(),
  mapCustomStyle: BlockCustomStyle = BlockCustomStyle(),
  onOpenTopic: (String) -> Unit = {},
  onOpenWhatsApp: () -> Unit = {}
) {
  val context = LocalContext.current
  var showMapPreviewDialog by remember { mutableStateOf(false) }
  val hp = config.pageConfig.homePage

  val customFooterBg = customStyle.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) }
  val fBgStart = customFooterBg ?: parseColorHex(hp.footerBg, Color.White)
  val fBgEnd = customFooterBg ?: parseColorHex(hp.footerBgEnd, Color.White)
  val fBorder = customStyle.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFFE5E7EB)) }
    ?: parseColorHex(hp.footerBorderColor, Color(0xFFE5E7EB))
  val fBorderW = (if (customStyle.borderWidthPx >= 0) customStyle.borderWidthPx else hp.footerBorderWidthPx).coerceIn(0, 8).dp
  val fRadius = (if (customStyle.radiusPx >= 0) customStyle.radiusPx else hp.footerRadiusPx).coerceIn(0, 36).dp
  val fText = customStyle.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF64748B)) }
    ?: parseColorHex(hp.footerTextColor, Color(0xFF64748B))
  val fHeading = customStyle.titleColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color(0xFF111827)) }
    ?: parseColorHex(hp.footerHeadingColor, Color(0xFF111827))
  val fLink = customStyle.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, RoyalMaroon) }
    ?: parseColorHex(hp.footerLinkColor, RoyalMaroon)

  val tBgStart = parseColorHex(hp.trustCardBg, Color(0xFFF8F9FA))
  val tBgEnd = parseColorHex(hp.trustCardBgEnd, Color(0xFFF8F9FA))
  val tBorder = parseColorHex(hp.trustCardBorder, Color(0xFFE5E7EB))
  val tBorderW = hp.trustCardBorderWidthPx.coerceIn(0, 4).dp
  val tText = parseColorHex(hp.trustCardTextColor, Color(0xFF111827))
  val tRadius = hp.trustCardRadiusPx.coerceIn(0, 32).dp

  val cBgStart = parseColorHex(hp.copyrightBg, Color(0xFFF8F9FA))
  val cBgEnd = parseColorHex(hp.copyrightBgEnd, Color(0xFFF8F9FA))
  val cBorder = parseColorHex(hp.copyrightBorder, Color(0xFFE5E7EB))
  val cText = parseColorHex(hp.copyrightTextColor, Color(0xFF64748B))
  val cRadius = hp.copyrightRadiusPx.coerceIn(0, 32).dp

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = 10.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    if (hp.showFooterMain) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(fRadius))
          .background(Brush.verticalGradient(listOf(fBgStart, fBgEnd)))
          .then(if (fBorderW > 0.dp) Modifier.border(fBorderW, fBorder, RoundedCornerShape(fRadius)) else Modifier)
          .padding(14.dp)
          .testTag("storefront_footer_card"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        // ROW 1 (Side-by-side 2 columns): Left = INFORMATION, Right = SUPPORT
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.Top
        ) {
          FooterLinkColumn(
            title = "INFORMATION",
            headingColor = fHeading,
            linkColor = fLink,
            items = listOf(
              "about" to "About us",
              "contact" to "Contact us",
              "terms" to "Terms & Conditions",
              "privacy" to "Privacy Policy",
              "data_deletion" to "Data Deletion"
            ),
            onItemClick = onOpenTopic,
            modifier = Modifier.weight(1f)
          )
          FooterLinkColumn(
            title = "SUPPORT",
            headingColor = fHeading,
            linkColor = fLink,
            items = listOf(
              "tracking" to "Order Tracking",
              "payment" to "Payment",
              "shipping" to "Shipping",
              "faq" to "FAQ"
            ),
            onItemClick = onOpenTopic,
            modifier = Modifier.weight(1f)
          )
        }

        HorizontalDivider(color = fHeading.copy(alpha = 0.14f))

        // ROW 2 (Side-by-side 2 columns): Left = CONSUMER POLICY, Right = SAJGOJ FASHION Contact Info
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.Top
        ) {
          FooterLinkColumn(
            title = "CONSUMER POLICY",
            headingColor = fHeading,
            linkColor = fLink,
            items = listOf(
              "refund" to "Refund Policy",
              "exchange" to "Exchange",
              "cancellation" to "Cancellation",
              "cookie" to "Cookie Policy",
              "discount" to "Extra Discount"
            ),
            onItemClick = onOpenTopic,
            modifier = Modifier.weight(1f)
          )

          // Right Column: Brand & Contact Info
          Column(
            modifier = Modifier
              .weight(1f)
              .testTag("footer_contact_info_block"),
            verticalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(22.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF0B0F19)),
                contentAlignment = Alignment.Center
              ) {
                Text(
                  text = config.storeName.take(1).uppercase(),
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Black,
                  color = Color.White
                )
              }
              Text(
                text = config.storeName,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Black,
                color = fHeading,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }

            Text(
              text = config.tagline.ifBlank { "আধুনিক ও রুচিশীল নারীদের প্রিমিয়াম কালেকশন।" },
              fontSize = 9.5.sp,
              color = fText.copy(alpha = 0.85f),
              lineHeight = 13.sp,
              maxLines = 3,
              overflow = TextOverflow.Ellipsis
            )

            Text(
              text = "📞 ${config.phone}",
              fontSize = 9.5.sp,
              fontWeight = FontWeight.SemiBold,
              color = fText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.clickable {
                runCatching { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${config.phone}"))) }
              }
            )
            Text(
              text = "💬 WA: ${config.whatsapp}",
              fontSize = 9.5.sp,
              fontWeight = FontWeight.SemiBold,
              color = fText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.clickable { onOpenWhatsApp() }
            )
            Text(
              text = "✉️ ${config.email}",
              fontSize = 9.5.sp,
              color = fText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.clickable {
                runCatching { context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${config.email}"))) }
              }
            )
            Text(
              text = "📍 ${config.address}",
              fontSize = 9.5.sp,
              color = fText,
              lineHeight = 12.sp,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
            Text(
              text = "🗺️ Google Map দেখুন ↗",
              fontSize = 9.5.sp,
              fontWeight = FontWeight.Bold,
              color = fLink,
              modifier = Modifier
                .clickable { showMapPreviewDialog = true }
                .padding(vertical = 2.dp)
                .testTag("footer_google_map_link")
            )
            Text(
              text = "🌐 FB  📸 IG  ▶️ YT",
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              color = fLink,
              modifier = Modifier.clickable { onOpenTopic("contact") }
            )
          }
        }

        HorizontalDivider(color = fHeading.copy(alpha = 0.14f))

        // ROW 3: Payment Methods
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "পেমেন্ট মেথড",
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Black,
            color = fHeading
          )

          @OptIn(ExperimentalLayoutApi::class)
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            if (config.bkashEnabled) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFFE2136E))
                  .padding(horizontal = 8.dp, vertical = 3.dp)
                  .testTag("footer_badge_bkash")
              ) {
                Text(text = "bKash", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
            if (config.nagadEnabled) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFFF6921E))
                  .padding(horizontal = 8.dp, vertical = 3.dp)
                  .testTag("footer_badge_nagad")
              ) {
                Text(text = "Nagad", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
            if (config.rocketEnabled) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFF8C3494))
                  .padding(horizontal = 8.dp, vertical = 3.dp)
                  .testTag("footer_badge_rocket")
              ) {
                Text(text = "Rocket", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
            if (config.codEnabled) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFF047857))
                  .padding(horizontal = 8.dp, vertical = 3.dp)
                  .testTag("footer_badge_cod")
              ) {
                Text(text = "Cash on Delivery", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
            if (config.visaEnabled) {
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color(0xFF1E3A8A))
                  .padding(horizontal = 8.dp, vertical = 3.dp)
                  .testTag("footer_badge_visa")
              ) {
                Text(text = "Visa / Mastercard", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
          }

          Text(
            text = "সারা দেশে নিরাপদ ক্যাশ অন ডেলিভারি ও ডিজিটাল পেমেন্ট সুবিধা।",
            fontSize = 10.sp,
            color = fText.copy(alpha = 0.8f)
          )
        }
      }
    }

    // 4 Trust Badges Grid (ordered via hp.trustBadgeOrder)
    if (hp.showTrustBadges) {
      val badgeMap = mapOf(
        "payment" to (hp.trust1Icon.ifBlank { "💳" } to hp.trust1Text.ifBlank { "নিরাপদ পেমেন্ট (bKash/COD)" }),
        "delivery" to (hp.trust2Icon.ifBlank { "⚡" } to hp.trust2Text.ifBlank { "দ্রুততম হোম ডেলিভারি" }),
        "return" to (hp.trust3Icon.ifBlank { "🔄" } to hp.trust3Text.ifBlank { "৭ দিনের সহজ রিটার্ন" }),
        "authentic" to (hp.trust4Icon.ifBlank { "👑" } to hp.trust4Text.ifBlank { "১০০% খাঁটি ও আসল পণ্য" })
      )
      val orderedBadges = hp.trustBadgeOrder.ifEmpty { listOf("payment", "delivery", "return", "authentic") }
        .mapNotNull { badgeMap[it] }

      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        orderedBadges.chunked(2).forEach { rowBadges ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            rowBadges.forEach { (icon, text) ->
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                  .weight(1f)
                  .clip(RoundedCornerShape(tRadius))
                  .background(Brush.horizontalGradient(listOf(tBgStart, tBgEnd)))
                  .then(if (tBorderW > 0.dp) Modifier.border(tBorderW, tBorder, RoundedCornerShape(tRadius)) else Modifier)
                  .padding(horizontal = 10.dp, vertical = 10.dp)
              ) {
                Text(text = icon, fontSize = 15.sp)
                Text(
                  text = text,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = tText,
                  maxLines = 2,
                  lineHeight = 13.sp,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.weight(1f)
                )
              }
            }
            if (rowBadges.size == 1) Spacer(modifier = Modifier.weight(1f))
          }
        }
      }
    }

    if (showGoogleMapAboveCopyright && config.showGoogleMap) {
      StorefrontGoogleMapCard(config = config, insideFooter = true, customStyle = mapCustomStyle)
    }

    // Copyright Bar
    if (hp.showCopyrightBar) {
      val copyTxt = hp.footerCopyrightOverride.ifBlank { "© 2026 ${config.storeName}. All Rights Reserved." }
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(cRadius))
          .background(Brush.horizontalGradient(listOf(cBgStart, cBgEnd)))
          .border(1.dp, cBorder, RoundedCornerShape(cRadius))
          .padding(horizontal = 12.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = copyTxt,
          fontSize = 10.5.sp,
          fontWeight = FontWeight.Bold,
          color = cText,
          textAlign = TextAlign.Center
        )
      }
    }
  }

  if (showMapPreviewDialog) {
    StoreGoogleMapDialog(
      config = config,
      onDismiss = { showMapPreviewDialog = false },
      onOpenExternalMap = { openStoreGoogleMap(context, config, directions = false) },
      onOpenDirections = { openStoreGoogleMap(context, config, directions = true) }
    )
  }
}

@Composable
private fun FooterLinkColumn(
  title: String,
  headingColor: Color,
  linkColor: Color,
  items: List<Pair<String, String>>,
  onItemClick: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = title,
      fontSize = 11.5.sp,
      fontWeight = FontWeight.Black,
      color = headingColor,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )
    HorizontalDivider(color = headingColor.copy(alpha = 0.16f), modifier = Modifier.padding(vertical = 3.dp))
    items.forEach { (key, label) ->
      Text(
        text = "▪ $label",
        fontSize = 10.5.sp,
        fontWeight = FontWeight.SemiBold,
        color = linkColor,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(6.dp))
          .clickable { onItemClick(key) }
          .padding(vertical = 4.dp)
          .testTag("footer_link_$key")
      )
    }
  }
}

@Composable
private fun StorefrontCatalogSortBar(
  productCount: Int,
  sortOption: ProductSortOption,
  onSortOptionSelected: (ProductSortOption) -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = Color.White,
    border = BorderStroke(1.dp, BorderGold.copy(alpha = 0.75f)),
    shadowElevation = 1.dp,
    modifier = Modifier
      .fillMaxWidth()
      .testTag("storefront_sort_bar")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 10.dp, vertical = 6.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = "🛍️ সকল পণ্য সাজান",
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Bold,
          color = RoyalMaroon,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = "$productCount টি প্রিমিয়াম কালেকশন",
          fontSize = 10.5.sp,
          color = AntiqueGoldDark,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      ProductSortDropdown(
        selectedOption = sortOption,
        onOptionSelected = onSortOptionSelected
      )
    }
  }
}

private fun resolveStoreMapQuery(config: StoreConfig): String =
  config.googleMapQuery.trim().ifBlank { config.address.trim().ifBlank { "Eastern Plaza, Hatirpool, Dhaka-1205" } }

private fun buildStoreMapOpenUrl(config: StoreConfig): String {
  val custom = config.googleMapUrl.trim()
  if (custom.startsWith("http")) return custom
  return "https://www.google.com/maps/search/?api=1&query=${Uri.encode(resolveStoreMapQuery(config))}"
}

private fun buildStoreMapDirectionsUrl(config: StoreConfig): String =
  "https://www.google.com/maps/dir/?api=1&destination=${Uri.encode(resolveStoreMapQuery(config))}"

private fun buildStoreMapEmbedUrl(config: StoreConfig): String =
  "https://maps.google.com/maps?q=${Uri.encode(resolveStoreMapQuery(config))}&t=&z=16&ie=UTF8&iwloc=&output=embed"

private fun openStoreGoogleMap(context: Context, config: StoreConfig, directions: Boolean) {
  val url = if (directions) buildStoreMapDirectionsUrl(config) else buildStoreMapOpenUrl(config)
  try {
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
  } catch (_: Exception) {
    Toast.makeText(context, "Google Map খোলা সম্ভব হয়নি", Toast.LENGTH_SHORT).show()
  }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun StorefrontGoogleMapCard(
  config: StoreConfig,
  insideFooter: Boolean = false,
  customStyle: BlockCustomStyle = BlockCustomStyle()
) {
  val context = LocalContext.current
  var showLiveMapDialog by remember { mutableStateOf(false) }
  val embedUrl = remember(config.googleMapQuery, config.address) { buildStoreMapEmbedUrl(config) }
  val mapBg = customStyle.bgColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, Color.White) } ?: Color.White
  val mapBorder = customStyle.borderColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, BorderGold) } ?: BorderGold
  val mapBorderW = (if (customStyle.borderWidthPx >= 0) customStyle.borderWidthPx else 1).coerceIn(0, 8).dp
  val mapRadius = (if (customStyle.radiusPx >= 0) customStyle.radiusPx else 16).coerceIn(0, 36).dp
  val mapFont = if (customStyle.fontFamily.isNotBlank()) resolvePageFontFamily(customStyle.fontFamily) else null
  val mapTitleCol = customStyle.titleColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, DarkEspresso) } ?: DarkEspresso
  val mapTextCol = customStyle.textColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, DarkEspresso.copy(alpha = 0.82f)) } ?: DarkEspresso.copy(alpha = 0.82f)
  val mapAccentCol = customStyle.accentColor.trim().takeIf { it.isNotBlank() }?.let { parseColorHex(it, NavyBlue) } ?: NavyBlue

  Surface(
    shape = RoundedCornerShape(mapRadius),
    color = mapBg,
    border = if (mapBorderW > 0.dp) BorderStroke(mapBorderW, mapBorder) else null,
    shadowElevation = 2.dp,
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = if (insideFooter) 4.dp else 10.dp)
      .testTag("storefront_google_map_card")
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
          Text(
            text = "📍 Google Map Location",
            fontFamily = mapFont,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (customStyle.accentColor.isNotBlank()) mapAccentCol else RoyalMaroon
          )
          Text(
            text = "আমাদের শোরুমে সরাসরি আসুন",
            fontFamily = mapFont,
            fontSize = (if (customStyle.titleSizePx in 10..32) customStyle.titleSizePx else 14).sp,
            fontWeight = FontWeight.Black,
            color = mapTitleCol,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = config.address,
            fontFamily = mapFont,
            fontSize = (if (customStyle.textSizePx in 9..24) customStyle.textSizePx else 11).sp,
            fontWeight = FontWeight.SemiBold,
            color = mapTextCol,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 14.sp
          )
          Text(
            text = "🕒 ১০:০০–২১:৩০ • 📞 ${config.phone}",
            fontFamily = mapFont,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = AntiqueGoldDark,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        // Compact square mini-map preview right next to the block title
        Box(
          modifier = Modifier
            .size(76.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(CreamSurface)
            .border(1.5.dp, BorderGold, RoundedCornerShape(12.dp))
            .clickable { showLiveMapDialog = true }
            .testTag("storefront_mini_map_square")
        ) {
          AndroidView(
            factory = { ctx ->
              runCatching {
                WebView(ctx).apply {
                  settings.javaScriptEnabled = true
                  settings.domStorageEnabled = true
                  settings.useWideViewPort = true
                  settings.loadWithOverviewMode = true
                  setInitialScale(45)
                  isHorizontalScrollBarEnabled = false
                  isVerticalScrollBarEnabled = false
                  webViewClient = WebViewClient()
                  loadUrl(embedUrl)
                }
              }.getOrElse { android.view.View(ctx) }
            },
            update = { view ->
              val wv = view as? WebView ?: return@AndroidView
              if (wv.url != embedUrl) {
                wv.loadUrl(embedUrl)
              }
            },
            modifier = Modifier.fillMaxSize()
          )
          // Transparent click overlay so tapping the square map opens the interactive map dialog cleanly
          Box(
            modifier = Modifier
              .fillMaxSize()
              .clickable { showLiveMapDialog = true }
          )
          Box(
            modifier = Modifier
              .align(Alignment.BottomEnd)
              .padding(4.dp)
              .clip(RoundedCornerShape(6.dp))
              .background(Color.Black.copy(alpha = 0.72f))
              .padding(horizontal = 4.dp, vertical = 2.dp)
          ) {
            Text(
              text = "↗",
              fontSize = 9.sp,
              fontWeight = FontWeight.Black,
              color = Color.White
            )
          }
        }
      }

      HorizontalDivider(color = BorderGold.copy(alpha = 0.45f))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Button(
          onClick = { openStoreGoogleMap(context, config, directions = false) },
          colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
          modifier = Modifier
            .weight(1f)
            .heightIn(min = 48.dp)
            .testTag("storefront_open_gmaps_btn")
        ) {
          Text("🗺️ গুগল ম্যাপে খুলুন", fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        }
        Button(
          onClick = { openStoreGoogleMap(context, config, directions = true) },
          colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
          modifier = Modifier
            .weight(1f)
            .heightIn(min = 48.dp)
            .testTag("storefront_directions_btn")
        ) {
          Text("🧭 ডিরেকশন নিন", fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        }
      }
    }
  }

  if (showLiveMapDialog) {
    StoreGoogleMapDialog(
      config = config,
      onDismiss = { showLiveMapDialog = false },
      onOpenExternalMap = { openStoreGoogleMap(context, config, directions = false) },
      onOpenDirections = { openStoreGoogleMap(context, config, directions = true) }
    )
  }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun StoreGoogleMapDialog(
  config: StoreConfig,
  onDismiss: () -> Unit,
  onOpenExternalMap: () -> Unit,
  onOpenDirections: () -> Unit
) {
  val embedUrl = remember(config.googleMapQuery, config.address) { buildStoreMapEmbedUrl(config) }

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = CreamBackground,
      border = BorderStroke(1.2.dp, BorderGold),
      modifier = Modifier
        .fillMaxWidth()
        .testTag("store_google_map_dialog")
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
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "📍 ${config.storeName}",
              fontSize = 14.sp,
              fontWeight = FontWeight.Black,
              color = RoyalMaroon
            )
            Text(
              text = config.address,
              fontSize = 11.sp,
              color = DarkEspresso,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(48.dp)
          ) {
            Icon(imageVector = Icons.Default.Close, contentDescription = "বন্ধ করুন", tint = RoyalMaroon)
          }
        }

        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, BorderGold, RoundedCornerShape(14.dp))
        ) {
          AndroidView(
            factory = { ctx ->
              WebView(ctx).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                webViewClient = WebViewClient()
                loadUrl(embedUrl)
              }
            },
            update = { webView ->
              if (webView.url != embedUrl) {
                webView.loadUrl(embedUrl)
              }
            },
            modifier = Modifier.fillMaxSize()
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Button(
            onClick = onOpenExternalMap,
            colors = ButtonDefaults.buttonColors(containerColor = NavyBlue),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
          ) {
            Text("গুগল ম্যাপ অ্যাপে খুলুন", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, maxLines = 1)
          }
          Button(
            onClick = onOpenDirections,
            colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 48.dp)
          ) {
            Text("🧭 ডিরেকশন নিন", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, maxLines = 1)
          }
        }
      }
    }
  }
}


