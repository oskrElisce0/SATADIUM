package edu.itvo.roompersistence.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import edu.itvo.roompersistence.presentation.player.screen.AddPlayerScreen
import edu.itvo.roompersistence.presentation.player.screen.PlayerListScreen
import edu.itvo.roompersistence.presentation.stadium.screen.StadiumListScreen
import edu.itvo.roompersistence.presentation.navigation.StadiumRoutes
import edu.itvo.roompersistence.presentation.stadium.screen.AddStadiumScreen
import edu.itvo.roompersistence.presentation.navigation.MenuScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph() {

    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination = StadiumRoutes.StadiumList.route
    ) {

        /*
        =========================================
        PLAYER LIST
        =========================================
         */

        composable(
            route = PlayerRoutes.PlayerList.route
        ) {

            PlayerListScreen(

                onNavigateToAddPlayer = {

                    navController.navigate(
                        PlayerRoutes.AddPlayer.route
                    )
                },

                onNavigateToEditPlayer = { playerId ->

                    navController.navigate(

                        PlayerRoutes.EditPlayer.createRoute(
                            playerId
                        )
                    )
                },

                onNavigateToStadiums = {
                    navController.navigate(StadiumRoutes.StadiumList.route)
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        /*
        =========================================
        ADD PLAYER
        =========================================
         */

        composable(
            route = PlayerRoutes.AddPlayer.route
        ) {

            AddPlayerScreen(

                playerId = null,

                onNavigateBack = {

                    navController.popBackStack()
                }
            )
        }

        /*
        =========================================
        STADIUM LIST
        =========================================
         */

        composable(
            route = StadiumRoutes.StadiumList.route
        ) {
            StadiumListScreen(
                onAddStadium = {
                    navController.navigate(StadiumRoutes.AddStadium.route)
                }
            )
        }

        /*
        =========================================
        ADD STADIUM
        =========================================
         */

        composable(
            route = StadiumRoutes.AddStadium.route
        ) {
            AddStadiumScreen(
                onPopBackStack = {
                    navController.popBackStack()
                }
            )
        }

        /*
        =========================================
        EDIT PLAYER
        =========================================
         */

        composable(

            route = PlayerRoutes.EditPlayer.route,

            arguments = listOf(

                navArgument("playerId") {

                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val playerId =
                backStackEntry.arguments
                    ?.getLong("playerId")

            AddPlayerScreen(

                playerId = playerId,

                onNavigateBack = {

                    navController.popBackStack()
                }
            )
        }
    }
}