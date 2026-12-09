# Kodak TV Remote

A native Android app (Kotlin + Jetpack Compose) to control Android TVs over your local Wi-Fi network.

Developer: **Sahil Jadhav**

This project is a modified, rebranded version of the open-source "Remote for Android TV" by Hari Moradiya,
distributed under the Apache License 2.0. See [LICENSE](LICENSE), [NOTICE](NOTICE) and [CHANGELOG.md](CHANGELOG.md).
It is not affiliated with Kodak or any TV manufacturer.

## Features
- Local network TV discovery and pairing, D-pad / touchpad / keyboard sync, volume, power, quick-launch shortcuts
- Casting of local photos, videos and audio via a local-only media server
- Appearance customisation (Material You, AMOLED dark theme) and remote layout customisation

## Build (GitHub Actions only, no local Android SDK needed)
1. Push this project to a GitHub repository (branch `main`).
2. Open the **Actions** tab, run **Kodak TV Remote - Build** (it also runs on every push).
3. Download the `KodakTVRemote-release-apk` artifact from the finished run.

The release APK is signed with the standard Android debug key so it can be sideloaded. It is **not** a Play Store-ready
signed build; supply your own keystore if you need one.

## Signing and updating (important)
Release APKs are signed with the standard Android **debug** key, not a private release key. GitHub Actions runners are
temporary, so the debug keystore may be generated fresh for each build and **different builds can carry different
signatures**. Android will not install an update whose signature differs from the installed app
("App not installed" / signature conflict).

- If an update fails to install, **uninstall the previous Kodak TV Remote first, then install the new APK**.
  Uninstalling removes app data, so paired TVs and in-app settings will likely need to be set up again.
- Updates installed over an APK from the *same* build signature work normally.
- To get a stable signature across builds you would need your own keystore (for example a keystore you generate once and
  keep, passed to the build via repository secrets). This project deliberately does not bundle or require one.

## Privacy
Firebase Analytics and Crashlytics have been removed. The app has no analytics or crash-reporting SDKs. Network use is
limited to local TV discovery/pairing/control and local media casting, plus optional user-triggered links
(e.g. opening a documentation URL in a browser) and Google Fonts if used by the UI.
