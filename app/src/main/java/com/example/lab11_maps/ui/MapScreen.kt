package com.example.lab11_maps.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen() {
    val context = LocalContext.current
    val arequipa = LatLng(-16.4090, -71.5375)

    // Inicializamos Google Maps (necesario para evitar errores)
    MapsInitializer.initialize(context)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(arequipa, 14f)
    }

    GoogleMap(
        cameraPositionState = cameraPositionState
    ) {

        // 🟦 POLÍGONOS DEL LABORATORIO
        val mallAventuraPolygon = listOf(
            LatLng(-16.432292, -71.509145),
            LatLng(-16.432757, -71.509626),
            LatLng(-16.433013, -71.509310),
            LatLng(-16.432566, -71.508853)
        )

        val parqueLambramaniPolygon = listOf(
            LatLng(-16.422704, -71.530830),
            LatLng(-16.422920, -71.531340),
            LatLng(-16.423264, -71.531110),
            LatLng(-16.423050, -71.530600)
        )

        val plazaDeArmasPolygon = listOf(
            LatLng(-16.398866, -71.536961),
            LatLng(-16.398744, -71.536529),
            LatLng(-16.399178, -71.536289),
            LatLng(-16.399299, -71.536721)
        )

        // Dibujar polígonos
        Polygon(points = plazaDeArmasPolygon, fillColor = Color.Blue, strokeColor = Color.Red, strokeWidth = 5f)
        Polygon(points = parqueLambramaniPolygon, fillColor = Color.Blue, strokeColor = Color.Red, strokeWidth = 5f)
        Polygon(points = mallAventuraPolygon, fillColor = Color.Blue, strokeColor = Color.Red, strokeWidth = 5f)

        // 🟩 POLILÍNEAS DEL LAB
        val rutaEjemplo = listOf(
            LatLng(-16.4090, -71.5375),
            LatLng(-16.4060, -71.5300),
            LatLng(-16.4020, -71.5250)
        )

        val rutaCentroCiudad = listOf(
            LatLng(-16.398866, -71.536961),
            LatLng(-16.400200, -71.535000),
            LatLng(-16.401500, -71.533800)
        )

        // Dibujar polilíneas
        Polyline(points = rutaEjemplo, color = Color.Magenta, width = 8f)
        Polyline(points = rutaCentroCiudad, color = Color.Cyan, width = 8f)
    }
}
