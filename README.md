# DoNext - Android To-Do App (MVVM & Room)

A task management Android application built with Kotlin, following the MVVM (Model-View-ViewModel) architectural pattern and leveraging Android Jetpack components.

## ✨ Highlights
- **Architecture**: MVVM (Model-View-ViewModel) with separation of concerns.
- **Local Persistence**: Room Database for offline task storage.
- **Async Execution**: Kotlin Coroutines for asynchronous database operations.
- **Lifecycle Awareness**: LiveData & ViewModel to survive configuration changes.
- **UI Binding**: ViewBinding for type-safe layout interaction.

## 🛠️ Tech Stack & Dependencies
- **Language**: Kotlin
- **Database**: Room Persistence Library (`androidx.room`)
- **Architecture Components**:
  - ViewModel (`androidx.lifecycle:lifecycle-viewmodel-ktx`)
  - LiveData (`androidx.lifecycle:lifecycle-livedata-ktx`)
- **Concurrency**: Kotlin Coroutines (`org.jetbrains.kotlinx:kotlinx-coroutines-android`)
- **UI Components**: Material 3 Design, RecyclerView, ConstraintLayout

## 🚀 Getting Started

### Prerequisites
- Android Studio Iguana or newer
- JDK 17
- Android SDK 34 (API Level 34)

### Clone & Build
```bash
git clone https://github.com/karrtik18/DoNext.git
cd DoNext
```
Open the project in Android Studio and synchronize with Gradle files.

## 📄 License
This project is licensed under the MIT License.
