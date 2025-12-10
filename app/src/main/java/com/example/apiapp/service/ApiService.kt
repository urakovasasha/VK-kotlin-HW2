package com.example.apiapp.service


import com.example.apiapp.data.*
import retrofit2.Call
import okhttp3.ResponseBody
import retrofit2.http.*

interface ApiService {
    @GET("api/cats")
    suspend fun getCats(
        @Query("limit") limit: Int = 20,
        @Query("skip") skip: Int = 0
    ): List<CatData>
}

