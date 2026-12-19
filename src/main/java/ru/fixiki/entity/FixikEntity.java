package ru.fixiki.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import ru.fixiki.ModEntities;
import ru.fixiki.ModItems;
import ru.fixiki.item.RepairUtil;

/**
 * Фиксик-помощник. Раз в 5 секунд чинит предмет в руке ближайшего игрока.
 * Симка дополнительно лечит игрока рядом.
 */
public class FixikEntity extends PathfinderMob {
    public FixikEntity(EntityType<? extends FixikEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level() instanceof ServerLevel server) {
            if (tickCount % 100 == 0) {
                Player p = level().getNearestPlayer(this, 6.0);
                if (p != null && RepairUtil.repair(p.getMainHandItem(), 8)) {
                    server.sendParticles(ParticleTypes.HAPPY_VILLAGER, p.getX(), p.getY() + 1.2, p.getZ(), 6, 0.3, 0.3, 0.3, 0.0);
                }
            }
            if (getType() == ModEntities.SIMKA && tickCount % 200 == 0) {
                Player p = level().getNearestPlayer(this, 6.0);
                if (p != null && p.getHealth() < p.getMaxHealth()) {
                    p.heal(2.0f);
                    server.sendParticles(ParticleTypes.HEART, p.getX(), p.getY() + 1.5, p.getZ(), 3, 0.3, 0.3, 0.3, 0.0);
                }
            }
        }
    }

    /** Отвёрткой можно «подлатать» самого фиксика. */
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(ModItems.SCREWDRIVER) && getHealth() < getMaxHealth()) {
            if (!level().isClientSide()) {
                heal(4.0f);
                playSound(SoundEvents.ANVIL_USE, 0.4f, 1.8f);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.VILLAGER_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource src) { return SoundEvents.VILLAGER_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.VILLAGER_DEATH; }
}
