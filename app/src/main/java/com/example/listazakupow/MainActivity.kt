package com.example.listazakupow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            // Stan list produktów - dwa MutableStateList do trzymania produktów
            val listWDomu = remember { mutableStateListOf<String>() }
            val listDoKupienia = remember { mutableStateListOf<String>() }

            NavHost(navController = navController, startDestination = Routes.glowny) {
                composable(Routes.glowny) {
                    glowny(navController, productsInHome = listWDomu)
                }
                composable(Routes.dodawanie) {
                    dodawanie(
                        navController,
                        onAddProduct = { produkt, doListy ->
                            if (doListy == "W domu") listWDomu.add(produkt)
                            else listDoKupienia.add(produkt)
                        }
                    )
                }
                composable(Routes.lista_co_kupic) {
                    lista_co_kupic(navController, productsToBuy = listDoKupienia)
                }
            }
        }
    }
}
