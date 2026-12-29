package com.livia.oshaviolations.content.fluids.sprinkler;

import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class SprinklerDropBlockHit {
    public static void onHit(Level level, BlockPos hitPos, SprinklerDropType.SprinklerDropTypes type) {
        //CreateOSHAviolation.LOGGER.info("BLOCK HIT: {}", type);
        BlockPos above = hitPos.above();
        BlockState aboveState = level.getBlockState(above);
        if (type == null)return;
        switch (type) {
            case LAVA -> {
                if (aboveState.isSolidRender(level,above))return;
                level.setBlock(hitPos.above(), Blocks.FIRE.defaultBlockState(), 3);
            }
            case WATER -> {
                extinguishInRadius(level,hitPos, Config.EXTINGUISH_RADIUS.getAsInt());
            }
            case HONEY -> {
                applyEffectInRadius(level,hitPos,Config.EXTINGUISH_RADIUS.getAsInt(), MobEffects.MOVEMENT_SLOWDOWN,2,200);
            }
            case CHOCOLATE -> {
                applyEffectInRadius(level,hitPos,Config.EXTINGUISH_RADIUS.getAsInt(),MobEffects.SATURATION,1,5);
            }
        }
    }

    public static void extinguishInRadius(Level level,BlockPos pos,int radius){
        for (int x = -radius; x <= radius; x++){
            for (int z = -radius; z <= radius; z++){
                for(int y = -radius; y <= radius; y++){
                    BlockPos extinguish = pos.offset(x,y,z);
                    if (level.getBlockState(extinguish).is(Blocks.FIRE)||level.getBlockState(extinguish).is(Blocks.SOUL_FIRE)){
                        level.setBlock(extinguish,Blocks.AIR.defaultBlockState(),3);
                    }
                }
            }
        }
    }
    public static void applyEffectInRadius(Level level, BlockPos pos, int radius, Holder<MobEffect> effect,int amplifier,int time){
        //CreateOSHAviolation.LOGGER.info("PONMNF");
        radius = (int)radius/2;//smaller radius
        for (int x = -radius; x <= radius; x++){
            for (int z = -radius; z <= radius; z++){
                for(int y = -radius; y <= radius; y++){
                    BlockPos AOEPos = pos.offset(x,y,z);
                    AABB AOE = new AABB(AOEPos);
                    for (LivingEntity livingEntity : level.getEntitiesOfClass(
                            LivingEntity.class,
                            AOE,
                            livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
                    )){
                        livingEntity.addEffect(new MobEffectInstance(effect,time,amplifier));
                    }
                }
            }
        }
    }
}

