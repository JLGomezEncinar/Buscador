package com.example.buscador.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object GeofenceRepository {

    private val _haLlegado = MutableStateFlow(false)
    private val _cambioObjetivo = MutableStateFlow(0)
    val cambioObjetivo = _cambioObjetivo.asStateFlow()
    val haLlegado = _haLlegado.asStateFlow()

    fun setHaLlegado(valor: Boolean) {
        _haLlegado.value = valor
    }
    fun setCambioObjetivo(valor: Int) {
        _cambioObjetivo.value = valor
    }
}