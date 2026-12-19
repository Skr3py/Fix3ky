package ru.fixiki.item;

import net.minecraft.world.item.ItemStack;

public final class RepairUtil {
    private RepairUtil() {}

    /** Чинит предмет на amount единиц прочности. Возвращает true, если что-то починено. */
    public static boolean repair(ItemStack stack, int amount) {
        if (stack.isEmpty() || !stack.isDamaged()) return false;
        stack.setDamageValue(Math.max(0, stack.getDamageValue() - amount));
        return true;
    }
}
