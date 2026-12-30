package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Adds the rare Energy Ancient Meteor to Overworld biomes. */
public final class EnergyMeteorGeneration {
    private EnergyMeteorGeneration() {}

    public static void register() {
        ResourceKey<PlacedFeature> meteor = ResourceKey.create(
                Registries.PLACED_FEATURE, IronManMod.id("energy_meteor"));

        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES,
                meteor);
    }
}
