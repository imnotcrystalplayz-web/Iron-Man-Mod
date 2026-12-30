package com.crystalplayz.ironmanmod;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Mines a 9x9x9 cube around the block broken with the Energy Pickaxe. */
public final class EnergyPickaxeMining {
    private static final Set<UUID> ACTIVE_MINERS = ConcurrentHashMap.newKeySet();

    private EnergyPickaxeMining() {}

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register(
                (Level level, Player player, BlockPos brokenPos, BlockState brokenState, net.minecraft.world.level.block.entity.BlockEntity blockEntity) -> {
                    if (level.isClientSide()
                            || !player.getMainHandItem().is(ModContent.ENERGY_PICKAXE)
                            || !ACTIVE_MINERS.add(player.getUUID())) {
                        return;
                    }

                    try {
                        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
                        for (int x = -4; x <= 4; x++) {
                            for (int y = -4; y <= 4; y++) {
                                for (int z = -4; z <= 4; z++) {
                                    if (x == 0 && y == 0 && z == 0) {
                                        continue;
                                    }

                                    cursor.set(brokenPos.getX() + x, brokenPos.getY() + y, brokenPos.getZ() + z);
                                    BlockState state = level.getBlockState(cursor);
                                    if (state.isAir()
                                            || state.getDestroySpeed(level, cursor) < 0.0f
                                            || !player.getMainHandItem().isCorrectToolForDrops(state)) {
                                        continue;
                                    }

                                    level.destroyBlock(cursor, true, player);
                                }
                            }
                        }
                    } finally {
                        ACTIVE_MINERS.remove(player.getUUID());
                    }
                }
        );
    }
}
