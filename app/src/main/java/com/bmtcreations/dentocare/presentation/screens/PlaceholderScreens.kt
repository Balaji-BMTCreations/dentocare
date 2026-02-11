package com.bmtcreations.dentocare.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

/**
 * Placeholder screens for features to be implemented
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceholderScreen(
    navController: NavController,
    title: String,
    description: String = "This feature is coming soon"
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.size(120.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🦷",
                            style = MaterialTheme.typography.displayLarge
                        )
                        Text(
                            text = "🚧",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun DoctorListScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Find Doctors",
        description = "Browse and select from verified dental professionals"
    )
}

@Composable
fun DoctorOnboardingScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Doctor Onboarding",
        description = "Complete your profile and upload verification documents"
    )
}

@Composable
fun DoctorScheduleScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Manage Schedule",
        description = "Set your availability and manage time slots"
    )
}

@Composable
fun DoctorAppointmentsScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Appointments",
        description = "View and manage your appointment bookings"
    )
}

@Composable
fun PatientAppointmentsScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "My Appointments",
        description = "View your past and upcoming consultations"
    )
}

@Composable
fun ProfileScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Profile",
        description = "Manage your account and settings"
    )
}

@Composable
fun TermsOfServiceScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Terms of Service",
        description = "Read our terms and conditions"
    )
}

@Composable
fun PrivacyPolicyScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Privacy Policy",
        description = "Learn how we protect your data"
    )
}
