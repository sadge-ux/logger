# Sadgissimo Logger

Server-side event forwarding mod for **Minecraft 1.21.1 / NeoForge 21.1.268**. Players do not need to install it on their clients.

## Events

- Player join / leave
- Player death
- Player dimension change
- Server start / stop

The mod sends JSON via HTTP POST to the Discord bot. The request includes an `x-mc-logger-key: <api_key>` header.

## Build on GitHub

1. Create a new empty GitHub repository.
2. Upload the contents of this folder to the repository root (not the enclosing folder).
3. Open **Actions** and enable workflows if GitHub asks.
4. Push a commit or run **Build NeoForge mod** using **Run workflow**.
5. Open the completed workflow and download the `sadgissimo-logger-neoforge-1.21.1` artifact.

The JAR is inside the downloaded artifact ZIP. Install the JAR in the Minecraft server's `mods` folder.

## Build locally

Requires Java 21 and Gradle 8.10.2 or newer compatible with the configured ModDevGradle plugin:

```bash
gradle clean build
```

Output: `build/libs/sadgissimo_logger-1.0.0.jar`.

## Configuration

On first startup, the mod creates:

`config/sadgissimo_logger.properties`

Edit it and restart the Minecraft server:

```properties
endpoint=http://83.168.105.56:8765/minecraft/events
api_key=CHANGE_ME_TO_A_LONG_RANDOM_SECRET
```

Set `endpoint` to the bot API URL reachable from the Minecraft container. Set `api_key` to the same long random secret configured in the bot. Do not publish this secret in GitHub or share it publicly. Use HTTPS or restrict access to the API port with your host firewall/private container network where possible.

**Important:** this repository contains the Minecraft mod only. The Discord bot must implement `POST /minecraft/events`, validate the `x-mc-logger-key` header, and process the event JSON. The mod does not create that endpoint by itself.
