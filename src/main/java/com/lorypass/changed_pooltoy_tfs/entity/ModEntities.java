package com.lorypass.changed_pooltoy_tfs.entity;

import com.lorypass.changed_pooltoy_tfs.entity.pooltoy.*;
import net.ltxprogrammer.changed.init.ChangedMobCategories;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntities {
        
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITIES, "changed_pooltoy_tfs");
    
    private static <T extends Entity> RegistryObject<EntityType<T>> registerChangedEntity(String registryName, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryName, () -> entityTypeBuilder.build(registryName));

    }

    public static final RegistryObject<EntityType<pooltoy_hypno_cat>> POOLTOY_HYPNO_CAT = registerChangedEntity("pooltoy_hypno_cat",
            EntityType.Builder.of(pooltoy_hypno_cat::new, ChangedMobCategories.CHANGED).clientTrackingRange(10).sized(0.7F, 1.93F));
    
    @SubscribeEvent
    public static void registerAttributes(@NotNull EntityAttributeCreationEvent event) {
        event.put(POOLTOY_HYPNO_CAT.get(), pooltoy_hypno_cat.createLatexAttributes().build());
    }

}
