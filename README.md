# Waterdog Logger

A simple packet logger plugin for Minecraft: Bedrock Edition, built for the Waterdog proxy. This plugin logs incoming packets from clients, making it useful for debugging network traffic and as a foundation for reverse engineering Bedrock protocol interactions.

## Features

- Logs client-bound / server-bound packets for each connected player.
- Easy to extend: Filter specific packet types or directions in the handler.
- Lightweight and non-intrusive: Uses Waterdog's plugin packet handler system.

## Requirements

- Waterdog proxy (version 2.0.4-SNAPSHOT or compatible).
- Java 22 (or the minimum java that's needed by the Waterdog proxy).
- Kotlin runtime.

## Installation

1. Build the plugin JAR:
   ```bash
   ./gradlew shadowJar
   ```
   This will generate `waterdog-logger-1.0-SNAPSHOT-all.jar` in the `build/libs/` directory.

2. Copy the JAR file to your Waterdog proxy's `plugins/` directory.

3. Restart the Waterdog proxy. The plugin will automatically enable and log its status.

## Usage

Once installed and enabled, the plugin will:
- Register a packet handler for each player upon server connection.
- Log client-bound packets in the console, including the player name, direction, and packet type.

Example log output:
```
[PlayerName] CLIENT_BOUND - LoginPacket
```

### Customization

To filter or modify logging behavior, edit `PacketLoggerHandler.kt`:
- Uncomment or add packet types in the `when` statement to skip logging specific packets (e.g., `BedrockPacketType.MOVE_ENTITY_DELTA`).
- Adjust the direction filter to include server-bound packets by modifying the `directionStr` logic.

## Building from Source

This project uses Gradle with Kotlin DSL.

1. Clone the repository.
2. Run `./gradlew build` to compile and test.
3. Use `./gradlew shadowJar` to create a shaded JAR with all dependencies.

### Dependencies

- Waterdog API (compile-only): `dev.waterdog.waterdogpe:waterdog:2.0.4-SNAPSHOT`
- Kotlin JVM plugin.

## Contributing

Feel free to fork and submit pull requests for improvements, such as additional packet filters or logging formats.

## Author

Afif87123