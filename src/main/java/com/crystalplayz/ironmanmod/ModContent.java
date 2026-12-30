package com.crystalplayz.ironmanmod;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Registry for the Energy materials and machine blocks. */
public final class ModContent {
    private ModContent() {}

    private static final SoundType ENERGY_ORE_SOUND = new SoundType(
            1.5f, 1.0f, SoundEvents.AMETHYST_BLOCK_BREAK, SoundEvents.AMETHYST_BLOCK_STEP,
            SoundEvents.AMETHYST_BLOCK_PLACE, SoundEvents.AMETHYST_BLOCK_HIT, SoundEvents.AMETHYST_BLOCK_FALL
    );

    public static final Block ENERGY_ORE = registerBlock("energy_ore", 3.0f, 3.0f, ENERGY_ORE_SOUND);
    public static final Block DEEPSLATE_ENERGY_ORE = registerBlock("deepslate_energy_ore", 4.5f, 3.0f, ENERGY_ORE_SOUND);
    public static final Block ENERGY_BLOCK = registerBlock("energy_block", 5.0f, 6.0f);
    public static final Block SUITSMITH_TABLE = registerMachineBlock("suitsmith_table", SuitsmithTableBlock::new, 3.5f, 6.0f);
    public static final Block CHARGER = registerMachineBlock("charger", ChargerBlock::new, 3.5f, 6.0f);

    public static final Item ENERGY_INGOT = Registry.register(
            BuiltInRegistries.ITEM, IronManMod.id("energy_ingot"),
            new Item(new Item.Properties().setId(itemKey("energy_ingot"))));
    public static final Item ENERGY_PICKAXE = Registry.register(
            BuiltInRegistries.ITEM, IronManMod.id("energy_pickaxe"),
            new Item(new Item.Properties().setId(itemKey("energy_pickaxe"))
                    .pickaxe(ModMaterials.ENERGY_TOOL, 0.0f, -2.8f)));

    private static ResourceKey<Item> itemKey(String path) {
        return ResourceKey.create(Registries.ITEM, IronManMod.id(path));
    }

    private static Block registerBlock(String path, float hardness, float resistance) {
        return registerBlock(path, hardness, resistance, SoundType.STONE);
    }

    private static Block registerBlock(String path, float hardness, float resistance, SoundType sound) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, IronManMod.id(path));
        Block block = Blocks.register(key, Block::new,
                BlockBehaviour.Properties.of().strength(hardness, resistance).sound(sound));
        Registry.register(BuiltInRegistries.ITEM, IronManMod.id(path),
                new BlockItem(block, new Item.Properties().setId(itemKey(path))));
        return block;
    }

    private static Block registerMachineBlock(String path, Function<BlockBehaviour.Properties, Block> factory,
                                               float hardness, float resistance) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, IronManMod.id(path));
        Block block = Blocks.register(key, factory,
                BlockBehaviour.Properties.of().strength(hardness, resistance));
        Registry.register(BuiltInRegistries.ITEM, IronManMod.id(path),
                new BlockItem(block, new Item.Properties().setId(itemKey(path))));
        return block;
    }

    public static void initialize() {
        IronManMod.LOGGER.info("Registered Energy materials and machine blocks.");
    }
}
