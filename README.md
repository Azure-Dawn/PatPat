# PatPat for LabyMod 4

This repository contains the LabyMod 4 addon, the original [LopyMine/PatPat](https://github.com/LopyMine/PatPat) Fabric companion (pinned as a submodule), and a Paper bridge for multiplayer packet relay.

## Target

Minecraft **1.21.11**.

## Components and artifacts

- **PatPat-LabyMod4** — LabyMod addon package and settings.
- **PatPat-Fabric-1.21.11** — upstream Fabric client companion. It contains the original PatPat hand renderer, frame animation/resource-pack handling, sound playback, keybind interaction and client packet handling.
- **PatPat-Paper-Bridge** — optional Paper 1.21.11 server plugin that relays the original PatPat V2 packets between nearby compatible clients.

The Paper bridge accepts the original C2S channel `patpat:pat_entity_c2s_packet_v2` and relays the original S2C channel `patpat:pat_entity_s2c_packet_v2`. It validates the target entity, visibility, interaction distance and a short cooldown.

### Installation

1. Install the LabyMod addon in LabyMod.
2. Install the Fabric companion jar and Fabric API in the Minecraft `mods` folder. This companion is currently required for the original PatPat hand renderer and its client-side interaction.
3. Install `PatPat-Paper-Bridge` on a Paper 1.21.11 server if the server does not run the original PatPat Fabric server implementation.
4. Do **not** run the Paper bridge and the original PatPat Fabric server mod together; both handle the same C2S packet and would relay duplicate animations.

Players need the compatible Fabric companion to render the original PatPat animation. The Paper plugin does not install client code and does not make vanilla clients render custom PatPat visuals.

## Build

GitHub Actions builds the addon, Fabric companion and Paper bridge as separate artifacts. The Paper bridge is built from `server-plugin/` with Java 21.

## Source and licensing

The Fabric companion is pinned to the upstream LopyMine/PatPat source. Its upstream license is LGPL-3.0-only; see the upstream `LICENSE` and this repository's `LICENSE`.
