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
    private var lastLoadedLaunches: List<Launch> = emptyList()

    private val apiService: ApiService = RetrofitInstance.api

    init {
        loadLaunchesFromApi()
    }

    private var lastApiCallTime = 0L

    private fun loadLaunchesFromApi() {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastApiCallTime < 100000) { // 🔹 1 heure d'intervalle
            Log.d("API_LIMIT", "Trop de requêtes, on attend.")
            _launches.value = getStaticLaunches()
            return
        }

        lastApiCallTime = currentTime
        viewModelScope.launch {
            try {
                val response = apiService.getLaunches("2025-02-10", "net", 4)
                if (response.isSuccessful) {
                    val data = response.body()
                    Log.d("API_RESPONSE", "Réponse API : $data")
                   lastLoadedLaunches = data?.results ?: emptyList()
                    _launches.postValue(getStaticLaunches())
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                    _launches.postValue(getStaticLaunches()) // ⬅️ Chargement des données statiques en cas d'exception
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
                _launches.postValue(getStaticLaunches()) // ⬅️ Chargement des données statiques en cas d'exception

            }
        }
    }

    fun searchLaunches(query: String?) {
        if (query.isNullOrEmpty()) {
            _launches.value = lastLoadedLaunches
        } else {
            _launches.value = lastLoadedLaunches.filter {
                it.name.contains(query, ignoreCase = true) ||
                        (it.launchServiceProvider?.name?.contains(query, ignoreCase = true)
                            ?: null) == true
            }
        }
    }
    private fun getStaticLaunches(): List<Launch> {
        return listOf(
            Launch(1.toString(), "Mission Demo 1", "2025-03-10", null, "Static Image URL"),
            Launch(2.toString(), "Falcon Heavy Test", "2025-04-22", null, "Static Image URL") ,
            Launch(3.toString(), "Artemis II", "2025-06-15", null, "https://via.placeholder.com/150"),
            Launch(4.toString(), "Starship Orbital Flight", "2025-07-01", null, "https://via.placeholder.com/150")
        )
    }
}