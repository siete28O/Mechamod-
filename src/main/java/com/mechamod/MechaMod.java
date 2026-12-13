package com.mechamod;

import com.mechamod.registry.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

public class MechaMod implements ModInitializer {
    public static final String MOD_ID = "mechamod";

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModEntities.register();
    }
}
