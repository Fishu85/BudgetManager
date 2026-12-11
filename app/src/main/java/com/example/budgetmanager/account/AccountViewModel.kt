package com.example.budgetmanager.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccountViewModel(
    private val accountRepo: AccountRepository = AccountRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(AccountUiState())
    val uiState: StateFlow<AccountUiState> = _uiState.asStateFlow()

    init {
        loadAccounts()
    }

    private fun loadAccounts() {
        viewModelScope.launch {
            accountRepo.observeAccounts()
                .catch { e ->
                    _uiState.update {
                        it.copy(errorMessage = e.localizedMessage ?: "Błąd pobierania kont")
                    }
                }
                .collect { accountList ->
                    val total = accountList.sumOf { it.balance }
                    _uiState.update {
                        it.copy(
                            accounts = accountList,
                            totalBalance = total
                        )
                    }
                }
        }
    }

    fun addAccount(name: String, balanceText: String) {
        if (name.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Podaj nazwę konta") }
            return
        }

        val balance = balanceText.replace(",", ".").toDoubleOrNull()
        if (balance == null) {
            _uiState.update { it.copy(errorMessage = "Podaj poprawną kwotę") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(
                isLoading = true,
                errorMessage = null,
                isAccountAdded = false
            ) }

            val result = accountRepo.addAccount(
                name = name,
                initialBalance = balance
            )

            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isAccountAdded = true) }
                },
                onFailure = {exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = exception.localizedMessage ?: "Błąd zapisu konta"
                        )
                    }
                }
            )
        }
    }

    fun resetState() {
        _uiState.update { AccountUiState() }
    }
}