package com.lorypass.changed_pooltoy_tfs.entity;

import com.lorypass.changed_pooltoy_tfs.entity.pooltoy.pooltoy_hypno_cat;

import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.init.ChangedRegistry;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class TransfurVariants {
    public static final DeferredRegister<TransfurVariant<?>> REGISTRY = ChangedRegistry.TRANSFUR_VARIANT.createDeferred("changed_pooltoy_tfs");

    public static final RegistryObject<TransfurVariant<pooltoy_hypno_cat>> POOLTOY_HYPNO_CAT = REGISTRY.register("pooltoy_hypno_cat",
        () -> TransfurVariant.Builder.of(ModEntities.POOLTOY_HYPNO_CAT).build());
}