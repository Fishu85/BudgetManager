package com.example.budgetmanager.nav.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.budgetmanager.R
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Image
import com.example.budgetmanager.ui.theme.Text1

@Composable
fun AppTopBar(
    nav: NavHostController
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Foreground)
            .statusBarsPadding()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text("Budget Manager",
            color = Text1,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.width(32.dp))

        Image(
            painter = painterResource(R.drawable.baseline_settings_24),
            contentDescription = "settings",
            colorFilter = ColorFilter.tint(Image),
            modifier = Modifier
                .height(48.dp)
                .width(48.dp)
        )
    }
}