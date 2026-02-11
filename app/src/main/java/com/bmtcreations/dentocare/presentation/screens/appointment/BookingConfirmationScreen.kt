package com.bmtcreations.dentocare.presentation.screens.appointment

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bmtcreations.dentocare.presentation.components.DentoCareButton
import com.bmtcreations.dentocare.presentation.components.DentoCareOutlinedButton
import com.bmtcreations.dentocare.presentation.navigation.Screen
import com.bmtcreations.dentocare.presentation.viewmodel.AppointmentViewModel
import java.util.*

@Composable
fun BookingConfirmationScreen(
    navController: NavController,
    appointmentId: String,
    viewModel: AppointmentViewModel
) {
    // Save appointment when screen loads
    LaunchedEffect(appointmentId) {
        // Get saved appointment data from navigation arguments or use demo data
        // For now using demo data - in production, fetch from previous screen
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, 1) // Tomorrow
        calendar.set(Calendar.HOUR_OF_DAY, 10)
        calendar.set(Calendar.MINUTE, 0)
        
        viewModel.addAppointment(
            doctorId = "doc1", // Dr. Monisha
            doctorName = "Dr. Monisha",
            patientName = "Demo Patient",
            date = calendar.time,
            timeSlot = "10:00 AM",
            consultationFee = 1
        )
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Success Icon
        Card(
            modifier = Modifier.size(120.dp),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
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
                        text = "✅",
                        style = MaterialTheme.typography.displayLarge
                    )
                    Text(
                        text = "🦷",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Booking Confirmed!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Your appointment has been successfully booked",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Appointment Details Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                DetailRow(icon = Icons.Default.Person, label = "Doctor", value = "Dr. Monisha")
                Spacer(modifier = Modifier.height(12.dp))
                DetailRow(icon = Icons.Default.CalendarMonth, label = "Date", value = "Tomorrow")
                Spacer(modifier = Modifier.height(12.dp))
                DetailRow(icon = Icons.Default.Schedule, label = "Time", value = "10:00 AM")
                Spacer(modifier = Modifier.height(12.dp))
                DetailRow(icon = Icons.Default.VideoCall, label = "Mode", value = "Video Consultation")
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Info Cards
        InfoChip(
            icon = Icons.Default.Email,
            text = "Confirmation email sent"
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        InfoChip(
            icon = Icons.Default.Sms,
            text = "SMS reminder will be sent 1 hour before"
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        InfoChip(
            icon = Icons.Default.CalendarMonth,
            text = "Added to your Google Calendar"
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Action Buttons
        DentoCareButton(
            text = "View Appointment Details",
            onClick = {
                navController.navigate(Screen.PatientAppointments.route) {
                    popUpTo(Screen.PatientHome.route)
                }
            },
            icon = Icons.Default.Visibility
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        DentoCareOutlinedButton(
            text = "Back to Home",
            onClick = {
                navController.navigate(Screen.PatientHome.route) {
                    popUpTo(Screen.PatientHome.route) { inclusive = true }
                }
            },
            icon = Icons.Default.Home
        )
    }
}

@Composable
private fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(80.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun InfoChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
