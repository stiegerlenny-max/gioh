# GIOH CLIENT — Minecraft 1.21.11

A client-side Fabric quality-of-life interface with an original charcoal/violet identity.

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.4 or newer
- Fabric API 0.141.7+1.21.11
- Java 21

## Build

On Windows:
```bat
gradlew.bat build
```

On Linux/macOS:
```sh
./gradlew build
```

The distributable mod is written to `build/libs/gioh-client-1.0.0.jar`.

## Current implemented features
- GIOH Click GUI opened by the physical `[` key (the Ü position on a standard German QWERTZ keyboard); changeable in Minecraft Controls.
- HUD overlay: FPS, coordinates, ping, WASD, armor points and sprint status.
- Module switches for the implemented HUD features.
- HUD position and scale controls.
- Violet/cyan accent selection, language preference, animation preference and settings reset.
- Persistent settings in `.minecraft/config/gioh-client.json`.
- Installed Fabric mod inventory with names and versions.
- GitHub Actions build artifact workflow.

## Important technical boundaries
Fabric mods are loaded during game startup. The Mod Manager therefore displays installed mods but does not pretend that arbitrary loaded mods can be switched on/off safely at runtime. Importing/installing arbitrary mod JARs is not implemented in this build. Categories without implemented modules are labelled accordingly rather than showing fake switches.

This is a client-side QoL/UI project. It does not include combat automation, server bypasses, or gameplay automation.

## CI
Push the project to a GitHub repository. The workflow at `.github/workflows/build.yml` compiles the project and uploads the resulting JAR as the `gioh-client-1.21.11` Actions artifact.
