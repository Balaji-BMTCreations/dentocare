# DentoCare - Dental Tele-Consultation App

A comprehensive dental tele-consultation mobile application connecting patients with verified dental professionals in India. Built with modern Android development practices and strict compliance with Indian telemedicine regulations.

## 🎯 Project Overview

DentoCare enables secure, paid dental consultations via video calls, integrating seamlessly with Google Calendar and Meet. The platform ensures legal compliance with the **Telemedicine Practice Guidelines 2020** and the **DPDP Act 2023**.

### Key Features

- **Patient Registration**: Secure sign-up with OTP verification (SMS & Email)
- **Doctor Onboarding**: Document verification system for dental professionals
- **Smart Scheduling**: Google Calendar integration with automatic Meet link generation
- **Secure Payments**: Razorpay integration for ₹249 consultation fee
- **Video Consultations**: Encrypted video calls via Google Meet
- **Legal Compliance**: Built-in consent management and legal disclaimers
- **Digital Prescriptions**: Telemedicine-compliant prescription system
- **Real-time Notifications**: SMS alerts to doctors on booking

## 🏗️ Architecture

The app follows **Clean Architecture** with **MVVM** pattern:

```
Presentation Layer (UI + ViewModels)
    ↓
Domain Layer (Use Cases + Models)
    ↓
Data Layer (Repositories + Data Sources)
```

### Technology Stack

**Frontend:**
- Jetpack Compose (Material Design 3)
- Navigation Component
- Kotlin Coroutines & Flow

**Backend & Services:**
- Firebase (Auth, Firestore, Storage, Analytics, FCM)
- Google Calendar API
- Google Meet integration

**Payments & Notifications:**
- Razorpay SDK
- SMS Gateway (Twilio/MSG91)
- Firebase Cloud Messaging

**Local Storage:**
- Room Database
- DataStore (Preferences)

## 📋 Prerequisites

Before building the project, ensure you have:

1. **Android Studio** Hedgehog | 2023.1.1 or newer
2. **JDK 17** or higher
3. **Android SDK** with API 26+ (minimum) and API 36 (target)
4. **Firebase Project** set up
5. **Google Cloud Project** with Calendar API enabled
6. **Razorpay Account** (for payments)
7. **SMS Gateway Account** (Twilio/MSG91)

## 🚀 Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/dentocare.git
cd dentocare
```

### 2. Firebase Setup

1. Create a Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app to your Firebase project
3. Download `google-services.json`
4. Place it in `app/` directory
5. Enable the following services:
   - Firebase Authentication (Phone & Email)
   - Cloud Firestore
   - Cloud Storage
   - Firebase Cloud Messaging
   - Firebase Analytics

### 3. Google Calendar API Setup

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Enable Google Calendar API
3. Create OAuth 2.0 credentials
4. Download `credentials.json` and add to project
5. Add authorized redirect URIs

### 4. Razorpay Setup

1. Sign up at [Razorpay Dashboard](https://dashboard.razorpay.com/)
2. Get your API Key ID and Secret
3. Add to `local.properties`:

```properties
razorpay.key.id=YOUR_KEY_ID
razorpay.key.secret=YOUR_KEY_SECRET
```

### 5. SMS Gateway Setup

1. Sign up for Twilio or MSG91
2. Get API credentials
3. Add to `local.properties`:

```properties
sms.api.key=YOUR_SMS_API_KEY
sms.sender.id=DENTOCARE
```

### 6. Update Constants

Edit `app/src/main/java/com/bmtcreations/dentocare/util/Constants.kt`:

```kotlin
const val RAZORPAY_KEY_ID = "YOUR_RAZORPAY_KEY_ID"
const val SMS_API_KEY = "YOUR_SMS_API_KEY"
```

### 7. Build the Project

```bash
./gradlew build
```

## 📱 Running the App

### Option 1: Android Emulator

1. Open Android Studio
2. Create/Start an AVD (API 26+)
3. Click Run or press `Shift + F10`

### Option 2: Physical Device

1. Enable Developer Options on your Android device
2. Enable USB Debugging
3. Connect via USB
4. Select your device and click Run

## 📁 Project Structure

```
app/src/main/java/com/bmtcreations/dentocare/
├── data/
│   ├── model/          # Data models (User, Doctor, Appointment, etc.)
│   ├── repository/     # Repository implementations
│   └── remote/         # Firebase & API services
├── domain/
│   ├── model/          # Domain models
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Business logic use cases
├── presentation/
│   ├── screens/        # UI screens
│   │   ├── auth/       # Authentication screens
│   │   ├── onboarding/ # Onboarding flows
│   │   ├── home/       # Home screens
│   │   ├── appointment/# Booking & scheduling
│   │   ├── consultation/# Video consultation
│   │   └── legal/      # Consent & legal screens
│   ├── navigation/     # Navigation setup
│   ├── viewmodel/      # ViewModels
│   └── components/     # Reusable UI components
├── util/               # Utilities, extensions, validators
└── ui/theme/           # App theme & styling
```

## 🔐 Security & Compliance

### Legal Compliance

✅ Telemedicine Practice Guidelines 2020 (NMC)  
✅ Digital Personal Data Protection Act 2023  
✅ Explicit patient consent mechanism  
✅ Emergency disclaimer  
✅ Prescription guidelines  

### Security Features

- End-to-end encryption for video calls
- AES-256 encryption for stored data
- JWT tokens for API authentication
- Secure storage for credentials
- SSL/TLS for all network calls

## 📊 Key Flows

### Patient Flow

1. Register/Login → OTP Verification
2. Browse Doctors
3. View Doctor Profile
4. Accept Legal Consent
5. Select Time Slot
6. Make Payment (₹249)
7. Receive Calendar Invite
8. Join Video Consultation
9. Receive Digital Prescription

### Doctor Flow

1. Register → Upload Documents
2. Wait for Verification
3. Set Availability Schedule
4. Receive Booking Notification (SMS)
5. Join Video Consultation
6. Create Digital Prescription

## 🧪 Testing

### Run Unit Tests

```bash
./gradlew test
```

### Run Instrumented Tests

```bash
./gradlew connectedAndroidTest
```

## 📈 Development Status

### Completed ✅

- [x] Project setup and architecture
- [x] Data models and entities
- [x] Utility classes and validators
- [x] Navigation structure
- [x] Theme and UI foundation
- [x] Dependencies configuration

### In Progress 🚧

- [ ] Authentication screens
- [ ] Firebase integration
- [ ] Doctor onboarding flow
- [ ] Appointment booking system
- [ ] Payment integration
- [ ] Google Calendar integration
- [ ] SMS notifications
- [ ] Video consultation
- [ ] Prescription management

### Planned 📋

- [ ] Admin panel for verification
- [ ] Analytics dashboard
- [ ] Push notifications
- [ ] Offline mode
- [ ] Multi-language support
- [ ] Health records integration

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is proprietary. All rights reserved.

## 👥 Team

- **Developer**: [Your Name]
- **Project Manager**: [PM Name]
- **UI/UX Designer**: [Designer Name]

## 📞 Support

For issues and queries:
- Email: support@dentocare.app
- Phone: +91-XXXXX-XXXXX

## 📚 Documentation

- [Architecture Guide](ARCHITECTURE.md)
- [Project Requirements](PROJECT_REQUIREMENTS.md)
- [API Documentation](docs/API.md) (Coming soon)
- [User Guide](docs/USER_GUIDE.md) (Coming soon)

## 🔄 Version History

### v1.0.0 (In Development)
- Initial project setup
- Core architecture implementation
- Data models and utilities
- Navigation structure

---

**Note**: This is a healthcare application. Please ensure all features comply with local regulations and medical guidelines before deployment.
