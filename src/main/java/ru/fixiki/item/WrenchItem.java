package ru.fixiki.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

/** Гаечный ключ: ПКМ по блоку «подтягивает гайки» и даёт Спешку на 30 секунд. */
public class WrenchItem extends Item {
    public WrenchItem(Properties properties) { super(properties); }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Player player = ctx.getPlayer();
        if (player == null) return InteractionResult.PASS;
        if (player.getCooldowns().isOnCooldown(ctx.getItemInHand())) return InteractionResult.FAIL;

        if (!ctx.getLevel().isClientSide()) {
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 600, 1));
            player.getCooldowns().addCooldown(ctx.getItemInHand(), 100);
            ctx.getItemInHand().hurtAndBreak(1, player, LivingEntity.getSlotForHand(ctx.getHand()));
            ctx.getLevel().playSound(null, ctx.getClickedPos(), SoundEvents.IRON_GOLEM_REPAIR, SoundSource.PLAYERS, 0.6f, 1.4f);
        }
        return InteractionResult.SUCCESS;
    }
}
