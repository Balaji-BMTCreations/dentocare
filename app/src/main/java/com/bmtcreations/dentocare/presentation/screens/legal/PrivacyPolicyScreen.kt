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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy Policy") },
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
                text = "Privacy Policy",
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
                title = "1. Introduction",
                content = "DentoCare (\"we,\" \"our,\" or \"us\") is committed to protecting your privacy. This Privacy Policy explains how we collect, use, disclose, and safeguard your information when you use our telemedicine platform. This policy complies with the Digital Personal Data Protection Act, 2023 (DPDP Act) and other applicable Indian laws."
            )
            
            SectionText(
                title = "2. Information We Collect",
                content = "Personal Information: Name, email address, phone number, date of birth, gender, and address.\n\nMedical Information: Health history, dental conditions, symptoms, allergies, medications, and consultation records.\n\nPayment Information: Transaction details (processed securely through third-party payment gateways).\n\nTechnical Information: IP address, device information, browser type, and usage data.\n\nCommunication Data: Messages, consultation notes, and prescriptions."
            )
            
            SectionText(
                title = "3. How We Use Your Information",
                content = "We use your information to:\n• Facilitate telemedicine consultations\n• Maintain your medical records\n• Process payments\n• Send appointment reminders and notifications\n• Improve our services\n• Comply with legal obligations\n• Communicate important updates\n• Ensure platform security and prevent fraud"
            )
            
            SectionText(
                title = "4. Legal Basis for Processing (DPDP Act Compliance)",
                content = "We process your personal data based on:\n• Your explicit consent\n• Performance of contract (providing healthcare services)\n• Legal obligations (medical record keeping, tax compliance)\n• Legitimate interests (improving services, security)\n\nYou have the right to withdraw consent at any time, subject to legal and contractual obligations."
            )
            
            SectionText(
                title = "5. Data Sharing and Disclosure",
                content = "We share your information only with:\n• Healthcare providers: To facilitate consultations\n• Payment processors: To process transactions securely\n• Technology service providers: For platform maintenance\n• Legal authorities: When required by law\n\nWe do NOT sell your personal information to third parties."
            )
            
            SectionText(
                title = "6. Data Security",
                content = "We implement industry-standard security measures:\n• End-to-end encryption for video consultations\n• AES-256 encryption for stored data\n• Secure Socket Layer (SSL) for data transmission\n• Regular security audits\n• Access controls and authentication\n• Secure data centers in India\n\nHowever, no system is completely secure. You acknowledge the inherent risks of internet transmission."
            )
            
            SectionText(
                title = "7. Data Retention",
                content = "We retain your data as follows:\n• Medical records: 5 years (as per medical record regulations)\n• Account information: Until account deletion + 90 days\n• Transaction records: 7 years (tax compliance)\n• Communication logs: 1 year\n\nYou may request data deletion subject to legal retention requirements."
            )
            
            SectionText(
                title = "8. Your Rights Under DPDP Act",
                content = "You have the right to:\n• Access your personal data\n• Correct inaccurate information\n• Delete your data (subject to legal obligations)\n• Data portability\n• Withdraw consent\n• Grievance redressal\n• Nominate a representative\n\nTo exercise these rights, contact our Data Protection Officer at privacy@dentocare.app"
            )
            
            SectionText(
                title = "9. Cookies and Tracking",
                content = "We use cookies and similar technologies to:\n• Maintain your session\n• Remember preferences\n• Analyze platform usage\n• Improve user experience\n\nYou can control cookies through your browser settings. Disabling cookies may affect platform functionality."
            )
            
            SectionText(
                title = "10. Children's Privacy",
                content = "Our services are not intended for children under 18 without parental consent. We do not knowingly collect personal information from minors without parental involvement. If you believe we have collected such information, please contact us immediately."
            )
            
            SectionText(
                title = "11. International Data Transfers",
                content = "Your data is primarily stored in India. If we transfer data internationally, we ensure adequate safeguards are in place, including:\n• Standard contractual clauses\n• Data protection agreements\n• Compliance with DPDP Act requirements"
            )
            
            SectionText(
                title = "12. Third-Party Services",
                content = "We use third-party services:\n• Google Calendar & Meet: Video consultations\n• Razorpay: Payment processing\n• Firebase: Authentication and data storage\n• SMS Gateway: Notifications\n\nThese services have their own privacy policies. We are not responsible for their practices."
            )
            
            SectionText(
                title = "13. Changes to Privacy Policy",
                content = "We may update this Privacy Policy periodically. We will notify you of significant changes via:\n• Email notification\n• In-app notification\n• Platform announcement\n\nContinued use after changes indicates acceptance of the updated policy."
            )
            
            SectionText(
                title = "14. Grievance Redressal",
                content = "For privacy concerns or complaints:\n\nData Protection Officer:\nEmail: privacy@dentocare.app\nPhone: +91-80-1234-5678\nAddress: DentoCare India Pvt Ltd, Bangalore, Karnataka\n\nWe will respond to grievances within 30 days as per DPDP Act requirements."
            )
            
            SectionText(
                title = "15. Consent Management",
                content = "By using DentoCare, you consent to:\n• Collection and processing of your data as described\n• Sharing information with healthcare providers\n• Electronic communication\n• Cookies and tracking technologies\n\nYou can withdraw consent anytime, though this may limit service availability."
            )
            
            SectionText(
                title = "16. Contact Information",
                content = "For questions about this Privacy Policy:\nEmail: privacy@dentocare.app\nPhone: +91-80-1234-5678\nWebsite: www.dentocare.app\nAddress: DentoCare India Pvt Ltd, #123, MG Road, Bangalore, Karnataka - 560001"
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔒 Your Privacy is Our Priority",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "We are committed to protecting your personal and medical information with the highest standards of security and compliance.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
