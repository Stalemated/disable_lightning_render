# Disable Lightning Render

A small client-side mod that stops lightning bolts from being rendered. The bolt still strikes, sets fires, makes its sound, and the sky still flashes, you just don't see the bolt itself.

Works on any server.

## Settings

Disable Lightning Render works on its own, with no dependencies. Out of the box, lightning is always hidden.

If [S-Lib](https://modrinth.com/mod/s-lib) 4.1.0 or newer is installed, you also get a setting to turn the mod on and off:

- Located in `config/disable_lightning_render.json5` as `hideLightning`.
- With [YACL](https://modrinth.com/mod/yacl) installed too, the config button in the mod list opens a config screen with a Hide Lightning toggle.
  - The Fabric version also needs [Mod Menu](https://modrinth.com/mod/modmenu) to display the config in-game.

## Dependencies

- None required
- **Optional:** [S-Lib](https://modrinth.com/mod/s-lib) 4.1.0 or newer for the config
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional, Fabric only:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

## Versions

| Minecraft       | Fabric | Forge | NeoForge |
|-----------------|--------|-------|----------|
| 1.20 - 1.20.1   | Yes    | Yes   |          |
| 1.20.2 - 1.20.3 | Yes    |       |          |
| 1.20.4          | Yes    |       | Yes      |
| 1.20.5 - 26.3   | Yes    |       | Yes      |
