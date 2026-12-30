package com.crystalplayz.ironmanmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

/** Shared materials used by Energy equipment. */
public final class ModMaterials {
    public static final TagKey<Item> REPAIRS_ENERGY_TOOLS =
            TagKey.create(Registries.ITEM, IronManMod.id("repairs_energy_tools"));

    public static final ToolMaterial ENERGY_TOOL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            2048,
            12.0f,
            4.0f,
            22,
            REPAIRS_ENERGY_TOOLS
    );

    private ModMaterials() {}
}
