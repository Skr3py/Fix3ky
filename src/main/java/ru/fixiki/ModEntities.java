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
    public static final EntityType<FixikEntity> FIXIK = make("fixik");
    public static final EntityType<FixikEntity> NOLIK = make("nolik");
    public static final EntityType<FixikEntity> SIMKA = make("simka");
    public static final EntityType<FixikEntity> DEDUS = make("dedus");

    private static EntityType<FixikEntity> make(String name) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, FixikiMod.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
                EntityType.Builder.of(FixikEntity::new, MobCategory.CREATURE)
                        .sized(0.45f, 0.9f)
                        .clientTrackingRange(8)
                        .build(key));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(FIXIK, FixikEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(NOLIK, FixikEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SIMKA, FixikEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DEDUS, FixikEntity.createAttributes());
    }
}
