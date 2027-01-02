package com.onlyh.rhythm.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.onlyh.rhythm.feature.details.DetailsRoute
import com.onlyh.rhythm.feature.home.HomeRoute

@Composable
fun RhythmNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = RhythmDestinations.HOME,
        modifier = modifier
    ) {
        composable(RhythmDestinations.HOME) {
            HomeRoute(
                onContinue = { itemId ->
                    navController.navigate(RhythmDestinations.details(itemId))
                }
            )
        }
        composable(
            route = RhythmDestinations.DETAILS_ROUTE,
            arguments = listOf(
                navArgument(RhythmDestinations.ITEM_ID) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            DetailsRoute(
                selectedItem = backStackEntry.arguments
                    ?.getString(RhythmDestinations.ITEM_ID)
                    .orEmpty(),
                onBack = navController::popBackStack
            )
        }
    }
}
