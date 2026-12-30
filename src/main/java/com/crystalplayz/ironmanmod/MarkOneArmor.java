package com.crystalplayz.ironmanmod;

import java.util.Map;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

/** Mark I suit pieces and their equipment material. */
public final class MarkOneArmor {
    public static final TagKey<Item> REPAIRS_MARK_I =
            TagKey.create(Registries.ITEM, IronManMod.id("repairs_mark_i"));
    public static final ResourceKey<EquipmentAsset> ASSET =
            ResourceKey.create(EquipmentAssets.ROOT_ID, IronManMod.id("mark_i"));

    public static final ArmorMaterial MATERIAL = new ArmorMaterial(
            33,
            Map.of(
                    ArmorType.HELMET, 2,
                    ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 5,
                    ArmorType.BOOTS, 2,
                    ArmorType.BODY, 6
            ),
            12,
            SoundEvents.ARMOR_EQUIP_IRON,
            0.0f,
            0.0f,
            REPAIRS_MARK_I,
            ASSET
    );

    public static final Item HELMET = register("mark_i_helmet", ArmorType.HELMET);
    public static final Item CHESTPLATE = register("mark_i_chestplate", ArmorType.CHESTPLATE);
    public static final Item LEGGINGS = register("mark_i_leggings", ArmorType.LEGGINGS);
    public static final Item BOOTS = register("mark_i_boots", ArmorType.BOOTS);

    private static Item register(String name, ArmorType type) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, IronManMod.id(name));
        Item item = new Item(new Item.Properties().setId(key).humanoidArmor(MATERIAL, type));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    private MarkOneArmor() {}

    public static void initialize() {
        IronManMod.LOGGER.info("Registered Mark I suit armor.");
    }
}
