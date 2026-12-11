package com.example.budgetmanager.account

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class AccountRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    private fun getUserAccountsCollection() =
        auth.currentUser?.uid?.let { uid ->
            firestore.collection("users")
                .document(uid)
                .collection("accounts")
        }

    fun observeAccounts(): Flow<List<Account>> = callbackFlow {
        val collection = getUserAccountsCollection()
        if (collection == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = collection.addSnapshotListener { snapshots, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }

            val account = snapshots?.documents?.mapNotNull { doc ->
                doc.toObject(Account::class.java)
            } ?: emptyList()

            trySend(account)
        }

        awaitClose { listener.remove() }
    }

    suspend fun addAccount(
        name: String,
        initialBalance: Double
    ): Result<Account> {
        return try {
            val collection = getUserAccountsCollection()
                ?: return Result.failure(Exception("Użytkownik nie jest zalogowany"))

            val newDocRef = collection.document()
            val newAccount = Account(
                id = newDocRef.id,
                name = name.trim(),
                balance = initialBalance,
                transactions = emptyList()
            )

            newDocRef.set(newAccount).await()
            Result.success(newAccount)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}