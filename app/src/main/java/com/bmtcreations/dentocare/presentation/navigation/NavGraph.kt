package com.bmtcreations.dentocare.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.bmtcreations.dentocare.presentation.screens.splash.SplashScreen
import com.bmtcreations.dentocare.presentation.screens.auth.LoginScreen
import com.bmtcreations.dentocare.presentation.screens.auth.RegisterScreen
import com.bmtcreations.dentocare.presentation.screens.auth.OTPVerificationScreen
import com.bmtcreations.dentocare.presentation.screens.home.PatientHomeScreen
import com.bmtcreations.dentocare.presentation.screens.home.DoctorHomeScreen
import com.bmtcreations.dentocare.presentation.screens.*
import com.bmtcreations.dentocare.presentation.screens.doctor.DoctorListScreen
import com.bmtcreations.dentocare.presentation.screens.doctor.DoctorProfileScreen
import com.bmtcreations.dentocare.presentation.screens.legal.LegalConsentScreen
import com.bmtcreations.dentocare.presentation.screens.legal.TermsOfServiceScreen
import com.bmtcreations.dentocare.presentation.screens.legal.PrivacyPolicyScreen
import com.bmtcreations.dentocare.presentation.screens.appointment.AppointmentBookingScreen
import com.bmtcreations.dentocare.presentation.screens.appointment.BookingConfirmationScreen
import com.bmtcreations.dentocare.presentation.screens.appointment.PatientAppointmentsScreen
import com.bmtcreations.dentocare.presentation.screens.payment.PaymentScreen
import com.bmtcreations.dentocare.presentation.screens.consultation.VideoConsultationScreen
import com.bmtcreations.dentocare.presentation.viewmodel.AppointmentViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Main navigation graph for the app
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Splash.route
) {
    // Shared ViewModel for appointments across screens
    val appointmentViewModel: AppointmentViewModel = viewModel()
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Splash Screen
        composable(route = Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        
        // Auth Flow
        composable(route = Screen.Onboarding.route) {
            // OnboardingScreen(navController = navController)
        }
        
        composable(route = Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        
        composable(route = Screen.Register.route) {
            RegisterScreen(navController = navController)
        }
        
        composable(
            route = Screen.OTPVerification.route,
            arguments = listOf(navArgument("phone") { type = NavType.StringType })
        ) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            OTPVerificationScreen(navController = navController, phone = phone)
        }
        
        // Patient Flow
        composable(route = Screen.PatientHome.route) {
            PatientHomeScreen(navController = navController)
        }
        
        composable(route = Screen.DoctorList.route) {
            DoctorListScreen(navController = navController)
        }
        
        composable(route = Screen.PatientAppointments.route) {
            PatientAppointmentsScreen(
                navController = navController,
                viewModel = appointmentViewModel
            )
        }
        
        composable(
            route = Screen.DoctorProfile.route,
            arguments = listOf(navArgument("doctorId") { type = NavType.StringType })
        ) { backStackEntry ->
            val doctorId = backStackEntry.arguments?.getString("doctorId") ?: ""
            DoctorProfileScreen(navController = navController, doctorId = doctorId)
        }
        
        composable(
            route = Screen.AppointmentBooking.route,
            arguments = listOf(navArgument("doctorId") { type = NavType.StringType })
        ) { backStackEntry ->
            val doctorId = backStackEntry.arguments?.getString("doctorId") ?: ""
            AppointmentBookingScreen(navController = navController, doctorId = doctorId)
        }
        
        composable(
            route = Screen.LegalConsent.route,
            arguments = listOf(navArgument("appointmentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appointmentId = backStackEntry.arguments?.getString("appointmentId") ?: ""
            LegalConsentScreen(navController = navController, appointmentId = appointmentId)
        }
        
        composable(
            route = Screen.Payment.route,
            arguments = listOf(navArgument("appointmentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appointmentId = backStackEntry.arguments?.getString("appointmentId") ?: ""
            PaymentScreen(navController = navController, appointmentId = appointmentId)
        }
        
        composable(
            route = Screen.BookingConfirmation.route,
            arguments = listOf(navArgument("appointmentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appointmentId = backStackEntry.arguments?.getString("appointmentId") ?: ""
            BookingConfirmationScreen(
                navController = navController,
                appointmentId = appointmentId,
                viewModel = appointmentViewModel
            )
        }
        
        composable(
            route = Screen.VideoConsultation.route,
            arguments = listOf(navArgument("appointmentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appointmentId = backStackEntry.arguments?.getString("appointmentId") ?: ""
            VideoConsultationScreen(navController = navController, appointmentId = appointmentId)
        }
        
        // Doctor Flow
        composable(route = Screen.DoctorOnboarding.route) {
            DoctorOnboardingScreen(navController = navController)
        }
        
        composable(route = Screen.DoctorHome.route) {
            DoctorHomeScreen(navController = navController)
        }
        
        composable(route = Screen.DoctorSchedule.route) {
            DoctorScheduleScreen(navController = navController)
        }
        
        composable(route = Screen.DoctorAppointments.route) {
            DoctorAppointmentsScreen(navController = navController)
        }
        
        // Common Screens
        composable(route = Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
        
        composable(route = Screen.TermsOfService.route) {
            TermsOfServiceScreen(navController = navController)
        }
        
        composable(route = Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen(navController = navController)
        }
        
        composable(route = Screen.TelemedicineGuidelines.route) {
            // TelemedicineGuidelinesScreen(navController = navController)
        }
    }
}
