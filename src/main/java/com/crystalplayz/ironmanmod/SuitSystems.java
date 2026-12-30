package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Gives players the Mark I suit and applies its non-combat base effects while worn. */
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
                if (player.tickCount % 20 != 0 || !wearingFullMarkOne(player)) {
                    continue;
                }
                apply(player, MobEffects.REGENERATION, 4);
                apply(player, MobEffects.RESISTANCE, 9);
                apply(player, MobEffects.FIRE_RESISTANCE, 0);
                apply(player, MobEffects.SATURATION, 0);
                apply(player, MobEffects.NIGHT_VISION, 0);
            }
        });
    }

    private static void apply(Player player,
            net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect,
            int amplifier) {
        player.addEffect(new MobEffectInstance(effect, 45, amplifier, true, false, true));
    }

    private static boolean wearingFullMarkOne(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(MarkOneArmor.HELMET)
                && player.getItemBySlot(EquipmentSlot.CHEST).is(MarkOneArmor.CHESTPLATE)
                && player.getItemBySlot(EquipmentSlot.LEGS).is(MarkOneArmor.LEGGINGS)
                && player.getItemBySlot(EquipmentSlot.FEET).is(MarkOneArmor.BOOTS);
    }

    private static void equipMarkOneIfNeeded(Player player) {
        if (wearingFullMarkOne(player)) {
            return;
        }
        player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(MarkOneArmor.HELMET));
        player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(MarkOneArmor.CHESTPLATE));
        player.setItemSlot(EquipmentSlot.LEGS, new ItemStack(MarkOneArmor.LEGGINGS));
        player.setItemSlot(EquipmentSlot.FEET, new ItemStack(MarkOneArmor.BOOTS));
    }
}
