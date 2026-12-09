# Changelog

## 3.0.0

**STS moves to S-Lib 4, and the 1.21.1 version catches up with everything added in 2.x!**

### Changes
- This is the first update since 1.1.1 on 1.21, so it brings everything added in 2.x: title centering, the scroll easing styles, `lines_per_scroll`, the title scroll speed and pause, the bypass key, and compat with Tooltip Overhaul, Obscure Tooltips, Spell Engine, and Pufferfish's Skills
- STS now needs S-Lib 4.1.0 or newer
- On Forge, STS now needs Forge 47.3.6 or newer
- Tooltip Overhaul older than 2.1.0, and Iceberg older than 1.3.0 on Minecraft 1.21 and 1.21.1, are now marked as incompatible

### Fixes
- Tooltip scroll not resetting when the same item's tooltip gets more or fewer lines (for example when holding Shift or pressing F3+H)
- Crash when the game window is tiny
- Crash with Tooltip Overhaul 2.0+ when STS measured a tooltip before Tooltip Overhaul had finished setting it up
- Spell Engine tooltips getting resized with `custom_tooltip_dimensions` turned off
- Very long item names hiding the body of a Tooltip Overhaul tooltip
- Long or wrapped titles overlapping the rest of the tooltip with Tooltip Overhaul 2.1
- the scrollbar of Tooltip Overhaul tooltips sitting away from the right edge when the rarity text is wider than the max width
- Changing the system clock no longer makes the scroll animation jump

## 2.4.0+1.20.1

### General Changes
- Updated the mod to work with S-Lib 3.0.1

## 2.3.2+1.20.1

### Fix
- STS is now fully compatible with 2.0.0+ versions of Tooltip Overhaul! (Fixed crash when opening your inventory with the 2.0.0+ version of Tooltip Overhaul installed)

## 2.3.1+1.20.1

### Fixes
- Internal tooltip context now gets cleared at the start of each rendering cycle. This fixes some tooltips flickering in some screens (such as AE2's terminals)
- Updated S-Lib dependency to 2.0.0 to implement a more unified way to register config files

## 2.3.0+1.20.1

**This update adds compat with Tooltip Overhaul, Tierify x Tooltip Overhaul compat, new scroll animation styles, scroll speed controls, and a bypass keybind.**

### New Features
- Added complete compatibility with **Tooltip Overhaul**. This includes STS tooltip scrolling, resizing, title overflow settings as well as title centering
- Added compatibility between **Tierify** and **Tooltip Overhaul**, allowing TO's components to get drawn inside a Tierify tooltip
- Added a new config option to change the scroll easing/animation formula:
  - Classic: Constant scrolling speed
  - Smooth: Natural scrolling with soft deceleration (default and how it behaved before)
  - Snappy: Quick and responsive scrolling
- Added a `lines_per_scroll` config slider to control how many lines are scrolled per mouse wheel tick (default: `1.5`)
- Added a configurable keybind to bypass tooltip scrolling and scroll the parent container instead
- Added compatibility with **Spell Engine** for spell tooltips inside the Spell Binding Table

### Fixes
- Fixed tooltip scrolling not being reset when viewing a different item
- Fixed crashes by fixing mixin bytecode targets
- Improved stability (and code readability)

## 2.2.0+1.20.1

**This update adds compatibility with Obscure Tooltips!**

### Changes
- Added complete compatibility with **Obscure Tooltips**. This includes STS tooltip scrolling, resizing, title overflow settings as well as title centering
- Removed the Puffish Skills compat toggle, making it permanent

### Fixes
- Cleaned up magic numbers and hardcoded margins, now dynamically reading them from compatible mods' configs
- Fixed an issue where sometimes LT incorrectly applied a 24px model offset to wrapped title lines in EMI
- Fixed an issue where the title centering algorithm would miscalculate the available width when LT was loaded due to invisible spaces injected by LT
- Fixed potential crashes in Forge due to using Fabric logic

## 2.1.1+1.20.1

### Fixes
- Fixed crash when using Pufferfish's Skills versions under 0.17.0


## 2.1.0+1.20.1

This version adds **Title Centering**, **Pufferfish's Skills compat**, and fixes to different crashes.

### New Features
- Added a title centering config option. It automatically centers the item or tooltip title horizontally within the available tooltip space.
- Added full compatibility with Pufferfish's Skills skill trees. Toggleable via the `puffish_compat` config option.

### Fixes
- Refactored quite a bit of the architecture to fix crashes when clearing lists (fixes `UnsupportedOperationException` crash) as well as crashing in Forge due to mixins
- Fixed minor alignment discrepancies when comparing LT and Tierify tooltips. (Especially title alignment)

### Updates
- Updated S-Lib dependency to 1.0.5

## 2.0.2+1.20.1

### Fixes
- Fixed a crash (`NullPointerException`) that could occur when rendering Legendary Tooltips compatibility without a valid item. (e.g. Traveler's Backpack)
- Fixed a visual bug where small tooltips would sometimes have an artificial empty space on the right side.

## 2.0.1+1.20.1

### Fixes
- Refactored internal calculations to optimize memory allocation
- Fixed the wrap logic to only target problematic mods (EMI, Iceberg) instead of overriding vanilla behavior globally. This restores compatibility with other mods that rely on native text wrapping (such as Tips, Boss Checklist, EMI Effect Addon, etc.).
- Preventatively fixed integer overflows in wrapping behavior by setting safer maximum limits.

## 2.0.0+1.20.1

### Changes
- **Internal State Overhaul:** Massive restructuring of the internal tooltip state management to resolve multiple critical layout bugs caused by third-party mod interactions (EMI, Legendary Tooltips, Tierify, Tooltip Overhaul).

### Fixes
- Fixed an issue where displaying a scrollable tooltip from Tooltip Overhaul would cancel scrolling for STS tooltips
- Fixed an issue where text would stop being wrapped for other mods (logic is only enabled for Legendary Tooltips compatibility)
- Fixed a bug where tooltips with less than 3 lines had an artificial empty space inserted at the bottom.

## 1.1.1+1.20.1

### Changes
- Changed default smoothness to 0.25 from 0.5 (250ms)

### Fix
- Fixed crashes due to mixins in both platforms

## 1.1.0

### New Features
- **Smooth Tooltip Scrolling:** Added FPS-independent, time-based smooth scrolling animation. Includes a new config option to adjust the scroll smoothness factor (from `0.0` for instant scrolling up to `1.0` for maximum smoothness).
- **EMI Compatibility:** Added full compatibility with EMI item tooltips. Features scrolling, resizing, and title overflow strategies within EMI's custom tooltip rendering.
- **Language Support:** Added Spanish and English localization for the new config options.

### Improvements & Fixes
- **Compatibility Optimization:** General optimization for mod compatibility functionality. 
- **Tooltip Resizing Fix:** Fixed a bug where tooltips sometimes failed to resize properly.

## 1.0.0

**This is the first standalone release of Smart Tooltip Scroll, decoupling all scrolling, resizing, and tooltip dimension logic from Custom Tooltip API into a dedicated mod!**

### Existing Features (From CTA 3.3.0)
- **Scrollable Tooltips:** Tooltips that are too long to fit on your screen can now be scrolled easily using your mouse wheel.
- **Resizable Tooltips:** Limit the maximum width and height of tooltips to a percentage of your screen, ensuring they never take up too much space.
- **Smart Scrolling Toggles:** Toggle scroll behavior in other containers (like the Creative Inventory) to prevent conflicts with other scrolling menus.

### New Features
- **Title Overflow Handling:** Added three smart ways to handle item names that are too long for the tooltip:
  - *Wrap:* Wraps the item name onto multiple lines cleanly.
  - *Truncate:* Cuts off the name at the tooltip's edge.
  - *Horizontal Scroll:* Automatically scrolls the item name back and forth dynamically.
- **Text Style Preservation:** Wrapping text now perfectly preserves custom colors, gradients, bold, and italic formatting without breaking the visual style.
- **Legendary Tooltips Compatibility:** Solved overlap bugs when rendering Legendary Tooltips components, ensuring clean spacing and alignment.
- **Tierify Compatibility:** The first scroll mod to fully support Tierify, allowing tooltips to scroll and wrap text correctly while viewing a tiered item. Also makes Legendary Tooltips compatible with it.
- **Language Support:** Added German translations and updated Spanish translations.

### Fixes
- Fixed a bug where text would draw over the bottom border of a tooltip when scrolling was active.
- Fixed spacing issues to ensure the gap between elements remains perfectly uniform.
- Fixed native wrapping issues on Forge and NeoForge.