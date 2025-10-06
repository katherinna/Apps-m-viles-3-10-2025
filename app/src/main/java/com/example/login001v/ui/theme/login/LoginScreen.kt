package com.example.login001v.ui.theme.login

import android.annotation.SuppressLint
import android.media.Image
import android.media.audiofx.Visualizer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.login001v.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun LoginScreen(
    navController: NavController,
    vm: LoginViewModel = viewModel ()

){

    val state=vm.uiState
    var showPass by remember { mutableStateOf(false) }

    // Definimos un esquema de colores

    val ColorScheme = darkColorScheme(
        primary =Color(0xFF98222E),
        onPrimary = Color.White,
        onSurface = Color(0xFF333333), // Texto oscuro para el fondo gris
    )  //fin dark

    MaterialTheme(
        colorScheme = ColorScheme
    ){ // inicio Aplicar Material


        Scaffold (
            topBar={
                // Define Contenido barra superior
                TopAppBar(title= { Text("Mi Primer App",
                    color = MaterialTheme.colorScheme.onPrimary,
                )}
                )
            }// fin topbar

        )//fin Scaff
        {  innerPadding ->
            //Inicio innerPadding
            Column (
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(16.dp)
                    .background(Color(0xFFF0F0F0)), // Fondo gris claro
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally // Centra el contenido horizontalmente
            ) // fin Columna
            { // Inicio Contenido
                // inicio Text
                Text(text="Bienvenido",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Image(
                    painter = painterResource(id= R.drawable.logoduoc),
                    contentDescription ="Logo App",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp),
                    contentScale = ContentScale.Fit
                )// fin Image

                // Agregar un espacio de 16.dp entre la imagen y el botón
                Spacer(modifier = Modifier.height(66.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp), // Añade espacio solo en los márgenes de la pantalla
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text(
                        "Texto uno",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f), // Color de texto más suave
                            fontWeight = FontWeight.Bold // Texto en negrita
                        ),
                        modifier = Modifier
                            .padding(end = 8.dp) // Añade espacio entre el texto y el borde
                    )

                    //mensaje error

                    if(state.error != null ){
                       Spacer(Modifier.height(8.dp))
                        Text(
                            text = state.error?: "",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )//fin text
                    }//fin state

                    //agregar espacio entre la imágen y el botón
                    Spacer(modifier = Modifier.height(66.dp))



                    // Texto dos con estilo atractivo y color amigable
                    Text(
                        "Texto dos",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f), // Color de texto más suave
                            fontWeight = FontWeight.Bold // Texto en negrita
                        ),
                        modifier = Modifier
                            .padding(start = 18.dp) // Añade espacio entre el texto y el borde
                    )
                }

                OutlinedTextField(
                    value = state.username,
                    onValueChange = vm::onUserNameChange,
                    label = {Text("Usuario")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(0.95f)
                )

                OutlinedTextField(
                    value = state.password,
                    onValueChange = vm::onPasswordChange,
                    label = {Text("Contraseña")},
                    singleLine = true,
                    visualTransformation = if (showPass) VisualTransformation.None else PasswordVisualTransformation(),

                    trailingIcon = {
                        TextButton(onClick = { showPass = !showPass }) {
                            Text(if (showPass) "Ocultar" else "Ver")
                        }


                    },//Fin Trail ,




                    modifier = Modifier.fillMaxWidth(0.95f)
                )

                // Agregar un espacio de 16.dp entre la imagen y el botón
                Spacer(modifier = Modifier.height(66.dp))

                Button(onClick ={/* accion futura*/},
                    //modifier = Modifier.fillMaxWidth()
                    modifier = Modifier.width(200.dp) // Ajusta el valor según lo que necesites

                ) {
                    Text("Presioname")
                }// fin Button

            } // fin Contenido

        }//Fin innerPadding

    } // fin Aplicar Material

}// fin HomeScreen


@Preview(showBackground = true)
@Composable

fun LoginScreenPreview(){
    // Crear un navController de manera ficticia para fines de la vista previa
    val navController = rememberNavController()

    // Puedes usar un ViewModel simulado aquí si no tienes acceso a uno real
    val vm = LoginViewModel() // Suponiendo que LoginViewModel está correctamente configurado para la vista previa
    LoginScreen(navController = navController, vm = vm)
}
