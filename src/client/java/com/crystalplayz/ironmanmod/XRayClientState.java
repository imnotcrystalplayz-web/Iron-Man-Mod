package com.crystalplayz.ironmanmod;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class XRayClientState {
    private static volatile boolean enabled;

    private XRayClientState() {}

    public static void setEnabled(boolean value) {
        enabled = value;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    private static boolean is(BlockState state, Block normal, Block deepslate) {
        return state.is(normal) || state.is(deepslate);
    }

    public static boolean isOre(BlockState state) {
        return is(state, Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE)
                || is(state, Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE)
                || is(state, Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE)
                || is(state, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE)
                || is(state, Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE)
                || is(state, Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE)
                || is(state, Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE)
                || is(state, Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE)
                || state.is(Blocks.NETHER_QUARTZ_ORE)
                || state.is(Blocks.ANCIENT_DEBRIS)
                || state.is(ModContent.ENERGY_ORE)
                || state.is(ModContent.DEEPSLATE_ENERGY_ORE)
                || state.is(ModContent.ENERGY_BLOCK);
    }
}