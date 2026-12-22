# <img src="app/src/main/ic_launcher-playstore.png" alt="Periodic Table Icon" height="36" align="center"> Periodic Table

Offline Android periodic table reference app built with Kotlin and Jetpack Compose. Provides full element data with instant search and full English and Bangla localization.

Available on [Google Play](https://play.google.com/store/apps/details?id=com.asiradnan.periodictable).

## Screenshots

<p align="center">
  <img src="screenshots/ss_from_ss_1.png" alt="Element List (Light)" width="210" />
  <img src="screenshots/ss_from_ss_2.png" alt="Element Details" width="210" />
  <img src="screenshots/fold_7_dark_english.png" alt="Dark Mode (Foldable)" width="210" />
</p>

## Key Features

- **Complete element catalog:** Browse all 118 chemical elements with atomic number, symbol, atomic weight, group, period, and category details.
- **Bilingual English & Bangla:** Switch the entire interface, element names, categories, and numerals between English and Bangla in one tap.
- **Instant search:** Filter elements by English name, Bangla name, or chemical symbol.
- **Light & dark themes:** Persistent theme toggle with clean readability across phones, foldables, and tablets.
- **100% offline:** Works without an internet connection or any runtime permissions.

## Engineering Highlights

- Bundles the complete 118-element dataset and custom English/Bangla translation maps (`Element.kt`, `Translator.kt`) locally in Kotlin so lookups and language switches happen with zero latency.
- Requests zero permissions in `AndroidManifest.xml` and persists user theme state locally via `ThemePreference`.
- Built with Navigation Compose (`2.10.0`) between `HomeScreen` and `ElementDetailScreen` with R8 minification and resource shrinking enabled for release builds.

## Tech Stack

- **Language:** Kotlin (`2.2.10`)
- **UI:** Jetpack Compose (`BOM 2026.08.00`), Material 3, Navigation Compose (`2.10.0`)
- **SDK:** `minSdk 29` · `targetSdk 37`
- **Build:** Gradle (Kotlin DSL, AGP `9.2.1`), R8

## License

Licensed under the [MIT License](LICENSE).
