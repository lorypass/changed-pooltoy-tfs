package com.lorypass.changed_pooltoy_tfs.entity.render;

import com.lorypass.changed_pooltoy_tfs.entity.pooltoy.*;
import com.lorypass.changed_pooltoy_tfs.changed_pooltoy_tfs;
import com.lorypass.changed_pooltoy_tfs.entity.model.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.ltxprogrammer.changed.Changed;
import net.ltxprogrammer.changed.client.renderer.AdvancedHumanoidRenderer;
import net.ltxprogrammer.changed.client.renderer.layers.*;
import net.ltxprogrammer.changed.client.renderer.model.armor.ArmorPooltoyWolfModel;
import net.ltxprogrammer.changed.entity.SpringType;
import net.ltxprogrammer.changed.entity.beast.PooltoyWolf;
import net.ltxprogrammer.changed.util.Color3;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class Pooltoyhypnocatrenderer extends AdvancedHumanoidRenderer<pooltoy_hypno_cat, hypno_cat_model, ArmorPooltoyWolfModel<pooltoy_hypno_cat>> {
    public Pooltoyhypnocatrenderer(EntityRendererProvider.Context context) {
        super(context, new hypno_cat_model(context.bakeLayer(hypno_cat_model.LAYER_LOCATION)), ArmorPooltoyWolfModel.MODEL_SET, 0.5f);
        var translucent = new LatexTranslucentLayer<>(this, this.model, changed_pooltoy_tfs.modResource("textures/pooltoy_hypno_cat_translucent.png"));
        this.addLayer(translucent);
        this.addLayer(TransfurCapeLayer.normalCape(this, context.getModelSet()));
        this.addLayer(new CustomEyesLayer<>(this, context.getModelSet(), CustomEyesLayer.fixedColor(Color3.fromInt(0xdbdbdb)), CustomEyesLayer.translucentIrisColorLeft(0.5f), CustomEyesLayer.translucentIrisColorRight(0.5f)));
        this.addLayer(GasMaskLayer.forSnouted(this, context.getModelSet()));
    }
    
    @Override
    public ResourceLocation getTextureLocation(pooltoy_hypno_cat p_114482_) {
        return changed_pooltoy_tfs.modResource("textures/pooltoy_hypno_cat.png");
    }

    @Override
    protected void scale(pooltoy_hypno_cat entity, PoseStack pose, float deltaTime) {
        super.scale(entity, pose, deltaTime);
        float spring = entity.getSimulatedSpring(SpringType.MODERATE_STRONG, SpringType.Direction.VERTICAL, deltaTime) * -0.125f;
        pose.scale(PooltoyWolf.SCALE - spring, PooltoyWolf.SCALE + spring, PooltoyWolf.SCALE - spring);
    }
    

}