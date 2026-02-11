package com.bmtcreations.dentocare.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.bmtcreations.dentocare.data.model.Appointment
import com.bmtcreations.dentocare.data.model.AppointmentStatus
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.*

/**
 * ViewModel for managing appointments
 * In-memory storage for testing (replace with Firebase in production)
 */
class AppointmentViewModel : ViewModel() {
    
    private val _appointments = MutableStateFlow<List<Appointment>>(emptyList())
    val appointments: StateFlow<List<Appointment>> = _appointments.asStateFlow()
    
    /**
     * Add new appointment
     */
    fun addAppointment(
        doctorId: String,
        doctorName: String,
        patientName: String,
        date: Date,
        timeSlot: String,
        consultationFee: Int
    ) {
        val appointment = Appointment(
            id = "apt_${System.currentTimeMillis()}",
            patientId = "patient_demo",
            doctorId = doctorId,
            patientName = patientName,
            doctorName = doctorName,
            scheduledDate = Timestamp(date),
            timeSlot = timeSlot,
            status = AppointmentStatus.SCHEDULED,
            consultationFee = consultationFee,
            meetLink = "https://meet.google.com/demo-link-${System.currentTimeMillis()}",
            googleMeetLink = "https://meet.google.com/demo-link-${System.currentTimeMillis()}",
            notes = "Scheduled via DentoCare mobile app",
            createdAt = Timestamp.now()
        )
        
        _appointments.value = _appointments.value + appointment
    }
    
    /**
     * Get upcoming appointments
     */
    fun getUpcomingAppointments(): List<AppointmentWithDetails> {
        val now = Date()
        return _appointments.value
            .filter { 
                it.status == AppointmentStatus.SCHEDULED && 
                it.scheduledDate.toDate().after(now)
            }
            .sortedBy { it.scheduledDate.toDate() }
            .map { appointment ->
                // Get doctor details (in real app, fetch from Firestore)
                AppointmentWithDetails(
                    appointment = appointment,
                    doctorName = getDoctorName(appointment.doctorId),
                    doctorSpecialization = getDoctorSpecialization(appointment.doctorId)
                )
            }
    }
    
    /**
     * Get past appointments
     */
    fun getPastAppointments(): List<AppointmentWithDetails> {
        val now = Date()
        return _appointments.value
            .filter { 
                it.scheduledDate.toDate().before(now) ||
                it.status == AppointmentStatus.COMPLETED ||
                it.status == AppointmentStatus.CANCELLED
            }
            .sortedByDescending { it.scheduledDate.toDate() }
            .map { appointment ->
                AppointmentWithDetails(
                    appointment = appointment,
                    doctorName = getDoctorName(appointment.doctorId),
                    doctorSpecialization = getDoctorSpecialization(appointment.doctorId)
                )
            }
    }
    
    /**
     * Cancel appointment
     */
    fun cancelAppointment(appointmentId: String) {
        _appointments.value = _appointments.value.map { appointment ->
            if (appointment.id == appointmentId) {
                appointment.copy(
                    status = AppointmentStatus.CANCELLED,
                    notes = "${appointment.notes}\nCancelled by patient"
                )
            } else {
                appointment
            }
        }
    }
    
    /**
     * Get doctor name (demo data)
     */
    private fun getDoctorName(doctorId: String): String {
        return when (doctorId) {
            "doc1" -> "Dr. Monisha"
            "doc2" -> "Dr. Priya Sharma"
            "doc3" -> "Dr. Rajesh Kumar"
            "doc4" -> "Dr. Anjali Mehta"
            else -> "Dr. Unknown"
        }
    }
    
    /**
     * Get doctor specialization (demo data)
     */
    private fun getDoctorSpecialization(doctorId: String): String {
        return when (doctorId) {
            "doc1" -> "B.D.S - General Dentistry"
            "doc2" -> "BDS, MDS (Orthodontics)"
            "doc3" -> "BDS, MDS (Endodontics)"
            "doc4" -> "BDS, MDS (Periodontics)"
            else -> "General Dentistry"
        }
    }
}

/**
 * Data class combining appointment with doctor details
 */
data class AppointmentWithDetails(
    val appointment: Appointment,
    val doctorName: String,
    val doctorSpecialization: String
)
