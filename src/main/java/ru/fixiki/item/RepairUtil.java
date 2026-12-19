package ru.fixiki.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class RepairUtil {
    public static EquipmentSlot slot(InteractionHand hand) {
        return hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
    }

    private RepairUtil() {}

    /** Чинит предмет на amount единиц прочности. Возвращает true, если что-то починено. */
    public static boolean repair(ItemStack stack, int amount) {
        if (stack.isEmpty() || !stack.isDamaged()) return false;
        stack.setDamageValue(Math.max(0, stack.getDamageValue() - amount));
        return true;
    }
}
