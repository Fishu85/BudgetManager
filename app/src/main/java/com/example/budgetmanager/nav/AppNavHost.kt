package com.example.budgetmanager.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.budgetmanager.auth.AuthViewModel
import com.example.budgetmanager.auth.ui.LoginScreen
import com.example.budgetmanager.account.ui.HomeScreen
import com.example.budgetmanager.nav.ui.AppTopBar
import com.example.budgetmanager.nav.ui.BottomNavBar
import com.example.budgetmanager.ui.theme.Background

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    val currentRoute = nav.currentBackStackEntryFlow
        .collectAsState(initial = nav.currentBackStackEntry)
        .value?.destination?.route
    val hideTopBottomBar = currentRoute in listOf("login")
    val authVm: AuthViewModel = viewModel()
    val startDestination = if (authVm.uiState.collectAsState().value.user != null) {
        "home"
    } else {
        "login"
    }

    Scaffold(
        containerColor = Background,
        topBar = {
            if (!hideTopBottomBar) {
                AppTopBar(nav)
            }
        },
        bottomBar = {
            if (!hideTopBottomBar) {
                BottomNavBar(nav)
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = startDestination,
            modifier = Modifier
                .padding(padding)
                .background(Background)
        ) {
            composable("login") {
                LoginScreen(
                    authVm = authVm,
                    onLoggedIn = {
                        nav.navigate("home") {
                            popUpTo("login") {
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen(

                )
            }
        }
    }
}