package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Gives players Mark I and applies suit effects for the five tiers. */
public final class SuitSystems {
    private SuitSystems() {}

    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            var player = handler.getPlayer();
            player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
            player.getAttachedOrCreate(BatteryData.EMERGENCY_RESERVE);
            equipMarkOneIfNeeded(player);
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (var player : server.getPlayerList().getPlayers()) {
                if (player.tickCount % 20 != 0 || !wearingFullSuit(player)) continue;
                int tier = MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST));
                int regenAmplifier = switch (tier) {
                    case 1 -> 4;
                    case 2 -> 9;
                    case 3 -> 14;
                    case 4 -> 19;
                    case 5 -> 254;
                    default -> 0;
                };
                int resistanceAmplifier = switch (tier) {
                    case 1 -> 9;
                    case 2 -> 19;
                    case 3 -> 29;
                    case 4 -> 39;
                    case 5 -> 254;
                    default -> 0;
                };
                apply(player, MobEffects.REGENERATION, regenAmplifier);
                apply(player, MobEffects.RESISTANCE, resistanceAmplifier);
                apply(player, MobEffects.FIRE_RESISTANCE, tier == 5 ? 254 : 0);
                apply(player, MobEffects.SATURATION, tier == 5 ? 254 : 0);
                apply(player, MobEffects.NIGHT_VISION, tier == 5 ? 254 : 0);
            }
        });
    }

    private static void apply(Player player,
            net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect,
            int amplifier) {
        player.addEffect(new MobEffectInstance(effect, 45, amplifier, true, false, true));
    }

    private static boolean wearingFullSuit(Player player) {
        return MarkOneArmor.isSuitPiece(player.getItemBySlot(EquipmentSlot.HEAD))
                && MarkOneArmor.isSuitPiece(player.getItemBySlot(EquipmentSlot.CHEST))
                && MarkOneArmor.isSuitPiece(player.getItemBySlot(EquipmentSlot.LEGS))
                && MarkOneArmor.isSuitPiece(player.getItemBySlot(EquipmentSlot.FEET))
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.HEAD))
                    == MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST))
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.LEGS))
                    == MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST))
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.FEET))
                    == MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST));
    }

    private static void equipMarkOneIfNeeded(Player player) {
        if (wearingFullSuit(player)) return;
        player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(MarkOneArmor.MARK_I_HELMET));
        player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(MarkOneArmor.MARK_I_CHESTPLATE));
        player.setItemSlot(EquipmentSlot.LEGS, new ItemStack(MarkOneArmor.MARK_I_LEGGINGS));
        player.setItemSlot(EquipmentSlot.FEET, new ItemStack(MarkOneArmor.MARK_I_BOOTS));
    }
}
