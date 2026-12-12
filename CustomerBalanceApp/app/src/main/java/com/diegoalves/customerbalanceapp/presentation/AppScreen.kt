// Propósito : Lista as telas do aplicativo para a navegação por estado.
// Consumido por: MainActivity
// Camada    : presentation
package com.diegoalves.customerbalanceapp.presentation

/**
 * Telas do aplicativo. A MainActivity guarda a tela atual em uma variável de
 * estado, e trocar o valor dessa variável troca a tela mostrada.
 */
enum class AppScreen {
    MAIN_MENU,
    CUSTOMERS,
    CUSTOMER_ENTRY,
    LIGHT_SENSOR
}
