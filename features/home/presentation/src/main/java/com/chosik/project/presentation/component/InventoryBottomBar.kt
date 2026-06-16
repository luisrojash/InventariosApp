package com.chosik.project.presentation.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.chosik.project.presentation.ui.BottomNavItem
import com.chosik.project.presentation.ui.Route


@Composable
fun InventoryBottomBar(
    navController: NavHostController
) {
    val items = listOf(
        BottomNavItem("Inicio", Icons.Outlined.Home, Route.Home.route),
        BottomNavItem("Productos", Icons.Outlined.GridView, Route.Products.route),
        // Añadimos el botón central "+" que navega a la pantalla de Ventas
        BottomNavItem("Ventas", Icons.Filled.Add, Route.Sales.route),
        BottomNavItem("Clientes", Icons.Outlined.Person, Route.Clients.route),
        BottomNavItem("Más", Icons.Outlined.MoreHoriz, Route.More.route)
    )

    val currentRoute = navController
        .currentBackStackEntryAsState()
        .value
        ?.destination
        ?.route

    NavigationBar(
        containerColor = Color.White
    ) {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(Route.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },
                label = {
                    Text(item.title)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF087D3C),
                    selectedTextColor = Color(0xFF087D3C),
                    indicatorColor = Color(0xFFE4F8EA),
                    unselectedIconColor = Color(0xFF6B7890),
                    unselectedTextColor = Color(0xFF6B7890)
                )
            )
        }
    }
}