package com.crystalplayz.ironmanmod;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;

/** Persistent, client-synced suit battery values. */
public final class BatteryData {
    public static final AttachmentType<Double> MAIN_BATTERY = AttachmentRegistry.create(
            IronManMod.id("main_battery"),
            builder -> builder
                    .initializer(() -> 100.0)
                    .persistent(Codec.DOUBLE)
                    .syncWith(ByteBufCodecs.DOUBLE, AttachmentSyncPredicate.targetOnly())
                    .copyOnDeath()
    );

    public static final AttachmentType<Double> EMERGENCY_RESERVE = AttachmentRegistry.create(
            IronManMod.id("emergency_reserve"),
            builder -> builder
                    .initializer(() -> 10.0)
                    .persistent(Codec.DOUBLE)
                    .syncWith(ByteBufCodecs.DOUBLE, AttachmentSyncPredicate.targetOnly())
                    .copyOnDeath()
    );

    private BatteryData() {}
}
