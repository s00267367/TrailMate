package com.example.trailmate.ui

import android.R
import com.example.trailmate.model.Trail

data class TrailMateUiState(
    val trails: List<Trail> = emptyList()
)
