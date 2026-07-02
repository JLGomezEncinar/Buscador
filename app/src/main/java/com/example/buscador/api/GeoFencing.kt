package com.example.buscador.api


import com.example.buscador.data.listaObjetivos
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingRequest


val miGeofence =
    Geofence.Builder()
// Set the request ID of the geofence. This is a string to identify this
// geofence.
.setRequestId("ID_PRUEBA")

// Set the circular region of this geofence.
.setCircularRegion(
listaObjetivos.latitud,
listaObjetivos.longitud,
50F
)

// Set the expiration duration of the geofence. This geofence gets automatically
// removed after this period of time.
.setExpirationDuration(Geofence.NEVER_EXPIRE)

// Set the transition types of interest. Alerts are only generated for these
// transition. We track entry and exit transitions in this sample.
.setTransitionTypes(Geofence.GEOFENCE_TRANSITION_ENTER)

// Create the geofence.
.build()

val geofencingRequest = GeofencingRequest.Builder()
    .setInitialTrigger(GeofencingRequest.INITIAL_TRIGGER_ENTER) // Evalúa al activarse
    .addGeofence(miGeofence) // Añade tu geofence
    .build()