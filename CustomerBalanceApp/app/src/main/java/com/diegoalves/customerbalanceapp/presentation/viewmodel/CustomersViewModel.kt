// Propósito: Guarda o estado da tela de clientes e pede os dados ao serviço.
// Consumido por: CustomersScreen
// Camada: presentation (viewmodel)

package com.diegoalves.customerbalanceapp.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.diegoalves.customerbalanceapp.business.model.Customer
import com.diegoalves.customerbalanceapp.business.service.CustomerService

class CustomersViewModel (
    private val customerService: CustomerService = CustomerService()
) : ViewModel() {

    var customers: List<Customer> by mutableStateOf(emptyList<Customer>())
        private set

    var isLoading: Boolean by mutableStateOf(false)
        private set

    var errorMessage: String? by mutableStateOf(null)
        private set


    fun loadCustomers(){
        isLoading = true
        errorMessage = null


        customerService.getCustomers(
            onLoaded = { loadedCustomers ->
                customers = loadedCustomers
                isLoading = false
            },
            onFailure = {exception ->
                errorMessage = "Could not load customers: \${exception.message}"
                isLoading = false
            }
        )
    }
}