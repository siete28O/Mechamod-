package com.mechamod.client;

import com.mechamod.MechaMod;
import com.mechamod.entity.MechEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class MechRenderer extends GeoEntityRenderer<MechEntity> {
    public MechRenderer(EntityRendererProvider.Context context) {
        // Busca: geo/entity/mech.geo.json, animations/entity/mech.animation.json, textures/entity/mech.png
        super(context, new DefaultedEntityGeoModel<>(MechaMod.id("mech")));
        this.shadowRadius = 1.2f;
    }
}
