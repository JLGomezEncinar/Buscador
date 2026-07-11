package com.example.buscador.states

data class MainState (
    val descubierta: Boolean = false,
    val distancia: Float = 0F,
    val objetivoActual : Int = 0,
)