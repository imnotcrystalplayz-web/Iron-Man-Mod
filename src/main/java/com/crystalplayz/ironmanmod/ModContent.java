package com.crystalplayz.ironmanmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * Central registry for the first set of Iron Man mod materials and machines.
 * Functional machine screens and world generation are implemented in later
 * systems; these registrations establish their stable IDs first.
 */
public final class ModContent {
    private ModContent() {}

    public static final Block ENERGY_ORE = registerBlock("energy_ore", 3.0f, 3.0f);
    public static final Block DEEPSLATE_ENERGY_ORE = registerBlock("deepslate_energy_ore", 4.5f, 3.0f);
    public static final Block ENERGY_BLOCK = registerBlock("energy_block", 5.0f, 6.0f);
    public static final Block SUITSMITH_TABLE = registerBlock("suitsmith_table", 3.5f, 6.0f);
    public static final Block CHARGER = registerBlock("charger", 3.5f, 6.0f);

    public static final Item ENERGY_INGOT = Items.register(
            IronManMod.id("energy_ingot"), new Item.Properties());
    public static final Item ENERGY_BLOCK_ITEM = Items.register(ENERGY_BLOCK);
    public static final Item ENERGY_PICKAXE = Items.register(
            IronManMod.id("energy_pickaxe"), new Item.Properties().pickaxe(Blocks.IRON_BLOCK, 8.0f, 1.0f));

    private static Block registerBlock(String path, float hardness, float resistance) {
        Identifier id = IronManMod.id(path);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
        Block block = Blocks.register(key, Block::new,
                BlockBehaviour.Properties.of().strength(hardness, resistance));
        Items.register(block);
        return block;
    }

    public static void initialize() {
        IronManMod.LOGGER.info("Registered Iron Man materials and machine blocks.");
    }
}
