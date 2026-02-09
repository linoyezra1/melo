# Setup Guide for מלו (Melo) App

## Quick Start

### 1. Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24 or higher
- Google Maps API Key

### 2. Get Google Maps API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Enable **Maps SDK for Android**
4. Create credentials (API Key)
5. Restrict the API key to Android apps (optional but recommended)
6. Copy your API key

### 3. Configure API Key

Edit `app/src/main/res/values/strings.xml` and replace `YOUR_GOOGLE_MAPS_API_KEY` with your actual API key:

```xml
<string name="google_maps_key">YOUR_ACTUAL_API_KEY_HERE</string>
```

### 4. Build and Run

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Connect an Android device or start an emulator
4. Click Run (▶️) or press `Shift+F10`

## Project Structure

```
melo/
├── app/
│   ├── build.gradle.kts          # App-level dependencies
│   ├── src/main/
│   │   ├── AndroidManifest.xml    # App configuration
│   │   ├── java/com/melo/app/
│   │   │   ├── data/
│   │   │   │   ├── model/         # Route, Stop models
│   │   │   │   └── MockData.kt    # Hebrew mock data
│   │   │   ├── ui/
│   │   │   │   ├── navigation/    # Navigation setup
│   │   │   │   ├── screens/       # All UI screens
│   │   │   │   ├── theme/         # Material 3 theme
│   │   │   │   └── viewmodel/     # MVVM ViewModels
│   │   │   ├── MainActivity.kt    # Entry point
│   │   │   └── MeloApplication.kt # Application class
│   │   └── res/
│   │       └── values/
│   │           └── strings.xml    # Strings (including Maps API key)
│   └── proguard-rules.pro
├── build.gradle.kts               # Project-level config
├── settings.gradle.kts             # Project settings
└── gradle.properties              # Gradle properties
```

## Features Implemented

✅ **Home Screen (Discover)**
- Hebrew header: "שבא לך לעשות היום?"
- Categories horizontal scroll
- Popular routes carousel
- Full routes list with large cards

✅ **Route Details Screen**
- Hero image
- Route information
- Info chips (duration, free/paid, stroller-friendly)
- Google Maps button
- RTL timeline with stops
- Navigation to each stop

✅ **Map Screen**
- Google Maps integration
- Route markers
- Polyline connecting stops
- Navigation support

✅ **RTL Support**
- All layouts use start/end
- Hebrew text throughout
- Timeline flows correctly in RTL
- Natural Hebrew UI

✅ **Design**
- Watermelon color palette (red, green, dark)
- Material 3 components
- Large images
- Rounded cards
- Generous spacing

## Mock Data

The app includes 5 Hebrew routes:
1. ערב יין עם חברות (Wine evening with friends)
2. שבת משפחתית קלילה (Easy family Saturday)
3. דייט שקיעה וקפה (Sunset and coffee date)
4. יום טבע עם עגלת קפה (Nature day with coffee stroller)
5. ערב ביתי מושלם (Perfect home evening)

## Troubleshooting

### Maps not showing?
- Verify API key is correct in `strings.xml`
- Check that Maps SDK for Android is enabled in Google Cloud Console
- Ensure device/emulator has internet connection

### RTL not working?
- Check device language is set to Hebrew
- Verify `android:supportsRtl="true"` in AndroidManifest
- Ensure all layouts use `start`/`end` instead of `left`/`right`

### Build errors?
- Sync Gradle files: `File > Sync Project with Gradle Files`
- Invalidate caches: `File > Invalidate Caches...`
- Clean project: `Build > Clean Project`

## Next Steps (Future Features)

The architecture is prepared for:
- Firebase integration
- User authentication
- Route saving/favorites
- User reviews
- AI recommendations
- Community routes

## Support

For issues or questions, check:
- Android Studio logs
- Logcat output
- Google Maps API documentation


