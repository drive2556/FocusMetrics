# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Development Commands

```bash
# Sync and build (from project root)
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run all unit tests
./gradlew test

# Run a single test class
./gradlew testDebugUnitTest --tests "com.focusmetrics.ExampleTest"

# Run lint
./gradlew lint

# Run lint on debug variant only
./gradlew lintDebug

# Clean build
./gradlew clean assembleDebug

# Install on connected device/emulator
./gradlew installDebug
```

> On Windows, use `gradlew.bat` instead of `./gradlew`.

## Architecture Overview

**Stack:** Kotlin + Jetpack Compose, Hilt DI, Room, DataStore, Coroutines/Flow, AdMob.

The app follows a strict **unidirectional data flow**:

```
TimerForegroundService
  └── companion StateFlow<TimerState>  (process-singleton)
        └── TimerServiceRepository     (Hilt @Singleton, no binding needed)
              └── TimerViewModel       (collects flow, sends Intents)
                    └── TimerScreen    (renders state, fires VM actions)
```

### Layer boundaries

| Package | Role | Key rule |
|---|---|---|
| `domain/model` | Pure Kotlin data classes & enums | No Android imports |
| `domain/repository` | Interfaces only | No Room/DAO references except `AnalyticsRepository` (exposes DAO result types directly for efficiency) |
| `domain/usecase` | Pure business logic, `@Inject constructor` | No ViewModels, no Android context |
| `data/db` | Room entities, DAOs, `AppDatabase` | Analytics queries live in `SessionDao` — don't duplicate them in `AnalyticsRepositoryImpl` |
| `data/repository` | Implements domain interfaces, maps entities ↔ domain models | One `Impl` per interface |
| `service` | `TimerForegroundService` + `TimerServiceRepository` | Service state is a companion `MutableStateFlow` — this is intentional so it survives unbind |
| `presentation/{screen}` | `Screen.kt` + `ViewModel.kt` per feature | ViewModels own all state; screens are stateless |
| `di` | Hilt modules | `DatabaseModule` provides DAOs; `RepositoryModule` uses `@Binds`; `DataStoreModule` provides the single `DataStore<Preferences>` |
| `ads` | `AdManager` (@Singleton) + `BannerAdView` composable | `AdManager` enforces 5-min frequency cap internally |

### Navigation & onboarding gate

`AppNavigation.kt` reads `onboarding_complete` from DataStore before rendering anything. If `null` (still loading), it returns early (blank screen). Once resolved it sets `startDestination` to either `onboarding` or `timer`. The bottom nav bar is hidden on the onboarding and history routes.

### Timer lifecycle

1. `TimerViewModel.startTimer()` → calls `TimerServiceRepository.startTimer()` → `context.startForegroundService(Intent)`
2. `TimerForegroundService.onStartCommand(ACTION_START)` starts a coroutine tick loop with `delay(1000L)`, updating the companion `StateFlow<TimerState>` each second.
3. On `ACTION_STOP` or `onTaskRemoved`, the service calls `SaveSessionUseCase` (which also updates today's `GoalEntity.achievedMinutes`).
4. The interstitial ad fires in `TimerViewModel` when `timerState.phase` transitions to `BREAK_RUNNING`, calling `AdManager.showInterstitialIfReady(activity)`.

### Database pre-population

`AppDatabase.PrepopulateCallback.onCreate()` inserts default categories (Work/Study/Personal/Exercise) and presets (Pomodoro 25/5, Deep Work 90/20, Custom 50/10) via raw SQL — this runs once on first install.

## Key Files to Know

- `gradle/libs.versions.toml` — all dependency versions live here; update versions here only
- `service/TimerForegroundService.kt` — companion `StateFlow` is the single source of truth for timer state across the entire app
- `data/db/dao/SessionDao.kt` — all analytics SQL queries (hourly, weekly, category, drop-off) are defined here
- `presentation/navigation/DataStoreExt.kt` — defines the `Context.appDataStore` property delegate used everywhere
- `presentation/theme/Color.kt` — heatmap intensity colors (`HeatNone`…`HeatMax`) used in both `AnalyticsScreen` and `StreaksScreen`

## Before Release Checklist

- Set `sdk.dir` in `local.properties` (not committed to VCS)

## AdMob IDs (production)

| Location | ID |
|---|---|
| `AndroidManifest.xml` meta-data | `ca-app-pub-9496803419838907~1822251770` |
| `ads/AdManager.kt` interstitial | `ca-app-pub-9496803419838907/3258622377` |
| `ads/BannerAdView.kt` banner | `ca-app-pub-9496803419838907/3258622377` |
