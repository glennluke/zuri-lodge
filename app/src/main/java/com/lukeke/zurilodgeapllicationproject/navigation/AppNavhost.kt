package com.lukeke.zurilodgeapllicationproject.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lukeke.zurilodgeapllicationproject.ui.Screens.About
import com.lukeke.zurilodgeapllicationproject.ui.Screens.BookingScreen
import com.lukeke.zurilodgeapllicationproject.ui.Screens.HomeScreen
import com.lukeke.zurilodgeapllicationproject.ui.Screens.SafariExperienceScreen
import com.lukeke.zurilodgeapllicationproject.ui.Screens.ViewRoomsScreen


@Composable
fun AppNavHost (
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = HOME_URL,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {

        composable(BOOK_URL) {
         BookingScreen(navController)
        }
        composable(HOME_URL) {
            HomeScreen(navController)
        }
        composable(ROOMS_URL)  {
            ViewRoomsScreen(navController)
        }
        composable(SAFARI_URL) {
            SafariExperienceScreen (navController)
        }
        composable(ABOUT_URL) {
            About(navController)
        }

    }
}