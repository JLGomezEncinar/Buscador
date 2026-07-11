package com.example.buscador.api

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.buscador.data.listaObjetivos
import com.example.buscador.repository.GeofenceRepository
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingEvent

class GeofenceBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val geofencingEvent = GeofencingEvent.fromIntent(intent)

        if (geofencingEvent != null && !geofencingEvent.hasError()) {
            val transitionType = geofencingEvent.geofenceTransition

            if (transitionType == Geofence.GEOFENCE_TRANSITION_ENTER) {
                // ¡El usuario ha llegado al destino!
                mostrarNotificacionPush(context)
            }
        }
    }

    private fun mostrarNotificacionPush(context: Context) {
        Toast.makeText(context,"Has llegado al objetivo", Toast.LENGTH_SHORT).show()
        GeofenceRepository.setHaLlegado(true)
        if (listaObjetivos.size > GeofenceRepository.cambioObjetivo.value+1){
            GeofenceRepository.setCambioObjetivo(GeofenceRepository.cambioObjetivo.value+1)
        }
    }
}