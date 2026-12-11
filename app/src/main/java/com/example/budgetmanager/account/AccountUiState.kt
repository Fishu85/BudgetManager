package com.example.budgetmanager.account

data class AccountUiState(
    val accounts: List<Account> = emptyList(),
    val totalBalance: Double = 0.0,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isAccountAdded: Boolean = false
)