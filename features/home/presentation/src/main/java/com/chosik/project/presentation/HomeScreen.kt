package com.chosik.project.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.chosik.project.presentation.component.InventoryBottomBar
import com.chosik.project.presentation.ui.Route


@Composable
fun HomeScreen() {
    val navController = rememberNavController()

    val currentRoute = navController
        .currentBackStackEntryAsState()
        .value
        ?.destination
        ?.route

    val showBottomBar = currentRoute in listOf(
        Route.Home.route,
        Route.Products.route,
        Route.Clients.route,
        Route.More.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                InventoryBottomBar(navController = navController)
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Route.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Use a distinct composable for Home content to avoid recursive calls
            composable(Route.Home.route) {
                HomeContent(
                    onGoToSales = {
                        navController.navigate(Route.Sales.route)
                    }
                )
            }

            composable(Route.Products.route) {
                ProductsScreen()
            }

            composable(Route.Clients.route) {
                ClientsScreen()
            }

            composable(Route.More.route) {
                MoreScreen()
            }

            composable(Route.Sales.route) {
                SalesScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun HomeContent(
    onGoToSales: () -> Unit = {}
) {
    Column {
        Text("Pantalla Principal (Home)")

        Button(onClick = onGoToSales) {
            Text("Ir a Ventas")
        }
    }
}

@Composable
fun SalesScreen(
    onBack: () -> Unit
) {
    Column {
        Text("Pantalla Ventas")

        Button(
            onClick = onBack
        ) {
            Text("Volver")
        }
    }
}

@Composable
fun ProductsScreen() {
    Text("Pantalla Productos")
}

@Composable
fun ClientsScreen() {
    Text("Pantalla Clientes")
}

@Composable
fun MoreScreen() {
    Text("Pantalla Más")
}