// Propósito: Regras de negócio dos clientes. Nesta versão, busca a lista ordenada por ID.
// Consumido por: CustomersViewModel
// Camada: business (service)
package com.diegoalves.customerbalanceapp.business.service

import com.diegoalves.customerbalanceapp.business.model.Customer
import com.diegoalves.customerbalanceapp.business.validation.BalanceValidationResult
import com.diegoalves.customerbalanceapp.business.validation.BalanceValidator
import com.diegoalves.customerbalanceapp.data.CustomerRepository
import java.math.BigDecimal


class CustomerService(
    private val customerRepository: CustomerRepository = CustomerRepository()
) {


    fun getCustomers(
        onLoaded: (List<Customer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        customerRepository.getAllCustomers(
            onSuccess = { storedCustomers ->
                onLoaded(storedCustomers.sortedBy { customer -> customer.id })
            },
            onFailure = onFailure
        )
    }


    // função para calcular o total somando todos os clientes. Como a conta é feita aqui os a tela só mostra o dado.
    fun calculateTotal(
        onCalculated: (customerCount: Int, totalBalance: BigDecimal) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        customerRepository.getAllCustomers(
            onSuccess = { storedCustomers ->
                var totalBalance: BigDecimal = BigDecimal.ZERO

                for (customer in storedCustomers) {
                    totalBalance = totalBalance + BigDecimal.valueOf(customer.balance)
                }

                onCalculated(storedCustomers.size, totalBalance)
            },
            onFailure = onFailure
        )
    }



    // Função para cadastrar clientes depende de outras duas funções uma para salvar o cliente e outra para gerar o ID. Antes de salvar, a função de save busca o maior ID existente que é a função calculateNextId  e soma 1, garantindo assim que cada novo cliente receba um ID único e crescente.

    fun addCustomer(
        name: String,
        location: String,
        balanceText: String,
        onSaved: () -> Unit,
        onValidationError: (String) -> Unit,
        onFailure: (Exception) -> Unit
    ){
        val trimmedName: String = name.trim()
        val trimmedLocation: String = location.trim()

        if (trimmedName.isEmpty()){
            onValidationError("Name is required.")
            return
        }

        if (trimmedLocation.isEmpty()){
            onValidationError("Location is required")
            return
        }

        val validationResult: BalanceValidationResult = BalanceValidator.validate(balanceText)

        when (validationResult){
            is BalanceValidationResult.Invalid -> {
                onValidationError(validationResult.message)
            }
            is BalanceValidationResult.Valid -> {
                saveWithNextId(
                    name = trimmedName,
                    location = trimmedLocation,
                    balance = validationResult.balance.toDouble(),
                    onSaved = onSaved,
                    onFailure = onFailure
                )
            }
        }

    }
    private fun saveWithNextId(
        name: String,
        location: String,
        balance: Double,
        onSaved: () -> Unit,
        onFailure: (Exception) -> Unit
    ){
        customerRepository.getAllCustomers(
            onSuccess = {storedCustomers ->
                val newCustomer: Customer = Customer(
                    id = calculateNextId(storedCustomers),
                    name =name,
                    location = location,
                    balance=balance
                )
                customerRepository.saveCustomer(
                    customer = newCustomer,
                    onSuccess = onSaved,
                    onFailure = onFailure
                )
            },
            onFailure = onFailure
        )
    }

    private fun calculateNextId(customers: List<Customer>): Long{
        var highestId: Long = 0L

        for(customer in customers){
            if (customer.id > highestId){
                highestId = customer.id
            }
        }
        return highestId +1L
    }
}