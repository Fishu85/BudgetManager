package com.example.budgetmanager.transaction

data class Transaction(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val amount: Double = 0.0,
    val date: Long = System.currentTimeMillis(),
    val type: TransactionType = TransactionType.STANDARD,
    val targetAccountId: String? = null,
    val targetAccountName: String? = null
)