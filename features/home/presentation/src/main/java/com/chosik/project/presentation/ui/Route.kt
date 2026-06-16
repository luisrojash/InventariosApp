package com.chosik.project.presentation.ui

sealed class Route(val route: String) {
    data object Home : Route("home")
    data object Products : Route("products")
    data object Clients : Route("clients")
    data object More : Route("more")
    data object Sales : Route("sales")
}