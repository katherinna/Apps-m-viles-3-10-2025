package com.example.login001v.view

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable

fun DrawerMenu(
    //recibeun parámetro y el controlador
    username: String,
    navController: NavController
){ //inicio drawer
    Column(modifier = Modifier.fillMaxSize())
    {//definimos lo que va dentro de la columna uwu

        Box(
            //ponemos el modiefer y las funciones
            modifier = Modifier.fillMaxWidth()
                .height(120.dp) //densidad del pixel
                .background(MaterialTheme.colorScheme.primary)
        ) //fin box
        {//inicio contenido
            Text(
                text = "Categorías user: $username",
                style = MaterialTheme.typography.headlineSmall, //materialtheme (que es el theme, es toda la parte gráfica, por ahora entiendelo como el css
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomStart)

            )

        }//termino ocntenido

        //items
        //desde aki es la parte de abajo, onda, el contenido uwu
        //LazyColumn: crea la lista de elementos que se desplazan verticalmente
        //ojo con el lazyRow xd

        LazyColumn (modifier = Modifier.weight(1f)) //es una fracción de, no va a usar la pantalla completa
        {
            item { //item 1

                NavigationDrawerItem(
                    label = {Text("Hamburguesa clasica")},
                    selected = false,
                    onClick = {
                        val nombre =  Uri.encode("Hamburguesa Clasica") //mantiene la integridad de la palabra (como la ñ uwu)
                        val precio = "5000"

                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },//fin onClick

                    //ícono
                    icon= {Icon(Icons.Default.Fastfood, contentDescription = "Clasica")}
                )
            } //fin item 1


            item { //item2
                NavigationDrawerItem(
                    label = {Text("Hamburguesa BBQ")},
                    selected = false,
                    onClick = {

                    },//fin onClick

                    //ícono
                    icon= {Icon(Icons.Default.LunchDining, contentDescription = "BBQ")}
                )

            }

            item { //item3
                NavigationDrawerItem(
                    label = {Text("Hamburguesa Veggie")},
                    selected = false,
                    onClick = {

                    },//fin onClick

                    //ícono
                    icon= {Icon(Icons.Default.Grass, contentDescription = "Veggie")}
                )


            } //fin3

            item { //item4
                NavigationDrawerItem(
                    label = {Text("Hamburguesa Picante")},
                    selected = false,
                    onClick = {

                    },//fin onClick

                    //ícono
                    icon= {Icon(Icons.Default.LocalFireDepartment, contentDescription = "Picante")}
                )

            } //fin item 4

            item { //item5
                NavigationDrawerItem(
                    label = {Text("Hamburguesa Doble")},
                    selected = false,
                    onClick = {

                    },//fin onClick

                    //ícono
                    icon= {Icon(Icons.Default.Star, contentDescription = "Doble")}
                )


            } //fin5

        }//fin lazy

        //footer
        Text(
            text = "@ 2025 Burger App",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier. fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center

        )


    }//fin columna


} //fin drawer

@Preview(showBackground = true)
@Composable
fun DrawerMenuPreview(){
    val navController = androidx.navigation.compose.rememberNavController()
    DrawerMenu(username = "Usuario Prueba", navController = navController)
}