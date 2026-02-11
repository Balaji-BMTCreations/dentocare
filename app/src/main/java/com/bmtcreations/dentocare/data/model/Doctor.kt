package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Doctor profile with verification details
 */
data class Doctor(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val qualification: String = "", // BDS/MDS
    val specialization: List<String> = emptyList(),
    val experience: Int = 0, // Years of experience
    val registrationNumber: String = "", // State Dental Council registration
    val registrationAuthority: String = "", // e.g., "Maharashtra State Dental Council"
    val verificationStatus: VerificationStatus = VerificationStatus.PENDING,
    val consultationFee: Int = 249, // In INR
    val languages: List<String> = listOf("English", "Hindi"),
    val rating: Float = 0.0f,
    val totalConsultations: Int = 0,
    val bio: String = "",
    val documents: DoctorDocuments = DoctorDocuments(),
    val availability: List<DoctorAvailability> = emptyList(),
    val approvedAt: Timestamp? = null,
    val approvedBy: String = "" // Admin user ID
)

data class DoctorDocuments(
    val degreeUrl: String = "",
    val registrationCertUrl: String = "",
    val idProofUrl: String = "",
    val uploadedAt: Timestamp = Timestamp.now(),
    val verifiedAt: Timestamp? = null
)

data class DoctorAvailability(
    val dayOfWeek: Int, // 1-7 (Monday-Sunday)
    val timeSlots: List<TimeSlot> = emptyList(),
    val isActive: Boolean = true
)

data class TimeSlot(
    val startTime: String = "", // Format: "HH:mm"
    val endTime: String = "",
    val slotDuration: Int = 30, // Duration in minutes
    val maxAppointments: Int = 1
)

enum class VerificationStatus {
    PENDING,
    UNDER_REVIEW,
    APPROVED,
    REJECTED,
    SUSPENDED
}
