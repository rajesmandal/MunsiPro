package com.munsi.pro.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.rememberNavController
import com.munsi.pro.navigation.AppNavigation
import com.munsi.pro.ui.component.BottomNavBar
import com.munsi.pro.ui.theme.MunsiProTheme

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val snackbarHostState = SnackbarHostState()
    val scope = rememberCoroutineScope()

    MunsiProTheme {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = { BottomNavBar() }
        ) { paddingValues ->
            AppNavigation(
                navController = navController,
                snackbarHostState = snackbarHostState,
                padding = paddingValues
            )
        }
    }
}