package com.crystalplayz.ironmanmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

/** Block entity registrations for the two suit machines. */
public final class ModBlockEntities {
    public static final BlockEntityType<ChargerBlockEntity> CHARGER =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, IronManMod.id("charger"),
                    FabricBlockEntityTypeBuilder.create(ChargerBlockEntity::new, ModContent.CHARGER).build());

    public static final BlockEntityType<SuitsmithBlockEntity> SUITSMITH_TABLE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, IronManMod.id("suitsmith_table"),
                    FabricBlockEntityTypeBuilder.create(SuitsmithBlockEntity::new, ModContent.SUITSMITH_TABLE).build());

    private ModBlockEntities() {}
    public static void initialize() {}
}
