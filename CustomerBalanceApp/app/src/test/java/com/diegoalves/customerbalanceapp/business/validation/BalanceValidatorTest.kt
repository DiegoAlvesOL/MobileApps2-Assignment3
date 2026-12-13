// Propósito : Verificar as regras de validação do saldo.
// Consumido por: Gradle (tarefa testDebugUnitTest)
// Camada    : teste unitário
package com.diegoalves.customerbalanceapp.business.validation

import java.math.BigDecimal
import org.junit.Assert.assertEquals
import org.junit.Test


class BalanceValidatorTest {

    // Um teste para dar o resultado positivo
    @Test
    fun validate_withDecimalNumber_returnsValid() {
        // Arrange
        val balanceText: String = "250.75"

        // Act
        val result: BalanceValidationResult = BalanceValidator.validate(balanceText)

        // Assert
        assertEquals(BalanceValidationResult.Valid(BigDecimal("250.75")), result)
    }

    //Um teste com 0 o sitema deve retornar um erro.
    @Test
    fun validate_withZero_returnsInvalid() {
        // Arrange
        val balanceText: String = "0"

        // Act
        val result: BalanceValidationResult = BalanceValidator.validate(balanceText)

        // Assert
        assertEquals(BalanceValidationResult.Invalid("Balance must be positive."), result)
    }

    //Número negativo deve ser recusado.
    @Test
    fun validate_withNegativeNumber_returnsInvalid() {
        // Arrange
        val balanceText: String = "-10"

        // Act
        val result: BalanceValidationResult = BalanceValidator.validate(balanceText)

        // Assert
        assertEquals(BalanceValidationResult.Invalid("Balance must be positive."), result)
    }

    //Texto que não é número deve ser recusado.
    @Test
    fun validate_withText_returnsInvalid() {
        // Arrange
        val balanceText: String = "abc"

        // Act
        val result: BalanceValidationResult = BalanceValidator.validate(balanceText)

        // Assert
        assertEquals(BalanceValidationResult.Invalid("Balance must be a number."), result)
    }
}