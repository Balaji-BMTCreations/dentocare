package com.bmtcreations.dentocare.presentation.navigation

/**
 * Sealed class representing all navigation destinations
 */
sealed class Screen(val route: String) {
    // Auth Flow
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object OTPVerification : Screen("otp_verification/{phone}") {
        fun createRoute(phone: String) = "otp_verification/$phone"
    }
    
    // Patient Flow
    object PatientHome : Screen("patient_home")
    object DoctorList : Screen("doctor_list")
    object DoctorProfile : Screen("doctor_profile/{doctorId}") {
        fun createRoute(doctorId: String) = "doctor_profile/$doctorId"
    }
    object AppointmentBooking : Screen("appointment_booking/{doctorId}") {
        fun createRoute(doctorId: String) = "appointment_booking/$doctorId"
    }
    object LegalConsent : Screen("legal_consent/{appointmentId}") {
        fun createRoute(appointmentId: String) = "legal_consent/$appointmentId"
    }
    object Payment : Screen("payment/{appointmentId}") {
        fun createRoute(appointmentId: String) = "payment/$appointmentId"
    }
    object BookingConfirmation : Screen("booking_confirmation/{appointmentId}") {
        fun createRoute(appointmentId: String) = "booking_confirmation/$appointmentId"
    }
    object PatientAppointments : Screen("patient_appointments")
    object VideoConsultation : Screen("video_consultation/{appointmentId}") {
        fun createRoute(appointmentId: String) = "video_consultation/$appointmentId"
    }
    
    // Doctor Flow
    object DoctorOnboarding : Screen("doctor_onboarding")
    object DoctorVerificationPending : Screen("doctor_verification_pending")
    object DoctorHome : Screen("doctor_home")
    object DoctorSchedule : Screen("doctor_schedule")
    object DoctorAppointments : Screen("doctor_appointments")
    object AppointmentDetails : Screen("appointment_details/{appointmentId}") {
        fun createRoute(appointmentId: String) = "appointment_details/$appointmentId"
    }
    object CreatePrescription : Screen("create_prescription/{appointmentId}") {
        fun createRoute(appointmentId: String) = "create_prescription/$appointmentId"
    }
    
    // Common
    object Profile : Screen("profile")
    object EditProfile : Screen("edit_profile")
    object Settings : Screen("settings")
    object Help : Screen("help")
    object TermsOfService : Screen("terms_of_service")
    object PrivacyPolicy : Screen("privacy_policy")
    object TelemedicineGuidelines : Screen("telemedicine_guidelines")
}
