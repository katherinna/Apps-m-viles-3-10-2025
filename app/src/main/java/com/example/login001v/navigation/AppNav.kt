package com.example.login001v.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.login001v.ui.theme.login.LoginScreen

@Composable

//tengo qeu hacer lo de home y tooa la cosa, está en los videos del profe

fun AppNav(){
    //crear navController, pa gestionar navegación

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login"){
            LoginScreen(navController = navController)
        }//fin composable1


        composable(
            route= "muestraDatos/{username}",
            arguments = listOf<>(
                navArgument("username"){
                    type = NavType.StringType
                }
            )//listOf
        )//fin composable2

        {//inicio back

            backStackEntry ->
            val username = backStackEntry.arguments?.getString("username").orEmpty()
            MuestraDatosScreen(username = username, navController = navController)

        }


    }// fin navHost


}//fin nav