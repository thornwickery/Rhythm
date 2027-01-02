package com.onlyh.rhythm.navigation

import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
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
    navController: NavHostController = rememberNavController(),
) {
    val spatialSpec = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
    val effectsSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()

    NavHost(
        navController = navController,
        startDestination = RhythmDestinations.HOME,
        modifier = modifier,
        enterTransition = {
            slideIntoContainer(
                towards = SlideDirection.Start,
                animationSpec = spatialSpec,
            ) { fullWidth -> fullWidth / 4 } + fadeIn(animationSpec = effectsSpec)
        },
        exitTransition = {
            slideOutOfContainer(
                towards = SlideDirection.Start,
                animationSpec = spatialSpec,
                targetOffset = { fullWidth -> fullWidth / 8 },
            ) + fadeOut(animationSpec = effectsSpec)
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = SlideDirection.End,
                animationSpec = spatialSpec,
                initialOffset = { fullWidth -> fullWidth / 8 },
            ) + fadeIn(animationSpec = effectsSpec)
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = SlideDirection.End,
                animationSpec = spatialSpec,
                targetOffset = { fullWidth -> fullWidth / 4 },
            ) + fadeOut(animationSpec = effectsSpec)
        },
    ) {
        composable(RhythmDestinations.HOME) {
            HomeRoute(
                onContinue = { itemId ->
                    navController.navigate(RhythmDestinations.details(itemId))
                },
            )
        }
        composable(
            route = RhythmDestinations.DETAILS_ROUTE,
            arguments = listOf(
                navArgument(RhythmDestinations.ITEM_ID) {
                    type = NavType.StringType
                }
            ),
        ) { backStackEntry ->
            DetailsRoute(
                selectedItem = backStackEntry.arguments
                    ?.getString(RhythmDestinations.ITEM_ID)
                    .orEmpty(),
                onBack = navController::popBackStack,
            )
        }
    }
}
