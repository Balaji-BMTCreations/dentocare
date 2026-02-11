package com.bmtcreations.dentocare.presentation.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bmtcreations.dentocare.presentation.components.*
import com.bmtcreations.dentocare.presentation.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientHomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("DentoCare") },
                actions = {
                    IconButton(onClick = { /* TODO: Notifications */ }) {
                        Icon(Icons.Default.Notifications, "Notifications")
                    }
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Default.AccountCircle, "Profile")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.DoctorList.route) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, "Book Appointment")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Welcome Section with Dental Icon
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "🦷",
                    style = MaterialTheme.typography.displaySmall
                )
                Column {
                    Text(
                        text = "Welcome Back!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Your dental health companion",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Quick Actions
            SectionHeader(title = "Quick Actions")
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = "Find Doctors",
                    icon = Icons.Default.Search,
                    onClick = { navController.navigate(Screen.DoctorList.route) },
                    modifier = Modifier.weight(1f)
                )
                
                QuickActionCard(
                    title = "My Appointments",
                    icon = Icons.Default.CalendarMonth,
                    onClick = { navController.navigate(Screen.PatientAppointments.route) },
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Upcoming Appointments
            SectionHeader(title = "Upcoming Appointments")
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoCard(
                title = "No Upcoming Appointments",
                content = "You don't have any scheduled appointments. Book a consultation with a verified dentist.",
                icon = Icons.Default.EventBusy
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Health Tips
            SectionHeader(title = "Dental Health Tips")
            
            Spacer(modifier = Modifier.height(12.dp))
            
            DentalTipCard(
                emoji = "🪥",
                tip = "Brush twice daily for 2 minutes each time using fluoride toothpaste"
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            DentalTipCard(
                emoji = "🧵",
                tip = "Floss daily to remove plaque between teeth"
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            DentalTipCard(
                emoji = "🦷",
                tip = "Visit your dentist every 6 months for regular checkups"
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            DentalTipCard(
                emoji = "😁",
                tip = "Smile! A healthy smile boosts your confidence"
            )
            
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun QuickActionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun DentalTipCard(emoji: String, tip: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Dental-themed emoji
            Text(
                text = emoji,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(end = 8.dp)
            )
            
            Text(
                text = tip,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
