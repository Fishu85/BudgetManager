package com.example.budgetmanager.account.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetmanager.R
import com.example.budgetmanager.ui.theme.Background
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Text1
import com.example.budgetmanager.ui.theme.ValueMinus
import com.example.budgetmanager.ui.theme.ValuePlus

@Composable
fun AddAccountDialog(
    onConfirm: (name: String, balance: String) -> Unit,
    onDismiss: () -> Unit,
    errorMessage: String? = null
) {
    var name by remember { mutableStateOf("")}
    var balance by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Foreground, RoundedCornerShape(16.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text("Dodaj konto",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Text1
            )
        }

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nazwa konta")},
            singleLine = true,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Background,
                focusedContainerColor = Background,
                unfocusedTextColor = Text1.copy(alpha = 0.8f),
                focusedTextColor = Text1,
                unfocusedLabelColor = Text1.copy(alpha = 0.7f),
                focusedLabelColor = Text1,
                unfocusedIndicatorColor = Background,
                focusedIndicatorColor = Text1,
                cursorColor = Text1
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )

        TextField(
            value = balance,
            onValueChange = { balance = it },
            label = { Text("Kwota początkowa (zł)")},
            singleLine = true,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Background,
                focusedContainerColor = Background,
                unfocusedTextColor = Text1.copy(alpha = 0.8f),
                focusedTextColor = Text1,
                unfocusedLabelColor = Text1.copy(alpha = 0.7f),
                focusedLabelColor = Text1,
                unfocusedIndicatorColor = Background,
                focusedIndicatorColor = Text1,
                cursorColor = Text1
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Button(
                onClick = { onConfirm(name, balance) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ValuePlus,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.baseline_check_24),
                    contentDescription = "potwierdź utworzenie konta",
                    colorFilter = ColorFilter.tint(Color.White)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text("Potwierdź",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                    )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { onDismiss() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ValueMinus,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.baseline_close_24),
                    contentDescription = "anuluj utworzenie konta",
                    colorFilter = ColorFilter.tint(Color.White)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text("Anuluj",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
        }
    }

    if (errorMessage != null) {
        Text(
            text = errorMessage,
            color = ValueMinus,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}