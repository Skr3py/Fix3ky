package ru.fixiki;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class FixikiMod implements ModInitializer {
    public static final String MOD_ID = "fixiki";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
    }
}
