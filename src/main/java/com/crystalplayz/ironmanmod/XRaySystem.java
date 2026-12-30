package com.crystalplayz.ironmanmod;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class XRaySystem {
    private static final double DRAIN_PER_TICK = 0.05 / 1200.0;
    private static final Set<UUID> ACTIVE = ConcurrentHashMap.newKeySet();

    private XRaySystem() {}

    public static void register() {
        PayloadTypeRegistry.serverboundPlay().register(
                XRayTogglePayload.TYPE, XRayTogglePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(XRayTogglePayload.TYPE,
                (payload, context) -> {
                    Player player = context.player();
                    if (!payload.enabled()) {
                        ACTIVE.remove(player.getUUID());
                        return;
                    }
                    if (wearingFullSuit(player)
                            && player.getAttachedOrCreate(BatteryData.MAIN_BATTERY) > 0.0) {
                        ACTIVE.add(player.getUUID());
                    }
                });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!ACTIVE.contains(player.getUUID())) continue;
                if (!wearingFullSuit(player)) {
                    ACTIVE.remove(player.getUUID());
                    continue;
                }
                double battery = player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
                if (battery <= 0.0) {
                    player.setAttached(BatteryData.MAIN_BATTERY, 0.0);
                    ACTIVE.remove(player.getUUID());
                    continue;
                }
                player.setAttached(BatteryData.MAIN_BATTERY,
                        Math.max(0.0, battery - DRAIN_PER_TICK));
            }
        });
    }

    private static boolean wearingFullSuit(Player player) {
        int tier = MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST));
        return tier > 0
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.HEAD)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.LEGS)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.FEET)) == tier;
    }
}