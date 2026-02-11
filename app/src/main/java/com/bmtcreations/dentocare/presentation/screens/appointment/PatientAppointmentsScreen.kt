package com.bmtcreations.dentocare.presentation.screens.appointment

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.bmtcreations.dentocare.data.model.AppointmentStatus
import com.bmtcreations.dentocare.presentation.navigation.Screen
import com.bmtcreations.dentocare.presentation.viewmodel.AppointmentViewModel
import com.bmtcreations.dentocare.presentation.viewmodel.AppointmentWithDetails
import com.bmtcreations.dentocare.util.toCurrency
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientAppointmentsScreen(
    navController: NavController,
    viewModel: AppointmentViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Upcoming", "Past")
    
    val upcomingAppointments = viewModel.getUpcomingAppointments()
    val pastAppointments = viewModel.getPastAppointments()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Appointments") },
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
        ) {
            // Tab Row
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { 
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(title)
                                if (index == 0 && upcomingAppointments.isNotEmpty()) {
                                    Badge { Text("${upcomingAppointments.size}") }
                                }
                            }
                        }
                    )
                }
            }
            
            // Content
            when (selectedTab) {
                0 -> {
                    if (upcomingAppointments.isEmpty()) {
                        EmptyAppointmentsView(
                            title = "No Upcoming Appointments",
                            message = "Book a consultation with our verified dental experts",
                            icon = "📅",
                            onBookClick = {
                                navController.navigate(Screen.DoctorList.route)
                            }
                        )
                    } else {
                        AppointmentsList(
                            appointments = upcomingAppointments,
                            navController = navController,
                            viewModel = viewModel,
                            isUpcoming = true
                        )
                    }
                }
                1 -> {
                    if (pastAppointments.isEmpty()) {
                        EmptyAppointmentsView(
                            title = "No Past Appointments",
                            message = "Your consultation history will appear here",
                            icon = "🕐",
                            onBookClick = null
                        )
                    } else {
                        AppointmentsList(
                            appointments = pastAppointments,
                            navController = navController,
                            viewModel = viewModel,
                            isUpcoming = false
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppointmentsList(
    appointments: List<AppointmentWithDetails>,
    navController: NavController,
    viewModel: AppointmentViewModel,
    isUpcoming: Boolean
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(appointments) { item ->
            AppointmentCard(
                appointmentWithDetails = item,
                navController = navController,
                viewModel = viewModel,
                isUpcoming = isUpcoming
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppointmentCard(
    appointmentWithDetails: AppointmentWithDetails,
    navController: NavController,
    viewModel: AppointmentViewModel,
    isUpcoming: Boolean
) {
    val appointment = appointmentWithDetails.appointment
    val dateFormat = SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault())
    val formattedDate = dateFormat.format(appointment.scheduledDate.toDate())
    
    var showCancelDialog by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (appointment.status) {
                AppointmentStatus.SCHEDULED -> MaterialTheme.colorScheme.primaryContainer
                AppointmentStatus.COMPLETED -> MaterialTheme.colorScheme.secondaryContainer
                AppointmentStatus.CANCELLED -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "👨‍⚕️",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }
                    }
                    
                    Column {
                        Text(
                            text = appointmentWithDetails.doctorName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = appointmentWithDetails.doctorSpecialization,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    }
                }
                
                // Status Badge
                StatusBadge(status = appointment.status)
            }
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
            
            // Details
            DetailRow(Icons.Default.CalendarMonth, "Date", formattedDate)
            Spacer(modifier = Modifier.height(8.dp))
            DetailRow(Icons.Default.Schedule, "Time", appointment.timeSlot)
            Spacer(modifier = Modifier.height(8.dp))
            DetailRow(Icons.Default.VideoCall, "Mode", "Video Consultation")
            Spacer(modifier = Modifier.height(8.dp))
            DetailRow(Icons.Default.Payment, "Fee", appointment.consultationFee.toCurrency())
            
            // Actions
            if (isUpcoming && appointment.status == AppointmentStatus.SCHEDULED) {
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { showCancelDialog = true },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Icon(Icons.Default.Cancel, null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Cancel")
                    }
                    
                    Button(
                        onClick = {
                            navController.navigate(Screen.VideoConsultation.createRoute(appointment.id))
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.VideoCall, null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Join Now")
                    }
                }
            }
        }
    }
    
    // Cancel Confirmation Dialog
    if (showCancelDialog) {
        AlertDialog(
            onDismissRequest = { showCancelDialog = false },
            icon = { Icon(Icons.Default.Cancel, null) },
            title = { Text("Cancel Appointment?") },
            text = { Text("Are you sure you want to cancel this appointment? This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.cancelAppointment(appointment.id)
                        showCancelDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Yes, Cancel")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCancelDialog = false }) {
                    Text("No, Keep It")
                }
            }
        )
    }
}

@Composable
private fun StatusBadge(status: AppointmentStatus) {
    val (text, color) = when (status) {
        AppointmentStatus.SCHEDULED -> "Scheduled" to MaterialTheme.colorScheme.primary
        AppointmentStatus.COMPLETED -> "Completed" to MaterialTheme.colorScheme.secondary
        AppointmentStatus.CANCELLED -> "Cancelled" to MaterialTheme.colorScheme.error
        else -> "Unknown" to MaterialTheme.colorScheme.outline
    }
    
    Surface(
        shape = MaterialTheme.shapes.small,
        color = color.copy(alpha = 0.2f)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = color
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
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
        )
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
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
private fun EmptyAppointmentsView(
    title: String,
    message: String,
    icon: String,
    onBookClick: (() -> Unit)?
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = icon,
            style = MaterialTheme.typography.displayLarge
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        if (onBookClick != null) {
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = onBookClick) {
                Icon(Icons.Default.Add, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Book Appointment")
            }
        }
    }
}
