package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelStructuralBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WaterWheelBlockEntity.class)
public abstract class WaterwheelMixin {
    @Shadow
    protected abstract int getSize();

    @Inject(method = "lazyTick", at = @At("HEAD")) //Lazytick ticks enough not to be a worry
    private void oshaviolation$playerDamage(CallbackInfo ci){
        WaterWheelBlockEntity wheelBlockEntity = (WaterWheelBlockEntity) (Object) this;
        if (Config.DO_WATERWHEEL_DAMAGE.get() && wheelBlockEntity.flowScore == 0) return;
        wheelBlockEntity.setLazyTickRate(10);
        Level level = wheelBlockEntity.getLevel();
        BlockPos pos = wheelBlockEntity.getBlockPos();
        AABB touchingWheel = new AABB(pos).inflate(0.1f);
        //CreateOSHAviolation.LOGGER.info("{}",wheelBlockEntity.flowScore);
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                touchingWheel,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )) {
            if (1 == getSize()) {
                livingEntity.hurt(level.damageSources().source(AllDamageSources.WATERWHEEL_DRAG),4);
            }
        }
        if (getSize() != 1) {
            BlockState state = level.getBlockState(pos);
            if (level instanceof ServerLevel serverLevel) {
                for (BlockPos checkPos : BlockPos.betweenClosed(
                        pos.offset(-1, -1, -1),
                        pos.offset(1, 1, 1))) {

                    BlockState checkState = serverLevel.getBlockState(checkPos);

                    if (checkState.getBlock() instanceof WaterWheelStructuralBlock structuralBlock && wheelBlockEntity.flowScore != 0) {
                        //CreateOSHAviolation.LOGGER.info("pong at {}", checkPos);
                        structuralBlock.tick(
                                checkState, serverLevel, checkPos, serverLevel.getRandom()
                        );
                    }
                }
            }
        }
    }
}