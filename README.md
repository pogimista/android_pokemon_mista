# projectbase — Android Starter Template

A clean, opinionated **Android starter template** for bootstrapping new apps quickly — built with **Kotlin**, **Jetpack Compose**, **Clean Architecture**, and **MVVM**. Skip the boilerplate and start shipping features on a structured, testable foundation.

> **What it's for:** Clone this to start a new Android project that already has a sensible architecture, module structure, and modern Gradle setup in place — instead of wiring it all up from scratch every time.

---

## ✨ Why use this template

- **Clean Architecture** out of the box — clear separation of concerns, easy to test and scale.
- **Jetpack Compose** UI — modern, declarative, no XML layouts.
- **MVVM** presentation layer with `ViewModel` + state-driven UI.
- **Modern Gradle** — Kotlin DSL (`build.gradle.kts`) for type-safe build scripts.
- A predictable folder structure your whole team can follow from day one.

## 🏗 Architecture

The project follows **Clean Architecture** with an **MVVM** presentation layer:

```
app/
├── data/          # Data sources, DTOs, repository implementations, mappers
├── domain/        # Entities, repository contracts, use cases (pure Kotlin)
└── presentation/  # Compose UI, ViewModels, UI state
```

**The flow:** UI (Compose) → ViewModel → Use Case → Repository → Data Source.

- **Domain layer** is pure Kotlin — no Android or framework dependencies, so it's trivial to unit test.
- **Data layer** implements the repository contracts defined in domain and handles data sources.
- **Presentation layer** exposes UI state from the `ViewModel`, which Compose observes and renders.

This mirrors the same separation used in production apps — keeping business logic independent of the UI and framework.

## 🛠 Tech Stack

| Area | Choice |
|------|--------|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | Clean Architecture + MVVM |
| Build | Gradle (Kotlin DSL) |
| DI | _e.g. Hilt / Koin — update to match the project_ |
| Networking | _e.g. Retrofit + OkHttp — update if used_ |
| Async | Coroutines / Flow |

> _Update the DI and Networking rows to reflect exactly what's wired into the template._

## 🚀 Getting Started

```bash
# 1. Clone
git clone https://github.com/pogimista/projectbase.git
cd projectbase

# 2. Open in Android Studio (latest stable), let Gradle sync

# 3. Run on an emulator or device
./gradlew installDebug
```

**Requirements:** Android Studio (latest stable), JDK 17+, Android SDK.

## 🧱 Using it as a base

1. Use this repo as a template (or clone and re-init git).
2. Rename the application ID and package to match your new app.
3. Add your feature modules following the `data / domain / presentation` structure.
4. Swap in your DI bindings, data sources, and theme.

## 🗺 Roadmap / Notes

- [ ] Add a sample feature module end-to-end (UI → domain → data)
- [ ] Add unit + UI test examples
- [ ] Wire up CI (lint, test, build)
- [ ] Document theming and design tokens

---

Built by **John Christopher B. Mista** — Senior/Lead Mobile Engineer (Android Native · iOS · Flutter).
[LinkedIn](https://www.linkedin.com/in/john-christopher-mista) · [GitHub](https://github.com/pogimista)
