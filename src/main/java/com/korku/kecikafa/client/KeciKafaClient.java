package com.korku.kecikafa.client;

import com.korku.kecikafa.KeciKafa;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class KeciKafaClient implements ClientModInitializer {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(KeciKafa.id("goat_stalker"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(LAYER, GoatStalkerModel::createLayer);
        EntityRenderers.register(KeciKafa.GOAT_STALKER, GoatStalkerRenderer::new);
    }
}
