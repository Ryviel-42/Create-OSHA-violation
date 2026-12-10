package com.livia.oshaviolations;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class AllDamageSources {
    public static final ResourceKey<DamageType> PRESS_BONK =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","press_bonk")
            );

    public static final ResourceKey<DamageType> PRESS_COMPACT =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","press_compact")
            );

    public static final ResourceKey<DamageType> MIXER_BLEND =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","mixer_blend")
            );

    public static final ResourceKey<DamageType> KINDLED_BURNER_BURN =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","kindled_burn")
            );

    public static final ResourceKey<DamageType> SEETHING_BURNER_BURN =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","seething_burn")
            );

    public static final ResourceKey<DamageType> MILLED =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","milled")
            );

    public static final ResourceKey<DamageType> CHUTE_FALL =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","chute_fall")
            );

    public static final ResourceKey<DamageType> WATERWHEEL_DRAG =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","waterwheel_drag")
            );

    public static final ResourceKey<DamageType> ARM_GRAB =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","arm_grab")
            );

    public static final ResourceKey<DamageType> FAN_BLADE =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","fan_blade")
            );

    public static final ResourceKey<DamageType> COG_GRIND =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","cog_grind")
            );

    public static final ResourceKey<DamageType> SHAFT_LATHE =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","shaft_lathe")
            );
}
