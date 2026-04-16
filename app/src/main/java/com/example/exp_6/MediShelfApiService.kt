package com.example.exp_6

import retrofit2.Call
import retrofit2.http.GET

interface MediShelfApiService {
    @GET("posts")
    fun getMedicines(): Call<List<Medicine>>
}