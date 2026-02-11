package com.bmtcreations.dentocare.presentation.screens.legal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsOfServiceScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Terms of Service") },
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
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "DentoCare Terms of Service",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Last Updated: October 16, 2025",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SectionText(
                title = "1. Acceptance of Terms",
                content = "By accessing and using DentoCare's telemedicine platform, you acknowledge that you have read, understood, and agree to be bound by these Terms of Service and our Privacy Policy. If you do not agree to these terms, please do not use our services."
            )
            
            SectionText(
                title = "2. Service Description",
                content = "DentoCare provides a telemedicine platform that connects patients with verified dental professionals for virtual consultations. Our services are designed for non-emergency dental consultations only and complement, but do not replace, traditional in-person dental care."
            )
            
            SectionText(
                title = "3. User Eligibility",
                content = "You must be at least 18 years old to use our services. If you are under 18, you may use the services only with the involvement of a parent or guardian. By using our services, you represent and warrant that you have the legal capacity to enter into these Terms."
            )
            
            SectionText(
                title = "4. Registration and Account",
                content = "To use our services, you must create an account with accurate and complete information. You are responsible for maintaining the confidentiality of your account credentials and for all activities that occur under your account. You must notify us immediately of any unauthorized use of your account."
            )
            
            SectionText(
                title = "5. Doctor Verification",
                content = "All doctors on our platform are verified and registered with their respective State Dental Councils. We verify credentials including BDS/MDS degrees, registration numbers, and valid government-issued identification. However, users should exercise their own judgment when selecting healthcare providers."
            )
            
            SectionText(
                title = "6. Telemedicine Limitations",
                content = "Telemedicine has inherent limitations. Virtual consultations may not be suitable for all dental conditions. The consulting dentist reserves the right to recommend an in-person visit for proper diagnosis and treatment. In case of dental emergencies, immediately contact local emergency services or visit the nearest dental clinic."
            )
            
            SectionText(
                title = "7. Consultation Fees",
                content = "The consultation fee of ₹249 is a one-time charge per consultation. All fees are clearly displayed before booking. Payment must be completed before the scheduled consultation. Fees are non-refundable except as required by applicable law or in cases where the doctor cancels the appointment."
            )
            
            SectionText(
                title = "8. Prescriptions",
                content = "Doctors on our platform may only prescribe medications as permitted under the Telemedicine Practice Guidelines, 2020. This includes over-the-counter medications and non-controlled substances. Prescriptions for controlled substances require an in-person consultation as mandated by law."
            )
            
            SectionText(
                title = "9. Medical Records and Privacy",
                content = "We maintain electronic medical records in compliance with the Digital Personal Data Protection Act, 2023. All consultations are confidential and protected under applicable privacy laws. We do not share your personal health information without your explicit consent, except as required by law."
            )
            
            SectionText(
                title = "10. User Responsibilities",
                content = "You agree to provide accurate medical history and information. You understand that the quality of consultation depends on the accuracy of information provided. You will not misuse the platform for obtaining medications unlawfully or for any illegal purposes."
            )
            
            SectionText(
                title = "11. Prohibited Uses",
                content = "You may not use our services for: obtaining controlled substances without proper authorization, sharing account credentials, harassing or threatening healthcare providers, submitting false information, attempting to breach our security systems, or any illegal activities."
            )
            
            SectionText(
                title = "12. Intellectual Property",
                content = "All content on the DentoCare platform, including text, graphics, logos, and software, is the property of DentoCare and protected by intellectual property laws. You may not reproduce, distribute, or create derivative works without our written permission."
            )
            
            SectionText(
                title = "13. Limitation of Liability",
                content = "DentoCare is a platform service provider. We are not liable for the medical advice, diagnosis, or treatment provided by healthcare providers. Our liability is limited to the amount paid for the consultation. We are not responsible for technical failures, internet connectivity issues, or force majeure events."
            )
            
            SectionText(
                title = "14. Indemnification",
                content = "You agree to indemnify and hold DentoCare harmless from any claims, losses, or damages arising from your use of the services, violation of these terms, or violation of any rights of another party."
            )
            
            SectionText(
                title = "15. Termination",
                content = "We reserve the right to suspend or terminate your account at any time for violation of these terms. You may terminate your account by contacting our support team. Termination does not affect any obligations incurred before termination."
            )
            
            SectionText(
                title = "16. Governing Law",
                content = "These Terms are governed by the laws of India. Any disputes shall be subject to the exclusive jurisdiction of the courts in Bangalore, Karnataka, India."
            )
            
            SectionText(
                title = "17. Changes to Terms",
                content = "We may modify these Terms at any time. We will notify you of significant changes via email or platform notification. Continued use of the service after changes constitutes acceptance of modified terms."
            )
            
            SectionText(
                title = "18. Contact Information",
                content = "For questions about these Terms of Service, please contact us at:\nEmail: legal@dentocare.app\nPhone: +91-80-1234-5678\nAddress: DentoCare India Pvt Ltd, Bangalore, Karnataka"
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = "By using DentoCare, you acknowledge that you have read and understood these Terms of Service and agree to be bound by them.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun SectionText(title: String, content: String) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
        )
    }
}
