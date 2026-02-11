package com.bmtcreations.dentocare.presentation.screens.legal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bmtcreations.dentocare.presentation.components.*
import com.bmtcreations.dentocare.presentation.navigation.Screen
import com.bmtcreations.dentocare.util.Constants

/**
 * Legal consent screen - CRITICAL for compliance
 * Must be shown before appointment booking
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LegalConsentScreen(
    navController: NavController,
    appointmentId: String
) {
    var termsAccepted by remember { mutableStateOf(false) }
    var privacyAccepted by remember { mutableStateOf(false) }
    var telemedicineAccepted by remember { mutableStateOf(false) }
    
    val allConsentsAccepted = termsAccepted && privacyAccepted && telemedicineAccepted
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Legal Consent") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Title
            Text(
                text = "Please Review and Accept",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Before proceeding with your consultation, please read and accept the following terms and disclaimers.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Emergency Disclaimer
            DisclaimerCard(
                title = "⚠️ Emergency Clause",
                content = Constants.EMERGENCY_DISCLAIMER,
                icon = Icons.Default.Warning
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Telemedicine Limitations
            InfoCard(
                title = "Telemedicine Limitations",
                content = Constants.TELEMEDICINE_DISCLAIMER,
                icon = Icons.Default.Info
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Pricing Information
            PricingCard(consultationFee = Constants.DEFAULT_CONSULTATION_FEE)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Dental Safety Icon
            Card(
                modifier = Modifier.size(100.dp),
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
                            text = "🦷",
                            style = MaterialTheme.typography.displayMedium
                        )
                        Text(
                            text = "✅",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Consent Section
            SectionHeader(title = "Your Consent")
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Terms of Service Consent
            ConsentCheckboxWithLink(
                text = "I have read and agree to the ",
                linkText = "Terms of Service",
                checked = termsAccepted,
                onCheckedChange = { termsAccepted = it },
                onLinkClick = {
                    navController.navigate(Screen.TermsOfService.route)
                }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Privacy Policy Consent
            ConsentCheckboxWithLink(
                text = "I have read and agree to the ",
                linkText = "Privacy Policy",
                checked = privacyAccepted,
                onCheckedChange = { privacyAccepted = it },
                onLinkClick = {
                    navController.navigate(Screen.PrivacyPolicy.route)
                }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Telemedicine Consent
            LabeledCheckbox(
                text = "I understand and consent to receiving dental consultation via telemedicine",
                checked = telemedicineAccepted,
                onCheckedChange = { telemedicineAccepted = it }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Important Note
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                )
            ) {
                Text(
                    text = "By checking the above boxes and proceeding, you acknowledge that you have read, understood, and agree to all the terms and conditions. Your consent will be recorded for legal compliance.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(12.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Proceed Button
            DentoCareButton(
                text = "I Accept - Proceed to Payment",
                onClick = {
                    // TODO: Log consent to Firestore
                    navController.navigate(Screen.Payment.createRoute(appointmentId))
                },
                enabled = allConsentsAccepted,
                icon = Icons.Default.CheckCircle
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Decline Button
            DentoCareOutlinedButton(
                text = "Decline",
                onClick = {
                    // Navigate back
                    navController.navigateUp()
                },
                icon = Icons.Default.Close
            )
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

/**
 * Pricing information card
 */
@Composable
private fun PricingCard(consultationFee: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Consultation Fee",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "One-time payment",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                )
            }
            Text(
                text = "₹$consultationFee",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/**
 * Checkbox with clickable link
 */
@Composable
private fun ConsentCheckboxWithLink(
    text: String,
    linkText: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onLinkClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = MaterialTheme.colorScheme.primary
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                TextButton(
                    onClick = onLinkClick,
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    Text(
                        text = linkText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
