package tcd.test.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class PolaroidItem extends Item {
    public PolaroidItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged;
    }
}