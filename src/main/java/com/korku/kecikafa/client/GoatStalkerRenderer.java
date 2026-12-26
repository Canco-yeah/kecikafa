package com.korku.kecikafa.client;

import com.korku.kecikafa.GoatStalker;
import com.korku.kecikafa.KeciKafa;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class GoatStalkerRenderer extends MobRenderer<GoatStalker, LivingEntityRenderState, GoatStalkerModel> {
    private static final Identifier TEXTURE = KeciKafa.id("textures/entity/goat_stalker.png");

    public GoatStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new GoatStalkerModel(context.bakeLayer(KeciKafaClient.LAYER)), 0.7F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
