// Propósito: Guarda o que o usuário digita no formulário e pede o cadastro ao serviço.
// Consumido por: CustomerEntryScreen
// Camada: presentation (viewmodel)

package com.diegoalves.customerbalanceapp.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.data.SourceLocation
import androidx.lifecycle.ViewModel
import com.diegoalves.customerbalanceapp.business.service.CustomerService

class CustomerEntryViewModel (
    private val customerService: CustomerService = CustomerService()
) : ViewModel(){

    var name: String by mutableStateOf("")
        private set

    var location: String by mutableStateOf("")
        private set

    var balanceText: String by mutableStateOf("")
        private set


    var errorMessage: String? by mutableStateOf("")
        private set


    var isSaving: Boolean by mutableStateOf(false)
        private set


    fun onNameChange(newName: String){
        name = newName
    }

    fun onLocationChange(newLocation: String){
        location = newLocation

    }

    fun onBalanceChange(newBalaceText: String){
        balanceText = newBalaceText
    }

    fun saveCustomer(onCustomerSaved: () -> Unit){
        if (isSaving){
            return
        }

        isSaving = true
        errorMessage = null

        customerService.addCustomer(
            name = name,
            location = location,
            balanceText = balanceText,
            onSaved = {
                isSaving = false
                resetForm()
                onCustomerSaved()
            },
            onValidationError = { message ->
                isSaving=false
                errorMessage =message
            },
            onFailure = { exception ->
                isSaving = false
                errorMessage = "Could not save the customer: \${exception.message}"
            }
        )
    }

    fun resetForm() {
        name = ""
        location = ""
        balanceText = ""
        errorMessage = null
    }
}