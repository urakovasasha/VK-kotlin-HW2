package com.example.apiapp.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiapp.data.*
import com.example.apiapp.service.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatViewModel : ViewModel() {
    private val dataProvider = DataProvider()

    val cats = dataProvider.cats
    val isLoading = dataProvider.isLoading
    val error = dataProvider.error

    private val _selectedCat = MutableStateFlow<CatData?>(null)
    val selectedCat: StateFlow<CatData?> = _selectedCat.asStateFlow()

    init {
        getCats()
    }

    fun getCats() {
        dataProvider.getCats()
    }

    fun updateCats() {
        dataProvider.getCats(isUpdate = true)
    }

    fun getMoreCats() {
        if (!dataProvider.isLoading.value) {
            dataProvider.getCats()
        }
    }

    fun retry() {
        dataProvider.retry()
    }

    fun selectCat(index: Int) {
        val cat = dataProvider.getCatInfo(index)
        if (cat != null) {
            _selectedCat.value = cat
        }
    }

    fun clearSelectCat() {
        _selectedCat.value = null
    }
}

