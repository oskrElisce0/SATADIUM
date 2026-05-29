package edu.itvo.roompersistence.presentation.navigation

sealed class StadiumRoutes(val route: String) {
    object StadiumList : StadiumRoutes("stadium_list")
    object AddStadium : StadiumRoutes("add_stadium")
}
