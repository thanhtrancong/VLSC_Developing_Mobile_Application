package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.api.RetrofitClient
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model.Product

class ProductRepository {
    suspend fun fetchProducts(): List<Product> {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProducts()
        }
    }

    suspend fun fetchProductById(id: Int): Product {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProductById(id)
        }
    }
}
