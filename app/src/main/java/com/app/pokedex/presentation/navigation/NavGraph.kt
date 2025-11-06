package com.app.pokedex.presentation.navigation

import androidx.compose.ui.Modifier

sealed class Screen(
    val route: String,
) {
    object Home : Screen("home")

    object Detail : Screen("pokemon/\{pokemonId\}") {
        fun createRoute(pokemonId: String) = "pokemon/$pokemonId"
    }
}

@Composable
fun PokemonNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier,
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                onPokemonClick = { pokemonId ->
                    navController.navigate(Screen.Detail.createRoute(pokemonId))
                },
            )
        }

        composable(
            route = Screen.Detail.route
                    arguments = listOf(navArgument("pokemonId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId") ?: "1"
            PokemonDetailScreen(
                pokemonId = pokemonId
                        onBackClick = { navController.popBackStack() },
            )
        }
    }
}

