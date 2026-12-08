package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model.Product
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.repository.ProductRepository

class DetailViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _product = MutableLiveData<Product>()
    val product: LiveData<Product> get() = _product

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    fun loadProductDetail(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _product.value = repository.fetchProductById(id)
            } catch (e: Exception) {
                _errorMessage.value = e.localizedMessage ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
