# Smart Tooltip Scroll

**Smart Tooltip Scroll (STS)** allows for scrollable and resizable tooltips, aiming for full compatibility with other mods.

## Features
- **Scrollable Tooltips:** Scroll through tooltips that are too big to fit on your screen.
- **Resizable Tooltips:** Customize the maximum width and height of tooltips.
- **Pinned Headers:** The item name and header remain pinned at the very top of the tooltip while you scroll through the description.
- **Long Titles:** Titles wider than the tooltip can be cut, wrapped into several lines, or scrolled sideways.
- **Bypass Key:** Hold left Ctrl (you can change it in the controls) to scroll the screen behind the tooltip instead of the tooltip.

The config file is `config/smart_tooltip_scroll.json5`. With YACL installed, it can also be changed in-game. Client side only.

## Compatibility

Current compatible mods:

* **Legendary Tooltips** (and Iceberg)
* **Tooltip Overhaul** (2.1.0+)
* **Obscure Tooltips**
* **EMI**
* **Tierify**
* **Spell Engine**
* **Pufferfish's Skills**

If there's any mod that breaks functionality, request it and it will be added

## Dependencies

- Fabric only: [Fabric API](https://modrinth.com/mod/fabric-api)
- [S-Lib](https://modrinth.com/mod/s-lib) 4.1.0 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional, Fabric only:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

## Versions

| Minecraft     | Fabric | Forge       | NeoForge |
|---------------|--------|-------------|----------|
| 1.20 - 1.20.1 | Yes    | 1.20.1 only |          |
| 1.21 - 1.21.1 | Yes    |             | Yes      |
