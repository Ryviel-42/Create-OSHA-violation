package com.livia.oshaviolations.content.kinetics.alarmbell;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class AlarmBellValueBox extends ValueBoxTransform.Sided {
    @Override
    protected boolean isSideActive(BlockState state, Direction side) {
        return side == state.getValue(AlarmBellBlock.FACING);
    }

    /*
    @Override
    public Vec3 getLocalOffset(LevelAccessor level, BlockPos pos, BlockState state) {
        return Vec3.atLowerCornerOf(Direction.SOUTH.getNormal()).scale(0)
                .add(8 / 16.0, 5 / 16.0, 8 / 16.0);
    }*/

    @Override
    public void rotate(LevelAccessor level, BlockPos pos, BlockState state, PoseStack ms) {
        super.rotate(level, pos, state, ms);
    }


    @Override
    protected Vec3 getSouthLocation() {
        return VecHelper.voxelSpace(8,8,5);
    }
}
