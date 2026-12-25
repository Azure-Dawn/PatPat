# PatPat for LabyMod 4

A LabyMod 4 port of [LopyMine/PatPat](https://github.com/LopyMine/PatPat).

## Minecraft compatibility

The LabyMod addon build targets Minecraft 1.21.11 and the 26.1+ versions currently listed in `gradle.properties` (26.1, 26.1.1, 26.1.2 and 26.3). GitHub Actions builds the declared version matrix.

The original PatPat Fabric project currently marks Fabric 26.1 as its active version. Fabric packet/server integration and the original client animation/rendering still need to be ported into this repository; a successful LabyMod addon build alone does not mean those Fabric features are implemented.

## Current status

This repository contains the LabyMod 4 addon scaffold, configuration and a basic local animation implementation. The original sound and texture assets are included. The complete original multiplayer packet flow, original hand renderer and full animation/resource-pack system are not yet integrated.

Original project license: LGPL-3.0. This port retains attribution to the original project; see [LICENSE](LICENSE).
