package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Adds the Energy ore placed features to every Overworld biome. */
public final class EnergyOreGeneration {
    private EnergyOreGeneration() {}

    public static void register() {
        ResourceKey<PlacedFeature> energyOre = ResourceKey.create(
                Registries.PLACED_FEATURE, IronManMod.id("energy_ore"));
        ResourceKey<PlacedFeature> deepslateEnergyOre = ResourceKey.create(
                Registries.PLACED_FEATURE, IronManMod.id("deepslate_energy_ore"));

        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                energyOre);
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                deepslateEnergyOre);
    }
}
