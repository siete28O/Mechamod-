package com.mechamod.registry;

import com.mechamod.MechaMod;
import com.mechamod.entity.MechEntity;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModEntities {
    private ModEntities() {}

    public static final EntityType<MechEntity> MECH = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            MechaMod.id("mech"),
            EntityType.Builder.of(MechEntity::new, MobCategory.MISC)
                    .sized(2.0f, 3.6f)
                    .passengerAttachments(3.0f)
                    .clientTrackingRange(10)
                    .build("mech"));

    public static final Item MECH_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            MechaMod.id("mech_spawn_egg"),
            new SpawnEggItem(MECH, 0x5B6470, 0xD9382B, new Item.Properties()));

    public static void register() {
        FabricDefaultAttributeRegistry.register(MECH, MechEntity.createAttributes());
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(MECH_SPAWN_EGG));
    }
}
