# World Connect

**Minecraft:** 1.21.11  
**Loader:** NeoForge 21.11.48  
**Java:** 21  
**Version:** 0.1.0 Alpha

World Connect aims to let friends play together across the internet, with consent-based resource-pack synchronization and mod compatibility checks.

## Alpha 0.1.0

This initial commit provides:
- NeoForge mod entry point and metadata.
- Java 21 / NeoForge Gradle build configuration.
- GitHub Actions build workflow.
- Initial feature roadmap.

Not implemented yet: internet relay, invitations, cross-network connectivity, mod installation, or automatic resource downloads. This starter build does not yet make worlds joinable over the internet.

## Planned architecture

1. Host session and invitation flow.
2. Authenticated relay / rendezvous service for players behind different routers.
3. Compatibility manifest for Minecraft, NeoForge, and installed mods.
4. Explicit consent before downloading server resource packs.
5. Strict validation, size limits, hashes, and safe download handling.

Mods containing executable code cannot be safely installed like resource packs. Any future mod-sync feature must clearly identify required mods, verify their source and versions, and require a separate install/restart step.

## Build

Requires JDK 21.

```bash
gradle build
```

The JAR is created in `build/libs/`.
