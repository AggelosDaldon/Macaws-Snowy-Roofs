# Daldon's Snowy Roofs — Forge 1.20.1

Dynamic snow accumulation and visual overlays for Macaw's Roofs.

- Requires Macaw's Roofs 2.3.x (`mcwroofs`) and Forge 47.x.
- Eight stages of natural snow accumulation and melting, manual snow placement, shovel removal, and synced steep base/top pairs.
- Optional Every Compat (Wood Good) and Every Compat (Stone Zone) integration. Stone Zone's seven normal and seven stone-brick roof families are identified by their generated IDs; their underlying stone texture remains visible through partial snow.
- No changes to roof block IDs or collision. Install on both clients and server for multiplayer.

## Build

Use Java 17, Gradle 8.x and ForgeGradle 6, with network access to Forge Maven. From the project folder, run `gradle build`. The built jar will be in `build/libs/`.

**Status:** Check GitHub Actions for build status. In-game verification is still required, especially dynamic Stone Zone textures and all orientations.

