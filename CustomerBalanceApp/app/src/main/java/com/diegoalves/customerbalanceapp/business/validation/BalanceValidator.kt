package com.diegoalves.customerbalanceapp.business.validation

import android.os.Message
import java.math.BigDecimal

sealed class BalanceValidationResult() {

    data class Valid(val balance: BigDecimal) : BalanceValidationResult()

    data class Invalid(val message: String) : BalanceValidationResult()
}

//valida o saldo digitado.
object BalanceValidator{
    fun validate(balanceText: String): BalanceValidationResult{
        val trimmedText: String = balanceText.trim()

        if (trimmedText.isEmpty()){
            return BalanceValidationResult.Invalid("Balance is required.")
        }
        val parsedBalance: BigDecimal? = trimmedText.toBigDecimalOrNull()

        if (parsedBalance == null) {
            return BalanceValidationResult.Invalid("Balance must be a number.")
        }

        if (parsedBalance.signum() <= 0) {
            return BalanceValidationResult.Invalid("Balance must be positive.")
        }

        if (parsedBalance.toDouble().isInfinite()) {
            return BalanceValidationResult.Invalid("Balance is too large.")
        }

        return BalanceValidationResult.Valid(parsedBalance)
    }
}