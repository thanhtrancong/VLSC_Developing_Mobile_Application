package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model.Product
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.repository.ProductRepository

enum class SortOrder {
    DEFAULT,
    PRICE_ASC,
    PRICE_DESC
}

class ProductViewModel : ViewModel() {
    private val repository = ProductRepository()

    private var rawProductList: List<Product> = emptyList()
    private var currentSearchQuery: String = ""
    private var currentSortOrder: SortOrder = SortOrder.DEFAULT

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                rawProductList = repository.fetchProducts()
                applyFilterAndSort()
            } catch (e: Exception) {
                _errorMessage.value = e.localizedMessage ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setSearchQuery(query: String) {
        currentSearchQuery = query
        applyFilterAndSort()
    }

    fun setSortOrder(sortOrder: SortOrder) {
        currentSortOrder = sortOrder
        applyFilterAndSort()
    }

    private fun applyFilterAndSort() {
        var filtered = if (currentSearchQuery.isBlank()) {
            rawProductList
        } else {
            rawProductList.filter { product ->
                product.title.contains(currentSearchQuery, ignoreCase = true)
            }
        }

        filtered = when (currentSortOrder) {
            SortOrder.DEFAULT -> filtered
            SortOrder.PRICE_ASC -> filtered.sortedBy { it.price }
            SortOrder.PRICE_DESC -> filtered.sortedByDescending { it.price }
        }

        _products.value = filtered
    }
}
