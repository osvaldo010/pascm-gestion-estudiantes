package com.example.my_application.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.my_application.model.Student


@Composable
fun ProfileScreen(
    students: List<Student>
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Estudiantes registrados",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (students.isEmpty()){
            Text(
                text = "No hay estudiantes registrados",
                style = MaterialTheme.typography.bodyLarge
            )
        }else{
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(students){
                    student -> Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        if (!student.photoUrl.isNullOrEmpty()){
                            Image(
                                painter = rememberAsyncImagePainter(student.photoUrl),
                                contentDescription = "Fotografía",
                                modifier = Modifier.size(100.dp)
                            )
                        }

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = student.name,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Carrera: ${student.career}")

                            Text("Semestre: ${student.semester}")

                            Text("Correo:")

                            Text(
                                text = student.email
                            )
                        }
                    }
                }
                }
            }
        }
    }
}