package com.bmtcreations.dentocare.data.remote.payment

import android.app.Activity
import com.bmtcreations.dentocare.data.model.Payment
import com.bmtcreations.dentocare.data.model.PaymentGateway
import com.bmtcreations.dentocare.data.model.PaymentStatus
import com.google.firebase.Timestamp
import com.razorpay.Checkout
import org.json.JSONObject
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

/**
 * Razorpay payment gateway service
 */
class RazorpayService {
    
    companion object {
        // TODO: Replace with your actual Razorpay keys
        const val RAZORPAY_KEY_ID = "rzp_test_YOUR_KEY_ID"
        private const val RAZORPAY_KEY_SECRET = "YOUR_KEY_SECRET"
    }
    
    /**
     * Initialize payment
     */
    fun initiatePayment(
        activity: Activity,
        payment: Payment,
        onSuccess: (String, String) -> Unit,
        onFailure: (String) -> Unit
    ) {
        try {
            val checkout = Checkout()
            checkout.setKeyID(RAZORPAY_KEY_ID)
            
            val options = JSONObject()
            options.put("name", "DentoCare")
            options.put("description", "Dental Consultation Fee")
            options.put("currency", payment.currency)
            options.put("amount", payment.amount * 100) // Amount in paise
            
            // Add patient details
            val prefill = JSONObject()
            prefill.put("email", "patient@example.com") // Get from user
            prefill.put("contact", "9876543210") // Get from user
            options.put("prefill", prefill)
            
            // Theme customization
            val theme = JSONObject()
            theme.put("color", "#2196F3")
            options.put("theme", theme)
            
            // Notes
            val notes = JSONObject()
            notes.put("appointment_id", payment.appointmentId)
            notes.put("patient_id", payment.patientId)
            notes.put("doctor_id", payment.doctorId)
            options.put("notes", notes)
            
            checkout.open(activity, options)
            
        } catch (e: Exception) {
            onFailure(e.message ?: "Payment initialization failed")
        }
    }
    
    /**
     * Verify payment signature
     */
    fun verifyPaymentSignature(
        orderId: String,
        paymentId: String,
        signature: String
    ): Boolean {
        return try {
            val generatedSignature = generateSignature(orderId, paymentId)
            generatedSignature == signature
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Generate signature for verification
     */
    private fun generateSignature(orderId: String, paymentId: String): String {
        val message = "$orderId|$paymentId"
        val sha256HMAC = Mac.getInstance("HmacSHA256")
        val secretKey = SecretKeySpec(RAZORPAY_KEY_SECRET.toByteArray(), "HmacSHA256")
        sha256HMAC.init(secretKey)
        
        val hash = sha256HMAC.doFinal(message.toByteArray())
        return hash.joinToString("") { "%02x".format(it) }
    }
    
    /**
     * Create payment object
     */
    fun createPaymentObject(
        appointmentId: String,
        patientId: String,
        doctorId: String,
        amount: Int
    ): Payment {
        return Payment(
            appointmentId = appointmentId,
            patientId = patientId,
            doctorId = doctorId,
            amount = amount,
            currency = "INR",
            status = PaymentStatus.PENDING,
            paymentGateway = PaymentGateway.RAZORPAY,
            createdAt = Timestamp.now()
        )
    }
}

/**
 * Payment result listener interface
 * Note: This should be implemented in MainActivity
 */
interface PaymentCallback {
    fun onPaymentSuccess(razorpayPaymentId: String?)
    fun onPaymentError(code: Int, message: String?)
}
