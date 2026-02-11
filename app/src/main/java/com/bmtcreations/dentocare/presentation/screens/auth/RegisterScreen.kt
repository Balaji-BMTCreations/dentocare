package com.bmtcreations.dentocare.presentation.screens.auth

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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.bmtcreations.dentocare.data.model.UserType
import com.bmtcreations.dentocare.presentation.components.*
import com.bmtcreations.dentocare.presentation.navigation.Screen
import com.bmtcreations.dentocare.presentation.viewmodel.AuthState
import com.bmtcreations.dentocare.presentation.viewmodel.AuthViewModel
import com.bmtcreations.dentocare.util.Validators

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: AuthViewModel = viewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var userType by remember { mutableStateOf(UserType.PATIENT) }
    var termsAccepted by remember { mutableStateOf(false) }
    
    // Validation states
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    
    val authState by viewModel.authState.collectAsState()
    
    // Handle auth state changes
    LaunchedEffect(authState) {
        when (val state = authState) {
            is AuthState.OTPRequired -> {
                navController.navigate(Screen.OTPVerification.createRoute(state.phoneNumber))
            }
            is AuthState.Authenticated -> {
                if (userType == UserType.PATIENT) {
                    navController.navigate(Screen.PatientHome.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                } else {
                    navController.navigate(Screen.DoctorOnboarding.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            }
            else -> {}
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Account") },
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
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Join DentoCare",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Register to book dental consultations",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // User Type Selection
            Text(
                text = "I am a:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FilterChip(
                    selected = userType == UserType.PATIENT,
                    onClick = { userType = UserType.PATIENT },
                    label = { Text("Patient") },
                    leadingIcon = {
                        Icon(Icons.Default.Person, null)
                    },
                    modifier = Modifier.weight(1f)
                )
                
                FilterChip(
                    selected = userType == UserType.DOCTOR,
                    onClick = { userType = UserType.DOCTOR },
                    label = { Text("Doctor") },
                    leadingIcon = {
                        Icon(Icons.Default.MedicalServices, null)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Full Name
            DentoCareTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    nameError = if (!Validators.isValidName(it) && it.isNotEmpty()) {
                        "Please enter a valid name"
                    } else null
                },
                label = "Full Name",
                placeholder = "Enter your full name",
                leadingIcon = Icons.Default.Person,
                isError = nameError != null,
                errorMessage = nameError,
                imeAction = ImeAction.Next
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Email
            DentoCareTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = if (!Validators.isValidEmail(it) && it.isNotEmpty()) {
                        "Please enter a valid email"
                    } else null
                },
                label = "Email Address",
                placeholder = "Enter your email",
                leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email,
                isError = emailError != null,
                errorMessage = emailError,
                imeAction = ImeAction.Next
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Phone Number
            DentoCareTextField(
                value = phone,
                onValueChange = {
                    if (it.length <= 10) {
                        phone = it
                        phoneError = if (!Validators.isValidPhoneNumber(it) && it.length == 10) {
                            "Please enter a valid 10-digit phone number"
                        } else null
                    }
                },
                label = "Phone Number",
                placeholder = "10-digit mobile number",
                leadingIcon = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone,
                isError = phoneError != null,
                errorMessage = phoneError,
                imeAction = ImeAction.Next
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Password
            DentoCarePasswordField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = if (!Validators.isValidPassword(it) && it.isNotEmpty()) {
                        "Password must be 8+ chars with uppercase, lowercase, digit & special char"
                    } else null
                },
                label = "Password",
                isError = passwordError != null,
                errorMessage = passwordError,
                imeAction = ImeAction.Next
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Confirm Password
            DentoCarePasswordField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = "Confirm Password",
                isError = confirmPassword.isNotEmpty() && confirmPassword != password,
                errorMessage = if (confirmPassword.isNotEmpty() && confirmPassword != password) {
                    "Passwords do not match"
                } else null,
                imeAction = ImeAction.Done
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Terms and Conditions
            LabeledCheckbox(
                text = "I agree to Terms of Service and Privacy Policy",
                checked = termsAccepted,
                onCheckedChange = { termsAccepted = it }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Error message
            if (authState is AuthState.Error) {
                ErrorMessage(
                    message = (authState as AuthState.Error).message
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            // Register Button
            DentoCareButton(
                text = "Create Account",
                onClick = {
                    viewModel.register(fullName, email, phone, password, userType)
                },
                enabled = fullName.isNotEmpty() &&
                        email.isNotEmpty() &&
                        phone.length == 10 &&
                        password.isNotEmpty() &&
                        confirmPassword == password &&
                        termsAccepted &&
                        nameError == null &&
                        emailError == null &&
                        phoneError == null &&
                        passwordError == null,
                isLoading = authState is AuthState.Loading,
                icon = Icons.Default.PersonAdd
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Login link
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account?",
                    style = MaterialTheme.typography.bodyMedium
                )
                TextButton(onClick = { navController.navigateUp() }) {
                    Text("Login")
                }
            }
        }
    }
}
