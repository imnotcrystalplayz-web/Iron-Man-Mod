package com.crystalplayz.ironmanmod;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class FlightSystem {
    private static final double DRAIN_PER_TICK = 0.5 / 1200.0;
    private static final double LANDING_MAX_DESCENT = -0.16;

    private FlightSystem() {}

    public static void register() {
        PayloadTypeRegistry.serverboundPlay().register(
                FlightTogglePayload.TYPE, FlightTogglePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(FlightTogglePayload.TYPE,
                (payload, context) -> setFlight(context.player(), payload.enabled()));

        // A complete Iron Man suit prevents fall damage.
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !(entity instanceof Player player
                        && source.is(DamageTypes.FALL)
                        && wearingFullSuit(player)));

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!wearingFullSuit(player)) {
                    if (player.getAbilities().flying) stopFlight(player);
                    continue;
                }

                if (player.getAbilities().flying) {
                    double battery = player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
                    if (battery <= 0.0) {
                        player.setAttached(BatteryData.MAIN_BATTERY, 0.0);
                        stopFlight(player);
                        continue;
                    }

                    player.setAttached(BatteryData.MAIN_BATTERY,
                            Math.max(0.0, battery - DRAIN_PER_TICK));

                    if (player.tickCount % 3 == 0
                            && player.level() instanceof net.minecraft.server.level.ServerLevel level) {
                        double x = player.getX();
                        double y = player.getY();
                        double z = player.getZ();
                        // Hand and foot thrusters.
                        level.sendParticles(ParticleTypes.FLAME, x - 0.43, y + 0.85, z, 1, 0.025, 0.02, 0.025, 0.01);
                        level.sendParticles(ParticleTypes.FLAME, x + 0.43, y + 0.85, z, 1, 0.025, 0.02, 0.025, 0.01);
                        level.sendParticles(ParticleTypes.FLAME, x - 0.18, y + 0.08, z, 1, 0.02, 0.02, 0.02, 0.01);
                        level.sendParticles(ParticleTypes.FLAME, x + 0.18, y + 0.08, z, 1, 0.02, 0.02, 0.02, 0.01);
                    }
                }

                // Smooth the final descent so landing feels powered rather than a hard drop.
                if (!player.onGround() && player.fallDistance > 1.5f) {
                    var velocity = player.getDeltaMovement();
                    if (velocity.y < LANDING_MAX_DESCENT) {
                        player.setDeltaMovement(velocity.x, LANDING_MAX_DESCENT, velocity.z);
                        player.fallDistance = 0.0f;
                    }
                    if (player.tickCount % 3 == 0
                            && player.level() instanceof net.minecraft.server.level.ServerLevel level) {
                        level.sendParticles(ParticleTypes.FLAME,
                                player.getX() - 0.18, player.getY() + 0.08, player.getZ(),
                                1, 0.02, 0.02, 0.02, 0.01);
                        level.sendParticles(ParticleTypes.FLAME,
                                player.getX() + 0.18, player.getY() + 0.08, player.getZ(),
                                1, 0.02, 0.02, 0.02, 0.01);
                    }
                }
            }
        });
    }

    private static void setFlight(Player player, boolean enabled) {
        if (!enabled) {
            stopFlight(player);
            return;
        }

        if (!wearingFullSuit(player)
                || player.getAttachedOrCreate(BatteryData.MAIN_BATTERY) <= 0.0) {
            return;
        }

        player.getAbilities().mayfly = true;
        player.getAbilities().flying = true;
        player.onUpdateAbilities();
    }

    private static void stopFlight(Player player) {
        player.getAbilities().flying = false;
        player.getAbilities().mayfly = false;
        player.onUpdateAbilities();
    }

    private static boolean wearingFullSuit(Player player) {
        int tier = MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.CHEST));
        return tier > 0
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.HEAD)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.LEGS)) == tier
                && MarkOneArmor.tier(player.getItemBySlot(EquipmentSlot.FEET)) == tier;
    }
}