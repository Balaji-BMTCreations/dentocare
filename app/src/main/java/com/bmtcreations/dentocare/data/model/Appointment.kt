package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Appointment booking model
 */
data class Appointment(
    @DocumentId
    val id: String = "",
    val patientId: String = "",
    val doctorId: String = "",
    val patientName: String = "",
    val doctorName: String = "",
    val scheduledDate: Timestamp = Timestamp.now(),
    val timeSlot: String = "", // e.g. "10:00 AM"
    val duration: Int = 30, // Minutes
    val consultationFee: Int = 249,
    val status: AppointmentStatus = AppointmentStatus.SCHEDULED,
    val meetLink: String = "", // Google Meet link
    val paymentId: String = "",
    val googleCalendarEventId: String = "",
    val googleMeetLink: String = "",
    val chiefComplaint: String = "",
    val notes: String = "",
    val prescriptionId: String = "",
    val createdAt: Timestamp = Timestamp.now(),
    val updatedAt: Timestamp = Timestamp.now(),
    val cancelledAt: Timestamp? = null,
    val cancellationReason: String = "",
    val reminderSent: Boolean = false
)

enum class AppointmentStatus {
    SCHEDULED,
    CONFIRMED,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
    NO_SHOW
}
