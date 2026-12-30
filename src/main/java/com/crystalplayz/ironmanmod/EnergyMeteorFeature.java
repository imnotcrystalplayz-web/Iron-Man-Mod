package com.crystalplayz.ironmanmod;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.util.RandomSource;

/** Places the exact 7x7x7 Energy Ancient Meteor pattern. */
public record EnergyMeteorFeature() implements Feature {
    public static final MapCodec<EnergyMeteorFeature> CODEC =
            MapCodec.unit(new EnergyMeteorFeature());

    private static final String[] SLICE = {
            "./////.",
            "/..?../",
            "/...../",
            "/?.?.?/",
            "/...../",
            "/..?../",
            "./////."
    };

    @Override
    public MapCodec<EnergyMeteorFeature> codec() {
        return CODEC;
    }

    public static void register() {
        Registry.register(
                BuiltInRegistries.FEATURE_TYPE,
                IronManMod.id("energy_meteor"),
                CODEC
        );
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator,
                         RandomSource random, BlockPos origin) {
        BlockState host = level.getBlockState(origin);
        boolean deepslateHost = host.is(Blocks.DEEPSLATE);

        // The meteor's centre must be underground in stone or deepslate.
        if (!host.is(Blocks.STONE) && !deepslateHost) {
            return false;
        }

        for (int y = 0; y < 7; y++) {
            for (int z = 0; z < 7; z++) {
                for (int x = 0; x < 7; x++) {
                    char cell = SLICE[y].charAt(x);
                    BlockPos target = origin.offset(x - 3, y - 3, z - 3);

                    switch (cell) {
                        case '/': {
                            BlockState existing = level.getBlockState(target);
                            boolean useDeepslate = existing.is(Blocks.DEEPSLATE)
                                    || (existing.isAir() && deepslateHost);
                            level.setBlock(target,
                                    (useDeepslate ? ModContent.DEEPSLATE_ENERGY_ORE
                                            : ModContent.ENERGY_ORE).defaultBlockState(), 2);
                            break;
                        }
                        case '?':
                            level.setBlock(target, ModContent.ENERGY_BLOCK.defaultBlockState(), 2);
                            break;
                        default:
                            level.setBlock(target, Blocks.AIR.defaultBlockState(), 2);
                            break;
                    }
                }
            }
        }

        IronManMod.LOGGER.info("Generated an Energy Ancient Meteor at {}", origin);
        return true;
    }
}
