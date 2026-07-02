package com.example.buscador.api

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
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
        // Aquí programas tu NotificationManager para lanzar el aviso visual/sonoro
    }
}