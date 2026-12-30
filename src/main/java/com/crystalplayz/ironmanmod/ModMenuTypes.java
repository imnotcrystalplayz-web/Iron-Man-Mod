package com.crystalplayz.ironmanmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

/** Custom menu registration for the Suitsmith Table. */
public final class ModMenuTypes {
    public static final MenuType<SuitsmithMenu> SUITSMITH = Registry.register(
            BuiltInRegistries.MENU, IronManMod.id("suitsmith"),
            new MenuType<>(SuitsmithMenu::new, FeatureFlagSet.of()));

    private ModMenuTypes() {}
    public static void initialize() {}
}
