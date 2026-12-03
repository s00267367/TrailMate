package com.example.trailmate.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.PolylineOptions
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.Polyline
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

    val markerLocations = remember { mutableStateListOf<LatLng>() }

    Column(){
        Button(
            onClick = {
                markerLocations.removeLastOrNull()
            }
        ){
            Text(
                text = "Remove Last Marker"
            )
        }
        GoogleMap(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            cameraPositionState = cameraPositionState,
            properties = properties,
            uiSettings = uiSettings,
            onMapLongClick = { latLng ->
                markerLocations.add(latLng)
            }
        ) {
            markerLocations.forEachIndexed { index, location ->
                Marker(
                    state = rememberMarkerState(position = location),
                    title = "Waypoint ${index + 1}"
                )
            }
            if (markerLocations.size >= 2) {
                Polyline(
                    points = markerLocations.toList(),
                    color = Color.Blue,
                    width = 8f,
                    clickable = true,
                    tag = "A"
                )
            }
        }
    }
}