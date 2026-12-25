# PatPat for LabyMod 4

A LabyMod 4 port of [LopyMine/PatPat](https://github.com/LopyMine/PatPat).

## Goal

Bring the original PatPat experience to LabyMod 4: interact with living entities to pet them, with custom animation/resource-pack support where the LabyMod API and Minecraft version allow it.

## Minecraft compatibility

The Gradle build is configured with the Minecraft version matrix from the official LabyMod addon template. This is the set of versions currently declared in `gradle.properties`; it is not a guarantee that every feature behaves identically on every version.

## Current status

This repository contains the LabyMod 4 addon project scaffold and CI build. The actual entity-interaction and rendering/animation port is not implemented yet. The original Fabric implementation cannot be copied directly into a LabyMod addon because it depends on Fabric/Minecraft internals.

Original project license: LGPL-3.0. This port retains attribution to the original project; see [LICENSE](LICENSE).
