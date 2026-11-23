# PharmaCare / Application_Pharma Project Documentation

## 1. Project Overview

This project is an Android mobile application built in Kotlin using Jetpack Compose. It is designed to provide a simple medicine lookup and support experience for users.

The app allows users to:
- log in with Firebase authentication or a local SQLite fallback database
- browse a medicine list and search by name
- search a medicine by symptoms like fever, pain, allergy, or infection
- view medicine details and caution information
- contact support from the app
- log out securely

The application is organized around a single `MainActivity.kt` file containing the database logic, authentication, repository data, navigation, and all UI screens.

---

## 2. Project Structure

```text
Application_Pharma/
├── app/
│   ├── build.gradle.kts
│   ├── google-services.json
│   ├── proguard-rules.pro
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/
│           │   └── uk/ac/tees/mad/simpleapp/
│           │       ├── MainActivity.kt
│           │       ├── AppNavigation.kt
│           │       ├── LoginScreen.kt
│           │       ├── HomeScreen.kt
│           │       ├── SearchByNameScreen.kt
│           │       ├── SearchBySymptomsScreen.kt
│           │       ├── DetailsScreen.kt
│           │       ├── ContactSupportScreen.kt
│           │       └── Theme.kt
│           └── res/
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── Instructions.txt
├── local.properties
├── Project_Documentation.md
└── document/
    └── project reports and sprint documents
```

---

## 3. Technologies and Libraries Used

### Core technologies
- Kotlin
- Android SDK
- Jetpack Compose
- Material 3
- Android Navigation Compose

### External / platform libraries
- Firebase Authentication (`firebase-auth-ktx`)
- Firebase Firestore (`firebase-firestore-ktx`)
- Google Services plugin for Firebase integration
- AndroidX Activity Compose
- AndroidX Lifecycle Runtime + ViewModel Compose
- SQLite (built-in Android database API)

### Build and tooling
- Gradle Kotlin DSL
- Android Gradle Plugin 8.5.2
- Kotlin Plugin 1.9.24
- Firebase Gradle plugin 4.4.2
- Java 17 target

### References / frameworks used in code
- `androidx.compose.*` for all screen composition and styling
- `androidx.navigation.compose.*` for route-based navigation
- `com.google.firebase.auth.FirebaseAuth` for login management
- `android.database.sqlite.SQLiteOpenHelper` for local offline account validation
- `android.content.ContentValues` for inserting local database rows

---

## 4. Application Architecture

The app follows a cleaner layered structure after final refinement:

1. `MainActivity` as the app entry point and session launcher.
2. `AppNavigation` for route-based navigation.
3. `AppAuthManager` for authentication management.
4. `LocalUserDatabaseHelper` for local SQLite-based login validation.
5. `MedicineRepository` for static medicine data and symptom matching.
6. Separate screen files for `Login`, `Home`, `Search`, `Details`, and `Contact`.
7. `Theme.kt` for app-wide Compose theme configuration.

The project is now organized as a modular Compose app, with logic separated into multiple Kotlin files while still remaining lightweight and suitable for a demo/prototype project.

---

## 5. Classes and Their Responsibilities

### `MainActivity`
Purpose:
- Launches the app and sets the Compose content.
- Creates the authentication manager instance.
- Hosts the app theme.
- Starts the navigation graph using `AppNavigation(authManager)`.

### `AppNavigation`
Purpose:
- Central navigation controller for the app.
- Handles routes:
  - `login`
  - `home`
  - `search_name`
  - `search_symptoms`
  - `details/{medicineName}`
  - `contact`

### `Theme.kt`
Purpose:
- Holds reusable app theme definitions and design colors.
- Keeps styling centralized for a cleaner presentation.

### `LoginScreen`
Purpose:
- Handles email and password input.
- Calls `authManager.login(...)`.
- Displays validation and success/error state.

### `HomeScreen`
Purpose:
- Displays the main dashboard after login.
- Provides access to search, support, and logout actions.

### `SearchByNameScreen`
Purpose:
- Allows a user to search medicine by name.
- Displays suggestions from `MedicineRepository.suggestions()`.

### `SearchBySymptomsScreen`
Purpose:
- Accepts symptom descriptions and finds a probable medicine match.

### `DetailsScreen`
Purpose:
- Displays all details for a selected medication.
- Shows name, type, description, usage instructions, and cautions.

### `ContactSupportScreen`
Purpose:
- Displays support contact details such as phone, email, WhatsApp, and office hours.

---

## 6. Screen Flow Summary

```text
MainActivity
  -> SimpleAppTheme
     -> AppNavigation(authManager)
        -> login screen
        -> home screen
        -> name search screen
        -> symptom search screen
        -> details screen
        -> contact screen
```

This structure reflects the latest project organization and is better suited for presentation and review.

---

## 7. UI Composable Functions

### `LoginScreen(authManager: AppAuthManager, onLoginSuccess: () -> Unit)`
Purpose:
- Displays email/password inputs and login button.

Behavior:
- stores email and password in Compose state
- validates login inputs
- calls `authManager.login(...)`
- on success:
  - shows Toast: "Login successful"
  - triggers `onLoginSuccess()`
- on failure:
  - displays the returned error message

This is the primary authentication UI.

---

### `HomeScreen(...)`
Purpose:
- Main dashboard after login.

Actions:
- `onContactSupport`: opens support screen
- `onSearchByName`: opens medicine-by-name search
- `onSearchBySymptoms`: opens symptom-based search
- `onLogout`: logs the user out and returns to login

---

### `HomeOptionCard(title: String, subtitle: String, color: Color, onClick: () -> Unit)`
Purpose:
- Reusable card UI for each home menu option.
- Provides click behavior and visual styling.

---

### `SearchByNameScreen(onSearch: (String) -> Unit, onBack: () -> Unit)`
Purpose:
- Lets the user search for medicine by exact or partial name.

Behavior:
- user enters query text
- button calls `onSearch(query.trim())`
- suggestion list is displayed using `MedicineRepository.suggestions()`

---

### `SearchBySymptomsScreen(onSearch: (String) -> Unit, onBack: () -> Unit)`
Purpose:
- Lets the user describe symptoms to find a related medicine.

Behavior:
- text field accepts symptom description
- button triggers `onSearch(symptom)`
- content includes example symptom prompts

---

### `DetailsScreen(medicine: MedicineInfo, onContactSupport: () -> Unit, onBack: () -> Unit)`
Purpose:
- Shows the detailed medicine profile.

Display sections:
- medicine name
- medicine type
- description
- condition used for
- how to use
- caution

This screen is the main information page displayed after a search result is found.

---

### `DetailSection(title: String, value: String)`
Purpose:
- A reusable section block used inside `DetailsScreen`.
- Displays a title and multi-line value in a styled layout.

---

### `ContactSupportScreen(onBack: () -> Unit)`
Purpose:
- Shows support contact information.

Contact cards displayed:
- Phone
- Email
- WhatsApp
- Office Hours

---

### `ContactCard(title: String, value: String)`
Purpose:
- Reusable UI card for each support field.

---

### `SimpleAppTheme(content: @Composable () -> Unit)`
Purpose:
- Top-level theme container.
- Wraps content with `MaterialTheme`.

---

## 8. Function/Call Relationships Summary

### Login flow
```text
MainActivity.onCreate()
  -> setContent
     -> AppNavigation(authManager)
        -> startDestination = if (loggedIn) "home" else "login"
           -> LoginScreen
              -> authManager.login(email, password)
                 -> FirebaseAuth or SQLite validation
                 -> onLoginSuccess() callback
                    -> navController.navigate("home")
```

### Medicine search by name flow
```text
SearchByNameScreen
  -> onSearch(query)
     -> MedicineRepository.searchByName(query)
        -> if found, navigate to details/{medicineName}
        -> else, navigate to generic fallback medical details
```

### Medicine search by symptoms flow
```text
SearchBySymptomsScreen
  -> onSearch(symptomText)
     -> MedicineRepository.searchBySymptoms(symptomText)
        -> route to medicine-specific details screen
```

### Logout flow
```text
HomeScreen
  -> onLogout
     -> authManager.logout()
        -> firebaseAuth.signOut()
        -> clear SharedPreferences
     -> navController.navigate("login")
```

---

## 9. Data Model Summary

The application uses a static medicine repository rather than a backend API. The data is hardcoded in `MedicineRepository` as `MedicineInfo` objects.

Medicine entries included:
- Paracetamol
- Ibuprofen
- Amoxicillin
- Cetirizine

Each object contains the name, medicine category, description, usage instructions, caution guidance, and color code.

---

## 10. Dependency and Security Notes

### Authentication
- Firebase Authentication is used when available.
- Local SQLite authentication is used as backup/fallback.
- SharedPreferences stores local login state.

### Security
- Passwords are stored in SQLite as plain text in the local database helper.
- This is acceptable for a demo app but not production-grade for real user data.

### Production readiness improvement
The app could be improved by:
- hashing passwords with `bcrypt`, `PBKDF2`, or Android Keystore-backed encryption
- depending entirely on secure backend authentication
- using Room database instead of raw SQLite
- removing hardcoded demo credentials from production code

---

## 11. App Purpose

This project is a demonstration application for medicine information access and healthcare support. It combines:
- UI navigation
- medicine lookup logic
- user login
- database-backed local authentication
- Firebase integration readiness

It is a good proof-of-concept app for a pharmacy or health assistance workflow.

---

## 12. Short Conclusion

The app is a single-file Kotlin Compose Android application that centralizes most logic into `MainActivity.kt`. It combines:
- local SQLite login management
- Firebase Authentication fallback
- medicine search repository
- Compose UI screens
- navigation routing

This gives a simple but functional medicine support app structure suitable for an academic project or early prototype.
