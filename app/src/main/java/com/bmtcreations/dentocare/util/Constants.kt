package com.bmtcreations.dentocare.util

/**
 * Application-wide constants
 */
object Constants {
    // App Configuration
    const val APP_NAME = "DentoCare"
    // Payment (₹1 for testing, change to ₹249 for production)
    const val DEFAULT_CONSULTATION_FEE = 1
    const val CONSULTATION_DURATION_MINUTES = 30
    
    // Firebase Collections
    const val COLLECTION_USERS = "users"
    const val COLLECTION_PATIENTS = "patients"
    const val COLLECTION_DOCTORS = "doctors"
    const val COLLECTION_APPOINTMENTS = "appointments"
    const val COLLECTION_PAYMENTS = "payments"
    const val COLLECTION_PRESCRIPTIONS = "prescriptions"
    const val COLLECTION_CONSENTS = "consents"
    
    // DataStore Preferences
    const val PREFERENCES_NAME = "dentocare_preferences"
    const val KEY_USER_ID = "user_id"
    const val KEY_USER_TYPE = "user_type"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    const val KEY_FCM_TOKEN = "fcm_token"
    
    // OTP Configuration
    const val OTP_LENGTH = 6
    const val OTP_TIMEOUT_SECONDS = 60L
    const val OTP_RESEND_DELAY_SECONDS = 30L
    
    // Google Calendar
    const val CALENDAR_SCOPE = "https://www.googleapis.com/auth/calendar"
    const val CALENDAR_SUMMARY_PREFIX = "DentoCare Consultation"
    
    // Payment Gateway (Razorpay)
    const val RAZORPAY_KEY_ID = "YOUR_RAZORPAY_KEY_ID" // TODO: Add from config
    const val RAZORPAY_KEY_SECRET = "YOUR_RAZORPAY_KEY_SECRET"
    const val CURRENCY_INR = "INR"
    
    // SMS Gateway
    const val SMS_API_KEY = "YOUR_SMS_API_KEY" // TODO: Add from config
    const val SMS_SENDER_ID = "DENTOCARE"
    
    // Legal & Compliance
    const val TERMS_URL = "https://dentocare.app/terms"
    const val PRIVACY_POLICY_URL = "https://dentocare.app/privacy"
    const val TELEMEDICINE_GUIDELINES_URL = "https://dentocare.app/telemedicine-guidelines"
    
    // Validation
    const val MIN_PASSWORD_LENGTH = 8
    const val MAX_FILE_SIZE_MB = 5
    const val ALLOWED_IMAGE_FORMATS = "jpg,jpeg,png,pdf"
    
    // UI Constants
    const val SPLASH_DELAY_MS = 2000L
    const val DEBOUNCE_DELAY_MS = 300L
    const val ANIMATION_DURATION_MS = 300
    
    // Error Messages
    const val ERROR_NETWORK = "No internet connection"
    const val ERROR_GENERIC = "Something went wrong. Please try again."
    const val ERROR_INVALID_OTP = "Invalid OTP. Please try again."
    const val ERROR_OTP_EXPIRED = "OTP has expired. Please request a new one."
    const val ERROR_PAYMENT_FAILED = "Payment failed. Please try again."
    const val ERROR_SLOT_UNAVAILABLE = "This slot is no longer available."
    
    // Success Messages
    const val SUCCESS_BOOKING = "Appointment booked successfully!"
    const val SUCCESS_PAYMENT = "Payment completed successfully!"
    const val SUCCESS_PROFILE_UPDATE = "Profile updated successfully!"
    
    // Notification Channels
    const val CHANNEL_APPOINTMENTS = "appointments"
    const val CHANNEL_REMINDERS = "reminders"
    const val CHANNEL_GENERAL = "general"
    
    // Date/Time Formats
    const val DATE_FORMAT_DISPLAY = "dd MMM yyyy"
    const val TIME_FORMAT_DISPLAY = "hh:mm a"
    const val DATE_TIME_FORMAT = "dd MMM yyyy, hh:mm a"
    
    // Telemedicine Compliance
    val EMERGENCY_DISCLAIMER = "This platform is for non-emergency consultations only. In case of a medical emergency, please visit the nearest hospital or clinic immediately."
    
    val TELEMEDICINE_DISCLAIMER = "Virtual consultations have limitations. The doctor may advise an in-person visit for a definitive diagnosis or treatment if required."
    
    val PRESCRIPTION_DISCLAIMER = "This prescription is issued following telemedicine guidelines. Only OTC medications and non-controlled substances are prescribed via telemedicine."
}
