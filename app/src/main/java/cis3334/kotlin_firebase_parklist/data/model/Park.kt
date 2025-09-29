package cis3334.kotlin_firebase_parklist.data.model

data class Park(
    val id: String = "",
    val name: String = "",
    val address: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)
