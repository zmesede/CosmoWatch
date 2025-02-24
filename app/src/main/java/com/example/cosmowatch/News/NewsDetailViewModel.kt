package com.example.cosmowatch.News

import android.util.Log
import androidx.lifecycle.*
import com.example.cosmowatch.RetrofitInstance
import kotlinx.coroutines.launch
import java.sql.Types.NULL

class NewsDetailViewModel : ViewModel() {
    private val _news = MutableLiveData<News?>()
    val news: LiveData<News?> = _news

    fun loadNewsDetails(newsId: Int?) {
        if (newsId == 0 || newsId == NULL) { // 🔹 Vérifie que l'ID n'est pas `null` ou vide
            Log.e("API_ERROR", "L'ID de l'évènement est null ou vide.")
            return
        }
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getNewsDetails(newsId)
                if (response.isSuccessful) {
                    _news.value = response.body()
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }
}
