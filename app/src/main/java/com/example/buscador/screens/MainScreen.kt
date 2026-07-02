package com.example.buscador.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.buscador.components.SolicitudPermisosUbicacion
import com.example.buscador.data.listaObjetivos
import com.example.buscador.viewmodels.MainViewModel

@Composable
fun MainScreen(navController: NavController) {
    val mainViewModel: MainViewModel = viewModel()
    val mainState by mainViewModel.mainState.collectAsState()
    SolicitudPermisosUbicacion(
        onPermisosConcedidos = {
            // Por ejemplo, aquí podrías decirle al viewModel que busque la ubicación inicial
            // viewModel.obtenerUbicacionActual()
        }
    )
    Column(modifier = Modifier.fillMaxSize()){
        Button(onClick = {mainViewModel.iniciarRastreoEnTiempoReal(listaObjetivos.latitud,listaObjetivos.longitud)}) { Text("Iniciar rastreo")}

        Text("La distancia entre estos dos puntos es de ${mainState.distancia} metros")
    }
}