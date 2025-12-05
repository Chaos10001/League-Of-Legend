# League of Legends App

A modern Android application built with Jetpack Compose that displays information about League of Legends champions.

## Features

*   **Champion List:** Browse a comprehensive list of League of Legends champions.
*   **Champion Details:** View detailed information about specific champions, including their spells and passives.
*   **Search:** Filter champions by name.

## Tech Stack

*   **Language:** Kotlin
*   **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
*   **Architecture:** MVVM (Model-View-ViewModel) with Clean Architecture principles
*   **Dependency Injection:** [Hilt](https://dagger.dev/hilt/)
*   **Navigation:** [Navigation Compose](https://developer.android.com/guide/navigation/navigation-compose)
*   **Networking:** [Ktor](https://ktor.io/)
*   **Network Response Handling:** [Sandwich](https://github.com/skydoves/sandwich)
*   **Image Loading:** [Coil](https://coil-kt.github.io/coil/)
*   **Serialization:** [Kotlin Serialization](https://github.com/Kotlin/kotlinx.serialization)

## Architecture

The application follows a clean architecture approach, separating concerns into:

*   **UI Layer:** Composable functions and ViewModels.
*   **Domain Layer:** Business logic, Use Cases, and Models.
*   **Data Layer:** Repositories and Data Sources.

## Setup

1.  Clone the repository.
2.  Open the project in Android Studio.
3.  Sync Gradle files.
4.  Run the application on an emulator or physical device.

---
*Disclaimer: This project is not affiliated with Riot Games.*
