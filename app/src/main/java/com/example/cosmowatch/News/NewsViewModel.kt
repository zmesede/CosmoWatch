package com.example.cosmowatch.News

import android.util.Log
import androidx.lifecycle.*
import com.example.cosmowatch.ApiService
import com.example.cosmowatch.RetrofitInstance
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
                    _news.postValue(data?.results ?: emptyList())
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                    _news.postValue(getStaticNews()) // 🔹 Charge les données statiques en cas d'échec
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
                _news.postValue(getStaticNews()) // 🔹 Charge les données statiques en cas d'exception
            }
        }
    }

    private fun getStaticNews(): List<News> {
        return listOf(
            News(1, "Succès du premier vol habité de Starship", "2025-02-01",
                "SpaceX a réussi son premier vol habité avec Starship..."),
            News(2, "La Chine annonce une mission vers Mars", "2025-01-30",
                "L'agence spatiale chinoise a dévoilé ses plans..."),
            News(3, "Découverte d'eau sur Europe", "2025-01-28",
                "La NASA confirme la présence d'eau liquide..."),
            News(4, "SpaceX bat un nouveau record", "2025-01-25",
                "Avec son 50ème lancement de l'année..."),
            News(5, "L'ESA sélectionne ses nouveaux astronautes", "2025-01-22",
                "L'agence spatiale européenne a choisi...")
        )
    }
}
