package com.crystalplayz.ironmanmod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public final class SuitsmithBlockEntity extends BlockEntity implements ImplementedContainer, MenuProvider {
    private final NonNullList<ItemStack> items = NonNullList.withSize(9, ItemStack.EMPTY);
    private boolean upgrading;

    public SuitsmithBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SUITSMITH_TABLE, pos, state);
    }

    @Override
    public NonNullList<ItemStack> getItems() { return items; }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.isEmpty() || (slot == 4
                ? MarkOneArmor.isSuitPiece(stack)
                : stack.is(ModContent.ENERGY_BLOCK.asItem()));
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (!canPlaceItem(slot, stack)) return;
        ImplementedContainer.super.setItem(slot, stack);
        tryUpgrade();
    }

    private void tryUpgrade() {
        if (upgrading) return;
        ItemStack armour = items.get(4);
        var next = MarkOneArmor.nextTier(armour);
        if (next == null) return;

        for (int i = 0; i < 9; i++) {
            if (i != 4 && !items.get(i).is(ModContent.ENERGY_BLOCK.asItem())) return;
        }

        upgrading = true;
        for (int i = 0; i < 9; i++) {
            if (i == 4) continue;
            ItemStack block = items.get(i);
            block.shrink(1);
            if (block.isEmpty()) items.set(i, ItemStack.EMPTY);
        }
        items.set(4, new ItemStack(next));
        upgrading = false;
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.ironmanmod.suitsmith_table");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new SuitsmithMenu(containerId, inventory, this);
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
    }
}
