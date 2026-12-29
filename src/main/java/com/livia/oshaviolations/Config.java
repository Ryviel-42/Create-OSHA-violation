package com.livia.oshaviolations;

import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    //Big part of mod
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue DO_PRESS_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_MIXER_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_MILLSTONE_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_CHUTE_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_BURNER_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_WATERWHEEL_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_ARM_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_FAN_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_SHAFT_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_COG_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_BOILER_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_HARVESTER_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_PIPE_DAMAGE;
    public static final ModConfigSpec.BooleanValue DO_HOT_PIPE_DAMAGE;
    public static final ModConfigSpec.BooleanValue SPEED_DAMAGE_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue COMPONENT_FIRE;
    public static final ModConfigSpec.BooleanValue KEEP_VITAL_COMPONENTS;

    public static final ModConfigSpec.IntValue KINETIC_DAMAGE_SPEED;
    public static final ModConfigSpec.IntValue COMPONENT_FIRE_CHANCE;
    public static final ModConfigSpec.IntValue EXTINGUISH_RADIUS;

    static {
        BUILDER.push("Component Damage");
        DO_PRESS_DAMAGE = BUILDER
                .comment("Whether presses deal damage")
                .define("press_damage",true);
        DO_MIXER_DAMAGE = BUILDER
                .comment("Whether mixers deal damage")
                .define("mixer_damage",true);
        DO_MILLSTONE_DAMAGE = BUILDER
                .comment("Whether millstones deal damage")
                .define("millstone_damage",true);
        DO_CHUTE_DAMAGE = BUILDER
                .comment("Whether chutes do damage")
                .define("chute_damage",true);
        DO_BURNER_DAMAGE = BUILDER
                .comment("Whether blaze burners do damage")
                .define("burner_damage",true);
        DO_WATERWHEEL_DAMAGE = BUILDER
                .comment("Whether water wheels do damage")
                .define("waterwheel_damage",true);
        DO_ARM_DAMAGE = BUILDER
                .comment("Whether mechanical arms do damage")
                .define("mechanical_arm_damage",true);
        DO_FAN_DAMAGE = BUILDER
                .comment("Whether fans do damge")
                .define("fan_damage",true);
        DO_SHAFT_DAMAGE = BUILDER
                .comment("Whether shafts do damage")
                .define("shaft_damage",true);
        DO_COG_DAMAGE = BUILDER
                .comment("Whether cogs do damage")
                .define("cog_damage",true);
        KINETIC_DAMAGE_SPEED = BUILDER
                .comment("Minimum speed for cogs and shafts to do damage")
                .defineInRange("minimum_hurt_rpm",128,0,Integer.MAX_VALUE);
        SPEED_DAMAGE_MULTIPLIER = BUILDER
                .comment("Whether damage is affected by speed, *fancy maths*")
                .define("speed_damage_multiplier",false);
        DO_BOILER_DAMAGE = BUILDER
                .comment("hot boilers burn you")
                .define("boiler_damage",true);
        DO_HARVESTER_DAMAGE = BUILDER
                .comment("moving harvesters hurt you")
                .define("harvester_damage",true);
        DO_PIPE_DAMAGE = BUILDER
                .comment("sucking pipes hurt you")
                .define("pipe_damage",true);
        DO_HOT_PIPE_DAMAGE = BUILDER
                .comment("hot pipes hurt you")
                .define("hot_pipe",true);
        BUILDER.pop();
        BUILDER.push("Kinetic fire");
        COMPONENT_FIRE = BUILDER
                .comment("Whether components have a chance of catching fire when overstressed")
                .define("component_fire",false);
        COMPONENT_FIRE_CHANCE = BUILDER
                .comment("Chance that a component will catch fire")
                .defineInRange("fire_chance",20,0,100);
        KEEP_VITAL_COMPONENTS = BUILDER
                .comment("dont burn or remove components considered vital")
                .define("keep_vital",false);
        EXTINGUISH_RADIUS = BUILDER
                .comment("Radius that the sprinkler extinguishes")
                .defineInRange("extinguish_radius",10,0,35);
        BUILDER.pop();

    }
    public static final ModConfigSpec SPEC = BUILDER.build();
    private Config(){}
}
