package com.bmtcreations.dentocare.data.remote.firebase

import com.bmtcreations.dentocare.data.model.*
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

/**
 * Repository for Firestore database operations
 */
class FirestoreRepository {
    
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    
    // ==================== DOCTORS ====================
    
    /**
     * Get all verified doctors
     */
    suspend fun getVerifiedDoctors(): Result<List<Doctor>> {
        return try {
            val snapshot = firestore.collection("doctors")
                .whereEqualTo("verificationStatus", VerificationStatus.APPROVED.name)
                .orderBy("rating", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val doctors = snapshot.toObjects(Doctor::class.java)
            Result.success(doctors)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get doctor by ID
     */
    suspend fun getDoctorById(doctorId: String): Result<Doctor> {
        return try {
            val doc = firestore.collection("doctors")
                .document(doctorId)
                .get()
                .await()
            
            val doctor = doc.toObject(Doctor::class.java)
                ?: throw Exception("Doctor not found")
            
            Result.success(doctor)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Search doctors
     */
    suspend fun searchDoctors(query: String): Result<List<Doctor>> {
        return try {
            val snapshot = firestore.collection("doctors")
                .whereEqualTo("verificationStatus", VerificationStatus.APPROVED.name)
                .get()
                .await()
            
            val doctors = snapshot.toObjects(Doctor::class.java)
                .filter { doctor ->
                    doctor.userId.contains(query, ignoreCase = true) ||
                    doctor.qualification.contains(query, ignoreCase = true) ||
                    doctor.specialization.any { it.contains(query, ignoreCase = true) }
                }
            
            Result.success(doctors)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== APPOINTMENTS ====================
    
    /**
     * Create appointment
     */
    suspend fun createAppointment(appointment: Appointment): Result<String> {
        return try {
            val docRef = firestore.collection("appointments")
                .add(appointment)
                .await()
            
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get appointments for patient
     */
    suspend fun getPatientAppointments(patientId: String): Result<List<Appointment>> {
        return try {
            val snapshot = firestore.collection("appointments")
                .whereEqualTo("patientId", patientId)
                .orderBy("scheduledDate", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val appointments = snapshot.toObjects(Appointment::class.java)
            Result.success(appointments)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get appointments for doctor
     */
    suspend fun getDoctorAppointments(doctorId: String): Result<List<Appointment>> {
        return try {
            val snapshot = firestore.collection("appointments")
                .whereEqualTo("doctorId", doctorId)
                .orderBy("scheduledDate", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val appointments = snapshot.toObjects(Appointment::class.java)
            Result.success(appointments)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Update appointment status
     */
    suspend fun updateAppointmentStatus(
        appointmentId: String,
        status: AppointmentStatus
    ): Result<Boolean> {
        return try {
            firestore.collection("appointments")
                .document(appointmentId)
                .update("status", status.name, "updatedAt", Timestamp.now())
                .await()
            
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== PAYMENTS ====================
    
    /**
     * Create payment record
     */
    suspend fun createPayment(payment: Payment): Result<String> {
        return try {
            val docRef = firestore.collection("payments")
                .add(payment)
                .await()
            
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Update payment status
     */
    suspend fun updatePaymentStatus(
        paymentId: String,
        status: PaymentStatus,
        razorpayPaymentId: String = "",
        razorpaySignature: String = ""
    ): Result<Boolean> {
        return try {
            val updates = mutableMapOf<String, Any>(
                "status" to status.name,
                "updatedAt" to Timestamp.now()
            )
            
            if (razorpayPaymentId.isNotEmpty()) {
                updates["razorpayPaymentId"] = razorpayPaymentId
            }
            if (razorpaySignature.isNotEmpty()) {
                updates["razorpaySignature"] = razorpaySignature
            }
            if (status == PaymentStatus.SUCCESS) {
                updates["completedAt"] = Timestamp.now()
            }
            
            firestore.collection("payments")
                .document(paymentId)
                .update(updates)
                .await()
            
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== PRESCRIPTIONS ====================
    
    /**
     * Create prescription
     */
    suspend fun createPrescription(prescription: Prescription): Result<String> {
        return try {
            val docRef = firestore.collection("prescriptions")
                .add(prescription)
                .await()
            
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get prescriptions for patient
     */
    suspend fun getPatientPrescriptions(patientId: String): Result<List<Prescription>> {
        return try {
            val snapshot = firestore.collection("prescriptions")
                .whereEqualTo("patientId", patientId)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val prescriptions = snapshot.toObjects(Prescription::class.java)
            Result.success(prescriptions)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== CONSENT LOGGING ====================
    
    /**
     * Log user consent
     */
    suspend fun logConsent(
        userId: String,
        appointmentId: String,
        ipAddress: String,
        consentsAccepted: Map<String, Boolean>
    ): Result<Boolean> {
        return try {
            val consentData = hashMapOf(
                "userId" to userId,
                "appointmentId" to appointmentId,
                "ipAddress" to ipAddress,
                "consentsAccepted" to consentsAccepted,
                "timestamp" to Timestamp.now()
            )
            
            firestore.collection("consents")
                .add(consentData)
                .await()
            
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
