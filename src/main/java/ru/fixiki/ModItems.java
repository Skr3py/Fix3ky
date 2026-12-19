package ru.fixiki;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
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
    public static final Item FIXIK_SPAWN_EGG = item("fixik_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.FIXIK));

    private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, FixikiMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(e -> {
            e.accept(SCREWDRIVER);
            e.accept(WRENCH);
            e.accept(POMOGATOR);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(e -> e.accept(FIXIK_SPAWN_EGG));
    }
}
