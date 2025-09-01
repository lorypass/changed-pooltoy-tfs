package com.lorypass.changed_pooltoy_tfs.entity.pooltoy;

import net.ltxprogrammer.changed.entity.*;
import net.ltxprogrammer.changed.entity.beast.AbstractPooltoy;
import net.ltxprogrammer.changed.util.Color3;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class pooltoy_hypno_cat extends AbstractPooltoy {
    public static final float SCALE = 1.3F;

    public pooltoy_hypno_cat(EntityType<? extends pooltoy_hypno_cat> p_19870_, Level p_19871_) {
        super(p_19870_, p_19871_);
    }

    @Override
    protected void setAttributes(AttributeMap attributes) {
        attributes.getInstance(Attributes.MOVEMENT_SPEED).setBaseValue(1.0);
        attributes.getInstance(ForgeMod.SWIM_SPEED.get()).setBaseValue(0.95);
        attributes.getInstance(Attributes.MAX_HEALTH).setBaseValue(14.0);
    }

    @Override
    public TransfurMode getTransfurMode() {
        return TransfurMode.NONE;
    }

    @Override
    public Color3 getTransfurColor(TransfurCause cause) {
        return Color3.getColor("#3a3e41");
    }
}