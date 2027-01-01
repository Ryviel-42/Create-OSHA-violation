package com.livia.oshaviolations;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class AllTags {
    public static final TagKey<Block> SHEARS_ON_OVERSTRESS =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath("createoshaviolation","shears_on_overstress"));
    public static final TagKey<Block> BURNS_ON_OVERSTRESS =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath("createoshaviolation","burns_on_overstress"));
    public static final TagKey<Block> VITAL_COMPONENT =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath("createoshaviolation","vital_component"));

    public static final TagKey<DamageType> PRESS_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "press"));
    public static final TagKey<DamageType> KINDLED_BLAZE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "kindled_blaze"));
    public static final TagKey<DamageType> SEETHING_BLAZE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "seething_blaze"));
    public static final TagKey<DamageType> CHUTE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "chute"));
    public static final TagKey<DamageType> COG_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "cog"));
    public static final TagKey<DamageType> SHAFT_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "shaft"));
    public static final TagKey<DamageType> FAN_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "fan"));
    public static final TagKey<DamageType> HOT_PIPE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "hot_pipe"));
    public static final TagKey<DamageType> HARVESTER_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "harvester"));
    public static final TagKey<DamageType> WATERWHEEL_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "waterwheel"));
    public static final TagKey<DamageType> ARM_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "arm"));
    public static final TagKey<DamageType> MILLSTONE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "millstone"));
    public static final TagKey<DamageType> MIXER_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "mixer"));
    public static final TagKey<DamageType> PIPE_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "pipe"));
    public static final TagKey<DamageType> TANK_DAMAGE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID, "tank"));

    public static final TagKey<Fluid> HOT_FLUID =
            TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"hot_fluids"));
}
