package ru.fixiki.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import ru.fixiki.FixikiMod;
import ru.fixiki.entity.FixikEntity;

/** Ванильная маленькая гуманоидная модель со своей текстурой для каждого персонажа. */
public class FixikRenderer extends HumanoidMobRenderer<FixikEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {
    private final Identifier texture;

    public FixikRenderer(EntityRendererProvider.Context ctx, String textureName) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY)), 0.25f);
        this.texture = FixikiMod.id("textures/entity/" + textureName + ".png");
    }

    @Override
    public HumanoidRenderState createRenderState() { return new HumanoidRenderState(); }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) { return texture; }
}
