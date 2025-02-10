package com.example.cosmowatch

import android.util.Log
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val _news = MutableLiveData<List<News>>()
    val news: LiveData<List<News>> = _news

    private val apiService: ApiService = RetrofitInstance.api

    init {
        loadNews()
    }

    private fun loadNews() {
        viewModelScope.launch {
            try {
                val response = apiService.getNews()
                if (response.isSuccessful) {
                    val data = response.body()
                    Log.d("API_RESPONSE", "Réponse API : $data")
                    _news.value = data?.results ?: emptyList()
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }
}

