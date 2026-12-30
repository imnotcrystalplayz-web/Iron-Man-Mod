package com.crystalplayz.ironmanmod;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record XRayTogglePayload(boolean enabled) implements CustomPacketPayload {
    public static final Type<XRayTogglePayload> TYPE =
            new Type<>(IronManMod.id("xray_toggle"));
    public static final StreamCodec<RegistryFriendlyByteBuf, XRayTogglePayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, XRayTogglePayload::enabled,
                    XRayTogglePayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}