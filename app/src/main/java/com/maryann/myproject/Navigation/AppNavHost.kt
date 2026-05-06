package com.maryann.myproject.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.maryann.myproject.ui.theme.screens.homescreen.HomeScreen
import com.maryann.myproject.ui.theme.screens.lessonscreen.LessonScreen
import com.maryann.myproject.ui.theme.screens.loginscreen.LoginScreen
import com.maryann.myproject.ui.theme.screens.profilescreen.ProfileScreen
import com.maryann.myproject.ui.theme.screens.quizscreen.QuizScreen
import com.maryann.myproject.ui.theme.screens.signupscreen.SignupScreen
import com.maryann.myproject.ui.theme.screens.splashscreen.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(onNavigateToNext = {
                navController.navigate(ROUTE_LOGIN) {
                    popUpTo(ROUTE_SPLASH) { inclusive = true }
                }
            })
        }

        composable(ROUTE_LOGIN) {
            LoginScreen(
                onNavigateToSignup = { navController.navigate(ROUTE_SIGNUP) },
                onLoginSuccess = {
                    navController.navigate(ROUTE_HOME) {
                        popUpTo(ROUTE_LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(ROUTE_SIGNUP) {
            SignupScreen(
                onNavigateToLogin = { navController.navigate(ROUTE_LOGIN) }
            )
        }

        composable(ROUTE_HOME) {
            HomeScreen(
                onNavigateToLessons = { navController.navigate(ROUTE_LESSONS) },
                onNavigateToQuiz = { navController.navigate(ROUTE_QUIZ) },
                onNavigateToProfile = { navController.navigate(ROUTE_PROFILE) }
            )
        }

        composable(ROUTE_LESSONS) {
            LessonScreen(
                onBackClick = { navController.popBackStack() },
                onLessonSelect = { /* TODO */ }
            )
        }

        composable(ROUTE_QUIZ) {
            QuizScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(ROUTE_PROFILE) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(ROUTE_LOGIN) {
                        popUpTo(ROUTE_HOME) { inclusive = true }
                    }
                }
            )
        }
        
        composable(ROUTE_PROGRESS) {
            // Placeholder for ProgressScreen if not implemented
        }
    }
}
