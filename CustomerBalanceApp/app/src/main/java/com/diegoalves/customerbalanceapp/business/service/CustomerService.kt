// Propósito: Regras de negócio dos clientes. Nesta versão, busca a lista ordenada por ID.
// Consumido por: CustomersViewModel
// Camada: business (service)
package com.diegoalves.customerbalanceapp.business.service

import com.diegoalves.customerbalanceapp.business.model.Customer
import com.diegoalves.customerbalanceapp.data.CustomerRepository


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
}