package ru.fixiki;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import ru.fixiki.entity.FixikEntity;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> FIXIK_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, FixikiMod.id("fixik"));

    public static final EntityType<FixikEntity> FIXIK = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, FIXIK_KEY,
            EntityType.Builder.of(FixikEntity::new, MobCategory.CREATURE)
                    .sized(0.45f, 0.9f)
                    .clientTrackingRange(8)
                    .build(FIXIK_KEY));

    public static void register() {
        FabricDefaultAttributeRegistry.register(FIXIK, FixikEntity.createAttributes());
    }
}
