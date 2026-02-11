package com.bmtcreations.dentocare.data.remote.calendar

import android.content.Context
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory
import com.google.api.client.util.DateTime
import com.google.api.services.calendar.Calendar
import com.google.api.services.calendar.CalendarScopes
import com.google.api.services.calendar.model.ConferenceData
import com.google.api.services.calendar.model.ConferenceSolutionKey
import com.google.api.services.calendar.model.CreateConferenceRequest
import com.google.api.services.calendar.model.Event
import com.google.api.services.calendar.model.EventAttendee
import com.google.api.services.calendar.model.EventDateTime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.*

/**
 * Google Calendar API service for creating appointments
 */
class GoogleCalendarService(private val context: Context) {
    
    private var calendarService: Calendar? = null
    
    /**
     * Initialize Google Calendar service
     */
    fun initialize(accountName: String) {
        val credential = GoogleAccountCredential.usingOAuth2(
            context,
            listOf(CalendarScopes.CALENDAR)
        )
        credential.selectedAccountName = accountName
        
        calendarService = Calendar.Builder(
            NetHttpTransport(),
            GsonFactory.getDefaultInstance(),
            credential
        )
            .setApplicationName("DentoCare")
            .build()
    }
    
    /**
     * Create calendar event with Google Meet link
     */
    suspend fun createAppointmentEvent(
        patientEmail: String,
        patientName: String,
        doctorEmail: String,
        doctorName: String,
        startDateTime: Date,
        durationMinutes: Int = 30
    ): Result<AppointmentEvent> = withContext(Dispatchers.IO) {
        try {
            val service = calendarService 
                ?: throw Exception("Calendar service not initialized")
            
            // Calculate end time
            val endDateTime = Date(startDateTime.time + (durationMinutes * 60 * 1000))
            
            // Create event
            val event = Event().apply {
                summary = "DentoCare - Dental Consultation"
                description = buildEventDescription(patientName, doctorName)
                
                // Set start and end time
                start = EventDateTime().setDateTime(DateTime(startDateTime))
                end = EventDateTime().setDateTime(DateTime(endDateTime))
                
                // Add attendees
                attendees = listOf(
                    EventAttendee().setEmail(patientEmail).setDisplayName(patientName),
                    EventAttendee().setEmail(doctorEmail).setDisplayName(doctorName)
                )
                
                // Create Google Meet conference
                conferenceData = ConferenceData().apply {
                    createRequest = CreateConferenceRequest().apply {
                        requestId = UUID.randomUUID().toString()
                        conferenceSolutionKey = ConferenceSolutionKey().apply {
                            type = "hangoutsMeet"
                        }
                    }
                }
                
                // Reminders
                reminders = com.google.api.services.calendar.model.Event.Reminders().apply {
                    useDefault = false
                    overrides = listOf(
                        com.google.api.services.calendar.model.EventReminder().apply {
                            method = "email"
                            minutes = 60
                        },
                        com.google.api.services.calendar.model.EventReminder().apply {
                            method = "popup"
                            minutes = 15
                        }
                    )
                }
            }
            
            // Insert event
            val createdEvent = service.events()
                .insert("primary", event)
                .setConferenceDataVersion(1)
                .setSendNotifications(true)
                .execute()
            
            // Extract Google Meet link
            val meetLink = createdEvent.conferenceData?.entryPoints
                ?.firstOrNull { it.entryPointType == "video" }
                ?.uri ?: ""
            
            Result.success(
                AppointmentEvent(
                    eventId = createdEvent.id,
                    meetLink = meetLink,
                    htmlLink = createdEvent.htmlLink
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Update event
     */
    suspend fun updateEvent(
        eventId: String,
        updates: Map<String, Any>
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val service = calendarService 
                ?: throw Exception("Calendar service not initialized")
            
            val event = service.events().get("primary", eventId).execute()
            
            // Apply updates
            updates.forEach { (key, value) ->
                when (key) {
                    "summary" -> event.summary = value as String
                    "description" -> event.description = value as String
                }
            }
            
            service.events().update("primary", eventId, event).execute()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Cancel event
     */
    suspend fun cancelEvent(eventId: String): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val service = calendarService 
                ?: throw Exception("Calendar service not initialized")
            
            service.events().delete("primary", eventId).execute()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Build event description
     */
    private fun buildEventDescription(patientName: String, doctorName: String): String {
        return """
            DentoCare Dental Consultation
            
            Patient: $patientName
            Doctor: $doctorName
            
            Important Notes:
            • Please join the meeting 5 minutes before the scheduled time
            • Ensure you have a stable internet connection
            • Have your medical history and current medications ready
            • This is a telemedicine consultation for non-emergency cases only
            
            If you face any technical issues, please contact support@dentocare.app
            
            Thank you for choosing DentoCare!
        """.trimIndent()
    }
}

/**
 * Appointment event data
 */
data class AppointmentEvent(
    val eventId: String,
    val meetLink: String,
    val htmlLink: String
)
