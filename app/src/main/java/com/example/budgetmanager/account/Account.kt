package com.example.budgetmanager.account

import com.example.budgetmanager.transaction.Transaction

data class Account(
    val id: String = "",
    val name: String = "",
    val balance: Double = 0.0,
    val transactions: List<Transaction> = emptyList()
)