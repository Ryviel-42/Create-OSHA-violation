package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.fluids.tank.BoilerData;
import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidTankBlockEntity.class)
public abstract class TankMixin {
    public BoilerData boiler;
    public int steamEngineBlocks;

    @Shadow
    public abstract boolean isController();

    @Shadow
    protected int height;

    @Shadow
    protected int width;

    @Inject(method = "tick",at = @At("HEAD"))
    private void oshaviolation$tankdamage (CallbackInfo ci){

        FluidTankBlockEntity tank = (FluidTankBlockEntity) (Object) this;
        BlockEntity be = tank.getControllerBE();
        if (!isController())return;
        boolean activeBoiler = boiler.isActive();
        if (!activeBoiler)return;
        if (boiler.getMaxHeatLevelForWaterSupply() == 0 || boiler.getTheoreticalHeatLevel() == 0)return;
        BlockPos worldPosition = tank.getBlockPos();
        Level level = tank.getLevel();
        //CreateOSHAviolation.LOGGER.info("{}",height);
        steamEngineBlocks = 0;
        int depth = width;//For clarity
        for (int h = 0; h < height;h++){
            for (int w = 0; w < width;w++){
                for (int d = 0; d < depth;d++) {
                    BlockState state = level.getBlockState(new BlockPos(worldPosition.getX() + w, worldPosition.getY() + h, worldPosition.getZ() + d));
                    if (state.getBlock() == AllBlocks.FLUID_TANK.get()) {
                        AABB tankArea = new AABB(new BlockPos(worldPosition.getX() + w, worldPosition.getY() + h, worldPosition.getZ() + d)).inflate(0.1);
                        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                                LivingEntity.class,
                                tankArea,
                                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
                        )){
                            livingEntity.hurt(level.damageSources().source(AllDamageSources.HOT_ENGINE),boiler.getTheoreticalHeatLevel());
                            livingEntity.setRemainingFireTicks(4);
                            steamEngineBlocks++;
                        }
                    }
                }
            }
        }
        //CreateOSHAviolation.LOGGER.info("Steam engine has {}",boiler.getMaxHeatLevelForWaterSupply());
    }
}
