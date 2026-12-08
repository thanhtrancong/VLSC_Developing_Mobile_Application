package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.api

import retrofit2.http.GET
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model.Product

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
