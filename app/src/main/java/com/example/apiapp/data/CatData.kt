package com.example.apiapp.data

data class CatData(
    val id: String,
    val tags: List<String>,
    val createdAt: String,
    val updatedAt: String
) {
    val imageUrl: String
        get() = "https://cataas.com/cat/$id"
}

