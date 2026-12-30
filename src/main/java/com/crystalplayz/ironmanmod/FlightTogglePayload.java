package com.crystalplayz.ironmanmod;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record FlightTogglePayload(boolean enabled) implements CustomPacketPayload {
    public static final Type<FlightTogglePayload> TYPE =
            new Type<>(IronManMod.id("flight_toggle"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FlightTogglePayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, FlightTogglePayload::enabled,
                    FlightTogglePayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
