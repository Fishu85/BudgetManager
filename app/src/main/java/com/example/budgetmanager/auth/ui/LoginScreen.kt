package com.example.budgetmanager.auth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetmanager.auth.AuthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.budgetmanager.R
import com.example.budgetmanager.ui.theme.Background
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Image
import com.example.budgetmanager.ui.theme.Text1
import com.example.budgetmanager.ui.theme.ValueMinus

@Composable
fun LoginScreen(
    authVm: AuthViewModel = viewModel(),
    onLoggedIn: () -> Unit = {}
) {
    val uiState by authVm.uiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(uiState.user) {
        if (uiState.user != null) {
            onLoggedIn()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.baseline_account_balance_wallet_24),
            contentDescription = "logo",
            colorFilter = ColorFilter.tint(Foreground),
            modifier = Modifier
                .height(196.dp)
                .width(196.dp)
        )

        Spacer(modifier = Modifier.height(128.dp))

        Text(
            "Budget Manager",
            color = Text1,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(64.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator(
                color = Image
            )
        } else {
            Button(
                onClick = { authVm.onGoogleSignInClick(context) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Foreground,
                    contentColor = Text1
                )
            ) {
                Text(
                    "Zaloguj się przez Google",
                    color = Text1,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            }
        }

        uiState.errorMessage?.let { error ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = error,
                color = ValueMinus,
            )
        }
    }
}
