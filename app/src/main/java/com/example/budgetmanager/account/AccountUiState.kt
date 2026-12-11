package com.example.budgetmanager.account

data class AccountUiState(
    val accounts: List<Account> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isAccountAdded: Boolean = false
)