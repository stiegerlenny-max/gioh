# Build status — GIOH CLIENT

This source snapshot is an improved working foundation, not a feature-complete Anubis-style client release.

Implemented in source: Fabric client initializer, Ü-position keybind, click GUI, HUD module toggles, FPS/coordinates/ping/WASD/armor/sprint overlay, HUD position/scale controls, persisted settings, installed-mod inventory, and GitHub Actions artifact workflow.

Not yet implemented: custom title/main menu, draggable visual HUD editor, full translations, profile management, local mod-JAR import/installation, and modules for every category. Fabric Loader does not support safely unloading arbitrary mods at runtime, so the mod list is informational.

The local build could not be completed in this environment because the Gradle distribution host could not be resolved (network/DNS unavailable). Consequently no compiled JAR is included and compatibility has not been runtime-tested. GitHub Actions is configured to perform the build after the source is pushed to a GitHub repository.
