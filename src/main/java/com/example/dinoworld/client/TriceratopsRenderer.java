package com.example.dinoworld.client;

import com.example.dinoworld.DinoWorld;
import com.example.dinoworld.DinoWorldClient;
import com.example.dinoworld.entity.Triceratops;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class TriceratopsRenderer extends MobRenderer<Triceratops, LivingEntityRenderState, TriceratopsModel> {
    private static final Identifier TEXTURE = DinoWorld.id("textures/entity/triceratops.png");
    /** Adult size relative to the geometry file. If this changes, change the hitbox in {@code ModEntities} to match. */
    private static final float MODEL_SCALE = 1.5f;
    private static final float SHADOW_RADIUS = 1.3f;

    public TriceratopsRenderer(EntityRendererProvider.Context context) {
        super(context, new TriceratopsModel(context.bakeLayer(DinoWorldClient.TRICERATOPS_LAYER)), SHADOW_RADIUS);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
        float scale = MODEL_SCALE * state.ageScale;
        poseStack.scale(scale, scale, scale);
    }
}
