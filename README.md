# Fitness Tracker App

A simple Android fitness tracking application built with Java.

## Features

### 1. Workout Logging
- Log your daily workouts with name, duration, and calories burned
- View your complete workout history
- Data persists across app restarts

### 2. Calorie Counter
- Track total calories burned across all workouts
- Real-time calorie tracking display
- Persistent calorie data storage

### 3. Reminders
- Set daily workout reminders
- Push notifications to remind you to exercise
- Customizable reminder times

## Tech Stack

- **Language:** Java
- **Platform:** Android
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)

## Project Structure

```
app/
├── src/main/
│   ├── java/com/fitnesstracker/
│   │   ├── MainActivity.java      # Main app activity
│   │   └── ReminderReceiver.java  # Notification receiver
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml  # Main UI layout
│   │   └── values/
│   │       ├── strings.xml        # String resources
│   │       └── themes.xml         # App theme
│   └── AndroidManifest.xml        # App manifest
├── build.gradle                   # App-level build config
└── proguard-rules.pro            # ProGuard rules
```

## How to Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Connect an Android device or start an emulator
4. Click "Run" to build and deploy the app

## Permissions Required

- `SCHEDULE_EXACT_ALARM` - For setting workout reminders
- `POST_NOTIFICATIONS` - For sending reminder notifications
- `RECEIVE_BOOT_COMPLETED` - To restore reminders after device restart

## License

This project is open source and available under the MIT License.
