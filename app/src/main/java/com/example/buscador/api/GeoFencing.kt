package com.example.buscador.api

import com.example.buscador.data.listaObjetivos
import com.example.buscador.repository.GeofenceRepository
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingRequest

// Transformamos las variables en una función que devuelve el Request actualizado
fun obtenerGeofencingRequestActual(): GeofencingRequest {
    // Leemos el índice actual justo en el momento de la llamada
    val indiceObjetivo = GeofenceRepository.cambioObjetivo.value
    val objetivo = listaObjetivos[indiceObjetivo]

    val miGeofence = Geofence.Builder()
        .setRequestId("ID_PRUEBA")
        .setCircularRegion(
            objetivo.latitud,
            objetivo.longitud,
            50F // 50 metros
        )
        .setExpirationDuration(Geofence.NEVER_EXPIRE)
        .setTransitionTypes(Geofence.GEOFENCE_TRANSITION_ENTER)
        .build()

    return GeofencingRequest.Builder()
        .setInitialTrigger(GeofencingRequest.INITIAL_TRIGGER_ENTER)
        .addGeofence(miGeofence)
        .build()
}