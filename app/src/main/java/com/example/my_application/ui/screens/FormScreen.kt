package com.example.my_application.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.my_application.model.Student
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.my_application.utils.createImageUri


@Composable
fun FormScreen(onSubmit: (Student) -> Unit){

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var career by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var errorMessage by remember { mutableStateOf("") }


    //Launcher de galeria
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) {
        uri -> imageUri = uri
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success){
            imageUri = photoUri
            Toast.makeText(
                context,
                "Imagen guardada en la galería",
                Toast.LENGTH_LONG
            ).show()
        }else{
            Toast.makeText(
                context,
                "No se pudo tomar la foto",
                Toast.LENGTH_LONG
            ).show()
        }

    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted){
            var uri = createImageUri(context)
            photoUri = uri
            cameraLauncher.launch(uri)
        }else{
            Toast.makeText(
                context,
                "Permiso de camra denegado",
                Toast.LENGTH_LONG
            ).show()
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Registro de estudiante")

        Spacer(Modifier.height(10.dp))

        Button(onClick = {galleryLauncher.launch("image/*")}) {
            Text("Seleccionar Foto")
        }

        Button(onClick = {permissionLauncher.launch(android.Manifest.permission.CAMERA)}) {
            Text("Tomar fotografía")
        }

        Spacer(Modifier.height(10.dp))

        imageUri?.let {
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )
        }

        Spacer(Modifier.height(10.dp))

        TextField(value = name, onValueChange = {name = it}, label = {Text("Nombre")})
        TextField(value = career, onValueChange = {career = it}, label = {Text("Carrera")})
        TextField(value = semester, onValueChange = {semester = it}, label = {Text("Semestre")})
        TextField(value = email, onValueChange = {email = it}, label = {Text("Email")})

        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            val student = Student(
                name = name,
                career = career,
                semester = semester,
                email = email,
                photoUrl = imageUri?.toString()
            )
            onSubmit(student)
        }) {
            Text("Guarda")
        }
    }
}