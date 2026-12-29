package com.livia.oshaviolations.content.fluids.sprinkler;

import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllParticleTypes;
import com.simibubi.create.content.fluids.FluidFX;
import com.simibubi.create.content.fluids.particle.FluidParticleData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.neoforge.fluids.FluidStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SprinklerDropEntity extends ThrowableProjectile {
    private static final Logger log = LoggerFactory.getLogger(SprinklerDropEntity.class);
    private FluidStack fluid = FluidStack.EMPTY;
    private SprinklerDropType.SprinklerDropTypes type = SprinklerDropType.SprinklerDropTypes.WATER;

    public SprinklerDropEntity(EntityType<? extends SprinklerDropEntity> entityType, Level level) {
        super(entityType, level);
    }
    public SprinklerDropEntity(EntityType<? extends SprinklerDropEntity> entityType, Level level, SprinklerDropType.SprinklerDropTypes type,FluidStack fluid){
        super(entityType,level);
        this.type = type;
        this.fluid = fluid.copy();
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult){
        super.onHitEntity(hitResult);
        if (level().isClientSide)return;
        Entity target = hitResult.getEntity();
        SprinklerDropEntityHit.onHit(level(),hitResult,type);
        return;
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult){
        super.onHitBlock(hitResult);
        if (level().isClientSide)return;
        BlockPos hitPos = hitResult.getBlockPos();
        BlockState fire = Blocks.FIRE.defaultBlockState();
        SprinklerDropBlockHit.onHit(level(),hitPos,type);
        discard();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    public void tick(){
        super.tick();
        if (level().isClientSide)return;
        if (tickCount %3 != 0)return;
        if (fluid.isEmpty())return;
        spawnParticles(fluid);
    }

    private void spawnParticles(FluidStack fluidStack){
        //CreateOSHAviolation.LOGGER.info("{}",fluidStack);
        if (!(level() instanceof ServerLevel serverLevel)) return;
        if (fluidStack.isEmpty()) return;
        ParticleOptions particle = new FluidParticleData(
                AllParticleTypes.FLUID_PARTICLE.get(),
                fluidStack
        );

        serverLevel.sendParticles(
                particle,
                getX(), getY(), getZ(),
                1,
                0, 0, 0,
                0
        );
    }
}
