# Changelog

All notable changes to the **TV Remote for Android TV** project will be documented in this file.

## [Kodak TV Remote 1.10-kodak] - Fork modifications by Sahil Jadhav

### Changed
- Rebranded as **Kodak TV Remote** (app name, launcher icon, notification/splash titles, developer line in Settings).
- Application ID changed to `com.sahiljadhav.kodaktvremote` (code namespace unchanged).
- Release build is signed with the standard debug key for sideloading (not Play Store ready); signatures may differ between CI builds, so updates may require uninstalling first (see README).
- Rating dialog no longer redirects to the Play Store; it now shows a one-time thank-you with an OK button.
- CI workflow now runs unit tests and builds/uploads the release APK; no Firebase config needed.

### Removed
- Firebase Analytics and Firebase Crashlytics (plugins, dependencies, initialisation, `AnalyticsHelper`, `CrashlyticsTree`).
- Support & About, Donation (incl. crypto addresses/images), feedback e-mail action and original developer contact links.
- Prebuilt original `app-release.apk` that shipped inside the source ZIP.

## [1.4.0] - 2026-06-25

### Added
- **Initial Public Open-Source Release**: Main repository created for community contributions.
- **Apache License 2.0**: Added open-source license.
- **Project Documentation**: Added comprehensive `README.md`, `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`, and CI build scripts.

### Changed
- **100% Free & Ad-Free Model**: Removed all monetization, AdMob SDK, billing client integrations, paywalls, and "Go Premium" options.
- **Performance Optimizations**: Simplified app splash screen startup time, removed unused dependencies, and cleaned up background work.
- **Refactoring & Reorganization**: Cleaned up the codebase structure for easier maintenance.
