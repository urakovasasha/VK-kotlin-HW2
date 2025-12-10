package com.example.apiapp.service

import com.example.apiapp.data.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DataProvider {
    private val BASE_URL = "https://cataas.com"
    private val client = Retrofit
        .Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    private val service = client.create(ApiService::class.java)

    private val _cats = MutableStateFlow<List<CatData>>(emptyList())
    val cats: StateFlow<List<CatData>> = _cats

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var currentSkip = 0
    private val limit = 20
    private val cache = mutableListOf<CatData>()

    fun getCats(isUpdate: Boolean = false) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                _isLoading.value = true
                _error.value = null

                var skip = 0
                if (!isUpdate) {
                    skip = currentSkip
                }

                val response = service.getCats(
                    limit = limit,
                    skip = skip
                )

                val newCats = response

                if (isUpdate) {
                    cache.clear()
                }
                cache.addAll(newCats)
                _cats.value = cache.toList()
                currentSkip = newCats.size

            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun retry() {
        currentSkip = 0
        getCats(isUpdate = true)
    }

    fun getCatInfo(index: Int): CatData? {
        return cache.getOrNull(index)
    }
}