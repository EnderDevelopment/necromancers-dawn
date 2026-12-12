# Necromancer's Dawn — Minecraft Server Plugin

Necromancer's Dawn is a lightweight Minecraft plugin for Paper servers (Minecraft 1.21, Java 21) that makes joining a server friendlier and adds two handy quality-of-life commands. When a player joins, the plugin replaces the default join message with a colorful, personalized welcome and sends the player a private tip about the server's commands. It also registers two commands: `/spawn`, which teleports the player to the spawn point of the world they are in, and `/heal`, which restores full health, hunger, and saturation and extinguishes fire. The plugin is written in Java against the Paper/Bukkit API, uses the Adventure Component API for clean colored messages, has no external dependencies, and builds into a single drop-in jar with Maven — a simple, solid starter plugin for any server or as a base for your own commands.

## Install

1. Make sure your server runs Paper 1.21 or newer on Java 21.
2. Download or clone this project's source code.
3. Build it with Maven:
   ```
   mvn clean package
   ```
   The compiled jar is written to `target/plugin.jar`.
4. Copy `target/plugin.jar` into your server's `plugins/` folder.
5. Restart the server. On startup the console logs:
   `Plugin enabled: welcome message, /spawn and /heal are ready.`

## Use

- Welcome message: when a player joins, everyone sees a gold-and-yellow `Welcome, PlayerName!` message, and the joining player receives a private aqua message pointing them to `/spawn` and `/heal`.
- `/spawn` — teleports you to the spawn point of the world you are currently in, then confirms with a green message.
- `/heal` — sets your health to its maximum (up to 20), food level to 20, saturation to 20, and extinguishes fire, then confirms with a green message.
- Console and other non-player senders get a red "Only players can use this command." message if they try `/spawn` or `/heal`.

Notes:

- No configuration file is needed; the plugin works out of the box once it is in the plugins folder.
- No permission nodes are defined, so both commands are available to every player by default.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/d822de3b-0934-41b8-8c37-e29c4ce9cc60?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=d822de3b-0934-41b8-8c37-e29c4ce9cc60
