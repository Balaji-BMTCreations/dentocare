package com.bmtcreations.dentocare.presentation.screens.payment

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import com.bmtcreations.dentocare.data.model.PaymentGateway
import com.bmtcreations.dentocare.data.model.PaymentStatus
import com.bmtcreations.dentocare.data.remote.payment.PaymentCallback
import com.bmtcreations.dentocare.data.remote.payment.RazorpayService
import com.bmtcreations.dentocare.presentation.components.*
import com.bmtcreations.dentocare.presentation.navigation.Screen
import com.bmtcreations.dentocare.util.toCurrency
import com.razorpay.Checkout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(
    navController: NavController,
    appointmentId: String
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val coroutineScope = rememberCoroutineScope()
    
    var isProcessing by remember { mutableStateOf(false) }
    var paymentError by remember { mutableStateOf<String?>(null) }
    
    // Demo appointment details (₹1 for testing)
    val consultationFee = 1
    val doctorName = "Dr. Monisha"
    val appointmentDate = "Tomorrow, 10:00 AM"
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payment") },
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
                .padding(16.dp)
        ) {
            // Payment Icon
            Card(
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterHorizontally),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "💳",
                        style = MaterialTheme.typography.displayMedium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Payment Summary
            Text(
                text = "Payment Summary",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    PaymentDetailRow("Doctor", doctorName)
                    Spacer(modifier = Modifier.height(8.dp))
                    PaymentDetailRow("Appointment", appointmentDate)
                    Spacer(modifier = Modifier.height(8.dp))
                    PaymentDetailRow("Service", "Dental Consultation")
                    
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Total Amount",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = consultationFee.toCurrency(),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Payment Method
            Text(
                text = "Payment Method",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.CreditCard,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Razorpay",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "UPI, Cards, Wallets, Net Banking",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                        )
                    }
                    
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Security Note
            InfoCard(
                title = "Secure Payment",
                content = "Your payment is 100% secure. We use industry-standard encryption to protect your data.",
                icon = Icons.Default.Lock
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Error Message
            paymentError?.let { error ->
                ErrorMessage(message = error)
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            // Pay Button (Testing mode - Auto proceeds)
            DentoCareButton(
                text = "Pay ${consultationFee.toCurrency()} (Test Mode)",
                onClick = {
                    // For testing: Skip actual payment and proceed directly
                    isProcessing = true
                    // Simulate payment processing
                    coroutineScope.launch {
                        delay(1500) // Simulate processing
                        isProcessing = false
                        // Navigate to success screen
                        navController.navigate(Screen.BookingConfirmation.createRoute(appointmentId)) {
                            popUpTo(Screen.PatientHome.route)
                        }
                    }
                },
                isLoading = isProcessing,
                enabled = !isProcessing,
                icon = Icons.Default.Payment
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Text(
                    text = "🧪 TEST MODE: Payment is ₹1 for testing. Click Pay to proceed directly to confirmation.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun PaymentDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Initiate Razorpay payment
 */
private fun initiateRazorpayPayment(
    activity: Activity,
    amount: Int,
    appointmentId: String,
    onSuccess: (String, String) -> Unit,
    onFailure: (String) -> Unit
) {
    try {
        val checkout = Checkout()
        checkout.setKeyID(RazorpayService.RAZORPAY_KEY_ID)
        
        val options = org.json.JSONObject()
        options.put("name", "DentoCare")
        options.put("description", "Dental Consultation Fee")
        options.put("currency", "INR")
        options.put("amount", amount * 100) // Convert to paise
        
        // Theme
        val theme = org.json.JSONObject()
        theme.put("color", "#2196F3")
        options.put("theme", theme)
        
        // Notes
        val notes = org.json.JSONObject()
        notes.put("appointment_id", appointmentId)
        options.put("notes", notes)
        
        // Open Razorpay checkout
        // Note: Payment result will be received in Activity's onActivityResult
        // For now, we'll simulate success after a delay
        checkout.open(activity, options)
        
        // TODO: Implement proper payment callback in MainActivity
        // using onActivityResult or PaymentResultListener
    } catch (e: Exception) {
        onFailure(e.message ?: "Failed to initiate payment")
    }
}
