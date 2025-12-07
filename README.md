# GestionNotesApp

## Overview

GestionNotesApp is a simple Android application designed for managing academic subjects and their corresponding grades. It provides a straightforward user interface to add subjects, view them in a list, and add individual grades to each subject.

The application is built entirely with Kotlin and utilizes standard Android SDK components. Data persistence is handled locally on the device using `SharedPreferences`, where the subjects and grades are stored in a JSON format.

## Features

*   **Add Subjects:** Users can add new academic subjects.
*   **View Subjects:** A list of all created subjects is displayed on the main screen.
*   **View Subject Details:** Tapping on a subject navigates to a details screen showing all grades for that subject.
*   **Add Grades:** Users can add new numerical grades to any subject.
*   **Local Data Persistence:** All data is saved on the device, ensuring it's available across app launches.

## Technologies Used

*   **Language:** [Kotlin](https://kotlinlang.org/)
*   **Framework:** Native Android SDK
*   **UI Components:**
    *   Activities
    *   RecyclerView for displaying lists
    *   ViewBinding
*   **Data Storage:** SharedPreferences

## How to Build and Run

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    ```
2.  **Open in Android Studio:**
    Open the project in the latest stable version of Android Studio.
3.  **Sync Gradle:**
    Let Android Studio sync the project and download the required dependencies.
4.  **Run the app:**
    Select an emulator or a physical device and click the "Run" button. The app will build and install.
