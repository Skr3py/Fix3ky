package ru.fixiki.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import ru.fixiki.FixikiMod;
import ru.fixiki.entity.FixikEntity;

/** Используем ванильную маленькую гуманоидную модель (как у детёныша зомби) со своей текстурой. */
public class FixikRenderer extends HumanoidMobRenderer<FixikEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {
    private static final Identifier TEXTURE = FixikiMod.id("textures/entity/fixik.png");

    public FixikRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY)), 0.25f);
    }

    @Override
    public HumanoidRenderState createRenderState() { return new HumanoidRenderState(); }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) { return TEXTURE; }
}
