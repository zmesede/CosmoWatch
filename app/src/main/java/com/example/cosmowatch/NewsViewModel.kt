package com.example.cosmowatch

import android.util.Log
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val _news = MutableLiveData<List<News>>()
    val news: LiveData<List<News>> = _news

    init {
        loadNews()
    }

    private fun loadNews() {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getNews()
                if (response.isSuccessful) {
                    _news.value = response.body()?.results ?: emptyList()
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }
}