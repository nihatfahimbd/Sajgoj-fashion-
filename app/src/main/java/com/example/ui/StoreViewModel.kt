package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import android.content.Context
import android.graphics.Bitmap
import com.example.ai.AiStylistSuggestion
import com.example.ai.AiTaskState
import com.example.ai.SajgojAiService
import com.example.data.model.BannerItem
import com.example.data.model.CartItem
import com.example.data.model.Category
import com.example.data.model.ComboPack
import com.example.data.model.Coupon
import com.example.data.model.CourierConfig
import com.example.data.model.CustomerLoyaltyCalculator
import com.example.data.model.CustomerLoyaltyStatus
import com.example.data.model.HomeSectionConfig
import com.example.data.model.InventorySyncEvent
import com.example.data.model.ManagedUserHelper
import com.example.data.model.ManagedUserProfile
import com.example.data.model.ManagedUserWithStats
import com.example.data.model.Order
import com.example.data.model.OrderItem
import com.example.data.model.OrderStatusNotification
import com.example.data.model.OrderTrackingSyncState
import com.example.data.model.PixelConfig
import com.example.data.model.PosInventoryItem
import com.example.data.model.Product
import com.example.data.model.ProductQuestion
import com.example.data.model.ProductReview
import com.example.data.model.ReelItem
import com.example.data.model.ReturnRecord
import com.example.data.model.SavedAddress
import com.example.data.model.SmsQueueItem
import com.example.data.model.StoreConfig
import com.example.data.model.SupportChatFeedState
import com.example.data.model.SupportChatMessage
import com.example.data.model.SupportChatThread
import com.example.data.model.SyncErrorLog
import com.example.data.model.SyncHealthState
import com.example.data.repository.StoreRepository
import com.example.data.repository.SupportChatRepository
import com.example.firebase.AuthUserSummary
import com.example.firebase.GoogleAuthHelper
import com.example.firebase.GoogleAuthHelper.authStateFlow
import com.example.notifications.OrderNotificationBus
import com.example.notifications.OrderNotificationHelper
import com.example.sms.SimSmsGatewayManager
import com.example.util.AdminQrLookupHelper
import com.example.util.AdminQrLookupResult
import com.example.util.VisualImageSearchHelper
import com.example.util.VisualSearchAnalysis
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class ImageSearchState(
  val imageUri: String,
  val fileName: String,
  val colorLabelBn: String,
  val colorHex: Long,
  val matchedIds: List<String>,
  val scores: Map<String, Int>
)

enum class AppScreen {
  STOREFRONT,
  ADMIN_PANEL,
  CUSTOMER_PROFILE,
  INFO_PAGE
}

enum class ProductSortOption(val label: String, val subtitleBn: String) {
  DEFAULT("Default (Featured)", "জনপ্রিয় / ডিফল্ট"),
  PRICE_LOW_TO_HIGH("Price: Low to High", "কম দাম থেকে বেশি"),
  PRICE_HIGH_TO_LOW("Price: High to Low", "বেশি দাম থেকে কম"),
  NEWEST_ARRIVALS("Newest Arrivals", "সর্বশেষ নতুন পণ্য")
}

fun sortStorefrontProducts(
  products: List<Product>,
  sortOption: ProductSortOption
): List<Product> {
  return when (sortOption) {
    ProductSortOption.PRICE_LOW_TO_HIGH -> products.sortedWith(
      compareBy<Product> { it.price }
        .thenByDescending { it.createdAt }
        .thenBy { it.id }
    )
    ProductSortOption.PRICE_HIGH_TO_LOW -> products.sortedWith(
      compareByDescending<Product> { it.price }
        .thenByDescending { it.createdAt }
        .thenBy { it.id }
    )
    ProductSortOption.NEWEST_ARRIVALS -> products.sortedWith(
      compareByDescending<Product> { it.createdAt }
        .thenBy { it.id }
    )
    ProductSortOption.DEFAULT -> products
  }
}

enum class AdminTab(val title: String, val icon: String) {
  DASHBOARD("ড্যাশবোর্ড", "📊"),
  HOME_PAGE_SETTING("Home Page Setting", "🏠"),
  PAGE_CONFIG("Page Configuration", "🛠️"),
  PRODUCTS("প্রোডাক্ট", "👗"),
  ORDERS("অর্ডার", "📦"),
  USER_MANAGEMENT("User Management", "🛡️"),
  QA("Q&A", "❓"),
  SUPPORT_CHAT("সাপোর্ট চ্যাট", "💬"),
  SHIPPING_INFO("Shipping info", "🚚"),
  MARKETING("মার্কেটিং", "🎁"),
  SMS_GATEWAY("SMS গেটওয়ে", "📲"),
  SETTINGS("সেটিংস", "⚙️")
}

@OptIn(ExperimentalCoroutinesApi::class)
class StoreViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = StoreRepository(application)
  private val supportChatRepository = SupportChatRepository(application)

  val products: StateFlow<List<Product>> = repository.products
  val reviews: StateFlow<List<ProductReview>> = repository.reviews
  val productQuestions: StateFlow<List<ProductQuestion>> = repository.productQuestions
  val categories: StateFlow<List<Category>> = repository.categories
  val cart: StateFlow<List<CartItem>> = repository.cart
  val orders: StateFlow<List<Order>> = repository.orders
  val returns: StateFlow<List<ReturnRecord>> = repository.returns
  val coupons: StateFlow<List<Coupon>> = repository.coupons
  val banners: StateFlow<List<BannerItem>> = repository.banners
  val homeSections: StateFlow<List<HomeSectionConfig>> = repository.homeSections
  val reels: StateFlow<List<ReelItem>> = repository.reels
  val combos: StateFlow<List<ComboPack>> = repository.combos
  val storeConfig: StateFlow<StoreConfig> = repository.storeConfig
  val courierConfig: StateFlow<CourierConfig> = repository.courierConfig
  val pixelConfig: StateFlow<PixelConfig> = repository.pixelConfig
  val posInventory: StateFlow<Map<String, PosInventoryItem>> = repository.posInventory
  val syncEvents: StateFlow<List<InventorySyncEvent>> = repository.syncEvents
  val syncHealth: StateFlow<SyncHealthState> = repository.syncHealth
  val syncErrorLogs: StateFlow<List<SyncErrorLog>> = repository.syncErrorLogs
  val smsQueue: StateFlow<List<SmsQueueItem>> = repository.smsQueue
  val orderNotifications: StateFlow<List<OrderStatusNotification>> = repository.orderNotifications
  val savedAddresses: StateFlow<List<SavedAddress>> = repository.savedAddresses
  val managedUsers: StateFlow<List<ManagedUserProfile>> = repository.managedUsers
  val orderTrackingSyncState: StateFlow<OrderTrackingSyncState> = repository.orderTrackingSyncState
  val unreadOrderNotificationCount: StateFlow<Int> = repository.orderNotifications
    .map { list -> list.count { !it.read } }
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

  private val _activeOrderBannerAlert = MutableStateFlow<OrderStatusNotification?>(null)
  val activeOrderBannerAlert: StateFlow<OrderStatusNotification?> = _activeOrderBannerAlert.asStateFlow()

  private val _isProcessingSmsQueue = MutableStateFlow(false)
  val isProcessingSmsQueue: StateFlow<Boolean> = _isProcessingSmsQueue.asStateFlow()

  private val _smsGatewayLastLog = MutableStateFlow("স্ট্যান্ডবাই (SIM Gateway প্রস্তুত)")
  val smsGatewayLastLog: StateFlow<String> = _smsGatewayLastLog.asStateFlow()

  // UI State
  private val _currentScreen = MutableStateFlow(AppScreen.STOREFRONT)
  val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

  private val _adminTab = MutableStateFlow(AdminTab.DASHBOARD)
  val adminTab: StateFlow<AdminTab> = _adminTab.asStateFlow()

  private val _isAdminLoggedIn = MutableStateFlow(false)
  val isAdminLoggedIn: StateFlow<Boolean> = _isAdminLoggedIn.asStateFlow()

  private val _searchQuery = MutableStateFlow("")
  val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

  private val _selectedCategory = MutableStateFlow("All")
  val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

  private val _sortOption = MutableStateFlow(ProductSortOption.DEFAULT)
  val sortOption: StateFlow<ProductSortOption> = _sortOption.asStateFlow()

  private val _imageSearchState = MutableStateFlow<ImageSearchState?>(null)
  val imageSearchState: StateFlow<ImageSearchState?> = _imageSearchState.asStateFlow()

  private val _homeScrollTrigger = MutableStateFlow(0)
  val homeScrollTrigger: StateFlow<Int> = _homeScrollTrigger.asStateFlow()

  private val _selectedProduct = MutableStateFlow<Product?>(null)
  val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

  private val _selectedOrderInvoice = MutableStateFlow<Order?>(null)
  val selectedOrderInvoice: StateFlow<Order?> = _selectedOrderInvoice.asStateFlow()

  private val _selectedShippingLabelOrder = MutableStateFlow<Order?>(null)
  val selectedShippingLabelOrder: StateFlow<Order?> = _selectedShippingLabelOrder.asStateFlow()

  private val _isCartOpen = MutableStateFlow(false)
  val isCartOpen: StateFlow<Boolean> = _isCartOpen.asStateFlow()

  private val _isCheckoutOpen = MutableStateFlow(false)
  val isCheckoutOpen: StateFlow<Boolean> = _isCheckoutOpen.asStateFlow()

  private val _activePolicyTopic = MutableStateFlow<String?>(null)
  val activePolicyTopic: StateFlow<String?> = _activePolicyTopic.asStateFlow()

  private val _toastEvent = MutableSharedFlow<String>(extraBufferCapacity = 32)
  val toastEvent: SharedFlow<String> = _toastEvent.asSharedFlow()

  private val _authUser = MutableStateFlow<AuthUserSummary?>(null)
  val authUser: StateFlow<AuthUserSummary?> = _authUser.asStateFlow()

  val customerLoyaltyStatus: StateFlow<CustomerLoyaltyStatus> =
    combine(orders, _authUser) { orderList, user ->
      CustomerLoyaltyCalculator.calculate(orders = orderList, authUser = user)
    }.stateIn(
      viewModelScope,
      SharingStarted.WhileSubscribed(5000),
      CustomerLoyaltyCalculator.calculate(emptyList(), null)
    )

  val derivedManagedUsers: StateFlow<List<ManagedUserWithStats>> =
    combine(managedUsers, orders, returns, _authUser) { mUsers, ordList, retList, user ->
      ManagedUserHelper.mergeUsersWithStats(
        managedUsers = mUsers,
        orders = ordList,
        returns = retList,
        authUser = user
      )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val currentUserManagedProfile: StateFlow<ManagedUserProfile?> =
    combine(derivedManagedUsers, _authUser, savedAddresses) { merged, user, addrs ->
      val userEmail = user?.email.orEmpty().trim()
      val userUid = user?.uid.orEmpty().trim()
      val defPhone = addrs.firstOrNull { it.isDefault }?.phone
        ?: addrs.firstOrNull()?.phone.orEmpty()
      val normDefPhone = ManagedUserHelper.normalizePhone(defPhone)
      merged.firstOrNull { item ->
        val u = item.profile
        (userEmail.isNotBlank() && u.email.equals(userEmail, ignoreCase = true)) ||
          (userUid.isNotBlank() && u.id == userUid) ||
          (normDefPhone.length >= 6 && ManagedUserHelper.normalizePhone(u.phone) == normDefPhone)
      }?.profile
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

  private val _isAuthBusy = MutableStateFlow(false)
  val isAuthBusy: StateFlow<Boolean> = _isAuthBusy.asStateFlow()

  private val _aiStylistState = MutableStateFlow<AiTaskState<AiStylistSuggestion>>(AiTaskState.Idle)
  val aiStylistState: StateFlow<AiTaskState<AiStylistSuggestion>> = _aiStylistState.asStateFlow()

  private val _aiAdminInsightsState = MutableStateFlow<AiTaskState<String>>(AiTaskState.Idle)
  val aiAdminInsightsState: StateFlow<AiTaskState<String>> = _aiAdminInsightsState.asStateFlow()

  private val _selectedAdminChatId = MutableStateFlow<String?>(null)
  val selectedAdminChatId: StateFlow<String?> = _selectedAdminChatId.asStateFlow()

  private val _isSendingSupportChat = MutableStateFlow(false)
  val isSendingSupportChat: StateFlow<Boolean> = _isSendingSupportChat.asStateFlow()

  val customerSupportThreadState: StateFlow<SupportChatFeedState<SupportChatThread?>> =
    _authUser.flatMapLatest { user ->
      if (user == null || user.uid.isBlank()) {
        flowOf(SupportChatFeedState.Idle)
      } else {
        supportChatRepository.observeCustomerThread(user.uid)
      }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SupportChatFeedState.Idle)

  val customerSupportMessagesState: StateFlow<SupportChatFeedState<List<SupportChatMessage>>> =
    _authUser.flatMapLatest { user ->
      if (user == null || user.uid.isBlank()) {
        flowOf(SupportChatFeedState.Idle)
      } else {
        supportChatRepository.observeMessages(user.uid)
      }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SupportChatFeedState.Idle)

  val adminSupportThreadsState: StateFlow<SupportChatFeedState<List<SupportChatThread>>> =
    _authUser.flatMapLatest { user ->
      if (user == null || !user.isAdmin) {
        flowOf(SupportChatFeedState.Idle)
      } else {
        supportChatRepository.observeAdminThreads()
      }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SupportChatFeedState.Idle)

  val adminSelectedChatMessagesState: StateFlow<SupportChatFeedState<List<SupportChatMessage>>> =
    combine(_authUser, _selectedAdminChatId) { user, chatId -> user to chatId }
      .flatMapLatest { (user, chatId) ->
        if (user == null || !user.isAdmin || chatId.isNullOrBlank()) {
          flowOf(SupportChatFeedState.Idle)
        } else {
          supportChatRepository.observeMessages(chatId)
        }
      }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SupportChatFeedState.Idle)

  val adminUnreadSupportCount: StateFlow<Int> =
    adminSupportThreadsState.map { state ->
      (state as? SupportChatFeedState.Ready)?.data?.sumOf { it.unreadByAdmin } ?: 0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

  val customerUnreadSupportCount: StateFlow<Int> =
    customerSupportThreadState.map { state ->
      (state as? SupportChatFeedState.Ready)?.data?.unreadByCustomer ?: 0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

  init {
    try {
      if (FirebaseApp.getApps(application).isNotEmpty()) {
        viewModelScope.launch {
          Firebase.auth.authStateFlow().collectLatest { firebaseUser ->
            val summary = GoogleAuthHelper.toSummary(firebaseUser)
            _authUser.value = summary
            repository.onAuthSessionChanged(firebaseUser)
            if (summary?.isAdmin == true) {
              _isAdminLoggedIn.value = true
            }
          }
        }
      }
    } catch (_: Exception) {
      // Safe fallback in isolated JVM unit test environments without FirebaseApp initialization
    }

    // Automatic Personal SIM SMS Gateway background queue processor (when toggled ON + SEND_SMS permission granted)
    viewModelScope.launch {
      combine(repository.smsQueue, repository.storeConfig) { queue, cfg ->
        cfg to queue.filter { it.status == "pending" && it.channel == "sim_gateway" }
      }.collectLatest { (cfg, pendingSimItems) ->
        if (cfg.smsGatewayDeviceEnabled &&
          pendingSimItems.isNotEmpty() &&
          SimSmsGatewayManager.hasSendSmsPermission(getApplication()) &&
          !_isProcessingSmsQueue.value
        ) {
          processPendingSmsQueueInternal(requireGatewaySwitch = true)
        }
      }
    }

    // Automated order status alert listener (Firestore real-time updates + local status transitions)
    viewModelScope.launch {
      repository.latestStatusAlert.collect { notif ->
        _activeOrderBannerAlert.value = notif
        _toastEvent.emit(OrderNotificationHelper.toastSummary(notif))
      }
    }

    // Incoming Firebase Cloud Messaging (FCM) push listener
    viewModelScope.launch {
      OrderNotificationBus.events.collect { fcmNotif ->
        repository.recordIncomingNotification(fcmNotif)
      }
    }
  }

  // Filtered Products (supports bilingual voice/text search, category filter, visual image search, and sorting)
  val filteredProducts: StateFlow<List<Product>> = combine(
    repository.products,
    _searchQuery,
    _selectedCategory,
    _imageSearchState,
    _sortOption
  ) { productList, query, cat, imgState, sort ->
    val trimmed = query.trim().lowercase()
    val expandedTerms = if (trimmed.isNotEmpty()) VisualImageSearchHelper.expandSearchAliases(trimmed) else emptyList()

    val filtered = productList.filter { product ->
      if (product.isDraft || !product.enabledForWeb) return@filter false
      val matchesSearch = if (trimmed.isEmpty()) {
        true
      } else {
        val haystack = "${product.name} ${product.sku} ${product.category} ${product.description} ${product.colors.joinToString(" ")}".lowercase()
        haystack.contains(trimmed) || expandedTerms.any { it.isNotEmpty() && haystack.contains(it) }
      }
      val matchesCategory = cat == "All" || product.category == cat
      val matchesImage = imgState == null || imgState.matchedIds.contains(product.id)
      matchesSearch && matchesCategory && matchesImage
    }

    when {
      sort != ProductSortOption.DEFAULT -> sortStorefrontProducts(filtered, sort)
      imgState != null -> filtered.sortedByDescending { imgState.scores[it.id] ?: 0 }
      else -> filtered
    }
  }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

  fun setScreen(screen: AppScreen) {
    _currentScreen.value = screen
  }

  fun setAdminTab(tab: AdminTab) {
    _adminTab.value = tab
  }

  fun setSearchQuery(query: String) {
    _searchQuery.value = query
  }

  fun setSelectedCategory(category: String) {
    _selectedCategory.value = category
  }

  fun setSortOption(option: ProductSortOption) {
    _sortOption.value = option
  }

  fun applyImageSearch(uriString: String, fileName: String, analysis: VisualSearchAnalysis) {
    _imageSearchState.value = ImageSearchState(
      imageUri = uriString,
      fileName = fileName,
      colorLabelBn = analysis.colorProfile.labelBn,
      colorHex = analysis.colorProfile.colorHex,
      matchedIds = analysis.matchedProductIds,
      scores = analysis.scores
    )
    _searchQuery.value = ""
    _selectedCategory.value = "All"
    _currentScreen.value = AppScreen.STOREFRONT
    emitToast("🖼️ ছবির রঙ (${analysis.colorProfile.labelBn}) অনুযায়ী ${analysis.matchedProductIds.size}টি পণ্য পাওয়া গেছে!")
  }

  fun clearImageSearch() {
    _imageSearchState.value = null
  }

  fun resetHomeFilters() {
    _searchQuery.value = ""
    _selectedCategory.value = "All"
    _sortOption.value = ProductSortOption.DEFAULT
    _imageSearchState.value = null
    _currentScreen.value = AppScreen.STOREFRONT
    _homeScrollTrigger.value = _homeScrollTrigger.value + 1
    emitToast("🏠 হোম পেজ ও সকল পণ্য প্রদর্শিত হচ্ছে")
  }

  fun handleScannedPayload(rawText: String): Boolean {
    val clean = rawText.trim()
    if (clean.isEmpty()) return false
    val matched = VisualImageSearchHelper.findProductByScanPayload(clean, products.value)
    return if (matched != null) {
      _currentScreen.value = AppScreen.STOREFRONT
      _selectedProduct.value = matched
      emitToast("🎉 পণ্য পাওয়া গেছে: ${matched.name}")
      true
    } else {
      _searchQuery.value = clean
      _selectedCategory.value = "All"
      _imageSearchState.value = null
      _currentScreen.value = AppScreen.STOREFRONT
      emitToast("📷 কোড '$clean' দিয়ে প্রোডাক্ট খোঁজা হচ্ছে...")
      false
    }
  }

  fun handleIncomingDomainLink(rawUrl: String): Boolean {
    val clean = rawUrl.trim()
    if (clean.isEmpty()) return false

    when (val lookup = AdminQrLookupHelper.lookup(clean, products.value, orders.value)) {
      is AdminQrLookupResult.OrderMatch -> {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedProduct.value = null
        _isCartOpen.value = false
        openInvoice(lookup.order)
        emitToast("🧾 অর্ডার #${lookup.order.id} খোলা হয়েছে")
        return true
      }
      is AdminQrLookupResult.ProductMatch -> {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedOrderInvoice.value = null
        _isCartOpen.value = false
        _selectedProduct.value = lookup.product
        emitToast("✨ ${lookup.product.name}")
        return true
      }
      is AdminQrLookupResult.NotFound -> Unit
    }

    val orderIdHint = Regex(
      "#order-([a-zA-Z0-9_#-]+)|[?&](?:order|orderId)=([a-zA-Z0-9_#-]+)|/orders?/([a-zA-Z0-9_#-]+)",
      RegexOption.IGNORE_CASE
    ).find(clean)?.let { m -> m.groupValues[1].ifBlank { m.groupValues[2] }.ifBlank { m.groupValues[3] } }
    if (!orderIdHint.isNullOrBlank()) {
      openOrderById(orderIdHint)
      return false
    }

    val parsedPath = try {
      android.net.Uri.parse(clean).path?.lowercase()?.trimEnd('/')?.ifBlank { "/" } ?: "/"
    } catch (_: Exception) {
      "/"
    }

    val policyPathMap = mapOf(
      "/privacy-policy" to "privacy",
      "/privacy" to "privacy",
      "/data-deletion" to "data_deletion",
      "/user-data-deletion" to "data_deletion",
      "/terms-and-conditions" to "terms",
      "/terms" to "terms",
      "/terms-of-service" to "terms",
      "/about-us" to "about",
      "/about" to "about",
      "/contact-us" to "contact",
      "/contact" to "contact",
      "/refund-policy" to "refund",
      "/return-policy" to "refund",
      "/shipping-policy" to "shipping",
      "/delivery-policy" to "shipping",
      "/exchange-policy" to "exchange",
      "/cancellation-policy" to "cancellation",
      "/cookie-policy" to "cookie",
      "/payment-policy" to "payment",
      "/faq" to "faq",
      "/order-tracking" to "tracking",
      "/track-order" to "tracking",
      "/offers" to "discount"
    )

    if (parsedPath == "/profile" || parsedPath == "/account" || parsedPath == "/customer-profile") {
      _selectedProduct.value = null
      _selectedOrderInvoice.value = null
      _isCartOpen.value = false
      _isCheckoutOpen.value = false
      _currentScreen.value = AppScreen.CUSTOMER_PROFILE
      emitToast("👤 কাস্টমার প্রোফাইল ড্যাশবোর্ড খোলা হয়েছে")
      return true
    }

    val matchedTopic = policyPathMap[parsedPath]
    if (matchedTopic != null) {
      _selectedProduct.value = null
      _selectedOrderInvoice.value = null
      _isCartOpen.value = false
      _isCheckoutOpen.value = false
      _activePolicyTopic.value = matchedTopic
      _currentScreen.value = AppScreen.INFO_PAGE
      emitToast("📄 পেজ খোলা হয়েছে")
      return true
    }

    when {
      parsedPath == "/checkout" -> {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedProduct.value = null
        _isCartOpen.value = false
        _isCheckoutOpen.value = true
        emitToast("💳 চেকআউট খোলা হয়েছে")
        return true
      }
      parsedPath == "/cart" -> {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedProduct.value = null
        _isCheckoutOpen.value = false
        _isCartOpen.value = true
        emitToast("🛒 শপিং কার্ট খোলা হয়েছে")
        return true
      }
      parsedPath == "/categories" || parsedPath == "/products" -> {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedCategory.value = "All"
        _selectedProduct.value = null
        emitToast("🛍️ সকল কালেকশন খোলা হয়েছে")
        return true
      }
      parsedPath.startsWith("/product/") -> {
        val rawPid = android.net.Uri.decode(parsedPath.removePrefix("/product/")).trim()
        val prod = products.value.firstOrNull {
          it.id.equals(rawPid, ignoreCase = true) ||
            it.sku.equals(rawPid, ignoreCase = true) ||
            it.name.lowercase().replace(" ", "-") == rawPid.lowercase()
        }
        if (prod != null) {
          _currentScreen.value = AppScreen.STOREFRONT
          _selectedOrderInvoice.value = null
          _isCartOpen.value = false
          _selectedProduct.value = prod
          emitToast("✨ ${prod.name}")
          return true
        }
      }
      parsedPath.startsWith("/category/") -> {
        val rawCat = android.net.Uri.decode(parsedPath.removePrefix("/category/")).trim()
        val matchedCat = categories.value.firstOrNull {
          it.name.equals(rawCat, ignoreCase = true) ||
            it.name.lowercase().replace(" ", "-") == rawCat.lowercase()
        }?.name ?: rawCat
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedCategory.value = matchedCat
        _selectedProduct.value = null
        emitToast("🏷️ ক্যাটাগরি: $matchedCat")
        return true
      }
    }

    _currentScreen.value = AppScreen.STOREFRONT
    _selectedProduct.value = null
    _selectedOrderInvoice.value = null
    _isCartOpen.value = false
    emitToast("🌐 সাজগোজ ফ্যাশন স্টোর খোলা হয়েছে")
    return true
  }

  fun handleBannerClick(banner: BannerItem, context: android.content.Context) {
    val raw = banner.link.trim()
    if (raw.isBlank()) return
    if (raw.startsWith("http://", ignoreCase = true) || raw.startsWith("https://", ignoreCase = true)) {
      if (!raw.contains("sajgoj.nfbd.workers.dev", ignoreCase = true)) {
        runCatching {
          context.startActivity(
            android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(raw))
              .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
          )
        }
        return
      }
    }
    if (raw.startsWith("#product-", ignoreCase = true)) {
      val pid = raw.removePrefix("#product-").trim()
      val prod = products.value.firstOrNull { it.id.equals(pid, ignoreCase = true) || it.sku.equals(pid, ignoreCase = true) }
      if (prod != null) {
        _currentScreen.value = AppScreen.STOREFRONT
        _selectedProduct.value = prod
        return
      }
    }
    if (raw.startsWith("#cat=", ignoreCase = true)) {
      val cat = android.net.Uri.decode(raw.removePrefix("#cat=")).trim()
      _currentScreen.value = AppScreen.STOREFRONT
      _selectedCategory.value = cat.ifBlank { "All" }
      return
    }
    val normalized = if (raw.startsWith("/") || raw.startsWith("http", ignoreCase = true)) raw else "/$raw"
    handleIncomingDomainLink(normalized)
  }

  fun openPolicyTopic(topic: String?) {
    if (topic.isNullOrBlank()) {
      closePolicyPage()
    } else {
      _activePolicyTopic.value = topic
      _currentScreen.value = AppScreen.INFO_PAGE
    }
  }

  fun clearPolicyTopic() {
    _activePolicyTopic.value = null
  }

  fun closePolicyPage() {
    _activePolicyTopic.value = null
    _currentScreen.value = AppScreen.STOREFRONT
  }

  fun openProductDetail(product: Product) {
    _selectedProduct.value = product
  }

  fun closeProductDetail() {
    _selectedProduct.value = null
  }

  fun openInvoice(order: Order) {
    _selectedOrderInvoice.value = order
  }

  fun closeInvoice() {
    _selectedOrderInvoice.value = null
  }

  fun openShippingLabel(order: Order) {
    _selectedShippingLabelOrder.value = order
  }

  fun closeShippingLabel() {
    _selectedShippingLabelOrder.value = null
  }

  fun setCartOpen(open: Boolean) {
    _isCartOpen.value = open
  }

  fun setCheckoutOpen(open: Boolean) {
    _isCheckoutOpen.value = open
  }

  fun loginAdmin(password: String): Boolean {
    if (password == "admin123" || password == "sajgoj2026") {
      _isAdminLoggedIn.value = true
      _currentScreen.value = AppScreen.ADMIN_PANEL
      emitToast("স্বাগতম! অ্যাডমিন প্যানেল আনলক করা হয়েছে।")
      return true
    } else {
      emitToast("ভুল পাসওয়ার্ড! অনুগ্রহ করে সঠিক পাসওয়ার্ড দিন।")
      return false
    }
  }

  fun logoutAdmin() {
    _isAdminLoggedIn.value = false
    _authUser.value = null
    _currentScreen.value = AppScreen.STOREFRONT
    viewModelScope.launch {
      withContext(NonCancellable) {
        try {
          if (FirebaseApp.getApps(getApplication()).isNotEmpty()) {
            repository.onAuthSessionChanged(null)
            GoogleAuthHelper.signOut(getApplication())
          }
        } catch (_: Exception) {
        }
      }
    }
    emitToast("অ্যাডমিন প্যানেল থেকে লগআউট সম্পন্ন হয়েছে।")
  }

  fun signInWithGoogle(activityContext: Context, unlockAdminIfVerified: Boolean = false) {
    if (_isAuthBusy.value) return
    viewModelScope.launch {
      _isAuthBusy.value = true
      val result = GoogleAuthHelper.signInInteractive(activityContext)
      _isAuthBusy.value = false
      result.onSuccess { user ->
        val summary = GoogleAuthHelper.toSummary(user)
        val matched = derivedManagedUsers.value.firstOrNull { item ->
          val u = item.profile
          (summary?.email?.isNotBlank() == true && u.email.equals(summary.email, ignoreCase = true)) ||
            (summary?.uid?.isNotBlank() == true && u.id == summary.uid)
        }?.profile
        if (summary?.isAdmin != true && matched != null && matched.accountStatus == "blocked") {
          withContext(NonCancellable) {
            GoogleAuthHelper.signOut(activityContext)
          }
          _authUser.value = null
          emitToast("🚫 অ্যাকাউন্ট ব্লক করা আছে! কারণ: ${matched.blockReason.ifBlank { "অ্যাডমিনের সাথে যোগাযোগ করুন।" }}")
          return@onSuccess
        }
        if (summary?.isAdmin != true && matched != null && matched.loginLocked) {
          withContext(NonCancellable) {
            GoogleAuthHelper.signOut(activityContext)
          }
          _authUser.value = null
          emitToast("🔐 আপনার লগইন লক করা হয়েছে! অ্যাডমিন আনলক করলে প্রবেশ করতে পারবেন।")
          return@onSuccess
        }
        _authUser.value = summary
        repository.onAuthSessionChanged(user)
        if (summary?.isAdmin == true) {
          _isAdminLoggedIn.value = true
          if (unlockAdminIfVerified) {
            _currentScreen.value = AppScreen.ADMIN_PANEL
          }
          emitToast("✅ অ্যাডমিন অ্যাকাউন্ট (${summary.email}) ভেরিফাইড ও সিঙ্কড!")
        } else if (unlockAdminIfVerified) {
          emitToast("👋 ${summary?.displayName ?: "ইউজার"} সাইন-ইন সম্পন্ন! (অ্যাডমিন অনুমতি সীমিত)")
        } else {
          emitToast("👋 স্বাগতম ${summary?.displayName ?: ""}! ক্লাউড সিঙ্ক সক্রিয় হয়েছে।")
        }
      }.onFailure { err ->
        emitToast("⚠️ ${err.localizedMessage ?: "Google Sign-In সম্পন্ন হয়নি।"}")
      }
    }
  }

  fun signOutGoogle(context: Context) {
    viewModelScope.launch {
      _isAuthBusy.value = true
      withContext(NonCancellable) {
        repository.onAuthSessionChanged(null)
        GoogleAuthHelper.signOut(context)
      }
      _authUser.value = null
      _isAdminLoggedIn.value = false
      _isAuthBusy.value = false
      emitToast("Google অ্যাকাউন্ট থেকে সাইন-আউট সম্পন্ন হয়েছে।")
    }
  }

  fun saveCustomerAddress(address: SavedAddress) {
    repository.saveCustomerAddress(address)
    emitToast("📍 ডেলিভারি ঠিকানা সফলভাবে সংরক্ষিত হয়েছে!")
  }

  fun setDefaultCustomerAddress(addressId: String) {
    repository.setDefaultCustomerAddress(addressId)
    emitToast("✓ ডিফল্ট ডেলিভারি ঠিকানা আপডেট হয়েছে!")
  }

  fun deleteCustomerAddress(addressId: String) {
    repository.deleteCustomerAddress(addressId)
    emitToast("🗑️ সংরক্ষিত ঠিকানা মুছে ফেলা হয়েছে।")
  }

  fun askAiStylist(prompt: String, occasion: String = "", bitmap: Bitmap? = null) {
    viewModelScope.launch {
      _aiStylistState.value = AiTaskState.Loading
      val result = SajgojAiService.askFashionStylist(
        userPrompt = prompt,
        catalog = products.value,
        occasion = occasion,
        referenceImage = bitmap
      )
      _aiStylistState.value = result.fold(
        onSuccess = { AiTaskState.Success(it) },
        onFailure = { AiTaskState.Error(it.localizedMessage ?: "AI সাজেশন পাওয়া যায়নি।") }
      )
    }
  }

  fun clearAiStylist() {
    _aiStylistState.value = AiTaskState.Idle
  }

  fun generateAdminStoreInsights() {
    viewModelScope.launch {
      _aiAdminInsightsState.value = AiTaskState.Loading
      val result = SajgojAiService.generateAdminStoreInsights(
        products = products.value,
        orders = orders.value
      )
      _aiAdminInsightsState.value = result.fold(
        onSuccess = { AiTaskState.Success(it) },
        onFailure = { AiTaskState.Error(it.localizedMessage ?: "AI ইনসাইট তৈরি করা যায়নি।") }
      )
    }
  }

  fun addToCart(
    product: Product,
    quantity: Int = 1,
    color: String = "",
    size: String = "",
    ageGroup: String = ""
  ) {
    val success = repository.addToCart(
      product = product,
      quantity = quantity,
      color = color,
      size = size,
      ageGroup = ageGroup
    )
    if (success) {
      val variantText = listOfNotNull(
        if (color.isNotBlank()) "কালার: $color" else null,
        if (size.isNotBlank()) "সাইজ: $size" else null,
        if (ageGroup.isNotBlank()) "বয়স: $ageGroup" else null
      ).joinToString(" | ")

      val toastMsg = if (variantText.isNotBlank()) {
        "\"${product.name}\" ($variantText) কার্টে যোগ করা হয়েছে! 🛒"
      } else {
        "\"${product.name}\" কার্টে যোগ করা হয়েছে! 🛒"
      }
      emitToast(toastMsg)
    } else {
      emitToast("দুঃখিত, এই পণ্যটি স্টক আউট!")
    }
  }

  fun buyNow(
    product: Product,
    quantity: Int = 1,
    color: String = "",
    size: String = "",
    ageGroup: String = ""
  ) {
    val success = repository.addToCart(
      product = product,
      quantity = quantity,
      color = color,
      size = size,
      ageGroup = ageGroup
    )
    if (success) {
      _selectedProduct.value = null
      _isCartOpen.value = true
    } else {
      emitToast("দুঃখিত, এই পণ্যটি স্টক আউট!")
    }
  }

  fun addComboToCart(combo: ComboPack) {
    val success = repository.addComboToCart(combo)
    if (success) {
      emitToast("🎁 \"${combo.title}\" কম্বো প্যাক কার্টে যোগ করা হয়েছে! (সেভ ৳${combo.savings}) 🛒")
    } else {
      emitToast("দুঃখিত, এই কম্বো প্যাকটি বর্তমানে স্টক আউট!")
    }
  }

  fun updateCartQty(itemKey: String, delta: Int) {
    repository.updateCartQuantity(itemKey, delta)
  }

  fun removeFromCart(itemKey: String) {
    repository.removeFromCart(itemKey)
    emitToast("পণ্যটি কার্ট থেকে সরানো হয়েছে।")
  }

  fun clearCart() {
    repository.clearCart()
  }

  fun addReview(productId: String, customerName: String, rating: Int, comment: String) {
    val dateStr = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
    val review = ProductReview(
      id = "rev-${System.currentTimeMillis()}",
      productId = productId,
      customerName = customerName.ifBlank { "ভেরিফাইড ক্রেতা" },
      rating = rating.coerceIn(1, 5),
      comment = comment,
      date = dateStr,
      createdAt = System.currentTimeMillis(),
      verified = true
    )
    repository.addReview(review)
    emitToast("ধন্যবাদ! আপনার মূল্যবান রিভিউটি সফলভাবে যুক্ত হয়েছে! ⭐")
  }

  fun submitProductQuestion(product: Product, customerName: String, customerPhone: String, question: String) {
    if (question.isBlank()) {
      emitToast("⚠️ অনুগ্রহ করে আপনার প্রশ্নটি লিখুন!")
      return
    }
    repository.submitProductQuestion(product, customerName, customerPhone, question)
    emitToast("✅ আপনার প্রশ্নটি পাঠানো হয়েছে! সাজগোজ অ্যাডমিন প্যানেল থেকে উত্তর দিলে এখানে দেখাবে।")
  }

  fun replyToProductQuestion(questionId: String, answer: String) {
    if (answer.isBlank()) {
      emitToast("⚠️ অনুগ্রহ করে উত্তর লিখুন!")
      return
    }
    repository.replyToProductQuestion(questionId, answer)
    emitToast("✅ উত্তর সফলভাবে প্রকাশ করা হয়েছে! প্রোডাক্ট পেজে যুক্ত হয়েছে।")
  }

  fun toggleProductQuestionVisibility(questionId: String) {
    repository.toggleProductQuestionVisibility(questionId)
    emitToast("👁️ প্রশ্নোত্তরের দৃশ্যমানতা আপডেট করা হয়েছে।")
  }

  fun deleteProductQuestion(questionId: String) {
    repository.deleteProductQuestion(questionId)
    emitToast("🗑️ প্রশ্নোত্তরটি মুছে ফেলা হয়েছে।")
  }

  fun placeOrder(
    customerName: String,
    phone: String,
    district: String,
    thana: String,
    address: String,
    paymentMethod: String,
    appliedCoupon: Coupon?,
    orderType: String = "Normal",
    deliveryType: String = "Standard",
    landmark: String = "",
    addressCategory: String = "Home",
    defaultShippingAddress: Boolean = false,
    walletAmountToUse: Int = 0
  ): Order? {
    val order = repository.placeOrder(
      customerName = customerName,
      phone = phone,
      district = district,
      thana = thana,
      address = address,
      paymentMethod = paymentMethod,
      appliedCoupon = appliedCoupon,
      orderType = orderType,
      deliveryType = deliveryType,
      landmark = landmark,
      addressCategory = addressCategory,
      defaultShippingAddress = defaultShippingAddress,
      walletAmountToUse = walletAmountToUse
    )
    if (order != null) {
      _isCheckoutOpen.value = false
      _isCartOpen.value = false
      val walletInfo = if (order.walletPaidAmount > 0) " (Wallet ৳${order.walletPaidAmount} ব্যবহৃত)" else ""
      emitToast("ধন্যবাদ ${order.customerName}! আপনার অর্ডার #${order.id} নিশ্চিত হয়েছে$walletInfo 🎉")
    } else {
      emitToast("অর্ডার সম্পন্ন করা সম্ভব হয়নি। কার্ট খালি!")
    }
    return order
  }

  fun updateOrderDeliveryPartner(orderId: String, deliveredBy: String) {
    repository.updateOrderDeliveryPartner(orderId, deliveredBy)
    emitToast("অর্ডার $orderId এর ডেলিভারি পার্টনার \"$deliveredBy\" সেট হয়েছে 🚚")
  }

  fun updateOrderStatus(orderId: String, status: String) {
    repository.updateOrderStatus(orderId, status)
    if (status == "Cancelled") {
      emitToast("অর্ডার $orderId বাতিল ও স্টক অটোমেটিক স্টোরফ্রন্ট + POS-এ রিস্টক ও প্রিপেইড/Wallet রিফান্ড সম্পন্ন! 🔄")
    } else {
      emitToast("অর্ডার $orderId এর স্ট্যাটাস \"$status\" এ আপডেট করা হয়েছে।")
    }
  }

  fun deleteOrder(orderId: String) {
    repository.deleteOrder(orderId)
    emitToast("🗑️ অর্ডার #$orderId স্থায়ীভাবে মুছে ফেলা হয়েছে।")
  }

  // User Management & Wallet Actions
  fun toggleUserVerified(userKey: String, seedProfile: ManagedUserProfile? = null) {
    val nowVerified = repository.toggleUserVerified(userKey, seedProfile)
    emitToast(if (nowVerified) "✓ ইউজার ভেরিফাইড (Blue Tick) করা হয়েছে!" else "ইউজারের ভেরিফাইড টিকমার্ক সরানো হয়েছে।")
  }

  fun updateManagedUserInfo(
    userKey: String,
    name: String,
    phone: String,
    email: String,
    address: String,
    district: String,
    thana: String,
    seedProfile: ManagedUserProfile? = null
  ) {
    repository.updateManagedUserInfo(
      userKey = userKey,
      name = name,
      phone = phone,
      email = email,
      address = address,
      district = district,
      thana = thana,
      seedProfile = seedProfile
    )
    emitToast("✅ ইউজারের তথ্য সফলভাবে আপডেট করা হয়েছে!")
  }

  fun blockManagedUser(userKey: String, reason: String, seedProfile: ManagedUserProfile? = null) {
    repository.blockManagedUser(userKey, reason, seedProfile)
    emitToast("🚫 ইউজারকে ব্লক করা হয়েছে (${reason.ifBlank { "অ্যাডমিন ব্লক" }})।")
  }

  fun unblockManagedUser(userKey: String, seedProfile: ManagedUserProfile? = null) {
    repository.unblockManagedUser(userKey, seedProfile)
    emitToast("✅ ইউজার আনব্লক ও Active করা হয়েছে!")
  }

  fun unlockUserLogin(userKey: String, seedProfile: ManagedUserProfile? = null) {
    repository.unlockUserLogin(userKey, seedProfile)
    emitToast("🔓 ইউজারের লগইন সমস্যা সমাধান ও অ্যাকাউন্ট আনলক করা হয়েছে!")
  }

  fun adminResetUserPassword(userKey: String, newTempPass: String, seedProfile: ManagedUserProfile? = null): String {
    val temp = repository.adminResetUserPassword(userKey, newTempPass, seedProfile)
    emitToast("🔑 নতুন Temporary Password সেট হয়েছে: $temp")
    return temp
  }

  fun customerChangePassword(currentPass: String, newPass: String) {
    val auth = _authUser.value
    val existing = currentUserManagedProfile.value
    val key = ManagedUserHelper.resolveLookupKey(
      phone = existing?.phone.orEmpty(),
      email = auth?.email.orEmpty().ifBlank { existing?.email.orEmpty() },
      fallbackId = auth?.uid.orEmpty().ifBlank { existing?.id.orEmpty() }
    )
    val (_, msg) = repository.customerChangePassword(
      userKey = key,
      currentPass = currentPass,
      newPass = newPass,
      seedProfile = existing ?: ManagedUserProfile(
        id = auth?.uid.orEmpty(),
        name = auth?.displayName.orEmpty(),
        email = auth?.email.orEmpty()
      )
    )
    emitToast(msg)
  }

  fun adjustUserWallet(
    userKey: String,
    type: String,
    amount: Int,
    note: String,
    seedProfile: ManagedUserProfile? = null
  ) {
    val nextBal = repository.adjustUserWallet(
      userKey = userKey,
      type = type,
      amount = amount,
      note = note,
      seedProfile = seedProfile
    )
    emitToast(
      if (type == "debit") {
        "💸 Wallet থেকে ৳$amount বাদ দেওয়া হয়েছে (বর্তমান ব্যালেন্স: ৳$nextBal)"
      } else {
        "💰 Wallet-এ ৳$amount যোগ করা হয়েছে (বর্তমান ব্যালেন্স: ৳$nextBal)"
      }
    )
  }

  fun recordPosSale(
    product: Product,
    quantity: Int,
    customerName: String = "কাউন্টার ক্রেতা (POS)",
    paymentMethod: String = "POS Cash"
  ): Order? {
    val qty = quantity.coerceIn(1, product.stock.coerceAtLeast(1))
    val item = OrderItem(
      productId = product.id,
      name = product.name,
      quantity = qty,
      price = product.price
    )
    val order = repository.recordPosSale(
      items = listOf(item),
      customerName = customerName,
      paymentMethod = paymentMethod
    )
    if (order != null) {
      emitToast("🧾 POS বিক্রয় #${order.id} সম্পন্ন! স্টোরফ্রন্ট ও POS স্টক সিঙ্ক হয়েছে (-${qty} পিস) 🔄")
    }
    return order
  }

  fun reconcileInventoryNow() {
    val count = repository.reconcileInventoryNow()
    emitToast("🔄 দ্বিমুখী সিঙ্ক সম্পন্ন! ${if (count > 0) "$count টি পণ্যের স্টক সমন্বয় হয়েছে" else "সব স্টক ১০০% সিঙ্কড আছে"} ✅")
  }

  fun clearSyncErrorLogs() {
    repository.clearSyncErrorLogs()
    emitToast("🗑️ POS সিঙ্ক ত্রুটির লগ পরিষ্কার করা হয়েছে।")
  }

  fun dispatchCourier(orderId: String, provider: String) {
    val tracking = repository.dispatchToCourier(orderId, provider)
    emitToast("অর্ডার $orderId $provider-এ ডিসপ্যাচ করা হয়েছে! ট্র্যাকিং: $tracking 🚚")
  }

  fun addReturnRecord(record: ReturnRecord) {
    repository.addReturnRecord(record)
    val settlementMsg = if (record.isExchange) {
      if (record.priceDifference > 0) {
        "কাস্টমার থেকে +৳${record.priceDifference} আদায়যোগ্য (${record.settlementMethod})"
      } else if (record.priceDifference < 0) {
        "কাস্টমারকে ৳${kotlin.math.abs(record.priceDifference)} ফেরতযোগ্য (${record.settlementMethod})"
      } else {
        "সমমূল্য পণ্য বিনিময় (০ ৳ ব্যালেন্স)"
      }
    } else {
      "কাস্টমারকে ৳${record.totalReturnValue} ফেরত (${record.settlementMethod})"
    }
    emitToast("🎉 রিটার্ন ও এক্সচেঞ্জ মেমো #${record.id} তৈরি হয়েছে! $settlementMsg")
  }

  fun addProduct(product: Product) {
    repository.addProduct(product)
    emitToast("নতুন পণ্য \"${product.name}\" সফলভাবে যুক্ত হয়েছে! ✨")
  }

  fun updateProduct(product: Product) {
    repository.updateProduct(product)
    emitToast("পণ্য আপডেট সম্পন্ন হয়েছে! ✅")
  }

  fun deleteProduct(productId: String) {
    repository.deleteProduct(productId)
    emitToast("পণ্যটি মুছে ফেলা হয়েছে।")
  }

  fun addCategory(category: Category) {
    repository.addCategory(category)
    emitToast("নতুন ক্যাটাগরি \"${category.name}\" যুক্ত হয়েছে! 🏷️")
  }

  fun deleteCategory(categoryId: String) {
    repository.deleteCategory(categoryId)
    emitToast("ক্যাটাগরি মুছে ফেলা হয়েছে।")
  }

  fun addCoupon(coupon: Coupon) {
    repository.addCoupon(coupon)
    emitToast("কুপন কোড \"${coupon.code}\" যোগ করা হয়েছে! 🎟️")
  }

  fun toggleCoupon(couponId: String) {
    repository.toggleCoupon(couponId)
    emitToast("কুপন স্ট্যাটাস পরিবর্তন করা হয়েছে।")
  }

  fun deleteCoupon(couponId: String) {
    repository.deleteCoupon(couponId)
    emitToast("কুপন মুছে ফেলা হয়েছে।")
  }

  fun addBanner(banner: BannerItem) {
    repository.addBanner(banner)
    emitToast("নতুন ব্যানার যুক্ত হয়েছে! 🖼️")
  }

  fun updateBanner(banner: BannerItem) {
    repository.updateBanner(banner)
    emitToast("ব্যানার আপডেট করা হয়েছে! 🖼️")
  }

  fun toggleBanner(bannerId: String) {
    repository.toggleBanner(bannerId)
    emitToast("ব্যানার সক্রিয়/নিষ্ক্রিয় করা হয়েছে।")
  }

  fun toggleBannerOverlay(bannerId: String) {
    repository.toggleBannerOverlay(bannerId)
    emitToast("ব্যানার ওভারলে টগল করা হয়েছে।")
  }

  fun deleteBanner(bannerId: String) {
    repository.deleteBanner(bannerId)
    emitToast("ব্যানার মুছে ফেলা হয়েছে।")
  }

  fun updateStoreConfig(config: StoreConfig) {
    repository.updateStoreConfig(config)
    emitToast("স্টোর সেটিংস সফলভাবে সংরক্ষিত হয়েছে! ⚙️")
  }

  fun updateCourierConfig(config: CourierConfig) {
    repository.updateCourierConfig(config)
    emitToast("কুরিয়ার কনফিগারেশন সংরক্ষিত হয়েছে! 🚚")
  }

  fun updatePixelConfig(config: PixelConfig) {
    repository.updatePixelConfig(config)
    emitToast("পিক্সেল ট্র্যাকিং সেটিংস আপডেট হয়েছে! 📊")
  }

  fun resetToDefaults() {
    repository.resetToDefaults()
    emitToast("স্টোরের সকল ডাটা ডিফল্ট অবস্থায় ফিরিয়ে আনা হয়েছে।")
  }

  fun toggleHomeSection(sectionId: String) {
    repository.toggleHomeSection(sectionId)
    emitToast("হোম পেজ ব্লক প্রদর্শনের অবস্থা আপডেট হয়েছে।")
  }

  fun moveHomeSection(sectionId: String, delta: Int) {
    repository.moveHomeSection(sectionId, delta)
  }

  fun updateHomeSection(sectionId: String, transform: (HomeSectionConfig) -> HomeSectionConfig) {
    repository.updateHomeSection(sectionId, transform)
  }

  fun toggleProductInHomeSection(sectionId: String, productId: String) {
    repository.toggleProductInHomeSection(sectionId, productId)
  }

  fun addCustomHomeSection(section: HomeSectionConfig) {
    repository.addCustomHomeSection(section)
    emitToast("নতুন ব্লক \"${section.title}\" হোম পেজে যুক্ত হয়েছে! ✨")
  }

  fun deleteHomeSection(sectionId: String) {
    repository.deleteHomeSection(sectionId)
    emitToast("হোম পেজ ব্লকটি সরানো হয়েছে।")
  }

  fun resetHomeSectionsToDefault() {
    repository.resetHomeSectionsToDefault()
    emitToast("হোম পেজ লেআউট ডিফল্ট অবস্থায় ফিরিয়ে আনা হয়েছে। 🏠")
  }

  fun likeReel(reelId: String) {
    repository.likeReel(reelId)
  }

  // -------------------- SMS GATEWAY ACTIONS --------------------

  fun enqueueSingleSms(
    phone: String,
    customerName: String = "",
    message: String,
    orderId: String = "",
    type: String = "custom"
  ): SmsQueueItem? {
    val item = repository.enqueueSms(
      phone = phone,
      customerName = customerName,
      message = message,
      orderId = orderId,
      type = type,
      channel = "sim_gateway"
    )
    if (item != null) {
      emitToast("📲 ${item.phone} নম্বরের SMS কিউতে যুক্ত হয়েছে!")
    } else {
      emitToast("⚠️ সঠিক মোবাইল নম্বর এবং মেসেজ লিখুন।")
    }
    return item
  }

  fun enqueueBulkSms(
    recipients: List<Pair<String, String>>,
    messageTemplate: String,
    type: String = "bulk_promo"
  ): Int {
    val count = repository.enqueueBulkSms(recipients, messageTemplate, type)
    if (count > 0) {
      emitToast("🚀 মোট $count জন গ্রাহকের জন্য Bulk SMS কিউ তৈরি হয়েছে!")
    } else {
      emitToast("⚠️ কোনো সঠিক মোবাইল নম্বর পাওয়া যায়নি।")
    }
    return count
  }

  fun processPendingSmsNow() {
    if (!SimSmsGatewayManager.hasSendSmsPermission(getApplication())) {
      emitToast("⚠️ প্রথমে সিম থেকে SMS পাঠানোর অনুমতি (SEND_SMS) দিন।")
      return
    }
    viewModelScope.launch {
      processPendingSmsQueueInternal(requireGatewaySwitch = false)
    }
  }

  private suspend fun processPendingSmsQueueInternal(requireGatewaySwitch: Boolean) {
    if (_isProcessingSmsQueue.value) return
    _isProcessingSmsQueue.value = true
    var sentCount = 0
    var failCount = 0
    try {
      while (true) {
        val cfg = repository.storeConfig.value
        if (requireGatewaySwitch && !cfg.smsGatewayDeviceEnabled) break
        if (!SimSmsGatewayManager.hasSendSmsPermission(getApplication())) {
          _smsGatewayLastLog.value = "⚠️ SEND_SMS পারমিশন না থাকায় পাঠানো থামানো হয়েছে"
          break
        }
        val nextItem = repository.smsQueue.value
          .filter { it.status == "pending" && it.channel == "sim_gateway" }
          .minByOrNull { it.createdAt } ?: break

        repository.updateSmsQueueStatus(nextItem.id, status = "sending")
        _smsGatewayLastLog.value = "📤 SIM দিয়ে পাঠানো হচ্ছে → ${nextItem.phone}"

        val sendResult = withContext(kotlinx.coroutines.Dispatchers.IO) {
          SimSmsGatewayManager.sendViaSim(getApplication(), nextItem.phone, nextItem.message)
        }
        sendResult.onSuccess { parts ->
          sentCount++
          val dev = SimSmsGatewayManager.deviceModelLabel()
          repository.updateSmsQueueStatus(
            smsId = nextItem.id,
            status = "sent",
            sentByDevice = "$dev (${parts}p)"
          )
          _smsGatewayLastLog.value = "✅ পাঠানো সম্পন্ন → ${nextItem.phone}"
        }.onFailure { err ->
          failCount++
          repository.updateSmsQueueStatus(
            smsId = nextItem.id,
            status = "failed",
            errorReason = err.localizedMessage ?: "SIM Send ব্যর্থ"
          )
          _smsGatewayLastLog.value = "❌ ব্যর্থ → ${nextItem.phone}: ${err.localizedMessage ?: ""}"
        }

        val hasMore = repository.smsQueue.value.any { it.status == "pending" && it.channel == "sim_gateway" }
        if (hasMore) {
          val delayMs = cfg.smsDelaySeconds.coerceIn(2, 15) * 1000L
          kotlinx.coroutines.delay(delayMs)
        }
      }
    } finally {
      _isProcessingSmsQueue.value = false
      if (sentCount > 0 || failCount > 0) {
        emitToast("📲 SIM SMS প্রসেসিং শেষ: $sentCount টি সফল${if (failCount > 0) ", $failCount টি ব্যর্থ" else ""}")
      }
    }
  }

  fun retrySmsQueueItem(smsId: String) {
    repository.updateSmsQueueStatus(smsId, status = "pending", channel = "sim_gateway", errorReason = "")
    emitToast("🔄 SMS পুনরায় কিউতে যোগ করা হয়েছে।")
  }

  fun markSmsSentViaPlaySafeIntent(smsId: String) {
    repository.updateSmsQueueStatus(
      smsId = smsId,
      status = "sent",
      channel = "intent_manual",
      sentByDevice = "Play-Safe SMS App Intent"
    )
  }

  fun deleteSmsQueueItem(smsId: String) {
    repository.deleteSmsQueueItem(smsId)
  }

  fun clearCompletedSmsQueue() {
    repository.clearCompletedSmsQueue()
    emitToast("🧹 সম্পন্ন হওয়া SMS লগ পরিষ্কার করা হয়েছে।")
  }

  // -------------------- REAL-TIME SUPPORT CHAT ACTIONS --------------------

  fun sendCustomerSupportMessage(text: String, orderId: String = "") {
    val user = _authUser.value
    if (user == null || user.uid.isBlank()) {
      emitToast("⚠️ লাইভ সাপোর্ট চ্যাট করতে প্রথমে Google দিয়ে সাইন-ইন করুন।")
      return
    }
    if (text.isBlank()) return
    viewModelScope.launch {
      _isSendingSupportChat.value = true
      val res = supportChatRepository.sendCustomerMessage(user = user, text = text, orderId = orderId)
      _isSendingSupportChat.value = false
      res.onFailure { err ->
        emitToast("⚠️ বার্তা পাঠানো যায়নি: ${err.localizedMessage ?: "আবার চেষ্টা করুন"}")
      }
    }
  }

  fun markCustomerSupportRead() {
    val user = _authUser.value ?: return
    val currentThread = (customerSupportThreadState.value as? SupportChatFeedState.Ready)?.data
    if (currentThread != null && currentThread.unreadByCustomer > 0) {
      viewModelScope.launch {
        supportChatRepository.markThreadReadByCustomer(user.uid)
      }
    }
  }

  fun selectAdminSupportThread(chatId: String?) {
    _selectedAdminChatId.value = chatId
    val user = _authUser.value
    if (!chatId.isNullOrBlank() && user?.isAdmin == true) {
      val target = (adminSupportThreadsState.value as? SupportChatFeedState.Ready)
        ?.data
        ?.firstOrNull { it.id == chatId || it.userId == chatId }
      if (target == null || target.unreadByAdmin > 0) {
        viewModelScope.launch {
          supportChatRepository.markThreadReadByAdmin(chatId)
        }
      }
    }
  }

  fun sendAdminSupportReply(chatId: String, text: String) {
    val user = _authUser.value
    if (user == null || !user.isAdmin) {
      emitToast("⚠️ রিপ্লাই দিতে ভেরিফাইড অ্যাডমিন Google অ্যাকাউন্ট দিয়ে সাইন-ইন করুন।")
      return
    }
    if (chatId.isBlank() || text.isBlank()) return
    viewModelScope.launch {
      _isSendingSupportChat.value = true
      val res = supportChatRepository.sendAdminReply(adminUser = user, chatId = chatId, text = text)
      _isSendingSupportChat.value = false
      res.onFailure { err ->
        emitToast("⚠️ উত্তর পাঠানো যায়নি: ${err.localizedMessage ?: "আবার চেষ্টা করুন"}")
      }
    }
  }

  fun toggleAdminSupportThreadStatus(chatId: String, currentStatus: String) {
    val user = _authUser.value
    if (user == null || !user.isAdmin) {
      emitToast("⚠️ স্ট্যাটাস পরিবর্তনের জন্য ভেরিফাইড অ্যাডমিন সাইন-ইন প্রয়োজন।")
      return
    }
    val nextStatus = if (currentStatus == "resolved") "open" else "resolved"
    viewModelScope.launch {
      supportChatRepository.updateThreadStatus(chatId, nextStatus).onSuccess {
        emitToast(
          if (nextStatus == "resolved") "✅ কথোপকথনটি সমাধানকৃত (Resolved) হিসেবে চিহ্নিত হয়েছে।"
          else "🔄 কথোপকথনটি পুনরায় খোলা (Open) হয়েছে।"
        )
      }.onFailure { err ->
        emitToast("⚠️ স্ট্যাটাস আপডেট ব্যর্থ: ${err.localizedMessage ?: ""}")
      }
    }
  }

  fun dismissOrderBannerAlert() {
    _activeOrderBannerAlert.value = null
  }

  fun markOrderNotificationRead(notificationId: String) {
    repository.markOrderNotificationRead(notificationId)
  }

  fun markAllOrderNotificationsRead() {
    repository.markAllOrderNotificationsRead()
  }

  fun clearOrderNotifications() {
    repository.clearOrderNotifications()
    _activeOrderBannerAlert.value = null
  }

  fun openOrderFromNotification(notification: OrderStatusNotification) {
    repository.markOrderNotificationRead(notification.id)
    if (_activeOrderBannerAlert.value?.id == notification.id) {
      _activeOrderBannerAlert.value = null
    }
    openOrderById(notification.orderId)
  }

  fun openOrderById(orderId: String) {
    if (orderId.isBlank()) return
    val matched = repository.orders.value.find { it.id.equals(orderId, ignoreCase = true) }
    if (matched != null) {
      _currentScreen.value = AppScreen.STOREFRONT
      openInvoice(matched)
    } else {
      emitToast("🔔 অর্ডার #$orderId এর আপডেট দেখতে অ্যাকাউন্ট পোর্টালে যান।")
    }
  }

  fun onPushPermissionResult(granted: Boolean) {
    if (granted) {
      repository.syncCustomerFcmToken()
      emitToast("🔔 অর্ডার স্ট্যাটাস পুশ নোটিফিকেশন চালু হয়েছে!")
    } else {
      emitToast("ℹ️ পুশ অনুমতি দেওয়া হয়নি — ইন-অ্যাপ অ্যালার্ট ও টোস্ট চালু থাকবে।")
    }
  }

  fun refreshOrdersFromFirestore() {
    repository.refreshOrdersFromFirestore()
    emitToast("🔄 Firestore থেকে সর্বশেষ অর্ডার স্ট্যাটাস আপডেট করা হচ্ছে...")
  }

  fun emitToast(msg: String) {
    viewModelScope.launch {
      _toastEvent.emit(msg)
    }
  }
}
