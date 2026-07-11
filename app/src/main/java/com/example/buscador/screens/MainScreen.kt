package com.example.buscador.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.buscador.api.obtenerGeofencingRequestActual
import com.example.buscador.components.SolicitudPermisosUbicacion
import com.example.buscador.data.listaObjetivos
import com.example.buscador.repository.GeofenceRepository
import com.example.buscador.viewmodels.MainViewModel

@Composable
fun MainScreen(navController: NavController) {
    val mainViewModel: MainViewModel = viewModel()
    val mainState by mainViewModel.mainState.collectAsState()
    val context = LocalContext.current
    var lat = listaObjetivos[mainState.objetivoActual].latitud
    var lon = listaObjetivos[mainState.objetivoActual].longitud
    var ocultarRastreo by remember { mutableStateOf(false) }
    var objetivoActualMostrado by remember { mutableStateOf(false) }
    var objetivosEncontrados by remember {mutableStateOf(false)}
    SolicitudPermisosUbicacion(
        onPermisosConcedidos = {
            // Por ejemplo, aquí podrías decirle al viewModel que busque la ubicación inicial
            // viewModel.obtenerUbicacionActual()
        }
    )
    Column(modifier = Modifier.fillMaxSize()){
        if (!ocultarRastreo) {
            Button(onClick = {
                ocultarRastreo = !ocultarRastreo

                mainViewModel.iniciarRastreoEnTiempoReal(lat, lon)
                val request = obtenerGeofencingRequestActual()

                // 2. Ejecutas la función activarAlerta que creamos en los pasos anteriores
                mainViewModel.activarAlerta(context, request)


            }) { Text("Iniciar rastreo") }
        }
            Button (onClick = {objetivoActualMostrado = !objetivoActualMostrado}){Text("Mostrar/Ocultar objetivo actual")}
        if (objetivoActualMostrado) {
            Text (listaObjetivos[mainState.objetivoActual].descripcion)
        }
        Button (onClick = {objetivosEncontrados = !objetivosEncontrados}) {Text("Mostrar/Ocultar objetivos encontrados")}
        if (objetivosEncontrados) {
            if (mainState.objetivoActual == 0) {
                Text ("No se ha encontrado ningún objetivo")
            } else {
                for (i in 0..<mainState.objetivoActual) {
                    Text (listaObjetivos[i].nombre)
                }
            }
        }
        Text("La distancia entre estos dos puntos es de ${mainState.distancia} metros")
         }
}