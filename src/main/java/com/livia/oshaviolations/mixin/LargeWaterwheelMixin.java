package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelStructuralBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WaterWheelStructuralBlock.class)
public abstract class LargeWaterwheelMixin {
    @Shadow
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
    }

    @Inject(method = "tick", at = @At("HEAD"))
    public void oshaviolation$dealdamage(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom, CallbackInfo ci){
        WaterWheelStructuralBlock structuralBlock = (WaterWheelStructuralBlock) (Object) this;

        AABB areaAroundWheel = new AABB(pPos).inflate(0.125);

        for (LivingEntity livingEntity : pLevel.getEntitiesOfClass(
                LivingEntity.class,
                areaAroundWheel,
                p -> p.isAlive() && !p.isSpectator()
        )) {
            //CreateOSHAviolation.LOGGER.info("I did something");
            livingEntity.hurt(pLevel.damageSources().source(AllDamageSources.WATERWHEEL_DRAG),6);
        }

    }
}

