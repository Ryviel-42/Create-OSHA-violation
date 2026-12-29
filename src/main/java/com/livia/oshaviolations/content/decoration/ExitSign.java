package com.livia.oshaviolations.content.decoration;

import com.livia.oshaviolations.CreateOSHAviolation;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllItems;
import com.simibubi.create.Create;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.equipment.wrench.WrenchItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

import static com.simibubi.create.AllItems.WRENCH;

public class ExitSign extends FaceAttachedHorizontalDirectionalBlock implements IWrenchable {
    public static final MapCodec<ExitSign> CODEC = simpleCodec(ExitSign::new);

    public static final BooleanProperty RIGHT_ARROW = BooleanProperty.create("right_arrow");

    public ExitSign(Properties p){
        super(p);
        registerDefaultState(stateDefinition.any()
                .setValue(FACE, AttachFace.WALL)
                .setValue(FACING,Direction.NORTH)
                .setValue(RIGHT_ARROW,true));
    }

    @Override
    protected VoxelShape getShape(BlockState state,
                                  BlockGetter level,
                                  BlockPos pos,
                                  CollisionContext context){
        double low = 4.0/16.0;
        double high = 14.0/16.0;
        double thickness = 1.0/16.0;

        return switch (state.getValue(FACING)){
            case SOUTH -> Shapes.box(0, low, 0, 1, high, thickness);
            case NORTH -> Shapes.box(0, low, 1 - thickness, 1, high, 1);
            case EAST  -> Shapes.box(0, low, 0, thickness, high, 1);
            case WEST  -> Shapes.box(1 - thickness, low, 0, 1, high, 1);
            default -> Shapes.empty();
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder){
        pBuilder.add(FACING,FACE,RIGHT_ARROW);//Adding states
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult){
        if (player.isShiftKeyDown()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (level.isClientSide) return ItemInteractionResult.SUCCESS;
        ItemStack inHand = player.getItemInHand(hand);
        if (inHand.getItem() == WRENCH.asItem()){
            BlockState inverseState = state.setValue(ExitSign.RIGHT_ARROW,!state.getValue(ExitSign.RIGHT_ARROW));
            level.setBlock(pos,inverseState, 3);
        } else {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext pContext){
        BlockState stateForPlacement = super.getStateForPlacement(pContext);
        if (stateForPlacement == null || stateForPlacement.getValue(FACE) != AttachFace.WALL) return null;
        if (stateForPlacement.getValue(FACE) == AttachFace.FLOOR)
            stateForPlacement = stateForPlacement.setValue(FACING,stateForPlacement.getValue(FACING));
        return stateForPlacement;
    }

    @Override
    protected MapCodec<? extends FaceAttachedHorizontalDirectionalBlock> codec() {
        return CODEC;
    }

}
