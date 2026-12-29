package com.livia.oshaviolations.content.fluids.sprinkler;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class SprinklerDropEntityHit {
    public static void onHit(Level level, EntityHitResult hitResult,SprinklerDropType.SprinklerDropTypes type){
        Entity target = hitResult.getEntity();
        if (type == null)return;
        switch (type){
            case CHOCOLATE -> {
                if (target instanceof LivingEntity livingEntity)
                livingEntity.addEffect(new MobEffectInstance(MobEffects.SATURATION,5));
            }
            case WATER -> {
                target.extinguishFire();
            }
            case HONEY -> {
                if (target instanceof LivingEntity livingEntity)
                livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,200,1));
            }
            case LAVA -> {
                target.setRemainingFireTicks(50);

            }
        }
    }
}
