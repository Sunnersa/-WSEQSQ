# Adaptive Particles — prototype 0.1.0

Client-side Fabric prototype for Minecraft Java 26.3.

## Current milestone
- Lightweight particle aura around the local player.
- Aura radius and particle count respond to sprinting.
- Height/accents respond to whether the player is airborne.
- Particle emission is throttled to reduce unnecessary work.

## Planned milestones
1. Verify this base against the exact 26.3 Fabric toolchain.
2. Add a settings screen and manual mode switching.
3. Add model-space body formations (human silhouette, cube, sphere).
4. Add adaptive transitions and state-specific behavior (walking, sprinting,
   jumping, swimming, crouching, riding).
5. Add configurable colors, density, speed and performance limits.

## Build
Requires JDK 25 and Gradle compatible with Fabric Loom 1.19.
Run `gradle build` from this folder. The distributable JAR will be in `build/libs/`.

This source has not yet been compiled in this environment. If Gradle reports
API or dependency errors, share the complete build log so the code can be
adjusted against the exact 26.3 artifacts installed on your machine.
