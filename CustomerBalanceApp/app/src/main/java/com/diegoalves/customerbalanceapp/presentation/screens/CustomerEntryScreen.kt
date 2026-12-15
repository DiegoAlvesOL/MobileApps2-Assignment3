// Propósito : Tela de cadastro de cliente. Nesta versão só tem o botão Cancel.
// Consumido por: MainActivity
// Camada    : presentation
package com.diegoalves.customerbalanceapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diegoalves.customerbalanceapp.presentation.viewmodel.CustomerEntryViewModel
import com.diegoalves.customerbalanceapp.ui.theme.CustomerBalanceAppTheme


@Composable
fun CustomerEntryScreen(
    onCustomerSaved: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier,
    customerEntryViewModel: CustomerEntryViewModel = viewModel()
) {
    CustomerEntryContent(
        name = customerEntryViewModel.name,
        location = customerEntryViewModel.location,
        balanceText = customerEntryViewModel.balanceText,
        errorMessage = customerEntryViewModel.errorMessage,
        isSaving = customerEntryViewModel.isSaving,
        onNameChange = { newName -> customerEntryViewModel.onNameChange(newName) },
        onLocationChange = { newLocation -> customerEntryViewModel.onLocationChange(newLocation) },
        onBalanceChange = { newBalanceText -> customerEntryViewModel.onBalanceChange(newBalanceText) },
        onSaveClick = { customerEntryViewModel.saveCustomer(onCustomerSaved = onCustomerSaved) },
        onCancelClick = {
            customerEntryViewModel.resetForm()
            onCancelClick()
        },
        modifier = modifier
    )
}

@Composable
private fun CustomerEntryContent(
    name: String,
    location: String,
    balanceText: String,
    errorMessage: String?,
    isSaving: Boolean,
    onNameChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onBalanceChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "New customer", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = {Text(text = "Name")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = location,
            onValueChange = onLocationChange,
            label = {Text(text = "Location")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = balanceText,
            onValueChange = onBalanceChange,
            label = {Text(text = "Balance")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage !=null){
            Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = onSaveClick,
            enabled = !isSaving
        ) {
            Text(text = "Save")
        }
        OutlinedButton(onClick = onCancelClick) {
            Text(text = "Cancel")
        }

    }
}

@Preview(showBackground = true, name = "Empty form")
@Composable
private fun CustomerEntryContentEmptyPreview() {
    CustomerBalanceAppTheme {
        CustomerEntryContent(
            name = "",
            location = "",
            balanceText = "",
            errorMessage = null,
            isSaving = false,
            onNameChange = {},
            onLocationChange = {},
            onBalanceChange = {},
            onSaveClick = {},
            onCancelClick = {}
        )
    }
}

@Preview(showBackground = true, name = "With error")
@Composable
private fun CustomerEntryContentWithErrorPreview() {
    CustomerBalanceAppTheme {
        CustomerEntryContent(
            name = "ABC",
            location = "Dublin",
            balanceText = "-5",
            errorMessage = "Name is required.",
            isSaving = false,
            onNameChange = {},
            onLocationChange = {},
            onBalanceChange = {},
            onSaveClick = {},
            onCancelClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Saving")
@Composable
private fun CustomerEntryContentSavingPreview() {
    CustomerBalanceAppTheme {
        CustomerEntryContent(
            name = "ABC",
            location = "Dublin",
            balanceText = "100",
            errorMessage = null,
            isSaving = true,
            onNameChange = {},
            onLocationChange = {},
            onBalanceChange = {},
            onSaveClick = {},
            onCancelClick = {}
        )
    }
}