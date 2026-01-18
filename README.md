# Hytale Hologram Plugin

A Hytale plugin that allows you to create floating text holograms with Minecraft-style color codes and formatting.

## Features

- Create holograms with custom text
- Minecraft-style color codes support (`&a`, `&c`, `&e`, etc.)
- Multi-line support using `\n` or `|`
- In-memory storage (lightweight)
- List and remove holograms

## Commands

- `/hologram create <text>` - Create a hologram
- `/hologram list` - List all holograms
- `/hologram remove <id>` - Remove a hologram by ID

## Color Codes

Use `&` followed by a character for colors:
- `&0` - Black
- `&1` - Dark Blue
- `&2` - Dark Green
- `&3` - Dark Aqua
- `&4` - Dark Red
- `&5` - Dark Purple
- `&6` - Gold
- `&7` - Gray
- `&8` - Dark Gray
- `&9` - Blue
- `&a` - Green
- `&b` - Aqua
- `&c` - Red
- `&d` - Light Purple
- `&e` - Yellow
- `&f` - White
- `&l` - Bold
- `&m` - Strikethrough
- `&n` - Underline
- `&o` - Italic
- `&r` - Reset

## Examples

```
/hologram create &aHello &bWorld!
/hologram create &lBold Text&r\n&oItalic Line 2
/hologram create &6Gold|&cRed|&9Blue
/hologram list
/hologram remove <id-from-list>
```

## Setup

### 1. Build the Plugin

```bash
./gradlew build
```

### 2. Run the Server

```bash
./gradlew runServer
```

## Note

Holograms are stored in-memory and will not persist between server restarts. This is a lightweight implementation for testing and development.

