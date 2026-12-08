package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("image") val imageUrl: String
)
