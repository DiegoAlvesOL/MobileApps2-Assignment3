// Propósito : Ponto de entrada do aplicativo. Guarda a tela atual e escolhe qual tela mostrar.
// Consumido por: Sistema Android (declarada no AndroidManifest.xml)
// Camada    : presentation
package com.diegoalves.customerbalanceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.diegoalves.customerbalanceapp.presentation.AppScreen
import com.diegoalves.customerbalanceapp.presentation.screens.CustomerEntryScreen
import com.diegoalves.customerbalanceapp.presentation.screens.CustomersScreen
import com.diegoalves.customerbalanceapp.presentation.screens.LightSensorScreen
import com.diegoalves.customerbalanceapp.presentation.screens.MainMenuScreen
import com.diegoalves.customerbalanceapp.ui.theme.CustomerBalanceAppTheme

/**
 * Única Activity do aplicativo. Toda a navegação acontece dentro dela.
 */
class MainActivity : ComponentActivity() {

    /**
     * Configura a janela e define o conteúdo Compose.
     *
     * @param savedInstanceState estado salvo anteriormente, se existir.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomerBalanceAppTheme {
                AppNavigation()
            }
        }
    }
}

/**
 * Guarda a tela atual e mostra a tela correspondente.
 * Trocar o valor de currentScreen troca a tela.
 */
@Composable
private fun AppNavigation() {
    var currentScreen: AppScreen by rememberSaveable { mutableStateOf(AppScreen.MAIN_MENU) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        val screenModifier: Modifier = Modifier.padding(innerPadding)

        when (currentScreen) {
            AppScreen.MAIN_MENU -> {
                MainMenuScreen(
                    onViewCustomersClick = { currentScreen = AppScreen.CUSTOMERS },
                    onLightSensorClick = { currentScreen = AppScreen.LIGHT_SENSOR },
                    modifier = screenModifier
                )
            }
            AppScreen.CUSTOMERS -> {
                CustomersScreen(
                    onAddCustomerClick = { currentScreen = AppScreen.CUSTOMER_ENTRY },
                    onBackToMenuClick = { currentScreen = AppScreen.MAIN_MENU },
                    modifier = screenModifier
                )
            }
            AppScreen.CUSTOMER_ENTRY -> {
                CustomerEntryScreen(
                    onCustomerSaved = { currentScreen = AppScreen.CUSTOMERS },
                    onCancelClick = { currentScreen = AppScreen.CUSTOMERS },
                    modifier = screenModifier
                )
            }
            AppScreen.LIGHT_SENSOR -> {
                LightSensorScreen(
                    onBackToMenuClick = { currentScreen = AppScreen.MAIN_MENU },
                    modifier = screenModifier
                )
            }
        }
    }
}
