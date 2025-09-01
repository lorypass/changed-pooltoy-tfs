package com.lorypass.changed_pooltoy_tfs.entity.render;

import com.lorypass.changed_pooltoy_tfs.entity.model.hypno_cat_model;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class pooltoyLayerDefinitions {
	// Imports omitted

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public class ModLayerDefinitions {
	    @SubscribeEvent
	    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
	        event.registerLayerDefinition(hypno_cat_model.LAYER_LOCATION, hypno_cat_model::createBodyLayer);
	    }
	}
}
