package ru.fixiki.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Фиксифон: ПКМ открывает экран телефона (только на клиенте). */
public class FixiphoneItem extends Item {
    /** Клиентская часть подставляет сюда открытие экрана. */
    public static Runnable OPEN = () -> {};

    public FixiphoneItem(Properties properties) { super(properties); }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) OPEN.run();
        return InteractionResult.SUCCESS;
    }
}
