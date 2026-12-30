package com.crystalplayz.ironmanmod;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class SuitsmithMenu extends AbstractContainerMenu {
    private static final int INPUT_SLOTS = 9;
    private static final int INVENTORY_START = INPUT_SLOTS;
    private static final int INVENTORY_END = INVENTORY_START + Inventory.INVENTORY_SIZE;
    private final Container container;

    public SuitsmithMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(INPUT_SLOTS));
    }

    public SuitsmithMenu(int containerId, Inventory inventory, Container container) {
        super(ModMenuTypes.SUITSMITH, containerId);
        checkContainerSize(container, INPUT_SLOTS);
        this.container = container;
        container.startOpen(inventory.player);

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                int index = column + row * 3;
                this.addSlot(new Slot(container, index, 62 + column * 18, 17 + row * 18) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return stack.isEmpty() || (index == 4
                                ? MarkOneArmor.isSuitPiece(stack)
                                : stack.is(ModContent.ENERGY_BLOCK.asItem()));
                    }
                });
            }
        }

        this.addStandardInventorySlots(inventory, 8, 84);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        Slot slot = this.slots.get(slotIndex);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();
        if (slotIndex < INPUT_SLOTS) {
            if (!this.moveItemStackTo(stack, INVENTORY_START, INVENTORY_END, true)) return ItemStack.EMPTY;
        } else if (!this.moveItemStackTo(stack, 0, INPUT_SLOTS, false)) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return container.stillValid(player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        container.stopOpen(player);
    }
}
