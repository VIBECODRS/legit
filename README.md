# ASTRA Client — Minecraft 1.21.11

A small Fabric client-side test utility project for Minecraft 1.21.11.

## Included
- Right Shift: opens the ClickGUI.
- O: starts/stops recording the local player's camera yaw/pitch at 20 samples/second.
- Recordings are saved under `.minecraft/astra/rotation-recordings/`.
- GitHub Actions builds the JAR and uploads it as an artifact.

This starter intentionally does not implement automated attacks, player targeting, anti-cheat evasion, or combat automation. The rotation recorder only records the local camera for offline analysis.

## Build
Requires JDK 21 and Gradle 9.2 or newer (Loom 1.14):
```bash
gradle --no-daemon build
```

## GitHub Actions
Create a GitHub repository, upload these files, and push to `main` or `master`. Open **Actions → Build ASTRA → Run workflow**. Download the `ASTRA-1.21.11` artifact from the completed run.

## Install
Copy the built JAR into the `mods` folder of a Fabric 1.21.11 instance that has Fabric API installed.
