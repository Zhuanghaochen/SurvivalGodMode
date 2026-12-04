# SurvivalGodMode (client-side experiment)

- Minecraft: 26.1.1
- Fabric Loader: 0.19.3+
- Java: 25+
- Build: GitHub Actions (`gradle build`)

## What this version does

Press **Enter** to toggle a client-side filter for the `ClientboundDamageEventPacket` notification when the local player is the victim and the damage source is either:

- attributed to a `Player` (including player-fired projectiles where the server identifies the shooter as the causing entity), or
- tagged with `minecraft:is_explosion`.

Other damage event notifications are passed through.

## Important limitation

This is **not server-side damage immunity**. The server has already applied damage before sending the packet. This mod only cancels a client-side damage-event notification; health synchronization, knockback, death, and server-side state remain authoritative and are not blocked. Do not rely on this mod to survive damage or to bypass server protections.

## Build

Requires JDK 25 and Gradle 9.4.0 or newer compatible with the configured Fabric Loom version:

```bash
gradle build
```

The built JAR is in `build/libs/`.
