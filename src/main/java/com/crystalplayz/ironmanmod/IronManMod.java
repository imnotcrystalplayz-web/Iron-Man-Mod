package com.crystalplayz.ironmanmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IronManMod implements ModInitializer {
    public static final String MOD_ID = "ironmanmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModContent.initialize();
        MarkOneArmor.initialize();
        ModBlockEntities.initialize();
        ModMenuTypes.initialize();
        SuitSystems.register();
        FlightSystem.register();
        XRaySystem.register();
        EnergyPickaxeMining.register();
        EnergyMeteorFeature.register();
        EnergyOreGeneration.register();
        EnergyMeteorGeneration.register();
        LOGGER.info("Iron Man Mod initialized.");
    }
}