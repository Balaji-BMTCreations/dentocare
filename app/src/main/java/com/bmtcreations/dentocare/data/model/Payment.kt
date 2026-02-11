package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Payment transaction model
 */
data class Payment(
    @DocumentId
    val id: String = "",
    val appointmentId: String = "",
    val patientId: String = "",
    val doctorId: String = "",
    val amount: Int = 249, // Amount in INR
    val currency: String = "INR",
    val status: PaymentStatus = PaymentStatus.PENDING,
    val paymentGateway: PaymentGateway = PaymentGateway.RAZORPAY,
    val razorpayOrderId: String = "",
    val razorpayPaymentId: String = "",
    val razorpaySignature: String = "",
    val failureReason: String = "",
    val createdAt: Timestamp = Timestamp.now(),
    val updatedAt: Timestamp = Timestamp.now(),
    val completedAt: Timestamp? = null
)

enum class PaymentStatus {
    PENDING,
    PROCESSING,
    SUCCESS,
    FAILED,
    REFUNDED
}

enum class PaymentGateway {
    RAZORPAY,
    STRIPE,
    PAYTM
}
