# <img src="store/icon/play-store-512.png" alt="Periodic Table Icon" height="36" align="center"> Periodic Table

Offline Android periodic table app built with Kotlin and Jetpack Compose. Covers all 118 elements with instant search, category and state filters, adaptive tablet/foldable layouts, and 10 languages including RTL and native numerals.

Available on [Google Play](https://play.google.com/store/apps/details?id=com.asiradnan.periodictable).

## Screenshots

<p align="center">
  <img src="store/screenshots/phone/home_light.png" alt="Element List (Light)" width="195" />
  <img src="store/screenshots/phone/detail_light.png" alt="Element Details (Light)" width="195" />
  <img src="store/screenshots/phone/home_dark.png" alt="Element List (Dark)" width="195" />
  <img src="store/screenshots/phone/language_picker_dark.png" alt="10-Language Picker (Dark)" width="195" />
</p>

## Key Features

- **118-element catalog:** Category color-coded tiles, superscript electron configurations (`1s² 2s² 2p⁶`), atomic mass, protons, rounded neutrons, electrons, state, group, period, and electronegativity.
- **10 languages with RTL & native numerals:** Supports English, Bangla, Hindi, Arabic (RTL), Urdu (RTL), Spanish, French, German, Japanese, and Chinese Simplified via a Material 3 bottom sheet, with localized digits across 5 numeral systems.
- **Search & filter chips:** Filter by physical state or element category and search by localized name, English name, chemical symbol, or atomic number (in Western or localized digits).
- **Light, dark & adaptive layouts:** Follows system dark mode on first launch with saved Light/Dark overrides, predictive back, and a two-pane List-Detail layout on screens `>= 600dp`.
- **Offline & zero permissions:** Requests no manifest permissions and runs completely locally without a backend.

## Engineering Highlights

- Uses `PeriodicTableViewModel` with `StateFlow<PeriodicTableUiState>`, `ElementKind`/`ElementState` enums, a sealed `ElementFilter` model, and type-safe Navigation Compose (`@Serializable` routes).
- Bundles all 118 elements and 10-language translation tables locally (`Element.kt`, `ElementNames.kt`, `AppStrings.kt`) with dynamic `LocalLayoutDirection` RTL mirroring and backward-compatible `SharedPreferences` language migration.
- Formats electron configurations with `AnnotatedString` superscript spans (`ElectronConfigFormatter`) and ships a 2.6 MB R8-minified release APK backed by 24 JUnit 4 unit tests (dataset invariants, filtering, ViewModel state, and all 10 languages).

## Tech Stack

- **Language:** Kotlin (`2.5.0`)
- **UI:** Jetpack Compose (`BOM 2026.12.00`), Material 3, Navigation Compose (`2.10.2`)
- **Architecture:** MVVM, `StateFlow`, `kotlinx.serialization` (`1.8.1`), `SharedPreferences`
- **SDK:** `minSdk 29` · `targetSdk 37`
- **Build & QA:** Gradle (Kotlin DSL, AGP `9.5.3`), R8, JUnit 4

## License

Licensed under the [MIT License](LICENSE).
