package com.livia.oshaviolations;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    //Big part of mod
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue DO_PRESS_DAMAGE =
            BUILDER.comment("Whether presses deal damage")
                    .define("press_damage",true);
    public static final ModConfigSpec.BooleanValue DO_MIXER_DAMAGE =
            BUILDER.comment("Whether mixers deal damage")
                    .define("mixer_damage",true);
    public static final ModConfigSpec.BooleanValue DO_MILLSTONE_DAMAGE =
            BUILDER.comment("Whether millstones deal damage")
                    .define("millstone_damage",true);
    public static final ModConfigSpec.BooleanValue DO_CHUTE_DAMAGE =
            BUILDER.comment("Whether chutes do damage")
                    .define("chute_damage",true);
    public static final ModConfigSpec.BooleanValue DO_BURNER_DAMAGE =
            BUILDER.comment("Whether blaze burners do damage")
                    .define("burner_damage",true);
    public static final ModConfigSpec.BooleanValue DO_WATERWHEEL_DAMAGE =
            BUILDER.comment("Whether water wheels do damage")
                    .define("waterwheel_damage",true);
    public static final ModConfigSpec.BooleanValue DO_ARM_DAMAGE =
            BUILDER.comment("Whether mechanical arms do damage")
                    .define("mechanical_arm_damage",true);
    public static final ModConfigSpec.BooleanValue DO_FAN_DAMAGE =
            BUILDER.comment("Whether fans do damge")
                    .define("fan_damage",true);
    public static final ModConfigSpec.BooleanValue DO_SHAFT_DAMAGE =
            BUILDER.comment("Whether shafts do damage")
                    .define("shaft_damage",true);
    public static final ModConfigSpec.BooleanValue DO_COG_DAMAGE =
            BUILDER.comment("Whether cogs do damage")
                    .define("cog_damage",true);
    public static final ModConfigSpec.IntValue KINETIC_DAMAGE_SPEED =
            BUILDER.comment("Minimum speed for cogs and shafts to do damage")
                    .defineInRange("minimum_hurt_rpm",128,0,Integer.MAX_VALUE);


    public static final ModConfigSpec SPEC = BUILDER.build();
    private Config(){}
}
