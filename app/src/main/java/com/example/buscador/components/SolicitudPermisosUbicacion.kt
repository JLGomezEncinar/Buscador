package com.example.buscador.components

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
fun SolicitudPermisosUbicacion(onPermisosConcedidos: () -> Unit) {

    // 1. Configuramos el launcher que reaccionará a la respuesta del usuario
    val launcherPermisos = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        val fineLocationConcedido = permisos[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val coarseLocationConcedido = permisos[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (fineLocationConcedido || coarseLocationConcedido) {
            // ¡Permiso aceptado! Ya podemos activar el GPS
            onPermisosConcedidos()
        } else {
            // Permiso denegado. Aquí deberías mostrar un mensaje al usuario explicándole por qué es necesaria la ubicación
        }
    }

    // 2. LaunchedEffect se ejecuta UNA SOLA VEZ cuando el componente aparece en pantalla (al cargar la app)
    LaunchedEffect(Unit) {
        launcherPermisos.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }
}