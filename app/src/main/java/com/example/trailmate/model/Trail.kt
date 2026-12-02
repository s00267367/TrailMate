package com.example.trailmate.model

data class Trail(
    val id: Int,
    val name: String,
    val location: LocationPlaceholder,
    val distanceKm: Double,
    val difficulty: Difficulty,
    val description: String = "",
    val isCompleted: Boolean = false
)

enum class Difficulty {
    Easy,
    Moderate,
    Hard
}

class LocationPlaceholder{

}