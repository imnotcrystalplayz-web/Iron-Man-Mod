package com.crystalplayz.ironmanmod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.UUID;

public final class ChargerBlockEntity extends BlockEntity implements ImplementedContainer, MenuProvider {
    private static final int SIZE = 27;
    private final NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private int chargingTicks;
    private double pendingCharge;
    private UUID chargingPlayer;

    public ChargerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CHARGER, pos, state);
    }

    @Override
    public NonNullList<ItemStack> getItems() { return items; }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.isEmpty() || stack.is(ModContent.ENERGY_INGOT)
                || stack.is(ModContent.ENERGY_BLOCK.asItem());
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (!canPlaceItem(slot, stack)) return;
        ImplementedContainer.super.setItem(slot, stack);
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.ironmanmod.charger");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return ChestMenu.threeRows(containerId, inventory, this);
    }

    public void beginCharging(Player player) {
        if (chargingTicks > 0 || player.level().isClientSide()) return;

        double capacity = MarkOneArmor.batteryCapacity(player);
        double current = player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
        if (capacity <= 0.0 || current >= capacity) return;

        double charge = 0.0;
        for (int i = 0; i < getContainerSize(); i++) {
            ItemStack stack = getItem(i);
            if (stack.is(ModContent.ENERGY_INGOT)) charge += stack.getCount() * 10.0;
            if (stack.is(ModContent.ENERGY_BLOCK.asItem())) charge += stack.getCount() * 100.0;
            items.set(i, ItemStack.EMPTY);
        }

        if (charge <= 0.0) return;
        pendingCharge = charge;
        chargingTicks = 100;
        chargingPlayer = player.getUUID();
        setChanged();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ChargerBlockEntity charger) {
        if (charger.chargingTicks <= 0) return;
        charger.chargingTicks--;
        if (charger.chargingTicks > 0) return;

        if (level instanceof ServerLevel serverLevel && charger.chargingPlayer != null) {
            ServerPlayer player = serverLevel.getServer().getPlayerList().getPlayer(charger.chargingPlayer);
            if (player != null) {
                double current = player.getAttachedOrCreate(BatteryData.MAIN_BATTERY);
                double capacity = MarkOneArmor.batteryCapacity(player);
                player.setAttached(BatteryData.MAIN_BATTERY, Math.min(capacity, current + charger.pendingCharge));
            }
        }

        charger.pendingCharge = 0.0;
        charger.chargingPlayer = null;
        charger.setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, items);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, items);
        chargingTicks = 0;
        pendingCharge = 0.0;
        chargingPlayer = null;
    }
}
