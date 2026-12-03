package com.example.budgetmanager.nav.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.budgetmanager.R
import com.example.budgetmanager.ui.theme.Foreground
import com.example.budgetmanager.ui.theme.Foreground2
import com.example.budgetmanager.ui.theme.Image
import com.example.budgetmanager.ui.theme.Text1

@Composable
fun BottomNavBar(
    nav: NavHostController
) {
    NavigationBar(
        containerColor = Foreground
    ) {
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Image(
                painter = painterResource(R.drawable.baseline_history_24),
                contentDescription = "history",
                colorFilter = ColorFilter.tint(Image),
                modifier = Modifier
                    .height(32.dp)
                    .width(32.dp)
            ) },
            label = { Text("Historia",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Image,
                selectedIconColor = Foreground2,
                unselectedTextColor = Text1,
                selectedTextColor = Foreground2
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Image(
                painter = painterResource(R.drawable.baseline_account_balance_24),
                contentDescription = "konta",
                colorFilter = ColorFilter.tint(Image),
                modifier = Modifier
                    .height(32.dp)
                    .width(32.dp)
            )},
            label = { Text("Konta",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold)},
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Image,
                selectedIconColor = Foreground2,
                unselectedTextColor = Text1,
                selectedTextColor = Foreground2
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Image(
                painter = painterResource(R.drawable.baseline_bar_chart_24),
                contentDescription = "statystyki",
                colorFilter = ColorFilter.tint(Image),
                modifier = Modifier
                    .height(32.dp)
                    .width(32.dp)
            )},
            label = { Text("Statystyki",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold)},
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Image,
                selectedIconColor = Foreground2,
                unselectedTextColor = Text1,
                selectedTextColor = Foreground2
            )
        )
    }
}