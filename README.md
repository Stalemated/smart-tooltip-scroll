# Smart Tooltip Scroll

**Smart Tooltip Scroll (STS)** allows for scrollable and resizable tooltips, aiming for full compatibility with other mods.

Supports Fabric, Forge, and NeoForge, from Minecraft 1.20 to 26.3. Requires [S-Lib](https://github.com/Stalemated/s-lib).

---

## Features

*   **Scrollable Tooltips:** Easily scroll through tooltips that are too big to fit on your screen.
*   **Resizable Tooltips:** Customize the maximum width and height of tooltips.
*   **Pinned Headers:** The item name and header remain pinned at the very top of the tooltip while you scroll through the description.
*   **Long Titles:** Titles wider than the tooltip can be cut, wrapped into several lines, or scrolled sideways.
*   **Bypass Key:** Hold left Ctrl (you can change it in the controls) to scroll the screen behind the tooltip instead of the tooltip.

---

## Versions

| Minecraft        | Fabric | Forge       | NeoForge    |
|------------------|--------|-------------|-------------|
| 1.20 - 1.20.1    | Yes    | 1.20.1 only |             |
| 1.20.2 - 1.20.4  | Yes    |             | 1.20.4 only |
| 1.20.5 - 1.20.6  | Yes    |             | Yes         |
| 1.21 - 1.21.1    | Yes    |             | Yes         |
| 1.21.2 - 1.21.4  | Yes    |             | Yes         |
| 1.21.5           | Yes    |             | Yes         |
| 1.21.6 - 1.21.8  | Yes    |             | Yes         |
| 1.21.9 - 1.21.10 | Yes    |             | Yes         |
| 1.21.11          | Yes    |             | Yes         |
| 26.1 - 26.1.2    | Yes    |             | Yes         |
| 26.2             | Yes    |             | Yes         |
| 26.3             | Yes    |             | Yes         |

---

## Compatibility

Current compatible mods:

* **Legendary Tooltips** (and Iceberg)
* **Tooltip Overhaul** (2.1.0+)
* **Obscure Tooltips**
* **EMI**
* **Tierify**
* **Spell Engine**
* **Pufferfish's Skills**

Each compat only exists where that mod has a version for that Minecraft version and loader:

| Minecraft        | Legendary Tooltips | Tooltip Overhaul | Obscure Tooltips | EMI              | Tierify        | Spell Engine     | Pufferfish's Skills |
|------------------|--------------------|------------------|------------------|------------------|----------------|------------------|---------------------|
| 1.20 - 1.20.1    | Fabric, Forge      | Fabric, Forge    | Fabric, Forge    | Fabric, Forge    | Fabric, Forge* | Fabric, Forge    | Fabric, Forge       |
| 1.20.2 - 1.20.4  | Fabric             |                  |                  | Fabric, NeoForge |                |                  | Fabric, NeoForge    |
| 1.20.5 - 1.20.6  | Fabric             |                  |                  | Fabric, NeoForge |                |                  |                     |
| 1.21 - 1.21.1    | Fabric, NeoForge   | Fabric, NeoForge | Fabric, NeoForge | Fabric, NeoForge |                | Fabric, NeoForge | Fabric, NeoForge    |
| 1.21.2 - 1.21.4  | Fabric, NeoForge   |                  |                  |                  |                |                  | Fabric, NeoForge    |
| 1.21.5           |                    |                  |                  |                  |                |                  | Fabric, NeoForge    |
| 1.21.6 - 1.21.8  |                    |                  |                  |                  |                |                  | Fabric, NeoForge    |
| 1.21.9 - 1.21.10 |                    |                  |                  |                  |                |                  | Fabric, NeoForge    |
| 1.21.11          | Fabric, NeoForge   |                  | Fabric, NeoForge |                  |                |                  | Fabric, NeoForge    |
| 26.1 - 26.1.2    | Fabric, NeoForge   | Fabric, NeoForge |                  |                  |                | Fabric, NeoForge | Fabric, NeoForge    |
| 26.2             | Fabric, NeoForge   |                  |                  |                  |                | Fabric, NeoForge | Fabric, NeoForge    |
| 26.3             | Fabric, NeoForge   |                  |                  |                  |                | Fabric, NeoForge | Fabric, NeoForge    |

\* Tierify is a Fabric mod. On Forge it works through Sinytra Connector.

If there's any mod that breaks functionality, request it and it will be added

---

## Config

The config file is `config/smart_tooltip_scroll.json5`. With YACL installed it can also be changed in-game.

| Key                          | Default    | Meaning                                                                                                                                                |
|------------------------------|------------|--------------------------------------------------------------------------------------------------------------------------------------------------------|
| `custom_tooltip_dimensions`  | `true`     | Turns the size limit and the scroll on or off                                                                                                          |
| `max_width_percentage`       | `50`       | Max tooltip width, as a percentage of the window (1-100)                                                                                               |
| `max_height_percentage`      | `50`       | Max tooltip height, as a percentage of the window (1-100)                                                                                              |
| `title_overflow_mode`        | `"SCROLL"` | What a title wider than the tooltip does. `"TRUNCATE"` cuts it and adds `...`, `"WRAP"` splits it into several lines and `"SCROLL"` slides it sideways |
| `title_centering`            | `true`     | Centers the title in the tooltip                                                                                                                       |
| `title_scroll_speed`         | `25`       | Speed of the sideways title scroll (1-100)                                                                                                             |
| `title_scroll_pause_time_ms` | `2000`     | How long the sideways title scroll stops at each end, in milliseconds                                                                                  |
| `scroll_easing_style`        | `"SMOOTH"` | Scroll animation. `"CLASSIC"` keeps the same speed, `"SMOOTH"` slows down at the end and `"SNAPPY"` is quick                                           |
| `scroll_smoothness`          | `0.25`     | `0.0` scrolls instantly, `1.0` is the smoothest                                                                                                        |
| `lines_per_scroll`           | `1.5`      | Lines scrolled with each step of the mouse wheel (0.5-5)                                                                                               |
| `lock_container_scrolling`   | `true`     | The mouse wheel only scrolls the tooltip, not the screen behind it (like the creative inventory)                                                       |
| `obscure_compat`             | `true`     | Size limit and scroll for Obscure Tooltips' tooltips                                                                                                   |
| `tooltip_overhaul_compat`    | `true`     | Size limit and scroll for Tooltip Overhaul's tooltips                                                                                                  |

---

## Dependencies

- [S-Lib](https://github.com/Stalemated/s-lib) 4.1.0 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen

#### Fabric only
- [Fabric API](https://modrinth.com/mod/fabric-api)
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

#### Forge only
- Forge 47.3.6 or newer

---

## Building from Source

Building needs JDK 25 and S-Lib in your mavenLocal, or set `slibLocal=false` in `gradle.properties` to pull it from Modrinth's Maven.

If going the first route, publish S-Lib first with `./gradlew publishToMavenLocal` in the [S-Lib repository](https://github.com/Stalemated/s-lib).

### Useful commands

The sources in git are written for `1.20.1-fabric`. To work on another version and loader:

```bash
./gradlew "Set active project to 1.21.1-neoforge"
```

Go back before committing:

```bash
./gradlew "Reset active project"
```

Build and test every version, then collect the jars in `build/libs/<mod version>/`:

```bash
./gradlew build
```

```bash
./gradlew buildAndCollect
```

---

## License

[MIT](LICENSE)
