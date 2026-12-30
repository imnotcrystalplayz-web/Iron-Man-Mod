package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class FlightSystem {
    private static final double DRAIN_PER_TICK = 0.5 / 1200.0;

    private FlightSystem() {}

    public static void register() {
        PayloadTypeRegistry.serverboundPlay().register(
                FlightTogglePayload.TYPE, FlightTogglePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(FlightTogglePayload.TYPE,
                (payload, context) -> setFlight(context.player(), payload.enabled()));

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!player.getAbilities().flying) continue;

                if (!wearingFullSuit(player)) {
                    stopFlight(player);
                    continue;
                }

                double battery = player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
                if (battery <= 0.0) {
                    player.setAttached(BatteryData.MAIN_BATTERY, 0.0);
                    stopFlight(player);
                    continue;
                }

                player.setAttached(BatteryData.MAIN_BATTERY,
                        Math.max(0.0, battery - DRAIN_PER_TICK));

                if (player.tickCount % 3 == 0 && player.level() instanceof net.minecraft.server.level.ServerLevel level) {
                    double x = player.getX();
                    double y = player.getY();
                    double z = player.getZ();
                    level.sendParticles(ParticleTypes.FLAME, x - 0.34, y + 0.25, z, 1, 0.025, 0.02, 0.025, 0.01);
                    level.sendParticles(ParticleTypes.FLAME, x + 0.34, y + 0.25, z, 1, 0.025, 0.02, 0.025, 0.01);
                    level.sendParticles(ParticleTypes.FLAME, x - 0.18, y + 0.08, z, 1, 0.02, 0.02, 0.02, 0.01);
                    level.sendParticles(ParticleTypes.FLAME, x + 0.18, y + 0.08, z, 1, 0.02, 0.02, 0.02, 0.01);
                }
            }
        });
    }

    private static void setFlight(Player player, boolean enabled) {
        if (!enabled) {
            stopFlight(player);
            return;
        }

        if (!wearingFullSuit(player)
                || player.getAttachedOrCreate(BatteryData.MAIN_BATTERY) <= 0.0) {
            return;
        }

        player.getAbilities().mayfly = true;
        player.getAbilities().flying = true;
        player.onUpdateAbilities();
    }

    private static void stopFlight(Player player) {
        player.getAbilities().flying = false;
        player.getAbilities().mayfly = false;
        player.onUpdateAbilities();
    }

    private static boolean wearingFullSuit(Player player) {
        int tier = MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST));
        return tier > 0
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.HEAD)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.LEGS)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.FEET)) == tier;
    }
}
