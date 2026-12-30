package com.crystalplayz.ironmanmod;

import java.util.Map;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class MarkOneArmor {
    public static final TagKey<Item> REPAIRS_MARK_I =
            TagKey.create(Registries.ITEM, IronManMod.id("repairs_mark_i"));
    public static final ResourceKey<EquipmentAsset> ASSET =
            ResourceKey.create(EquipmentAssets.ROOT_ID, IronManMod.id("mark_i"));

    public static final ArmorMaterial MATERIAL = new ArmorMaterial(
            33,
            Map.of(ArmorType.HELMET, 2, ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 5, ArmorType.BOOTS, 2, ArmorType.BODY, 6),
            12, SoundEvents.ARMOR_EQUIP_IRON, 0.0f, 0.0f, REPAIRS_MARK_I, ASSET
    );

    public static final Item MARK_I_HELMET = register("mark_i_helmet", ArmorType.HELMET);
    public static final Item MARK_I_CHESTPLATE = register("mark_i_chestplate", ArmorType.CHESTPLATE);
    public static final Item MARK_I_LEGGINGS = register("mark_i_leggings", ArmorType.LEGGINGS);
    public static final Item MARK_I_BOOTS = register("mark_i_boots", ArmorType.BOOTS);
    public static final Item MARK_II_HELMET = register("mark_ii_helmet", ArmorType.HELMET);
    public static final Item MARK_II_CHESTPLATE = register("mark_ii_chestplate", ArmorType.CHESTPLATE);
    public static final Item MARK_II_LEGGINGS = register("mark_ii_leggings", ArmorType.LEGGINGS);
    public static final Item MARK_II_BOOTS = register("mark_ii_boots", ArmorType.BOOTS);
    public static final Item MARK_III_HELMET = register("mark_iii_helmet", ArmorType.HELMET);
    public static final Item MARK_III_CHESTPLATE = register("mark_iii_chestplate", ArmorType.CHESTPLATE);
    public static final Item MARK_III_LEGGINGS = register("mark_iii_leggings", ArmorType.LEGGINGS);
    public static final Item MARK_III_BOOTS = register("mark_iii_boots", ArmorType.BOOTS);
    public static final Item MARK_IV_HELMET = register("mark_iv_helmet", ArmorType.HELMET);
    public static final Item MARK_IV_CHESTPLATE = register("mark_iv_chestplate", ArmorType.CHESTPLATE);
    public static final Item MARK_IV_LEGGINGS = register("mark_iv_leggings", ArmorType.LEGGINGS);
    public static final Item MARK_IV_BOOTS = register("mark_iv_boots", ArmorType.BOOTS);
    public static final Item MARK_V_HELMET = register("mark_v_helmet", ArmorType.HELMET);
    public static final Item MARK_V_CHESTPLATE = register("mark_v_chestplate", ArmorType.CHESTPLATE);
    public static final Item MARK_V_LEGGINGS = register("mark_v_leggings", ArmorType.LEGGINGS);
    public static final Item MARK_V_BOOTS = register("mark_v_boots", ArmorType.BOOTS);

    private static Item register(String name, ArmorType type) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, IronManMod.id(name));
        Item item = new Item(new Item.Properties().setId(key).humanoidArmor(MATERIAL, type));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static boolean isSuitPiece(ItemStack stack) {
        return tier(stack) != 0;
    }

    public static int tier(ItemStack stack) {
        if (stack.is(MARK_I_HELMET) || stack.is(MARK_I_CHESTPLATE) || stack.is(MARK_I_LEGGINGS) || stack.is(MARK_I_BOOTS)) return 1;
        if (stack.is(MARK_II_HELMET) || stack.is(MARK_II_CHESTPLATE) || stack.is(MARK_II_LEGGINGS) || stack.is(MARK_II_BOOTS)) return 2;
        if (stack.is(MARK_III_HELMET) || stack.is(MARK_III_CHESTPLATE) || stack.is(MARK_III_LEGGINGS) || stack.is(MARK_III_BOOTS)) return 3;
        if (stack.is(MARK_IV_HELMET) || stack.is(MARK_IV_CHESTPLATE) || stack.is(MARK_IV_LEGGINGS) || stack.is(MARK_IV_BOOTS)) return 4;
        if (stack.is(MARK_V_HELMET) || stack.is(MARK_V_CHESTPLATE) || stack.is(MARK_V_LEGGINGS) || stack.is(MARK_V_BOOTS)) return 5;
        return 0;
    }

    public static Item nextTier(ItemStack stack) {
        if (stack.is(MARK_I_HELMET)) return MARK_II_HELMET;
        if (stack.is(MARK_I_CHESTPLATE)) return MARK_II_CHESTPLATE;
        if (stack.is(MARK_I_LEGGINGS)) return MARK_II_LEGGINGS;
        if (stack.is(MARK_I_BOOTS)) return MARK_II_BOOTS;
        if (stack.is(MARK_II_HELMET)) return MARK_III_HELMET;
        if (stack.is(MARK_II_CHESTPLATE)) return MARK_III_CHESTPLATE;
        if (stack.is(MARK_II_LEGGINGS)) return MARK_III_LEGGINGS;
        if (stack.is(MARK_II_BOOTS)) return MARK_III_BOOTS;
        if (stack.is(MARK_III_HELMET)) return MARK_IV_HELMET;
        if (stack.is(MARK_III_CHESTPLATE)) return MARK_IV_CHESTPLATE;
        if (stack.is(MARK_III_LEGGINGS)) return MARK_IV_LEGGINGS;
        if (stack.is(MARK_III_BOOTS)) return MARK_IV_BOOTS;
        if (stack.is(MARK_IV_HELMET)) return MARK_V_HELMET;
        if (stack.is(MARK_IV_CHESTPLATE)) return MARK_V_CHESTPLATE;
        if (stack.is(MARK_IV_LEGGINGS)) return MARK_V_LEGGINGS;
        if (stack.is(MARK_IV_BOOTS)) return MARK_V_BOOTS;
        return null;
    }

    public static double batteryCapacity(Player player) {
        return switch (tier(player.getItemBySlot(EquipmentSlot.CHEST))) {
            case 1 -> 100.0;
            case 2 -> 200.0;
            case 3, 4, 5 -> Double.MAX_VALUE;
            default -> 0.0;
        };
    }

    public static void initialize() {
        IronManMod.LOGGER.info("Registered all five Iron Man suit tiers.");
    }

    private MarkOneArmor() {}
}
