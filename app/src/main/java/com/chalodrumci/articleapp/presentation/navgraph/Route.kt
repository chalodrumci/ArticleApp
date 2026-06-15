package com.chalodrumci.articleapp.presentation.navgraph

sealed class Route(
    val route: String
) {
    object OnboardingScreen: Route(route = "onBoardingScreen")
    object HomeScreen: Route(route = "homeScreen")
    object SearchScreen: Route(route = "searchScreen")
    object BookmarkScreen: Route(route = "bookMarkScreen")
    object DetailsScreen: Route(route = "detailsScreen")
    object AppStartNavigation: Route(route = "appStartNavigation")
    object NewsNavigator: Route(route = "newsNavigator")

    object NewsNavigatorScreen: Route(route = "newsNavigatorScreen")

}