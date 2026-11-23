package uk.ac.tees.mad.simpleapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(authManager: AppAuthManager) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = if (authManager.isLoggedIn()) "home" else "login"
    ) {
        composable("login") {
            LoginScreen(
                authManager = authManager,
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                authManager = authManager,
                onContactSupport = { navController.navigate("contact") },
                onSearchByName = { navController.navigate("search_name") },
                onSearchBySymptoms = { navController.navigate("search_symptoms") },
                onLogout = {
                    authManager.logout()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable("search_name") {
            SearchByNameScreen(
                onSearch = { medicineName ->
                    val medicine = MedicineRepository.searchByName(medicineName)
                    if (medicine != null) {
                        navController.navigate("details/${medicine.name}")
                    } else {
                        navController.navigate("details/Medicine")
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("search_symptoms") {
            SearchBySymptomsScreen(
                onSearch = { symptom ->
                    val medicine = MedicineRepository.searchBySymptoms(symptom)
                    if (medicine != null) {
                        navController.navigate("details/${medicine.name}")
                    } else {
                        navController.navigate("details/Medicine")
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("details/{medicineName}") { backStackEntry ->
            val medicineName = backStackEntry.arguments?.getString("medicineName") ?: "Medicine"
            val medicine = MedicineRepository.searchByName(medicineName)
                ?: MedicineRepository.searchBySymptoms(medicineName)
                ?: MedicineInfo(
                    name = medicineName,
                    type = "General medicine",
                    description = "Please confirm with a pharmacist or clinician before use.",
                    whenToUse = "Use according to your symptoms and healthcare advice.",
                    howToUse = "Follow the package instructions carefully and do not exceed the dose limit.",
                    caution = "Only use when appropriate and if it matches your condition.",
                    color = Color(0xFF7EC8FF)
                )

            DetailsScreen(
                medicine = medicine,
                onContactSupport = { navController.navigate("contact") },
                onBack = { navController.popBackStack() }
            )
        }

        composable("contact") {
            ContactSupportScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
