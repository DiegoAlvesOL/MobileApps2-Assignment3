// Propósito: Único ponto do aplicativo que conversa com o Firestore para os clientes.
// Consumido por: CustomerService (camada business)
// Camada: data
package com.diegoalves.customerbalanceapp.data

import com.diegoalves.customerbalanceapp.business.model.Customer
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore


class CustomerRepository (
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val customersCollection: CollectionReference = firestore.collection(COLLECTION_NAME)


    fun getAllCustomers(
        onSuccess: (List<Customer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        customersCollection.get()
            .addOnSuccessListener { querySnapshot ->
                val storedCustomers: List<Customer> = querySnapshot.toObjects(Customer::class.java)
                onSuccess(storedCustomers)
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }

    fun saveCustomer(
        customer: Customer,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ){
        customersCollection.document(customer.id.toString()).set(customer)
            .addOnSuccessListener { _ ->
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }



    private companion object{
        const val COLLECTION_NAME: String = "customers"
    }
}