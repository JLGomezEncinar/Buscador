package com.example.buscador.viewmodels

import android.app.Application
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.location.Location
import androidx.lifecycle.AndroidViewModel
import com.example.buscador.api.GeofenceBroadcastReceiver
import com.example.buscador.data.listaObjetivos
import com.example.buscador.states.MainState
import com.google.android.gms.location.GeofencingRequest
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel(application: Application) : AndroidViewModel (application){
    private val _mainState = MutableStateFlow(MainState())
    val mainState: StateFlow<MainState> = _mainState.asStateFlow()
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)
    fun onDiscoverChange (descubierta: Boolean){
        _mainState.update { currentState -> currentState.copy(descubierta = descubierta) }
    }
    fun onDistanceChange (distancia: Float){
        _mainState.update { currentState -> currentState.copy(distancia = distancia) }
    }
    fun activarAlerta(context: Context, request: GeofencingRequest) {
        val geofencingClient = LocationServices.getGeofencingClient(context)

        // Crear el PendingIntent que despertará al Receiver
        val intent = Intent(context, GeofenceBroadcastReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )

        // Registrar la valla en el sistema (Requiere haber verificado permisos antes)
        try {
            geofencingClient.addGeofences(request, pendingIntent).run {
                addOnSuccessListener {
                    // Alerta configurada con éxito
                }
                addOnFailureListener {
                    // Error al configurar (por ejemplo, GPS desactivado)
                }
            }
        } catch (e: SecurityException) {
            // Manejar falta de permisos de ubicación
        }
    }
    private val locationRequest = LocationRequest.Builder(
        Priority.PRIORITY_HIGH_ACCURACY,
        5000L // Actualizar cada 5 segundos
    ).setMinUpdateIntervalMillis(2000L).build()

    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {
            val ultimaUbicacion = locationResult.lastLocation ?: return

            // ¡Aquí ocurre la magia! Pasamos las coordenadas actuales y las de destino
            val metrosRestantes = calcularDistancia(
                latUsuario = ultimaUbicacion.latitude,
                lonUsuario = ultimaUbicacion.longitude,
                latDestino = listaObjetivos.latitud,
                lonDestino = listaObjetivos.longitud
            )

            // Actualizamos el estado para que Compose redibuje la pantalla
            onDistanceChange(metrosRestantes)
        }
    }

    fun iniciarRastreoEnTiempoReal(lat: Double, lon: Double) {


        try {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                null // Usa el hilo principal/looper por defecto
            )
        } catch (e: SecurityException) {
            // Manejar falta de permisos
        }
    }

    private fun calcularDistancia(latUsuario: Double, lonUsuario: Double, latDestino: Double, lonDestino: Double): Float {
        val resultado = FloatArray(1)
        Location.distanceBetween(latUsuario, lonUsuario, latDestino, lonDestino, resultado)
        return resultado[0]
    }

    override fun onCleared() {
        super.onCleared()
        // Importante: Detener el GPS cuando el ViewModel se destruya para no agotar la batería
        fusedLocationClient.removeLocationUpdates(locationCallback)
    }
}
