package ru.fixiki;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import ru.fixiki.item.FixiphoneItem;
import ru.fixiki.item.PomogatorItem;
import ru.fixiki.item.ScrewdriverItem;
import ru.fixiki.item.WrenchItem;

import java.util.function.Function;

public class ModItems {
    public static final Item SCREWDRIVER = item("screwdriver", ScrewdriverItem::new,
            new Item.Properties().stacksTo(1).durability(250));
    public static final Item WRENCH = item("wrench", WrenchItem::new,
            new Item.Properties().stacksTo(1).durability(250));
    public static final Item POMOGATOR = item("pomogator", PomogatorItem::new,
            new Item.Properties().stacksTo(1).durability(32));
    public static final Item FIXIPHONE = item("fixiphone", FixiphoneItem::new,
            new Item.Properties().stacksTo(1));

    public static final Item FIXIK_SPAWN_EGG = item("fixik_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.FIXIK));
    public static final Item NOLIK_SPAWN_EGG = item("nolik_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.NOLIK));
    public static final Item SIMKA_SPAWN_EGG = item("simka_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.SIMKA));
    public static final Item DEDUS_SPAWN_EGG = item("dedus_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.DEDUS));

    public static final ResourceKey<CreativeModeTab> TAB_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, FixikiMod.id("main"));

    public static final CreativeModeTab TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.FIXIPHONE))
            .title(Component.translatable("creativeTab.fixiki"))
            .displayItems((params, output) -> {
                output.accept(FIXIPHONE);
                output.accept(SCREWDRIVER);
                output.accept(WRENCH);
                output.accept(POMOGATOR);
                output.accept(FIXIK_SPAWN_EGG);
                output.accept(NOLIK_SPAWN_EGG);
                output.accept(SIMKA_SPAWN_EGG);
                output.accept(DEDUS_SPAWN_EGG);
            })
            .build();

    private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, FixikiMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_KEY, TAB);
    }
}
