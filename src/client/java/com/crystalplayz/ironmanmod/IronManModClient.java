package com.crystalplayz.ironmanmod;

import java.util.Locale;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;
import net.minecraft.network.chat.Component;

public final class IronManModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(
                (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                ModMenuTypes.SUITSMITH, SuitsmithScreen::new);

        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                IronManMod.id("battery_hud"),
                (graphics, delta) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    if (minecraft.player == null || minecraft.gui.hud.isHidden()) return;

                    double battery = minecraft.player.getAttachedOrElse(BatteryData.MAIN_BATTERY, 100.0);
                    int width = graphics.guiWidth();
                    if (battery <= 0.0) {
                        graphics.fill(0, 0, width, graphics.guiHeight(), 0x30FF0000);
                        graphics.text(minecraft.font, Component.literal("BATTERY LOW"),
                                6, 6, 0xFFFF3333, true);
                    }

                    String value = String.format(Locale.ROOT, "%.1f%%", battery);
                    graphics.text(minecraft.font, Component.literal("BATTERY"),
                            6, 18, 0xFFFFFFFF, true);
                    graphics.text(minecraft.font, Component.literal(value),
                            width - minecraft.font.width(value) - 6, 6, 0xFFFFFFFF, true);
                }
        );
    }
}
