# 🧊 Fridge Check

**An AI-Powered Smart Assistant for your Kitchen.**

Fridge Check turns your smartphone into a culinary consultant. By combining Google’s Gemini 3 Flash for computer vision and **TheMealDB API** for recipe discovery, the app identifies ingredients you have on hand, factors in your persistent pantry staples, and ranks the best meals you can cook right now.

## ✨ Features

- **Home Hub & Playful Bento UI:** Dedicated home screen with a cartoon fridge mascot, quick access to camera scanning, manual ingredient entry, and pantry staples, plus an overflow menu (personalization coming soon).
- **Visual Ingredient Scanning:** Snap a photo with CameraX, and Gemini (`gemini-3-flash-preview`) identifies food items automatically. Images are scaled down (max 1024px) for fast uploads, and non-food photos return `NO_FOOD_DETECTED`.
- **Manual Ingredient Selection:** Add ingredients manually or adjust detected items before searching so you have full control over what gets matched.
- **Persistent Pantry Staples:** Manage everyday essentials you always keep at home (9 defaults: Salt, Pepper, Sugar, Water, Olive Oil, Vegetable Oil, Flour, Butter, and Garlic). Saved locally with `SharedPreferences`, you can add custom staples (individually or comma-separated), toggle them active/inactive, remove items, or restore the defaults.
- **Smart Recipe Discovery (TheMealDB):** Normalizes queries across singular/plural forms, common synonyms (e.g., *scallions → spring onions*, *cilantro → coriander*), and base protein fallbacks. Queries ingredients concurrently, prioritizes overlapping matches, fetches full meal details with a 6-second timeout, and falls back to built-in sample recipes if the network is unavailable or times out.
- **Multifactor Filtering & Ranking:** Filters out non-ASCII titles and recipes with competing unowned proteins. Scores recipes by:
  - Matched scanned ingredients (`+50` each)
  - Main-course category boost (`+20`)
  - Matched pantry staples (`+2` each)
  - Essential ingredient coverage ratio (up to `+10`)
  - Missing essential ingredients (`-3` each, ignoring trivial garnishes), with lowest missing count as the tiebreaker.
- **Missing-Ingredient Chips:** Cleaned-up ingredient names strip quantities, measurements (e.g., `tbsp`, `tsp`, `cloves`), prep words (e.g., `chopped`, `diced`, `minced`), parenthetical notes, and trailing clauses. Displayed on a compact single line with a `+N` overflow badge.
- **Rich Recipe Results UI:** Highlights the top recommendation in a hero card (styled in mint green for a 100% match) with recipe photography via Coil, category pills, and an **Other Great Matches** list.
- **In-App Recipe Instructions:** Opens full recipes inside Chrome Custom Tabs with sharing enabled, falling back to the meal's page on TheMealDB when no external source URL is available.

## 🛠️ Tech Stack

- **Language:** Kotlin (`2.3.20`)
- **UI Framework:** Jetpack Compose with Material 3 (Compose BOM `2026.03.00`)
- **AI Backend:** Google Generative AI SDK (`gemini-3-flash-preview`)
- **Recipe API:** TheMealDB REST API (`filter.php` & `lookup.php`)
- **Networking:** Retrofit `3.0.0` & Gson Converter
- **Image Loading:** Coil Compose (`2.7.0`)
- **Hardware Integration:** CameraX (`1.5.3`)
- **In-App Browser:** AndroidX Browser / Chrome Custom Tabs (`1.9.0`)
- **Local Persistence:** `SharedPreferences`
- **Concurrency:** Kotlin Coroutines
- **Build & Dependencies:** AGP `9.5.2`, Gradle Version Catalog (`gradle/libs.versions.toml`), Java 11, `minSdk 24` / `targetSdk 36`

## 🚀 Getting Started

### Prerequisites

- **Gemini API Key:** Required for visual ingredient scanning. Get one from [Google AI Studio](https://aistudio.google.com/).
- **TheMealDB API Key (Optional):** The app defaults to TheMealDB's free public key (`"1"`). You can supply a supporter key if desired.

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/daiyichen27/fridge-check.git
   ```

2. Open the project in Android Studio.

3. Create or update `local.properties` in the root directory (git-ignored) and add your keys:

   ```properties
   GEMINI_API_KEY=your_gemini_key
   # Optional: defaults to free public key "1"
   MEALDB_API_KEY=1
   ```

   > Legacy `EDAMAM_ID` and `EDAMAM_KEY` build config fields are still kept in `app/build.gradle.kts` for compatibility, but are no longer required or used.

4. Sync Gradle and run the `app` configuration on a device or emulator.

## 📖 How It Works

1. **Choose Ingredients:** Scan your fridge/pantry with CameraX or enter ingredients manually.
2. **Analyze (Scan Mode):** The captured image is downscaled and sent to Gemini (`gemini-3-flash-preview`) to extract a comma-separated list of food items.
3. **Include Pantry Staples:** Your active staples from `PantryManager` are automatically counted as owned ingredients.
4. **Fetch & Filter:** Ingredient candidates are queried concurrently against TheMealDB (`filter.php` followed by `lookup.php` for full ingredient lists), filtered to English ASCII titles and compatible proteins.
5. **Rank & Display:** Recipes are scored and displayed with the top recommendation hero card, cleaned single-line missing-ingredient chips, and full recipe photos. Tap any recipe to open instructions in Chrome Custom Tabs.

## 🧪 Testing

Run local unit tests covering ingredient cleanup, search candidate generation, overlap matching, protein filtering, and recipe scoring:

```bash
./gradlew :app:testDebugUnitTest
```

## ⚖️ Attributions

This project is made possible by the following services and libraries:

- **[TheMealDB API](https://www.themealdb.com/):** Provides the recipe database, ingredient lists, cooking sources, and meal photography.
- **[Google Gemini 3 Flash](https://aistudio.google.com/):** Powers the computer vision and ingredient extraction logic.
- **[Coil](https://coil-kt.github.io/coil/):** Handles asynchronous image loading and caching for recipe photos.
- **[CameraX](https://developer.android.com/media/camera/camerax):** Powers the in-app camera preview and image capture.
- **[Material Design 3](https://m3.material.io/):** Design system used throughout the Jetpack Compose UI.

## 🛡️ License

Distributed under the MIT License. See `LICENSE` for more information.
