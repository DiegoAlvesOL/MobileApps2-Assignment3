// Propósito: Representa um cliente do aplicativo e um documento da coleção "customers".
// Consumido por: CustomerRepository, CustomerService, ViewModels e telas
// Camada: business (model)


package com.diegoalves.customerbalanceapp.business.model

data class Customer(
    val id: Long = 0L,
    val name: String = "",
    val location: String = "",
    val balance: Double = 0.0
)
