package com.example.budgetmanager.account.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetmanager.account.Account
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Text1
import com.example.budgetmanager.ui.theme.ValueMinus
import com.example.budgetmanager.ui.theme.ValuePlus
import com.google.apps.card.v1.OnClick
import java.util.Locale

@Composable
fun AccountCard(
    account: Account,
    onClick: () -> Unit = {}
) {
    val balanceColor = if (account.balance >= 0) ValuePlus else ValueMinus
    val formattedBalance = String.format(Locale("pl", "PL"), "%.2f zł", account.balance)

    Row (
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Foreground, RoundedCornerShape(16.dp))
            .padding(16.dp)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(3f),
            horizontalAlignment = Alignment.Start
        ) {
            Text(account.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Text1
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f),
            horizontalAlignment = Alignment.End
        ) {
            Text(formattedBalance,
                color = balanceColor,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp)
        }
    }
}