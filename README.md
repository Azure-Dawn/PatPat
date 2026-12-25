# PatPat for LabyMod 4

This repository contains a LabyMod 4 addon shell and a pinned copy of the original [LopyMine/PatPat](https://github.com/LopyMine/PatPat) Fabric project as the `patpat-fabric` submodule.

## Minecraft compatibility

The current target is **Minecraft 1.21.11 only**.

## Original PatPat functionality

The original PatPat Fabric implementation is built from the upstream source in `patpat-fabric`. This preserves the original hand renderer, animation/resource-pack system and multiplayer packet implementation instead of approximating the animation with the LabyMod humanoid model.

The build workflow produces two separate artifacts:

- `PatPat-LabyMod4`: the LabyMod addon shell.
- `PatPat-Fabric-1.21.11`: the original Fabric mod for Minecraft 1.21.11.

**Install the Fabric companion jar in the Minecraft `mods` folder** to use the original PatPat renderer and interaction. Fabric API is required. The companion is a separate Fabric mod; it is not loaded from inside the LabyMod addon jar.

## Source and license

The Fabric implementation is pinned to the upstream LopyMine/PatPat repository. Its original license is LGPL-3.0-only; see the upstream `LICENSE` and this repository's `LICENSE`.

No separate hand-animation API is needed; the renderer and packet handling come from the upstream PatPat Fabric implementation. Fabric API remains a required dependency.
