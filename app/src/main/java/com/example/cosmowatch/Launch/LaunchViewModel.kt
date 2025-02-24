package com.example.cosmowatch.Launch

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cosmowatch.ApiService
import com.example.cosmowatch.RetrofitInstance
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LaunchesViewModel : ViewModel() {
    private val _launches = MutableLiveData<List<Launch>>()
    val launches: LiveData<List<Launch>> = _launches

    private val apiService: ApiService = RetrofitInstance.api

    init {
        loadLaunchesFromApi()
    }

    private var lastApiCallTime = 0L

    private fun loadLaunchesFromApi() {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastApiCallTime < 3600000) { // 🔹 1 heure d'intervalle
            Log.d("API_LIMIT", "Trop de requêtes, on attend.")
            return
        }

        lastApiCallTime = currentTime
        viewModelScope.launch {
            try {
                val response = apiService.getLaunches("2025-02-10", "net", 4)
                if (response.isSuccessful) {
                    val data = response.body()
                    Log.d("API_RESPONSE", "Réponse API : $data")
                    _launches.value = data?.results ?: emptyList()
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }

    fun searchLaunches(query: String?) {
        if (query.isNullOrEmpty()) {
            loadLaunchesFromApi()
        } else {
            _launches.value = _launches.value?.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.launchServiceProvider.name.contains(query, ignoreCase = true)
            }
        }
    }
}