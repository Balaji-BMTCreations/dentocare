# Dentocare - Architecture Documentation

## Architecture Pattern: MVVM (Model-View-ViewModel) with Clean Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                         Presentation                         │
│  ┌────────────┐  ┌────────────┐  ┌────────────┐            │
│  │   Screens  │  │ ViewModels │  │   UI State │            │
│  └────────────┘  └────────────┘  └────────────┘            │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                         Domain                               │
│  ┌────────────┐  ┌────────────┐  ┌────────────┐            │
│  │  Use Cases │  │   Models   │  │ Interfaces │            │
│  └────────────┘  └────────────┘  └────────────┘            │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                          Data                                │
│  ┌────────────┐  ┌────────────┐  ┌────────────┐            │
│  │Repositories│  │  Data Src  │  │   Network  │            │
│  └────────────┘  └────────────┘  └────────────┘            │
└─────────────────────────────────────────────────────────────┘
```

## Package Structure

```
com.bmtcreations.dentocare/
├── data/
│   ├── local/
│   │   ├── dao/                    # Room DAOs
│   │   ├── database/               # Database instances
│   │   └── preferences/            # DataStore preferences
│   ├── remote/
│   │   ├── api/                    # Retrofit API interfaces
│   │   ├── dto/                    # Data Transfer Objects
│   │   └── firebase/               # Firebase services
│   ├── repository/                 # Repository implementations
│   └── model/                      # Data models
│
├── domain/
│   ├── model/                      # Domain models
│   ├── repository/                 # Repository interfaces
│   └── usecase/                    # Business logic use cases
│
├── presentation/
│   ├── navigation/                 # Navigation setup
│   ├── screens/
│   │   ├── auth/
│   │   │   ├── login/
│   │   │   ├── register/
│   │   │   └── otp/
│   │   ├── onboarding/
│   │   │   ├── patient/
│   │   │   └── doctor/
│   │   ├── home/
│   │   │   ├── patient/
│   │   │   └── doctor/
│   │   ├── appointment/
│   │   │   ├── booking/
│   │   │   ├── schedule/
│   │   │   └── details/
│   │   ├── consultation/
│   │   │   ├── video/
│   │   │   └── prescription/
│   │   ├── profile/
│   │   ├── payment/
│   │   └── legal/
│   │       ├── consent/
│   │       ├── terms/
│   │       └── privacy/
│   ├── viewmodel/                  # ViewModels
│   ├── components/                 # Reusable UI components
│   └── theme/                      # Theme, colors, typography
│
├── util/
│   ├── Constants.kt                # App constants
│   ├── NetworkResult.kt            # Network response wrapper
│   ├── Resource.kt                 # Generic resource wrapper
│   ├── Extensions.kt               # Extension functions
│   └── Validators.kt               # Input validators
│
└── di/                             # Dependency injection (if using Hilt/Koin)
```

## Core Components

### 1. Data Layer

#### Models
- **User**: Patient/Doctor common fields
- **Patient**: Patient-specific data
- **Doctor**: Doctor profile with verification status
- **Appointment**: Appointment details
- **TimeSlot**: Available time slots
- **Consultation**: Consultation session details
- **Prescription**: Digital prescription
- **Payment**: Payment transaction
- **LegalConsent**: User consent records

#### Repositories
- **AuthRepository**: Authentication operations
- **UserRepository**: User profile management
- **DoctorRepository**: Doctor-specific operations
- **AppointmentRepository**: Appointment scheduling
- **ConsultationRepository**: Consultation management
- **PaymentRepository**: Payment processing
- **CalendarRepository**: Google Calendar integration
- **NotificationRepository**: SMS/Email/Push notifications

### 2. Domain Layer

#### Use Cases
- **AuthUseCases**: Login, register, verify OTP
- **DoctorVerificationUseCase**: Document verification
- **BookAppointmentUseCase**: Appointment booking flow
- **ScheduleCalendarEventUseCase**: Google Calendar integration
- **ProcessPaymentUseCase**: Payment processing
- **SendNotificationUseCase**: Multi-channel notifications
- **ManageConsentUseCase**: Legal consent management

### 3. Presentation Layer

#### ViewModels
- **AuthViewModel**: Authentication state
- **OnboardingViewModel**: Onboarding flow
- **HomeViewModel**: Home screen data
- **AppointmentViewModel**: Appointment booking
- **DoctorListViewModel**: Doctor discovery
- **ConsultationViewModel**: Video consultation
- **PaymentViewModel**: Payment processing
- **ProfileViewModel**: User profile

#### UI States
```kotlin
sealed class UiState<out T> {
    object Idle : UiState<Nothing>()
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}
```

## Navigation Flow

```
Splash Screen
    ↓
Onboarding (First time users)
    ↓
Login/Register
    ↓
OTP Verification
    ↓
├─ Patient Flow
│   ↓
│   Patient Home
│   ↓
│   Doctor Discovery
│   ↓
│   Doctor Profile
│   ↓
│   Legal Consent
│   ↓
│   Time Slot Selection
│   ↓
│   Payment
│   ↓
│   Booking Confirmation
│   ↓
│   Video Consultation
│
└─ Doctor Flow
    ↓
    Document Upload
    ↓
    Verification Pending
    ↓
    Doctor Home
    ↓
    Manage Schedule
    ↓
    Appointment List
    ↓
    Video Consultation
    ↓
    Create Prescription
```

## Key Technologies

### Authentication
- Firebase Authentication
- SMS OTP via Firebase Phone Auth
- Email OTP via Firebase

### Database
- **Primary**: Cloud Firestore
- **Local Cache**: Room Database
- **Preferences**: DataStore

### APIs & Services
- **Google Calendar API**: Event creation, Meet link generation
- **Razorpay API**: Payment processing
- **SMS API**: Twilio/MSG91 for doctor notifications
- **Firebase Cloud Messaging**: Push notifications

### Security
- SSL/TLS for all network calls
- AES-256 encryption for sensitive data
- JWT tokens for API authentication
- Secure storage for credentials

## State Management

### ViewModel State
```kotlin
data class AppointmentBookingState(
    val selectedDoctor: Doctor? = null,
    val selectedDate: LocalDate? = null,
    val selectedTimeSlot: TimeSlot? = null,
    val availableSlots: List<TimeSlot> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val consentGiven: Boolean = false,
    val paymentStatus: PaymentStatus = PaymentStatus.Pending
)
```

## Error Handling

### Network Errors
- Connection timeout
- No internet connection
- Server errors (4xx, 5xx)
- API rate limiting

### Business Logic Errors
- Invalid OTP
- Insufficient balance
- Slot already booked
- Doctor unavailable
- Document verification failed

### User Input Errors
- Invalid email/phone format
- Weak password
- Missing required fields
- Invalid file format/size

## Testing Strategy

### Unit Tests
- ViewModels
- Use Cases
- Repositories
- Validators

### Integration Tests
- API calls
- Database operations
- Payment flows

### UI Tests
- Navigation flows
- Form validations
- Button interactions

## Performance Considerations

- **Image Optimization**: WebP format, lazy loading
- **Data Caching**: Room for offline support
- **Pagination**: For doctor lists, appointment history
- **Background Tasks**: WorkManager for scheduled tasks
- **Memory Management**: ViewModelScope for coroutines

## Accessibility

- **Content Descriptions**: All UI elements
- **Text Scaling**: Support for large text
- **Color Contrast**: WCAG AA compliance
- **Touch Targets**: Minimum 48dp
- **Screen Reader**: TalkBack support

## Analytics & Monitoring

- Firebase Analytics for user behavior
- Crashlytics for crash reporting
- Custom events for key user actions
- Performance monitoring

## Future Scalability

- Modularization (feature modules)
- Multi-language support
- Multiple payment gateways
- Health records integration
- AI symptom checker
- Video recording (for medical records)
