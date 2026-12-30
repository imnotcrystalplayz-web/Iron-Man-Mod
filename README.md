# Iron Man Mod

Minecraft Java Edition mod for **Minecraft 26.3** using **Fabric**.

## Implemented foundation

- Fabric Loom configured for Minecraft 26.3's unobfuscated environment.
- Fabric Loader and Fabric API dependencies.
- Registered Energy Ore and Deepslate Energy Ore.
- Registered Energy Block, Energy Ingot, Energy Pickaxe, Suitsmith Table, and Charger.
- English display names for the registered content.

## Suit upgrade tiers

- **Mark I:** base effects, 100% maximum battery.
- **Mark II:** twice Mark I effects, 200% maximum battery.
- **Mark III:** three times Mark I effects, no maximum battery.
- **Mark IV:** four times Mark I effects, except Strength 50; no maximum battery.
- **Mark V:** all effects level 255; no maximum battery.

## Remaining implementation

The registered content is currently a foundation, not a finished playable feature set. Recipes, textures/models, loot tables, machine screens and inventory logic, suit equipment, battery/HUD, flight, X-Ray, effects, and Energy Ancient Meteor generation still need implementation and in-game testing.

## Development

- Minecraft: 26.3 Java Edition
- Mod loader: Fabric
- Java toolchain: 25
- Build system: Gradle with Fabric Loom
- Mod ID: `ironmanmod`
