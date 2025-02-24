package com.example.cosmowatch.Launch

import android.util.Log
import androidx.lifecycle.*
import com.example.cosmowatch.RetrofitInstance
import kotlinx.coroutines.launch

class LaunchDetailViewModel : ViewModel() {
    private val _launch = MutableLiveData<Launch?>()
    val launch: LiveData<Launch?> = _launch

    fun loadLaunchDetails(launchId: String?) {
        if (launchId.isNullOrEmpty()) { // 🔹 Vérifie que l'ID n'est pas `null` ou vide
            Log.e("API_ERROR", "L'ID du lancement est null ou vide.")
            return
        }
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getLaunchDetails(launchId)
                if (response.isSuccessful) {
                    _launch.value = response.body()
                } else {
                    Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }
}
