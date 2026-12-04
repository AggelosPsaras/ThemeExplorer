# ThemeExplorer

An Android application, written in Java, that presents a themed collection of topics. The current theme is **Skyrim Dragons**. The user enters their name, chooses a topic and opens a detail screen with an image, a description and a rating option.

Developed for the course *Modern Topics in Software Technology – Mobile Software* (7th semester), Department of Informatics, University of Piraeus.

<p align="center">
  <img src="screenshots/main.png" alt="Main screen" width="280" />
  &nbsp;&nbsp;&nbsp;
  <img src="screenshots/detail.png" alt="Detail screen" width="280" />
</p>

## Features

- **Main screen:** introduction to the theme with a hero image, name input and a topic selector (Spinner)
- **Input validation:** the user can't continue without entering a name
- **Detail screen:** personalised welcome message, topic image, title and description
- **Rating:** a 5-star RatingBar that confirms the rating with a Toast message
- **Options menu:** short usage instructions and an *About* screen
- **Navigation:** Up navigation in the toolbar and back buttons on every secondary screen
- **Edge-to-edge layout** with correct system-bar insets

## Architecture

The app has three activities that pass data with explicit Intents:

| Activity | Responsibility |
|:--|:--|
| `MainActivity` | Collects the user's name and topic choice, validates input, hosts the options menu |
| `DetailActivity` | Receives `visitor_name` and `topic_index` through Intent extras and loads the matching topic from string-array resources |
| `AboutActivity` | Static information screen |

All topic content (titles, descriptions) lives in `res/values/strings.xml`. To add a new theme, you only change the resources, not the code.

## Tech Stack

- **Language:** Java 11
- **UI:** XML layouts, Material Components (MaterialToolbar, Material buttons), ConstraintLayout
- **Libraries:** AndroidX AppCompat, Activity
- **Min SDK:** 29 (Android 10) · **Target SDK:** 37

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/AggelosPsaras/ThemeExplorer.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync, then run the app on an emulator or a device with Android 10 or later.

## Project Structure

```
app/src/main/
├── java/gr/unipi/themeexplorer/
│   ├── MainActivity.java
│   ├── DetailActivity.java
│   └── AboutActivity.java
└── res/
    ├── layout/      # activity_main, activity_detail, activity_about
    ├── menu/        # Options menu
    ├── drawable/    # Theme and topic images
    └── values/      # Strings, topic content, colors, themes
```

## Disclaimer

This is an academic, non-commercial project. *The Elder Scrolls V: Skyrim* and all related names belong to Bethesda Softworks.

## Author

**Aggelos Psaras**, Department of Informatics, University of Piraeus
