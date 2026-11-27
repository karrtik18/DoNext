# DoNext - Android Task Management App

![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-SDK%2034-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange?style=for-the-badge)
![Database](https://img.shields.io/badge/Database-Room%20SQLite-4285F4?style=for-the-badge&logo=sqlite&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

**DoNext** is a native Android task management application built in Kotlin. Engineered following Google's official **MVVM (Model-View-ViewModel)** architectural recommendations, the app leverages **Room Database**, **Kotlin Coroutines**, and **Android Jetpack** components to deliver a responsive, offline-first task tracking experience.

---

## 🏗️ Architecture & Data Flow

The project follows a strict separation of concerns utilizing the Repository Pattern:

```mermaid
flowchart TD
    A[View: MainActivity / Dialog] -->|Observes LiveData / Dispatches Events| B[ViewModel: MainViewModel]
    B -->|Calls Coroutine Suspend Functions| C[Repository: ToDoRepository]
    C -->|Executes Async Queries| D[Room DAO: ToDoDao]
    D -->|Persists & Reads Data| E[(SQLite: ToDoDatabase)]
```

---

## 🚀 Core Features

### 1. Complete Task Lifecycle (CRUD)
- **Create**: Add new tasks complete with **Title**, **Description**, **Due Date** (via Material Date Picker), and **Priority Level** (*High*, *Medium*, *Low*).
- **Read**: Live observable task list populated dynamically via Room and LiveData.
- **Update**: In-place editing of task parameters, dates, and priorities with pre-filled validation dialogs.
- **Delete**: Instant deletion of completed or obsolete items from local storage.

### 2. Search & Dynamic Filtering
- **Real-time Search**: Live text watcher filtering tasks instantaneously as the user types in the search query.
- **Priority Indicators**: Distinct visual color badges and sorting capabilities for High, Medium, and Low urgency tasks.

### 3. Local Data Storage & Concurrency
- **Room Database**: Offline persistence backed by SQLite with an optimized table schema (`todo_table`).
- **Asynchronous Coroutines**: All database I/O runs asynchronously off the main UI thread via `Dispatchers.IO`, ensuring 60 FPS UI performance.

### 4. UI/UX & Quality
- **Material 3 Design**: Built using `TextInputLayout`, `CardView`, and interactive bottom/dialog surfaces.
- **Efficient Recycling**: Smooth scrolling with `RecyclerView` leveraging custom item view holders.
- **Input Validation**: Safeguards preventing empty task submissions and malformed inputs.

---

## 🛠️ Tech Stack & Jetpack Libraries

| Component | Library / Tool | Purpose |
| :--- | :--- | :--- |
| **Language** | Kotlin 1.9 | Modern, safe Android programming |
| **Architecture** | MVVM + Repository Pattern | Clean separation of business logic and UI |
| **Persistence** | Room (`androidx.room:room-runtime:2.6.1`) | Local SQLite abstraction & schema mapping |
| **Concurrency** | Coroutines (`kotlinx-coroutines-android`) | Non-blocking asynchronous database operations |
| **Lifecycle** | ViewModel & LiveData | Lifecycle-aware reactive state management |
| **View Binding** | Android ViewBinding | Type-safe view references without `findViewById` |
| **UI Components** | Google Material 3 (`com.google.android.material`) | Modern inputs, dialogs, and date pickers |

---

## 📦 Getting Started

### Prerequisites
- **Android Studio**: Iguana (2023.2.1) or newer
- **JDK**: Java 17+
- **Min SDK**: API 24 (Android 7.0 Nougat)
- **Target SDK**: API 34 (Android 14)

### Installation
```bash
# 1. Clone the repository
git clone https://github.com/karrtik18/DoNext.git

# 2. Open in Android Studio
cd DoNext
```
Sync project with Gradle files and run on an emulator or physical Android device.

---

## 📄 License
This project is licensed under the [MIT License](LICENSE).
