# מלו (Melo) - Android App

A modern Android application built with Kotlin and Jetpack Compose, designed to inspire users with day plans and routes.

## Features

- **Full Hebrew (RTL) Support** - Complete right-to-left layout support
- **Modern UI** - Material 3 design with watermelon-inspired color palette
- **Route Discovery** - Browse routes by categories
- **Route Details** - Beautiful timeline view of route stops
- **Google Maps Integration** - View routes on a map with navigation

## Architecture

- **Kotlin** - Modern language features
- **Jetpack Compose** - Declarative UI
- **MVVM** - Model-View-ViewModel architecture
- **Material 3** - Latest Material Design
- **Navigation Compose** - Type-safe navigation

## Setup Instructions

### 1. Google Maps API Key

1. Get a Google Maps API key from [Google Cloud Console](https://console.cloud.google.com/)
2. Enable the following APIs:
   - Maps SDK for Android
   - Places API (optional, for future features)
3. Add your API key to `app/src/main/res/values/strings.xml`:
   ```xml
   <string name="google_maps_key">YOUR_API_KEY_HERE</string>
   ```

### 2. Build the Project

1. Open the project in Android Studio
2. Sync Gradle files
3. Build and run on an emulator or device

## Project Structure

```
app/src/main/java/com/melo/app/
├── data/
│   ├── model/          # Data models (Route, Stop)
│   └── MockData.kt     # Mock data in Hebrew
├── ui/
│   ├── navigation/     # Navigation setup
│   ├── screens/        # UI screens
│   │   ├── home/       # Home/Discover screen
│   │   ├── routedetails/ # Route details screen
│   │   └── map/        # Map screen
│   ├── theme/          # Material 3 theme
│   └── viewmodel/      # ViewModels
└── MainActivity.kt     # Main activity
```

## Color Palette

- **Watermelon Red**: Primary color (#E63946)
- **Watermelon Green**: Secondary color (#2A9D8F)
- **Watermelon Dark**: Tertiary color (#264653)
- **Background**: White (#FFFBFE)

## RTL Support

The app is fully configured for Hebrew (RTL):
- All layouts use `start`/`end` instead of `left`/`right`
- Text alignment adapts automatically
- Timeline and navigation flow correctly in RTL
- AndroidManifest includes `android:supportsRtl="true"`

## Future Features (Prepared but not implemented)

- Firebase integration
- User reviews
- Save routes
- Smart recommendations
- AI-generated plans
- Community routes

## Requirements

- Android Studio Hedgehog or later
- Min SDK: 24
- Target SDK: 34
- Kotlin 1.9.20+

## License

This project is created for demonstration purposes.


