package cis3334.kotlin_firebase_parklist.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import cis3334.kotlin_firebase_parklist.data.model.Park
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class ParkViewModel : ViewModel() {

    val instanceId: String = UUID.randomUUID().toString()

    // Internal mutable list for sample data - Updated with local MN State Parks
    private val _sampleParksList = mutableListOf(
        Park(id = "park1", name = "Jay Cooke State Park", address = "780 MN-210, Carlton, MN 55718", latitude = 46.6577, longitude = -92.2175),
        Park(id = "park2", name = "Gooseberry Falls State Park", address = "3206 MN-61, Two Harbors, MN 55616", latitude = 47.1436, longitude = -91.4647),
        Park(id = "park3", name = "Tettegouche State Park", address = "5702 MN-61, Silver Bay, MN 55614", latitude = 47.3090, longitude = -91.2720)
    )

    private val _parks = MutableStateFlow<List<Park>>(emptyList())
    val parks: StateFlow<List<Park>> = _parks.asStateFlow()

    private val _selectedPark = MutableStateFlow<Park?>(null)
    val selectedPark: StateFlow<Park?> = _selectedPark.asStateFlow()

    init {
        Log.d("ParkViewModel", "Instance created: $instanceId")
        loadParks()
    }

    fun loadParks() {
        // Simulate loading parks (in future, this would be from FirebaseService)
        _parks.value = _sampleParksList.toList() // Emit a new list
    }

    fun selectPark(parkId: String?) { // Made parkId nullable to handle potential null from navigation
        _selectedPark.value = parkId?.let { id -> _sampleParksList.find { it.id == id } }
    }

    fun addPark(park: Park) {
        // For now, generate a simple unique ID for sample data if not provided
        val newParkWithId = if (park.id.isBlank()) {
            park.copy(id = "park${_sampleParksList.size + 1 + (Math.random() * 1000).toInt()}") // Slightly more unique for local adds
        } else {
            park
        }
        Log.d("ParkViewModel", "Adding park: ${newParkWithId.name}, Instance: $instanceId")
        _sampleParksList.add(newParkWithId)
        _parks.value = _sampleParksList.toList() // Emit the updated list
        Log.d("ParkViewModel", "Parks list size after add: ${_parks.value.size}")
    }

    // Called when the ViewModel is cleared from memory.
    override fun onCleared() {
        super.onCleared()
        Log.d("ParkViewModel", "Instance cleared: $instanceId")
    }
}
