package com.bmtcreations.dentocare.data.remote.sms

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import java.text.SimpleDateFormat
import java.util.*

/**
 * SMS notification service
 * Supports both Twilio and MSG91 (Indian SMS gateway)
 */
class SMSService {
    
    companion object {
        // TODO: Replace with your actual credentials
        private const val MSG91_API_KEY = "YOUR_MSG91_API_KEY"
        private const val MSG91_SENDER_ID = "DENTOCARE"
        private const val MSG91_ROUTE = "4" // Transactional route
        
        // MSG91 API endpoint
        private const val MSG91_URL = "https://api.msg91.com/api/v5/flow/"
    }
    
    private val client = OkHttpClient()
    
    /**
     * Send appointment confirmation to doctor
     */
    suspend fun sendDoctorNotification(
        phoneNumber: String,
        patientName: String,
        appointmentDate: Date,
        appointmentTime: String
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val formattedDate = dateFormat.format(appointmentDate)
            
            val message = buildDoctorMessage(patientName, formattedDate, appointmentTime)
            
            sendSMS(phoneNumber, message)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Send appointment confirmation to patient
     */
    suspend fun sendPatientConfirmation(
        phoneNumber: String,
        doctorName: String,
        appointmentDate: Date,
        appointmentTime: String,
        meetLink: String
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val formattedDate = dateFormat.format(appointmentDate)
            
            val message = buildPatientMessage(
                doctorName,
                formattedDate,
                appointmentTime,
                meetLink
            )
            
            sendSMS(phoneNumber, message)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Send appointment reminder
     */
    suspend fun sendAppointmentReminder(
        phoneNumber: String,
        recipientName: String,
        appointmentTime: String,
        meetLink: String
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val message = """
                DentoCare Reminder
                
                Dear $recipientName,
                
                Your dental consultation is scheduled in 1 hour at $appointmentTime.
                
                Join here: $meetLink
                
                Please join 5 minutes early.
                
                -DentoCare Team
            """.trimIndent()
            
            sendSMS(phoneNumber, message)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Send OTP
     */
    suspend fun sendOTP(phoneNumber: String, otp: String): Result<Boolean> = 
        withContext(Dispatchers.IO) {
        try {
            val message = """
                Your DentoCare verification code is: $otp
                
                Valid for 10 minutes. Do not share this code with anyone.
                
                -DentoCare
            """.trimIndent()
            
            sendSMS(phoneNumber, message)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Send SMS via MSG91
     */
    private fun sendSMS(phoneNumber: String, message: String): Boolean {
        return try {
            // Clean phone number (remove +91 if present)
            val cleanNumber = phoneNumber.replace("+91", "").replace(" ", "")
            
            // Build request body
            val requestBody = FormBody.Builder()
                .add("sender", MSG91_SENDER_ID)
                .add("route", MSG91_ROUTE)
                .add("country", "91")
                .add("sms", message)
                .add("mobiles", cleanNumber)
                .build()
            
            // Build request
            val request = Request.Builder()
                .url("https://api.msg91.com/api/sendhttp.php")
                .addHeader("authkey", MSG91_API_KEY)
                .post(requestBody)
                .build()
            
            // Execute request
            val response = client.newCall(request).execute()
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Build doctor notification message
     */
    private fun buildDoctorMessage(
        patientName: String,
        date: String,
        time: String
    ): String {
        return """
            New Appointment Booked!
            
            Patient: $patientName
            Date: $date
            Time: $time
            
            Check your DentoCare dashboard for details.
            
            -DentoCare Team
        """.trimIndent()
    }
    
    /**
     * Build patient confirmation message
     */
    private fun buildPatientMessage(
        doctorName: String,
        date: String,
        time: String,
        meetLink: String
    ): String {
        return """
            Appointment Confirmed!
            
            Doctor: $doctorName
            Date: $date
            Time: $time
            
            Join consultation: $meetLink
            
            You'll receive a reminder 1 hour before.
            
            -DentoCare Team
        """.trimIndent()
    }
}
