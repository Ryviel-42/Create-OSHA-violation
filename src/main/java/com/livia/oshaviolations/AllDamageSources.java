package com.livia.oshaviolations;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class AllDamageSources {
    public static int RpmBasedDamage(int RPM, int baseDamage){
        if (!Config.SPEED_DAMAGE_MULTIPLIER.get()) return baseDamage;
        RPM = Math.abs(RPM);//Make sure its positive
        int damage = (int) Math.round(baseDamage*(Math.pow(2,0.017*RPM)-1)/10)+1;//just so it always deals damage <3
        return damage;
    }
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

    public static final ResourceKey<DamageType> HOT_PIPE =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","hot_pipe")
            );

    public static final ResourceKey<DamageType> HOT_ENGINE =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","hot_boiler")
            );

    public static final ResourceKey<DamageType> HARVESTER =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","harvester")
            );

    public static final ResourceKey<DamageType> DELTA_P =
            ResourceKey.create(
                    Registries.DAMAGE_TYPE,
                    ResourceLocation.fromNamespaceAndPath("createoshaviolation","delta_p")
            );
}
