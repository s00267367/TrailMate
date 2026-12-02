package com.example.trailmate.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState

@Composable
fun Map(){
    // Define initial coordinates (e.g., Dublin)
    val dublin = LatLng(53.3498, -6.2603)

    // Control camera position and zoom level
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(dublin, 12f)
    }

    // Optional: Customize map behavior and UI controls
    val uiSettings = MapUiSettings(
        zoomControlsEnabled = true,
        compassEnabled = true
    )
    val properties = MapProperties(
        mapType = MapType.NORMAL
    )

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = properties,
        uiSettings = uiSettings
    ) {
        // Add markers inside the GoogleMap content lambda
        Marker(
            state = rememberMarkerState(position = dublin),
            title = "Dublin",
            snippet = "Capital of Ireland"
        )
    }
}