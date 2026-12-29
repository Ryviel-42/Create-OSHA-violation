package com.livia.oshaviolations.content.kinetics.alarmbell;

import com.livia.oshaviolations.AllBlockEntities;
import com.livia.oshaviolations.AllShapes;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AlarmBellBlock extends DirectionalKineticBlock implements IBE<AlarmBellBlockEntity>, SimpleWaterloggedBlock {
    public AlarmBellBlock(Properties properties){
        super(properties);
        registerDefaultState(super.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,false));
    }
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty TOGGLE_MODE = BooleanProperty.create("toggle_mode");

    public static Direction getFacing(BlockState state) {
        return state.getValue(FACING);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(FACING).getAxis();
    }

    @Override
    public Class<AlarmBellBlockEntity> getBlockEntityClass() {
        return AlarmBellBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends AlarmBellBlockEntity> getBlockEntityType() {
        return AllBlockEntities.ALARM_BELL.get();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context){
        //CreateOSHAviolation.LOGGER.info("Alarm facing: {}", state.getValue(FACING));
        return AllShapes.ALARM_BELL.get(state.getValue(FACING));
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face){
        return face == state.getValue(FACING).getOpposite();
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
        builder.add(TOGGLE_MODE);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context){
        BlockState state = super.getStateForPlacement(context);
        if (state == null)return null;
        FluidState FluidState = context.getLevel().getFluidState(context.getClickedPos());
        return super.getStateForPlacement(context)
                .setValue(BlockStateProperties.WATERLOGGED,Boolean.valueOf(FluidState.getType() == Fluids.WATER))
                .setValue(BlockStateProperties.POWERED,false)
                .setValue(TOGGLE_MODE,true)
                .setValue(BlockStateProperties.FACING,context.getClickedFace());

    }

    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(BlockStateProperties.POWERED) ? 15 : 0;
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return getSignal(state, level, pos, direction);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult){
        if (player.isShiftKeyDown())return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (level.isClientSide)return ItemInteractionResult.SUCCESS;
        ItemStack inHand = player.getItemInHand(hand);
        //CreateOSHAviolation.LOGGER.info("{}",inHand);
        if (inHand.getItem() == AllItems.WRENCH.get() && state.getValue(TOGGLE_MODE)){
            level.setBlock(pos,state.setValue(BlockStateProperties.POWERED,false), AlarmBellBlock.UPDATE_ALL);
        }
        return ItemInteractionResult.SUCCESS;
    }

}
