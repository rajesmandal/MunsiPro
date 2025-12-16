package com.munsi.pro.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.munsi.pro.ui.theme.MunsiProTheme

@Composable
fun BottomNavBar() {
    // State to track the selected item
    var selectedItem by remember { mutableStateOf(0) }

    // List of navigation items
    val items = listOf("Labour", "Site Work", "Purchases", "Payments", "Reports")
    val icons = listOf(Icons.Filled.Person, Icons.Filled.Work, Icons.Filled.ShoppingCart, Icons.Filled.CurrencyRupee, Icons.Filled.Leaderboard)

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = Color.White
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = { Icon(imageVector = icons[index], contentDescription = item) },
                label = { Text(item) },
                selected = selectedItem == index,
                onClick = { selectedItem = index },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = MaterialTheme.colorScheme.secondary,
                    selectedTextColor = Color.White,
                    unselectedTextColor = MaterialTheme.colorScheme.secondary
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavBarPreview() {
    MunsiProTheme(dynamicColor = false) {
        BottomNavBar()
    }
}