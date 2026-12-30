package com.crystalplayz.ironmanmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Registry for the first Energy materials and machine blocks. */
public final class ModContent {
    private ModContent() {}

    public static final Block ENERGY_ORE = registerBlock("energy_ore", 3.0f, 3.0f);
    public static final Block DEEPSLATE_ENERGY_ORE = registerBlock("deepslate_energy_ore", 4.5f, 3.0f);
    public static final Block ENERGY_BLOCK = registerBlock("energy_block", 5.0f, 6.0f);
    public static final Block SUITSMITH_TABLE = registerBlock("suitsmith_table", 3.5f, 6.0f);
    public static final Block CHARGER = registerBlock("charger", 3.5f, 6.0f);

    public static final Item ENERGY_INGOT = Items.register(
            IronManMod.id("energy_ingot"), new Item.Properties());
    public static final Item ENERGY_PICKAXE = Items.register(
            IronManMod.id("energy_pickaxe"), new Item.Properties());

    private static Block registerBlock(String path, float hardness, float resistance) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, IronManMod.id(path));
        Block block = Blocks.register(key, Block::new,
                BlockBehaviour.Properties.of().strength(hardness, resistance));
        Items.register(block);
        return block;
    }

    public static void initialize() {
        IronManMod.LOGGER.info("Registered Energy materials and machine blocks.");
    }
}
