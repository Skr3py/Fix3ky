package ru.fixiki.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import ru.fixiki.ModEntities;
import ru.fixiki.item.FixiphoneItem;

public class FixikiClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.FIXIK, ctx -> new FixikRenderer(ctx, "fixik"));
        EntityRendererRegistry.register(ModEntities.NOLIK, ctx -> new FixikRenderer(ctx, "nolik"));
        EntityRendererRegistry.register(ModEntities.SIMKA, ctx -> new FixikRenderer(ctx, "simka"));
        EntityRendererRegistry.register(ModEntities.DEDUS, ctx -> new FixikRenderer(ctx, "dedus"));
        FixiphoneItem.OPEN = FixiphoneScreen::open;
    }
}
