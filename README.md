# Promodo - Pomodoro Timer App

A simple and elegant Pomodoro timer app built with Jetpack Compose, following Clean Architecture principles and featuring a shadcn-inspired neutral theme.

## Features

### Timer Screen
- **Circular Progress Indicator**: Visual timer that fills up as time progresses
- **Time Display**: Shows remaining time in MM:SS format
- **Control Buttons**:
  - **Start/Pause**: Toggle timer state
  - **Restart**: Reset current timer to initial duration
  - **Next**: Switch between Focus and Break modes

### Settings Screen
- **Timer Configuration**:
  - Focus Time: 1-60 minutes (default: 25 min)
  - Break Time: 1-30 minutes (default: 5 min)
- **Appearance**:
  - Dark/Light theme toggle
- **Notifications**:
  - Sound alarm on completion
  - Custom alarm sound selection (with preview)
  - Vibration on completion

## Architecture

The app follows **Clean Architecture** pattern with three main layers:

### Data Layer (`data/`)
- `model/TimerSettings.kt`: Data model for user settings
- `repository/SettingsRepository.kt`: Handles persistence using DataStore

### Domain Layer (`domain/`)
- `model/TimerState.kt`: Timer state and mode models
- `usecase/TimerUseCase.kt`: Timer logic and countdown flow

### Presentation Layer (`presentation/`)
- `timer/`: Timer screen and ViewModel
- `settings/`: Settings screen and ViewModel
- `navigation/`: Navigation setup and routes

### UI Layer (`ui/`)
- `theme/`: Shadcn neutral color palette and Material3 theme
- `components/`: Reusable shadcn-inspired components
  - `Button.kt`: Button with variants (default, secondary, outline, ghost, destructive)
  - `Card.kt`: Card component with title and description
  - `Switch.kt`: Custom switch with label support
  - `Slider.kt`: Slider with label and value display

## Design System

The app uses a **shadcn neutral theme** with carefully crafted color palettes for both light and dark modes:

### Light Mode
- Background: `#FFFFFF`
- Foreground: `#0A0A0A`
- Primary: `#171717`
- Secondary: `#F5F5F5`
- Muted: `#737373`

### Dark Mode
- Background: `#0A0A0A`
- Foreground: `#FAFAFA`
- Primary: `#FAFAFA`
- Secondary: `#262626`
- Muted: `#A3A3A3`

## Technologies Used

- **Jetpack Compose**: Modern UI toolkit
- **Material3**: Material Design components
- **Navigation Compose**: Navigation between screens
- **DataStore**: Persistent data storage
- **Kotlin Coroutines & Flow**: Asynchronous programming
- **ViewModel**: State management
- **Clean Architecture**: Separation of concerns

## Permissions

- `VIBRATE`: Required for vibration notification on timer completion

## How to Build

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or physical device (API 21+)

## Project Structure

```
org.thebytearray.promodo/
├── data/
│   ├── model/
│   │   └── TimerSettings.kt
│   └── repository/
│       └── SettingsRepository.kt
├── domain/
│   ├── model/
│   │   └── TimerState.kt
│   └── usecase/
│       └── TimerUseCase.kt
├── presentation/
│   ├── navigation/
│   │   ├── NavGraph.kt
│   │   └── Screen.kt
│   ├── settings/
│   │   ├── SettingsScreen.kt
│   │   └── SettingsViewModel.kt
│   └── timer/
│       ├── TimerScreen.kt
│       └── TimerViewModel.kt
└── ui/
    ├── components/
    │   ├── Button.kt
    │   ├── Card.kt
    │   ├── Slider.kt
    │   └── Switch.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## License

This project is open source and available under the MIT License.

