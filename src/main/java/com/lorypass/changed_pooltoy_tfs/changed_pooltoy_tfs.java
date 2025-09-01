package com.lorypass.changed_pooltoy_tfs;


import com.lorypass.changed_pooltoy_tfs.entity.ModEntities;
import com.lorypass.changed_pooltoy_tfs.entity.TransfurVariants;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;;

// The value here should match an entry in the META-INF/mods.toml file
@Mod("changed_pooltoy_tfs")
public class changed_pooltoy_tfs
{
	public static final String MODID = "changed_pooltoy_tfs";
	private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(modResource(MODID), () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
	public changed_pooltoy_tfs() {
    final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
    ModEntities.REGISTRY.register(modEventBus);
    TransfurVariants.REGISTRY.register(modEventBus);
	}
    public static ResourceLocation modResource(String path) {
        return new ResourceLocation("changed_pooltoy_tfs", path);
    }
    public static String modResourceStr(String path) {
        return MODID + ":" + path;
    }
}
