package com.crystalplayz.ironmanmod;

import java.util.Locale;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;

public final class IronManModClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(IronManMod.id("suit"));
    private static final KeyMapping XRAY_KEY = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.ironmanmod.xray", InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_H, CATEGORY));
    private static boolean jumpWasDown;
    private static boolean xrayEnabled;
    private static int soundCheckTicks;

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

                    if (xrayEnabled) {
                        graphics.text(minecraft.font, Component.literal("X-RAY VISION ACTIVE"),
                                6, 34, 0xFF55FFFF, true);
                    }
                }
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) {
                jumpWasDown = false;
                setXrayEnabled(client, false);
                return;
            }

            while (XRAY_KEY.consumeClick()) {
                double battery = client.player.getAttachedOrElse(BatteryData.MAIN_BATTERY, 100.0);
                if (!wearingFullSuit(client) || battery <= 0.0) {
                    setXrayEnabled(client, false);
                    ClientPlayNetworking.send(new XRayTogglePayload(false));
                } else {
                    setXrayEnabled(client, !xrayEnabled);
                    ClientPlayNetworking.send(new XRayTogglePayload(xrayEnabled));
                }
            }

            if (xrayEnabled) {
                double battery = client.player.getAttachedOrElse(BatteryData.MAIN_BATTERY, 100.0);
                if (battery <= 0.0 || !wearingFullSuit(client)) {
                    setXrayEnabled(client, false);
                    ClientPlayNetworking.send(new XRayTogglePayload(false));
                }
            }

            boolean jumpDown = client.options.keyJump.isDown();
            if (jumpDown && !jumpWasDown && !client.player.onGround()
                    && wearingFullSuit(client)) {
                boolean enable = !client.player.getAbilities().flying;
                ClientPlayNetworking.send(new FlightTogglePayload(enable));
            }
            jumpWasDown = jumpDown;

            if (++soundCheckTicks >= 20) {
                soundCheckTicks = 0;
                if (nearEnergyOre(client)) {
                    client.level.playLocalSound(
                            client.player.getX(), client.player.getY(), client.player.getZ(),
                            SoundEvents.AMETHYST_BLOCK_STEP, SoundSource.BLOCKS,
                            1.5f, 1.0f, false);
                }
            }
        });
    }

    private static void setXrayEnabled(Minecraft client, boolean enabled) {
        if (xrayEnabled == enabled) return;
        xrayEnabled = enabled;
        XRayClientState.setEnabled(enabled);
        if (client.level != null) {
            client.levelExtractor.allChanged();
        }
    }

    private static boolean wearingFullSuit(Minecraft client) {
        int tier = MarkOneArmor.tier(client.player.getItemBySlot(EquipmentSlot.CHEST));
        return tier > 0
                && MarkOneArmor.tier(client.player.getItemBySlot(EquipmentSlot.HEAD)) == tier
                && MarkOneArmor.tier(client.player.getItemBySlot(EquipmentSlot.LEGS)) == tier
                && MarkOneArmor.tier(client.player.getItemBySlot(EquipmentSlot.FEET)) == tier;
    }

    private static boolean nearEnergyOre(Minecraft client) {
        var origin = client.player.blockPosition();
        for (int x = -5; x <= 5; x++) {
            for (int y = -4; y <= 4; y++) {
                for (int z = -5; z <= 5; z++) {
                    var pos = origin.offset(x, y, z);
                    var state = client.level.getBlockState(pos);
                    if (state.is(ModContent.ENERGY_ORE)
                            || state.is(ModContent.DEEPSLATE_ENERGY_ORE)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}