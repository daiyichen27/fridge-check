# <img src="assets/fridge-mascot.svg" alt="Fridge Check mascot" width="28" align="absmiddle" /> Fridge Check

An Android application that identifies ingredients from photos and recommends recipes you can cook with what you already have. By combining Google's Gemini 3 Flash for image analysis with TheMealDB API for recipe discovery, Fridge Check accounts for your pantry staples and ranks meals to minimize missing ingredients.

## Features

- **Home Screen:** Provides quick access to camera scanning, manual ingredient entry, and pantry staples management. Includes an overflow menu placeholder for upcoming personalization settings.
- **Visual Ingredient Scanning:** Uses CameraX and Gemini (`gemini-3-flash-preview`) to detect food items from photos. Images are downscaled (max 1024px) before upload, and non-food images return `NO_FOOD_DETECTED`.
- **Manual Ingredient Selection:** Add ingredients manually or edit detected items before searching for recipes.
- **Persistent Pantry Staples:** Tracks everyday essentials saved locally with `SharedPreferences` (9 defaults: Salt, Pepper, Sugar, Water, Olive Oil, Vegetable Oil, Flour, Butter, and Garlic). Supports adding custom staples individually or comma-separated, toggling active state, deleting items, and restoring defaults.
- **Recipe Discovery (TheMealDB):** Normalizes ingredient queries across singular/plural forms, common synonyms (e.g., *scallions* to *spring onions*, *cilantro* to *coriander*), and base protein fallbacks. Queries ingredients concurrently, prioritizes overlapping matches, fetches full meal details with a 6-second timeout, and falls back to built-in sample recipes if the network is unavailable or times out.
- **Multifactor Filtering and Ranking:** Excludes non-ASCII titles and recipes containing competing unowned proteins. Scores recipes by:
  - Matched scanned ingredients (`+50` each)
  - Main-course category boost (`+20`)
  - Matched pantry staples (`+2` each)
  - Essential ingredient coverage ratio (up to `+10`)
  - Missing essential ingredients (`-3` each, ignoring trivial garnishes), with lowest missing count as the tiebreaker.
- **Missing-Ingredient Display:** Strips quantities, units (e.g., `tbsp`, `tsp`, `cloves`), preparation words (e.g., `chopped`, `diced`, `minced`), parenthetical notes, and trailing clauses to show clean ingredient names on a single line with a `+N` overflow badge.
- **Recipe Results Interface:** Highlights the top recommendation in a hero card (green accent for a 100% match) with recipe photography loaded via Coil, category tags, and a secondary list of additional matches.
- **In-App Recipe Viewing:** Opens full cooking instructions in Chrome Custom Tabs with sharing enabled, falling back to the meal's page on TheMealDB when no external source URL is available.

## Tech Stack

- **Language:** Kotlin (`2.3.20`)
- **UI Framework:** Jetpack Compose with Material 3 (Compose BOM `2026.03.00`)
- **AI Backend:** Google Generative AI SDK (`gemini-3-flash-preview`)
- **Recipe API:** TheMealDB REST API (`filter.php` and `lookup.php`)
- **Networking:** Retrofit `3.0.0` and Gson Converter
- **Image Loading:** Coil Compose (`2.7.0`)
- **Camera:** CameraX (`1.5.3`)
- **In-App Browser:** AndroidX Browser / Chrome Custom Tabs (`1.9.0`)
- **Local Persistence:** `SharedPreferences`
- **Concurrency:** Kotlin Coroutines
- **Build Configuration:** AGP `9.5.2`, Gradle Version Catalog (`gradle/libs.versions.toml`), Java 11, `minSdk 24` / `targetSdk 36`

## Getting Started

### Prerequisites

- **Gemini API Key:** Required for visual ingredient scanning. Obtain one from [Google AI Studio](https://aistudio.google.com/).
- **TheMealDB API Key (Optional):** Defaults to TheMealDB's free public key (`"1"`). A supporter key can be configured if desired.

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/daiyichen27/fridge-check.git
   ```

2. Open the project in Android Studio.

3. Create or update `local.properties` in the project root (git-ignored) and add your keys:

   ```properties
   GEMINI_API_KEY=your_gemini_key
   # Optional: defaults to free public key "1"
   MEALDB_API_KEY=1
   ```

   > Legacy `EDAMAM_ID` and `EDAMAM_KEY` build config fields remain in `app/build.gradle.kts` for compatibility but are no longer required or used.

4. Sync Gradle and run the `app` configuration on a device or emulator.

## How It Works

1. **Select Ingredients:** Capture a photo with CameraX or enter ingredients manually.
2. **Analyze Image (Scan Mode):** The photo is downscaled and sent to Gemini (`gemini-3-flash-preview`) to extract a comma-separated list of food items.
3. **Apply Pantry Staples:** Active staples stored by `PantryManager` are automatically treated as owned ingredients.
4. **Fetch and Filter:** Candidate ingredient terms are queried concurrently against TheMealDB (`filter.php`, followed by `lookup.php` for full ingredient lists), then filtered for English ASCII titles and compatible proteins.
5. **Rank and Display:** Recipes are scored and displayed with the top match card, cleaned single-line missing-ingredient chips, and recipe images. Selecting a recipe opens its instructions in Chrome Custom Tabs.

## Testing

Run local unit tests for ingredient cleanup, query candidate generation, overlap matching, protein filtering, and recipe scoring:

```bash
./gradlew :app:testDebugUnitTest
```

## Attributions

- **[TheMealDB API](https://www.themealdb.com/):** Recipe database, ingredient lists, source links, and meal photography.
- **[Google Gemini 3 Flash](https://aistudio.google.com/):** Vision-based ingredient extraction.
- **[Coil](https://coil-kt.github.io/coil/):** Asynchronous image loading and caching.
- **[CameraX](https://developer.android.com/media/camera/camerax):** In-app camera preview and image capture.
- **[Material Design 3](https://m3.material.io/):** UI component and design system.

## License

Distributed under the MIT License. See `LICENSE` for more information.
