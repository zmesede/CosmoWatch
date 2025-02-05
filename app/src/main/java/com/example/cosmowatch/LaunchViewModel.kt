package com.example.cosmowatch

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LaunchesViewModel : ViewModel() {
    private val _launches = MutableLiveData<List<Launch>>()
    val launches: LiveData<List<Launch>> = _launches

    init {
        loadLaunches()
    }

    private fun loadLaunches() {
        // Placeholder data
        val launchesList = listOf(
            Launch(1, "SpaceX Starlink 4-5", "2025-02-10", "SpaceX"),
            Launch(2, "Ariane 6 Vol inaugural", "2025-02-15", "ESA"),
            Launch(3, "Atlas V NROL-107", "2025-02-20", "ULA"),
            Launch(4, "Soyuz MS-25", "2025-02-25", "Roscosmos"),
            Launch(5, "Falcon Heavy USSF-52", "2025-03-01", "SpaceX")
        )
        _launches.value = launchesList
    }

    fun searchLaunches(query: String?) {
        if (query.isNullOrEmpty()) {
            loadLaunches()
        } else {
            _launches.value = _launches.value?.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.agency.contains(query, ignoreCase = true)
            }
        }
    }
}