# EduSpark – Project 2

## Student Information

- Name: Nazif Adnin
- Matric Number: A197174
- Instructor: Dr. Norizal
- University: Universiti Kebangsaan Malaysia (UKM)
- Project: Mobile Application Development – Project 2

## Project Overview

EduSpark is an Android educational application developed to support Sustainable Development Goal 4 (SDG 4): Quality Education. The application helps students discover educational classes, manage their enrolments, explore learning resources and share educational information with other users.

Project 2 extends the original application by integrating local database storage, cloud database services, a public REST API and camera hardware functionality.

## Sustainable Development Goal

SDG 4: Quality Education

EduSpark aims to improve access to educational resources by providing a platform where students can discover learning opportunities, search for books and share useful educational information.

## Application Screens

1. Home Screen
2. Class Details Screen
3. Enrollment Screen
4. Profile Screen
5. My Enrollments Screen
6. Community Learning Screen
7. Learning Resources Screen

## Main Features

### 1. Room Database

- Stores enrolled classes locally.
- Allows students to view and remove enrolments.
- Preserves enrolment records after restarting the application.
- Supports offline access to saved enrolments.

### 2. Firebase Firestore

- Stores shared educational resources in a cloud database.
- Uses Firebase Anonymous Authentication.
- Retrieves community resources through a real-time listener.
- Allows users to delete their own shared resources.

### 3. REST API – Open Library

- Retrieves book information from the Open Library API.
- Supports searches using book titles and ISBN numbers.
- Displays book titles, authors, publication years and available ISBN information.
- Provides loading indicators and error messages.

### 4. Camera Hardware

- Uses the device camera to scan ISBN-13 barcodes.
- Implements barcode recognition using ZXing.
- Automatically searches Open Library using the scanned ISBN.
- Supports portrait-mode barcode scanning.

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Jetpack Compose | User interface development |
| Material 3 | UI components and styling |
| Navigation Compose | Screen navigation |
| ViewModel | Application state management |
| Room Database | Local data persistence |
| Firebase Firestore | Cloud database |
| Firebase Authentication | Anonymous user authentication |
| Open Library API | External educational book data |
| ZXing | ISBN barcode scanning |
| Kotlin Coroutines | Asynchronous operations |

## Application Architecture

The application uses the Model-View-ViewModel (MVVM) approach to separate user interface components, application state and data operations.

- Screens: Display the user interface.
- ViewModels: Manage application state and user actions.
- Repositories: Manage database and API operations.
- Data Models: Represent courses, books and community resources.

## Project Structure

```text
app/src/main/java/
└── com.example.a197174_nazif_drnorizal_project1/
    ├── data/
    ├── navigation/
    ├── screens/
    ├── ui/theme/
    ├── viewmodel/
    ├── MainActivity.kt
    └── PortraitCaptureActivity.kt
```

The original Project 1 package namespace is retained for compatibility, while Project 2 uses a separate application ID.

## Installation and Setup

1. Clone this repository.
2. Open the project using Android Studio.
3. Install the required Android SDK.
4. Create a Firebase project.
5. Register an Android application using the following application ID:

   `com.example.a197174_nazif_drnorizal_project2`

6. Download the Firebase `google-services.json` file.
7. Place the file inside the `app` directory.
8. Enable Anonymous Authentication in Firebase.
9. Create a Cloud Firestore database.
10. Configure Firestore security rules.
11. Sync the Gradle project.
12. Run the application using an Android emulator or physical Android device.

Minimum SDK: API 24

The Firebase configuration file is excluded from this public repository. A valid Firebase configuration is required to build and run the application.

## Firestore Security Rules

```text
rules_version = '2';

service cloud.firestore {
  match /databases/{database}/documents {
    match /community_resources/{resourceId} {
      allow read: if request.auth != null;

      allow create: if request.auth != null
        && request.resource.data.userId == request.auth.uid;

      allow update: if request.auth != null
        && resource.data.userId == request.auth.uid
        && request.resource.data.userId == resource.data.userId;

      allow delete: if request.auth != null
        && resource.data.userId == request.auth.uid;
    }
  }
}
```

## API Information

API Provider: Open Library

Base URL:

https://openlibrary.org

Example title search:

https://openlibrary.org/search.json?title=java

Example ISBN search:

https://openlibrary.org/search.json?isbn=9780134685991

## Current Limitations

- Internet access is required for Firebase and Open Library searches.
- Camera availability is required for barcode scanning.
- Book information depends on the availability of Open Library records.
- Student profile information is not permanently stored.
- Cross-device Firebase synchronisation has not been independently tested.

## Learning Outcomes

Through this project, I gained practical experience in Android application development, local and cloud database integration, REST API communication, hardware integration, application architecture and version control using Git and GitHub.

## References and Resources

- Android Developers: https://developer.android.com
- Firebase Documentation: https://firebase.google.com/docs
- Open Library API: https://openlibrary.org/developers/api
- ZXing Android Embedded: https://github.com/journeyapps/zxing-android-embedded
- United Nations SDG 4: https://sdgs.un.org/goals/goal4

## AI Acknowledgement

ChatGPT was used as a supporting tool for implementation guidance, code generation, debugging, documentation and learning explanations. The application was implemented and tested in Android Studio.

## Acknowledgement

This project was developed for academic purposes at Universiti Kebangsaan Malaysia (UKM).
