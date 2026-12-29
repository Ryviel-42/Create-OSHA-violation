package com.livia.oshaviolations.content.fluids.sprinkler;

import com.livia.oshaviolations.AllBlockEntities;
import com.livia.oshaviolations.AllEntityTypes;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllFluids;
import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.List;

public class SprinklerBlockEntity extends SmartBlockEntity {
    public SprinklerBlockEntity(BlockPos pos, BlockState state){
        super(AllBlockEntities.SPRINKLER.get(),pos,state);
    }
    public int spurtTimer;

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {

    }

    @Override
    public void tick() {
        super.tick();
        Level level = getLevel();
        BlockPos pos = getBlockPos();
        BlockState state = getBlockState();
        if (level == null|| level.isClientSide)return;
        BlockPos above = pos.above();
        BlockEntity tankBe = level.getBlockEntity(above);
        //CreateOSHAviolation.LOGGER.info("TONKED {}",state.getValue(BlockStateProperties.POWERED));
        if (!state.getValue(BlockStateProperties.POWERED))return;
        if ( tankBe instanceof FluidTankBlockEntity tankBlockEntity){
            FluidTankBlockEntity controller = tankBlockEntity.getControllerBE();
            if (controller == null)return;
            IFluidHandler tank = level.getCapability(
                    Capabilities.FluidHandler.BLOCK,
                    controller.getBlockPos(),
                    null
            );
            if (tank == null)return;
            FluidStack fluid = tank.getFluidInTank(0);
            int amount = fluid.getAmount();
            if (amount == 0)return;
            if (spurtTimer <= 0) {
                //CreateOSHAviolation.LOGGER.info("Tank above me has {}", amount);
                sprayParticle(getDropType(fluid),fluid);
                FluidStack drained = tank.drain(4, IFluidHandler.FluidAction.EXECUTE);
                spurtTimer = RandomSource.create().nextInt()%5;
            } else{
                spurtTimer--;
            }
        }
    }

    private SprinklerDropType.SprinklerDropTypes getDropType(FluidStack fluid) {
        //CreateOSHAviolation.LOGGER.info("{}",fluid);
        if (fluid.getFluid() == Fluids.WATER) return SprinklerDropType.SprinklerDropTypes.WATER;
        if (fluid.getFluid() == Fluids.LAVA) return SprinklerDropType.SprinklerDropTypes.LAVA;
        if (fluid.is(AllFluids.HONEY.getType())) return SprinklerDropType.SprinklerDropTypes.HONEY;
        if (fluid.is(AllFluids.CHOCOLATE.getType())) return SprinklerDropType.SprinklerDropTypes.CHOCOLATE;
        return null;
    }

    private void sprayParticle(SprinklerDropType.SprinklerDropTypes type,FluidStack fluid){
        RandomSource random = RandomSource.create();
        SprinklerDropEntity drop = new SprinklerDropEntity(AllEntityTypes.SPRINKLER_DROP.get(),level,type,fluid);

        drop.setPos(worldPosition.getX()+0.5,worldPosition.getY()+0.5,worldPosition.getZ()+0.5);
        drop.setDeltaMovement((random.nextFloat() * 2 - 1)/1.5,0,(random.nextFloat() * 2 - 1)/1.5);
        level.addFreshEntity(drop);
    }
}
