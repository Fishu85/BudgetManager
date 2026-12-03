package com.example.budgetmanager.home.ui

import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.budgetmanager.auth.AuthViewModel

@Composable
fun HomeScreen(
    authVm: AuthViewModel = viewModel(),
    onSignOut: () -> Unit = {}
) {
    Button(
        onClick = {authVm.signOut()}
    ) { }
}