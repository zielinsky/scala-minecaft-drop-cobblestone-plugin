# CobblestoneDrop – Minecraft Plugin (Scala 3)

A Minecraft plugin for PaperMC servers written in Scala 3. Drops custom items from stone blocks according to configurable chances and Y-levels.

## Prerequisites

- Java 17 or higher
- SBT (Scala Build Tool)
- Scala 3.3.4 LTS
- PaperMC server (1.20.2 or compatible version)

## Project Structure

```
cobblestone-drop/
├── build.sbt
├── project/
│   ├── build.properties
│   └── plugins.sbt
├── src/
│   └── main/
│       ├── scala/
│       │   └── com/zielinsky/cobblestonedrop/
│       │       ├── Main.scala         # Main plugin class
│       │       └── CobblestoneDrop.scala # Drop logic
│       └── resources/
│           ├── plugin.yml     # Plugin configuration
│           └── config.yml     # Drop configuration
└── README.md
```

## Building the Plugin

1. **Clean and compile:**
   ```bash
   sbt clean compile
   ```
2. **Create plugin JAR:**
   ```bash
   sbt assembly
   ```
   This will create a JAR file in `target/scala-3.3.4/cobblestone-drop-1.0.0.jar`

## Features

- Custom item drops from breaking stone blocks
- Drop chances and item types configurable in YAML
- Per-item Y-level (maxY) restriction for drops
- Written in modern Scala 3

## Configuration

Edit `src/main/resources/config.yml` to customize drop behavior:

```yaml
items:
  cobblestone:
    amount: 1
    chance: 50.0
    maxY: 256
  stone:
    amount: 1
    chance: 10.0
    maxY: 100
  iron_ore:
    amount: 1
    chance: 5.0
    maxY: 64
  diamond:
    amount: 1
    chance: 1.0
    maxY: 16
```
- **material**: The item name (key, e.g. `diamond`, `iron_ore`, `cobblestone`). Must match a valid Bukkit `Material` name (case-insensitive).
- **amount**: How many items to drop if selected.
- **chance**: Percent chance (0-100) for this item to drop when a stone block is broken.
- **maxY**: The maximum Y-level at which this item can drop (inclusive).

## How it Works

- When a player breaks a stone block, the plugin:
  - Filters items by the block's Y-level (<= maxY)
  - Rolls a random chance for each item (cumulative, roulette wheel selection)
  - Drops the selected item at the block's location
  - Removes the stone block

## No Commands or Permissions

This plugin does not add any commands or permissions. All configuration is done via `config.yml`.

## Troubleshooting

- Ensure your item keys in config.yml match valid Bukkit `Material` names (see [Spigot Javadocs](https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/Material.html)).
- Check server logs for errors if drops do not work as expected.

## License

This project is provided as-is for educational and development purposes. 