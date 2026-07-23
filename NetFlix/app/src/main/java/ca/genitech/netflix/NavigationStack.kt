package ca.genitech.netflix

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ca.genitech.netflix.screen.AcceuilNetflix
import ca.genitech.netflix.screen.ConnexionNetflix
import ca.genitech.netflix.screen.DetailFilm
import ca.genitech.netflix.screen.InscriptionNetflix

@Composable
fun NavigationStack() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "connexion") {


        composable("connexion") {
            ConnexionNetflix(navController)
        }

        composable("acceuil") {
            AcceuilNetflix(navController)
        }

        composable("inscription") {
            InscriptionNetflix(navController)
        }

        composable(
            route = "detail/{filmId}",
            arguments = listOf(navArgument("filmId") { type = NavType.IntType })
        ) { backStackEntry ->
            val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0
            DetailFilm(navController, filmId)
        }

    }

}
