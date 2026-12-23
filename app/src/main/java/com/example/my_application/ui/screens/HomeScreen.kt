package com.example.my_application.ui.screens

import android.service.settings.preferences.SettingsPreferenceMetadata
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(
    onGoForm:() -> Unit,

    onGoProfile:() -> Unit
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Panel principal",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Sistema de gestión de estudiantes",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        //Card 1 agregar estudiante
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Agregar estudiante",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Registra un nuevo estudiante con datos y fotografía")

                Spacer(modifier = Modifier.height(12.dp))

                Button(onClick = onGoForm) {
                    Text("Ir al formulario")}
            }
        }


        //Card 2 ver perfil

        Card(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Ver perfil",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("Consulta la información del estudiante registrado")

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onGoProfile) {
                Text("Ver perfil")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}