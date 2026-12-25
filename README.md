# PatPat for LabyMod 4

A LabyMod 4 port of [LopyMine/PatPat](https://github.com/LopyMine/PatPat).

## Minecraft compatibility

For now, this repository targets **Minecraft 1.21.11 only**. The GitHub Actions build is configured to produce the 1.21.11 addon artifact.

The original PatPat Fabric project currently marks Fabric 26.1 as its active version. Fabric packet/server integration and the original client animation/rendering still need to be ported into this repository; a successful LabyMod addon build alone does not mean those Fabric features are implemented.

## Current status

This repository contains the LabyMod 4 addon scaffold, configuration and a basic local animation implementation. The original sound and texture assets are included. The complete original multiplayer packet flow, original hand renderer and full animation/resource-pack system are not yet integrated.

Original project license: LGPL-3.0. This port retains attribution to the original project; see [LICENSE](LICENSE).
