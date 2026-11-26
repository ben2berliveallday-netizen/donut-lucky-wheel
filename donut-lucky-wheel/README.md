# Donut Lucky Wheel

A client-side Fabric mod for Minecraft **1.21.11**. Use `/spin` (or `/luckywheel`) to open a roulette-style screen.

## Features
- Local client command: `/spin`
- Animated 4.5-second wheel
- 30% win / 70% lose roll
- Starter prize pool: 16 Diamond Blocks, 8 Netherite Ingots, Elytra, Beacon, Netherite Block, Dragon Egg
- No server-side installation required; this is a client-side visual helper

## Important limitations
- The mod **does not detect, verify, or charge** the 2,000,000 coin payment. The player must confirm payment manually before clicking Spin.
- It **does not grant items** on Donut SMP. A win is displayed on your screen; you must deliver the prize yourself.
- The roll is client-side and can be manipulated by the client owner. Do not present it as independently verifiable or server-enforced randomness.
- Check Donut SMP's rules before using a paid chance-based wheel. The server may restrict gambling or real-money/coin wagering mechanics.

## Build the uploadable JAR

Requirements: **JDK 21** and **Gradle 9.2.1** (or a compatible Gradle 9.x release).

1. Open a terminal in this folder.
2. Run `gradle build`.
3. The uploadable mod JAR will be in `build/libs/`. Choose `donut-lucky-wheel-1.0.0.jar` (not a `-sources` or `-dev` JAR).
4. In Modrinth, create a new project with project type **Mod**, loader **Fabric**, and game version **1.21.11**. Upload that JAR as a version file.

Fabric API is a required dependency and should be marked as required on the Modrinth version page.

## Dependencies
- Minecraft 1.21.11
- Fabric Loader 0.18.1+
- Fabric API 0.141.1+1.21.11
- Java 21+
