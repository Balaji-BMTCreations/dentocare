# DentoCare - Implementation Guide

## Step-by-Step Implementation Plan

This guide provides a detailed roadmap for implementing all features of the DentoCare app.

---

## Phase 1: Foundation & Setup ✅ COMPLETED

### 1.1 Project Setup
- [x] Android project structure
- [x] Gradle configuration with Java 17
- [x] Dependencies setup
- [x] Package structure

### 1.2 Data Models
- [x] User, Patient, Doctor models
- [x] Appointment, Payment models
- [x] Prescription model
- [x] Enums and status types

### 1.3 Utilities
- [x] Constants
- [x] Validators
- [x] Extensions
- [x] Resource wrappers

### 1.4 UI Foundation
- [x] Theme and colors
- [x] Navigation structure
- [x] Splash screen
- [x] MainActivity setup

---

## Phase 2: Firebase Integration (NEXT)

### 2.1 Firebase Configuration

**File**: `app/google-services.json`

1. Download from Firebase Console
2. Place in `app/` directory
3. Update `.gitignore` to exclude sensitive data

**Add to `app/build.gradle.kts`**:
```kotlin
plugins {
    id("com.google.gms.google-services")
}
```

### 2.2 Firebase Repository

**Create**: `data/remote/firebase/FirebaseAuthRepository.kt`

Features:
- Phone authentication with OTP
- Email authentication
- User state management
- Token refresh

**Create**: `data/remote/firebase/FirestoreRepository.kt`

Collections:
- users
- patients
- doctors
- appointments
- payments
- prescriptions

### 2.3 Firebase Services

**Create**: `data/remote/firebase/FirebaseStorageService.kt`

Upload features:
- Doctor documents (degree, ID, registration)
- Profile images
- Prescription PDFs

---

## Phase 3: Authentication Screens

### 3.1 Login Screen

**File**: `presentation/screens/auth/login/LoginScreen.kt`

Components:
- Email/Phone input field
- Password field
- "Forgot Password" link
- Social login buttons (optional)
- "Sign Up" navigation

**ViewModel**: `presentation/viewmodel/AuthViewModel.kt`

State management:
- Login loading state
- Error handling
- Navigation triggers

### 3.2 Registration Screen

**File**: `presentation/screens/auth/register/RegisterScreen.kt`

Fields:
- Full name
- Email
- Phone number
- Password
- User type (Patient/Doctor)
- Terms acceptance checkbox

Validation:
- Real-time field validation
- Password strength indicator
- Error messages

### 3.3 OTP Verification Screen

**File**: `presentation/screens/auth/otp/OTPVerificationScreen.kt`

Features:
- 6-digit OTP input
- Auto-read SMS (if permission granted)
- Resend OTP timer (30 seconds)
- Both SMS and Email OTP support

---

## Phase 4: User Onboarding

### 4.1 Patient Onboarding

**File**: `presentation/screens/onboarding/patient/PatientOnboardingScreen.kt`

Steps:
1. Profile completion (DOB, gender, address)
2. Medical history (optional)
3. Emergency contact
4. Tutorial/walkthrough

### 4.2 Doctor Onboarding

**File**: `presentation/screens/onboarding/doctor/DoctorOnboardingScreen.kt`

Steps:
1. Professional details (qualification, experience)
2. Registration number entry
3. Document upload:
   - BDS/MDS degree
   - Council registration certificate
   - Government ID
4. Consultation fee setup (default ₹249)
5. Language preferences
6. Bio and specialization

**Document Upload Component**:
```kotlin
@Composable
fun DocumentUploadCard(
    title: String,
    documentType: DocumentType,
    onUploadClick: () -> Unit
)
```

### 4.3 Verification Pending Screen

**File**: `presentation/screens/doctor/DoctorVerificationPendingScreen.kt`

Display:
- Status message
- Estimated verification time
- Contact support option

---

## Phase 5: Home Screens

### 5.1 Patient Home

**File**: `presentation/screens/home/patient/PatientHomeScreen.kt`

Sections:
- Welcome message
- Quick actions (Book Appointment, View History)
- Featured doctors
- Health tips
- Upcoming appointments

### 5.2 Doctor Home

**File**: `presentation/screens/home/doctor/DoctorHomeScreen.kt`

Sections:
- Today's appointments
- Stats (total consultations, earnings)
- Quick actions (Manage Schedule, View History)
- Notifications

---

## Phase 6: Doctor Discovery & Booking

### 6.1 Doctor List Screen

**File**: `presentation/screens/doctor/DoctorListScreen.kt`

Features:
- Search functionality
- Filters (specialization, experience, rating)
- Sort options (rating, experience, fee)
- Doctor cards with key info

### 6.2 Doctor Profile Screen

**File**: `presentation/screens/doctor/DoctorProfileScreen.kt`

Sections:
- Profile photo and basic info
- Qualification and experience
- Registration details
- Languages spoken
- Rating and reviews
- Consultation fee
- "Book Appointment" button

### 6.3 Appointment Booking Screen

**File**: `presentation/screens/appointment/booking/AppointmentBookingScreen.kt`

Steps:
1. Date selection (calendar view)
2. Available time slots
3. Chief complaint (text input)
4. Summary review

---

## Phase 7: Legal Compliance Screens

### 7.1 Legal Consent Screen

**File**: `presentation/screens/legal/consent/LegalConsentScreen.kt`

**CRITICAL COMPONENTS**:

```kotlin
@Composable
fun LegalConsentScreen() {
    // Emergency Disclaimer
    DisclaimerCard(
        title = "Emergency Clause",
        content = Constants.EMERGENCY_DISCLAIMER,
        icon = Icons.Default.Warning
    )
    
    // Telemedicine Limitations
    DisclaimerCard(
        title = "Telemedicine Limitations",
        content = Constants.TELEMEDICINE_DISCLAIMER,
        icon = Icons.Default.Info
    )
    
    // Pricing
    PricingCard(fee = 249)
    
    // Consent Checkboxes
    ConsentCheckbox(
        text = "I have read and agree to Terms of Service",
        checked = termsAccepted,
        onCheckedChange = { termsAccepted = it }
    )
    
    ConsentCheckbox(
        text = "I have read and agree to Privacy Policy",
        checked = privacyAccepted,
        onCheckedChange = { privacyAccepted = it }
    )
    
    ConsentCheckbox(
        text = "I consent to telemedicine consultation",
        checked = telemedicineAccepted,
        onCheckedChange = { telemedicineAccepted = it }
    )
    
    // Proceed button (disabled until all checked)
    Button(
        enabled = allConsentsAccepted,
        onClick = { /* Proceed to payment */ }
    )
}
```

### 7.2 Terms of Service Screen

**File**: `presentation/screens/legal/TermsOfServiceScreen.kt`

Content from: `Constants.TERMS_URL`

### 7.3 Privacy Policy Screen

**File**: `presentation/screens/legal/PrivacyPolicyScreen.kt`

Content from: `Constants.PRIVACY_POLICY_URL`

---

## Phase 8: Payment Integration

### 8.1 Payment Screen

**File**: `presentation/screens/payment/PaymentScreen.kt`

Display:
- Appointment summary
- Amount: ₹249
- Payment methods
- Razorpay checkout

### 8.2 Razorpay Integration

**Create**: `data/remote/payment/RazorpayService.kt`

```kotlin
class RazorpayService {
    fun createOrder(amount: Int): Order
    fun verifyPayment(paymentId: String, orderId: String, signature: String): Boolean
}
```

**Implementation**:
```kotlin
val checkout = Checkout().apply {
    setKeyID(Constants.RAZORPAY_KEY_ID)
}

val options = JSONObject().apply {
    put("name", "DentoCare")
    put("description", "Consultation Fee")
    put("currency", "INR")
    put("amount", 24900) // in paise
    put("order_id", orderId)
}

checkout.open(activity, options)
```

---

## Phase 9: Google Calendar Integration

### 9.1 Calendar Service

**Create**: `data/remote/calendar/GoogleCalendarService.kt`

```kotlin
class GoogleCalendarService {
    fun createEvent(
        doctorEmail: String,
        patientEmail: String,
        startTime: DateTime,
        duration: Int
    ): Event {
        val event = Event().apply {
            summary = "DentoCare Consultation"
            description = "Dental consultation via telemedicine"
            start = EventDateTime().setDateTime(startTime)
            end = EventDateTime().setDateTime(startTime.plusMinutes(duration))
            
            // Add Google Meet
            conferenceData = ConferenceData().apply {
                createRequest = CreateConferenceRequest().apply {
                    requestId = UUID.randomUUID().toString()
                    conferenceSolutionKey = ConferenceSolutionKey().apply {
                        type = "hangoutsMeet"
                    }
                }
            }
            
            // Add attendees
            attendees = listOf(
                EventAttendee().setEmail(patientEmail),
                EventAttendee().setEmail(doctorEmail)
            )
        }
        
        return calendar.events()
            .insert("primary", event)
            .setConferenceDataVersion(1)
            .execute()
    }
}
```

### 9.2 OAuth Setup

**AndroidManifest.xml**:
```xml
<intent-filter>
    <action android:name="com.google.codelabs.appauth.HANDLE_AUTHORIZATION_RESPONSE"/>
    <category android:name="android.intent.category.DEFAULT"/>
</intent-filter>
```

---

## Phase 10: SMS Notifications

### 10.1 SMS Service

**Create**: `data/remote/sms/SMSService.kt`

```kotlin
class SMSService {
    fun sendDoctorNotification(
        phoneNumber: String,
        patientName: String,
        appointmentTime: String
    ) {
        val message = """
            New Appointment Booked!
            Patient: $patientName
            Time: $appointmentTime
            Check your dashboard: https://dentocare.app/doctor
        """.trimIndent()
        
        // Send via Twilio/MSG91 API
    }
}
```

**Integration with Appointment Creation**:
```kotlin
suspend fun bookAppointment(appointment: Appointment) {
    // Save appointment
    firestore.collection("appointments").add(appointment)
    
    // Create calendar event
    val event = calendarService.createEvent(...)
    
    // Send SMS to doctor
    smsService.sendDoctorNotification(
        doctor.phoneNumber,
        appointment.patientName,
        appointment.scheduledDate.toFormattedDateTime()
    )
}
```

---

## Phase 11: Video Consultation

### 11.1 Consultation Screen

**File**: `presentation/screens/consultation/VideoConsultationScreen.kt`

Features:
- Google Meet embedded view (WebView)
- Appointment details display
- Timer
- End consultation button
- Create prescription button (doctor only)

### 11.2 Google Meet Integration

```kotlin
@Composable
fun GoogleMeetView(meetLink: String) {
    AndroidView(
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                loadUrl(meetLink)
            }
        }
    )
}
```

---

## Phase 12: Prescription Management

### 12.1 Create Prescription Screen

**File**: `presentation/screens/prescription/CreatePrescriptionScreen.kt`

Form fields:
- Diagnosis
- Medications (name, dosage, frequency, duration)
- Advice
- Follow-up required checkbox
- Digital signature

### 12.2 Prescription PDF Generation

**Create**: `util/PrescriptionPdfGenerator.kt`

Include:
- Doctor details and registration number
- Patient details
- Prescription date
- Diagnosis and medications
- Doctor's digital signature
- Legal disclaimer

---

## Phase 13: Admin Panel (Future)

### 13.1 Doctor Verification

Dashboard for:
- Pending verifications
- Document review
- Approve/Reject actions
- Communication with doctors

---

## Testing Checklist

### Unit Tests
- [ ] Validators
- [ ] Data models
- [ ] ViewModels
- [ ] Use cases

### Integration Tests
- [ ] Firebase operations
- [ ] Payment flow
- [ ] Calendar integration
- [ ] SMS sending

### UI Tests
- [ ] Login flow
- [ ] Booking flow
- [ ] Payment flow
- [ ] Navigation

### Manual Testing
- [ ] OTP verification (real device)
- [ ] Video consultation quality
- [ ] Calendar invites
- [ ] SMS reception
- [ ] Payment success/failure
- [ ] Consent logging

---

## Deployment Checklist

- [ ] Remove all test/debug API keys
- [ ] Update all URLs to production
- [ ] Enable ProGuard/R8
- [ ] Sign APK with release keystore
- [ ] Test on multiple devices
- [ ] Privacy policy hosted
- [ ] Terms of service hosted
- [ ] Support email configured
- [ ] Analytics configured
- [ ] Crash reporting enabled
- [ ] Play Store listing ready
- [ ] Screenshots prepared
- [ ] App icon finalized

---

## Performance Optimization

1. **Image Optimization**
   - Use WebP format
   - Implement caching (Coil)
   - Lazy loading

2. **Database Queries**
   - Index Firestore fields
   - Pagination for lists
   - Offline persistence

3. **Network Calls**
   - Retry mechanism
   - Timeout configuration
   - Request caching

4. **Memory Management**
   - ViewModelScope for coroutines
   - Proper lifecycle handling
   - Bitmap recycling

---

## Monitoring & Analytics

### Firebase Analytics Events

```kotlin
// Track key user actions
analytics.logEvent("appointment_booked") {
    param("doctor_id", doctorId)
    param("consultation_fee", 249)
}

analytics.logEvent("payment_completed") {
    param("amount", 249)
    param("payment_method", "razorpay")
}
```

### Crashlytics

```kotlin
FirebaseCrashlytics.getInstance().apply {
    setUserId(userId)
    log("User action: $action")
    recordException(exception)
}
```

---

## Next Steps

1. **Immediate**: Implement Authentication screens
2. **Week 1**: Complete Firebase integration
3. **Week 2**: Build booking flow
4. **Week 3**: Payment and Calendar integration
5. **Week 4**: Video consultation
6. **Week 5**: Testing and refinement
7. **Week 6**: Production deployment

---

**Last Updated**: Implementation foundations complete
**Status**: Ready for Phase 2
