package com.livia.oshaviolations.content.fluids.sprinkler;

import com.livia.oshaviolations.AllBlockEntities;
import com.livia.oshaviolations.AllShapes;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SprinklerBlock extends Block implements SimpleWaterloggedBlock, IBE<SprinklerBlockEntity> {
    public SprinklerBlock(Properties properties){
        super(properties);
        registerDefaultState(super.defaultBlockState().setValue(BlockStateProperties.POWERED,false).setValue(BlockStateProperties.WATERLOGGED,false));
    }

    @Override
    protected boolean canSurvive(BlockState state,LevelReader level,BlockPos pos){
        BlockPos above = pos.above();
        return level.getBlockState(above).is(AllBlocks.FLUID_TANK.get());
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state){
        return PushReaction.NORMAL;
    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType) {
        return false;
    }

    @Override
    public FluidState getFluidState(BlockState state){
        return state.getValue(BlockStateProperties.WATERLOGGED)? Fluids.WATER.getSource(false):Fluids.EMPTY.defaultFluidState();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder){
        builder.add(BlockStateProperties.WATERLOGGED);
        builder.add(BlockStateProperties.POWERED);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context){
        BlockState state = super.getStateForPlacement(context);
        BlockPos above = context.getClickedPos().above();
        if (state == null)return null;
        if (!context.getLevel().getBlockState(above).is(AllBlocks.FLUID_TANK.get()))return null;
        FluidState FluidState = context.getLevel().getFluidState(context.getClickedPos());
        return super.getStateForPlacement(context)
                .setValue(BlockStateProperties.WATERLOGGED,Boolean.valueOf(FluidState.getType() == Fluids.WATER))
                .setValue(BlockStateProperties.POWERED, context.getLevel().hasNeighborSignal(context.getClickedPos()));
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return getSignal(state, level, pos, direction);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context){
        return AllShapes.SPRINKLER.get(Direction.UP);
    }

    @Override
    protected BlockState updateShape(
            BlockState state, Direction direction, BlockState neighbourState, LevelAccessor level, BlockPos pos, BlockPos neighbourPos
    ) {
        if (direction == Direction.UP && !canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighbourState, level, pos, neighbourPos);
    }

    @Override
    public Class<SprinklerBlockEntity> getBlockEntityClass() {
        return SprinklerBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends SprinklerBlockEntity> getBlockEntityType() {
        return AllBlockEntities.SPRINKLER.get();
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston){
        if (level.isClientSide)return;
        boolean powered = level.hasNeighborSignal(pos);
        if (powered != state.getValue(BlockStateProperties.POWERED)){
            level.setBlock(pos,state.setValue(BlockStateProperties.POWERED,powered),Block.UPDATE_ALL);
        }
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
    }
}
