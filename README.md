# Pokedex Compose Multi-Module

[![Linktree](https://img.shields.io/badge/linktree-1de9b6?style=for-the-badge&logo=linktree&logoColor=white)](https://linktr.ee/nicos_nicolaou)
[![Site](https://img.shields.io/badge/Site-blue?style=for-the-badge&label=Web)](https://nicosnicolaou16.github.io/)
[![X](https://img.shields.io/badge/X-%23000000.svg?style=for-the-badge&logo=X&logoColor=white)](https://twitter.com/nicolaou_nicos)
[![LinkedIn](https://img.shields.io/badge/linkedin-%230077B5.svg?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/nicos-nicolaou-a16720aa)
[![Medium](https://img.shields.io/badge/Medium-12100E?style=for-the-badge&logo=medium&logoColor=white)](https://medium.com/@nicosnicolaou)
[![Mastodon](https://img.shields.io/badge/-MASTODON-%232B90D9?style=for-the-badge&logo=mastodon&logoColor=white)](https://androiddev.social/@nicolaou_nicos)
[![Bluesky](https://img.shields.io/badge/Bluesky-0285FF?style=for-the-badge&logo=Bluesky&logoColor=white)](https://bsky.app/profile/nicolaounicos.bsky.social)
[![Dev.to blog](https://img.shields.io/badge/dev.to-0A0A0A?style=for-the-badge&logo=dev.to&logoColor=white)](https://dev.to/nicosnicolaou16)
[![YouTube](https://img.shields.io/badge/YouTube-%23FF0000.svg?style=for-the-badge&logo=YouTube&logoColor=white)](https://www.youtube.com/@nicosnicolaou16)
[![Google Developer Profile](https://img.shields.io/badge/Developer_Profile-blue?style=for-the-badge&label=Google)](https://g.dev/nicolaou_nicos)

A modern Pokédex app for Android built with the latest technologies recommended by Google. This project showcases a clean, scalable multi-module architecture and a fluid user interface using Jetpack Compose.

> [!IMPORTANT]
> A similar project is also available in Flutter (Dart)!  
> 👉 **[Pokedex_Flutter](https://github.com/NicosNicolaou16/Pokedex_Flutter)** 👈

## ✨ Features

*   **Modern UI:** Built entirely with **Jetpack Compose** for a declarative and intuitive UI.
*   **Dynamic Theming:** Extracts prominent colors from Pokémon images using the **Palette API** to create dynamic and immersive detail screens.
*   **Seamless Transitions:** Implements the new **Shared Element Transition** for smooth navigation between the list and detail views.
*   **Offline Support:** Caches Pokémon data using **Room Database**, allowing the app to work offline.
*   **Efficient Networking:** Fetches data from the [PokéAPI](https://pokeapi.co/) using **Retrofit**.
*   **Optimized Performance:** Leverages **Coroutines** for asynchronous operations, **KSP** for faster annotation processing, and **R8** for code shrinking.
*   **Scalable Architecture:** Follows the **MVVM** pattern with a repository, ensuring a clean separation of concerns and maintainable code.
*   **Type-Safe Navigation:** Utilizes **Navigation 3** for robust, compile-time checked, and error-free navigation.

## 📸 Screenshots & Demos

<p align="left">
  <img src="examples/Screenshot_20240511_012335.png" alt="Pokemon List Screen" height="500" width="200">
  <img src="examples/Screenshot_20240816_221338.png" alt="Pokemon Detail Screen" height="500" width="200">
  <img src="examples/Screenshot_20240816_221449.png" alt="Pokemon Stats" height="500" width="200">
  <img src="examples/example_gif1.gif" alt="List to Detail Transition" height="500" width="200">
  <img src="examples/example_gif2.gif" alt="Scrolling and Searching" height="500" width="200">
</p>
<p align="left">
  <img src="examples/Screenshot_20251214_201927.png" alt="Landscape Detail View" height="500" width="400">
  &nbsp;
  <img src="examples/example_gif3.gif" alt="Landscape to Portrait Transition" height="500" width="400">
</p>

## 🛠️ Tech Stack & Libraries

This project is built with **[Kotlin](https://kotlinlang.org/docs/getting-started.html)** and utilizes a variety of modern Android libraries and tools:

- **UI:** [Jetpack Compose](https://developer.android.com/develop/ui/compose), [Coil](https://coil-kt.github.io/coil/compose/) (Image Loading), [Palette API](https://developer.android.com/develop/ui/views/graphics/palette-colors)
- **Architecture:** [MVVM](https://developer.android.com/topic/architecture#recommended-app-arch), [UI State Management](https://developer.android.com/topic/architecture/ui-layer/events#handle-viewmodel-events)
- **Asynchronicity:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html), [Kotlin KTX](https://developer.android.com/kotlin/ktx)
- **Navigation:** [Navigation Compose 3](https://developer.android.com/guide/navigation/navigation-3), [Navigation Type Safety](https://medium.com/androiddevelopers/navigation-compose-meet-type-safety-e081fb3cf2f8), [Shared Element Transition](https://developer.android.com/develop/ui/compose/animation/shared-elements)
- **Data:** [Retrofit](https://square.github.io/retrofit/) (Networking), [Room](https://developer.android.com/training/data-storage/room), [Room 3](https://developer.android.com/kotlin/multiplatform/room#migrate-from-support-sqlite) (Database)
- **Dependency Injection:** [Hilt](https://dagger.dev/hilt/)
- **Serialization:** [Kotlin Serialization](https://kotlinlang.org/docs/serialization.html)
- **Testing & CI:** [JUnit 4](https://junit.org/junit4/), [MockK](https://mockk.io/), [GitHub Actions](https://docs.github.com/en/actions)
- **Build & Optimization:** [KSP](https://developer.android.com/build/migrate-to-ksp), [R8](https://developer.android.com/build/shrink-code)
- **Custom Components:** [PercentageWithAnimation](https://github.com/NicosNicolaou16/PercentagesWithAnimationCompose) for displaying Pokémon stats built by [@NicosNicolaou16](https://github.com/NicosNicolaou16).
- **[Baseline Profiles](https://developer.android.com/topic/performance/baselineprofiles)**: Improves app performance by pre-compiling critical code paths.
- **[Startup Benchmarks](https://developer.android.com/topic/performance/benchmarking/macrobenchmark-overview)**: Measures cold app startup time to verify Baseline Profile effectiveness.

## 📦 Modules Overview

This project follows a multi-module architecture to promote separation of concerns, scalability, and improved build times.

- **`:app`**
  - The main application module. It starts the app and connects all the other modules with Hilt.

- **`:compose_ui` (Feature Module)**
  - Contains all UI-related components, screens, and utilities. This module is responsible for everything the user sees and interacts with.

- **`:core` (Core Module)**
  - Holds the shared UI models, the `Resource` wrapper and the repository interfaces. It does not depend on any other module.

- **`:database` (Core Module)**
  - Manages the local database using Room (entities, DAOs and mappers) and holds the repository implementations, which combine the API and the database.

- **`:navigation` (Core Module)**
  - Handles all navigation logic, defining screen destinations and ensuring a consistent and type-safe flow throughout the app.

- **`:network` (Core Module)**
  - Responsible for all remote data operations, including API services (Retrofit), data transfer objects (DTOs), and network-related dependency injection.

- **`:baselineprofile`**
  - Generates the Baseline Profile and runs the Startup Benchmarks.

### Module Dependencies

Each module knows only what it needs, and only `:app` connects everything.

```mermaid
graph TD
    app[":app"] --> navigation[":navigation"]
    app --> database[":database"]
    app --> network[":network"]
    app --> core[":core"]
    navigation --> compose_ui[":compose_ui"]
    navigation --> core
    compose_ui --> core
    database --> network
    database --> core
    network --> core
```

| Module        | Depends on                                      | Why                                                                             |
|---------------|-------------------------------------------------|---------------------------------------------------------------------------------|
| `:core`       | -                                               | Holds the shared models, `Resource` and the repository interfaces               |
| `:network`    | `:core`                                         | Calls the PokéAPI                                                               |
| `:database`   | `:network`, `:core`                             | Holds the repository implementations, which fetch from the API and save to Room |
| `:compose_ui` | `:core`                                         | The ViewModels only need the repository interfaces                              |
| `:navigation` | `:compose_ui`, `:core`                          | Opens the screens and passes the selected Pokémon                               |
| `:app`        | `:navigation`, `:database`, `:network`, `:core` | Starts the app and lets Hilt connect everything                                 |

**Why `:compose_ui` does not depend on `:database` or `:network`:** the ViewModels use the repository interfaces from `:core`, and Hilt provides the implementations from `:database` in `:app`.

- **Clear boundaries:** a screen cannot call Room or Retrofit directly, because it does not compile.
- **Less rebuilding:** a change in `:database` does not recompile `:compose_ui` or `:navigation`.
- **Easier changes:** Room or Retrofit can be replaced without touching the UI.
- **Simpler tests:** the ViewModel tests only mock an interface.

## 🏗️ Architecture

The project follows **Clean Architecture** principles combined with **MVVM (Model-View-ViewModel)** and **Unidirectional Data Flow (UDF)**. This ensures a clean separation of concerns, making the codebase scalable, maintainable, and testable.

### Project Structure

```
Pokedex_Compose_Multi_Module/
│
├── app/                                          # Main application module
│   └── com/nicos/pokedex_compose_multi_module/
│       ├── MainActivity.kt                       # Entry point / host activity
│       ├── PokemonApplication.kt                 # Application class (Hilt)
│       └── ui/theme/                             # Color.kt, Theme.kt, Type.kt
│
├── baselineProfile/                              # BaselineProfileGenerator.kt, StartupBenchmarks.kt
│
├── compose_ui/                                   # Presentation / Compose UI module
│   ├── components/                               # GenericViews.kt, Toolbar.kt (shared UI)
│   ├── pokemon_list_screen/                      # Pokémon list feature
│   │   ├── PokemonListScreen.kt                  # Screen
│   │   ├── PokemonListViewModel.kt               # ViewModel
│   │   └── PokemonListState.kt                   # UI State
│   ├── pokemon_details_screen/                   # Pokémon details feature
│   │   ├── PokemonDetailsScreen.kt               # Screen
│   │   ├── PokemonDetailsViewModel.kt            # ViewModel
│   │   └── PokemonDetailsState.kt                # UI State
│   └── utils/                                    # Color.kt, extensions/extensions.kt
│
├── core/                                         # Core / Domain module
│   ├── data/                                     # UI/domain models
│   │   ├── PokemonUi.kt
│   │   ├── PokemonDetailsUI.kt
│   │   ├── StatsUi.kt
│   │   └── pokemon_details_data_model/           # PokemonDetailsDataModel.kt
│   ├── domain/repositories/                      # Repository contracts
│   │   ├── PokemonListRepository.kt
│   │   └── PokemonDetailsRepository.kt
│   └── utilities/                                # Resource.kt (Resource wrapper)
│
├── database/                                     # Local data module (Room)
│   ├── data/
│   │   ├── room_database/
│   │   │   ├── entities/                         # PokemonEntity, PokemonDetailsEntity,
│   │   │   │   │                                 #   PokemonDetailsWithStatsEntity, StatsEntity
│   │   │   │   └── dao/                          # PokemonDao, PokemonDetailsDao, StatsDao
│   │   │   ├── init_database/                    # BaseDao.kt, MyRoomDatabase.kt
│   │   │   └── type_converters/                  # TypeConverter.kt
│   │   ├── mappers/                              # PokemonDetailsMapper, StatsMapper, PokemonsUi
│   │   ├── repository_impl/                      # PokemonListRepositoryImpl, PokemonDetailsRepositoryImpl
│   │   └── repository_module/                    # RepositoriesModule.kt (Hilt bindings)
│   └── di/                                        # MyRoomDatabaseModule.kt (Room DI)
│
├── navigation/                                   # Navigation module
│   └── navigation/
│       ├── Navigation.kt
│       ├── navigation_3/                         # NavCompose.kt, NavigationState.kt, Navigator.kt
│       └── screen_routes/                        # Screens.kt (type-safe destinations)
│
└── network/                                      # Remote data module (Retrofit)
    ├── data/
    │   ├── dto/                                  # PokemonDto, PokemonDetailsDto, StatDto, StatsDto
    │   ├── pokemon_response_model/               # PokemonResponse.kt
    │   ├── remote/                               # PokemonService.kt, init_network/MyNetworkManager.kt
    │   └── services/                             # PokemonModule.kt
    ├── di/                                       # network_module/NetworkModules.kt,
    │                                             #   handing_error_module/HandlingErrorModule.kt
    └── generic_classes/                          # HandlingError.kt
```

## 🔧 How to Create an Android Library Module

To add a new library module in Android Studio, follow these steps:
1.  Go to `File` -> `New` -> `New Module...`
2.  Select `Android Library` from the list.
3.  Provide a name for your module (e.g., `feature_new`).
4.  Click `Finish`.
5.  Add only the modules it needs. A new feature module usually needs just `:core`:
    ```kotlin
    implementation(projects.core)
    ```
6.  If it has screens, add it to `:navigation`. If it has Hilt modules, `:app` must also depend on it, directly or through another module.

## ⚡ Performance Optimization

To ensure the best user experience and smooth animations, this project uses **Baseline Profiles**. These profiles provide a list of classes and methods that are pre-compiled on the device, reducing startup time and improving frame rates by minimizing Just-In-Time (JIT) compilation during critical user journeys.

### Key Optimized Journeys:
*   **App Startup**: Faster initial launch.
*   **List Navigation**: Smooth scrolling through the Pokémon collection.
*   **Image Loading**: Optimized Coil image loading during list interactions.
*   **Screen Transitions**: Seamless navigation between the list and detail screens.

### Generating Baseline Profiles:
You can generate a new Baseline Profile by running the following Gradle command:
```bash
./gradlew :app:generateReleaseBaselineProfile
```
The generated profile will be automatically picked up during the release build process to optimize the final APK.

### Measuring Startup Performance:
To verify how effective the Baseline Profile is, run the Startup Benchmarks. They compare cold startup time **without** compilation (`CompilationMode.None`) against startup **with** the Baseline Profile applied (`CompilationMode.Partial`):
```bash
./gradlew :baselineProfile:connectedBenchmarkReleaseAndroidTest
```
Run this on a **physical device** (not an emulator) for accurate results. Baseline Profile generation and benchmarking require **API 33+**, or a rooted (AOSP) device/emulator on API 28+.

## 🧪 Unit Tests

The core logic of the app is covered by local unit tests, which run on the JVM without a device or
emulator.

### What Is Tested:
*   **`:database`**: `PokemonListRepositoryImpl` and `PokemonDetailsRepositoryImpl` (fetching, pagination, saving, offline cache and errors).
*   **`:compose_ui`**: `PokemonListViewModel` and `PokemonDetailsViewModel` (loading, success, next page, offline and error states).
*   **`:network`**: Parsing of the PokéAPI responses.

### Testing Libraries:
*   **[JUnit 4](https://junit.org/junit4/)**: Test framework.
*   **[MockK](https://mockk.io/)**: Mocks for the API service, database and repositories.
*   **[kotlinx-coroutines-test](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/)**: Testing coroutines and Flows.

### Running the Unit Tests:
```bash
./gradlew testDebugUnitTest
```
This runs the tests of every module. Each module has its own HTML report at `<module>/build/reports/tests/testDebugUnitTest/index.html`.

The tests also run automatically with **GitHub Actions** on every pull request into `main` and after every merge.

## ⚙️ Versioning

- **Target SDK:** `37`
- **Minimum SDK:** `29`
- **Kotlin Version:** `2.5.0`
- **AGP Version:** `9.5.3`
- **Gradle Version:** `9.9.4`

## 📚 APIs & References

### Data Sources
- **Primary API:** [PokéAPI (pokeapi.co)](https://pokeapi.co/)
- **Image Sprites:** [PokeAPI/sprites on GitHub](https://github.com/PokeAPI/sprites)

### Articles & Inspiration
- **Shared Element Transitions:**
  - [Shared Element Transitions in Jetpack Compose](https://fvilarino.medium.com/shared-element-transitions-in-jetpack-compose-8f553078101e)
  - [Building a Shared Element Transition in Jetpack Compose](https://getstream.io/blog/shared-element-compose/)
- **Type-Safe Navigation:**
  - [Navigation-Compose meets Type-Safety](https://medium.com/androiddevelopers/navigation-compose-meet-type-safety-e081fb3cf2f8)
- **UI/UX Design Inspiration:**
  - [Dribbble - Pokedex App by Alexandr](https://dribbble.com/shots/6540871-Pokedex-App) (Note: Used as inspiration, not a direct copy)
- **App Icon:**
  - Derived from [Fandom Ideas Wiki](https://ideas.fandom.com/wiki/Pok%C3%A9_Ball_Pok%C3%A9mon_Ideas_(Super_Smash_Bros._series)?file=Pok%C3%A9_Ball_Redraw_by_oykawoo.png)

## ⭐ Stargazers

If you enjoy this project, please give it a star!
Check out all the stargazers
here: [Stargazers on GitHub](https://github.com/NicosNicolaou16/Pokedex_Compose_Multi_Module/stargazers)

## 🙏 Support & Contributions

This project is actively maintained. Feedback, bug reports, and feature requests are welcome! Please feel free to **open an issue** or submit a **pull request**.