package com.example.exp_6

import com.google.gson.annotations.SerializedName

data class Medicine(
    val id: Int,
    @SerializedName("title")
    val name: String,
    @SerializedName("body")
    val expiryDate: String,
    @SerializedName("userId")
    val quantity: Int
)