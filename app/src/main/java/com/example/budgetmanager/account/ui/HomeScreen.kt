package com.example.budgetmanager.account.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.budgetmanager.account.AccountViewModel
import com.example.budgetmanager.auth.AuthViewModel
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Text1
import com.example.budgetmanager.ui.theme.ValueMinus
import com.example.budgetmanager.ui.theme.ValuePlus
import java.util.Locale

@Composable
fun HomeScreen(
    authVm: AuthViewModel = viewModel(),
    onSignOut: () -> Unit = {},
    accountVm: AccountViewModel = AccountViewModel()
) {
    val uiState by accountVm.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    val totalBalanceColor = if (uiState.totalBalance >= 0) ValuePlus else ValueMinus
    val formattedTotalBalance = String.format(Locale("pl", "PL"), "%.2f zł", uiState.totalBalance)

    LaunchedEffect(uiState.isAccountAdded) {
        if (uiState.isAccountAdded) {
            showDialog = false
            accountVm.resetState()
        }
    }

    Button(
        onClick = {authVm.signOut()}
    ) { }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        if (uiState.accounts.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(6f),
                verticalArrangement = Arrangement.Center
            ) {
                Text("Brak kont. Kliknij '+', aby utworzyć konto",
                    color = Text1.copy(alpha = 0.7f),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(8f)
            ) {
                items(
                    items = uiState.accounts,
                    key = { account -> account.id }
                ) {  account ->
                    AccountCard(
                        account = account,
                        onClick = { }
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { showDialog = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Foreground,
                    contentColor = Text1
                ),
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text("+",
                    color = Text1,
                    fontWeight = FontWeight.Bold,
                    fontSize = 48.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Środki łącznie:",
                color = Text1,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Text(formattedTotalBalance,
                color = totalBalanceColor,
                fontWeight = FontWeight.Bold,
                fontSize = 48.sp)
        }

    }

    if (showDialog) {
        Dialog(
            onDismissRequest = {
                showDialog = false
                accountVm.resetState()
            }
        ) {
            AddAccountDialog(
                onConfirm = { name, balance ->
                    accountVm.addAccount(name, balance)
                    showDialog = false
                },
                onDismiss = {
                    showDialog = false
                    accountVm.resetState()
                },
                errorMessage = uiState.errorMessage
            )
        }
    }
}