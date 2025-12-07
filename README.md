# Aptitude Master - Android App

An Android application for practicing and mastering aptitude concepts including Quantitative Aptitude, Logical Reasoning, Verbal Ability, and Data Interpretation.

## Features

- **4 Main Categories:**
  - Quantitative Aptitude (Numbers, Algebra, Geometry)
  - Logical Reasoning (Patterns, Sequences, Logic)
  - Verbal Ability (Grammar, Vocabulary, Comprehension)
  - Data Interpretation (Charts, Graphs, Tables)

- **Interactive Quiz System:**
  - Multiple choice questions
  - Navigate between questions
  - Score tracking
  - Results summary

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 8 or higher
- Android SDK (API 24 minimum, API 34 target)
- Gradle 8.1.0 or later

## First Time Setup

1. Open the project in Android Studio
2. Android Studio will automatically:
   - Download Gradle wrapper files
   - Generate app icon resources (if missing)
   - Sync project dependencies
3. Wait for the Gradle sync to complete before building

## Building the APK

### Using Android Studio:

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to this directory and select it
4. Wait for Gradle sync to complete
5. Go to `Build > Build Bundle(s) / APK(s) > Build APK(s)`
6. The APK will be generated in `app/build/outputs/apk/debug/app-debug.apk`

### Using Command Line:

1. Make sure you have Android SDK and Gradle installed
2. Navigate to the project directory
3. Run:
   ```bash
   ./gradlew assembleDebug
   ```
   (On Windows: `gradlew.bat assembleDebug`)
4. The APK will be in `app/build/outputs/apk/debug/app-debug.apk`

### Building Release APK:

For a release APK (signed and optimized):

1. In Android Studio: `Build > Generate Signed Bundle / APK`
2. Or via command line: `./gradlew assembleRelease`

## Project Structure

```
AptitudeApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/aptitude/app/
│   │       │   ├── MainActivity.kt          # Main screen with categories
│   │       │   ├── CategoryActivity.kt      # Category details screen
│   │       │   ├── QuizActivity.kt          # Quiz interface
│   │       │   ├── CategoryAdapter.kt       # RecyclerView adapter
│   │       │   ├── Question.kt              # Question data model
│   │       │   ├── AptitudeCategory.kt       # Category data model
│   │       │   └── QuestionRepository.kt    # Question data source
│   │       ├── res/
│   │       │   ├── layout/                  # XML layouts
│   │       │   ├── values/                  # Strings, colors, themes
│   │       │   └── mipmap/                  # App icons
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## Adding More Questions

Edit `QuestionRepository.kt` and add questions to the respective category methods:
- `getQuantitativeQuestions()`
- `getLogicalReasoningQuestions()`
- `getVerbalQuestions()`
- `getDataInterpretationQuestions()`

## Installation

1. Enable "Install from Unknown Sources" on your Android device
2. Transfer the APK to your device
3. Open the APK file and install

## License

This project is open source and available for educational purposes.

