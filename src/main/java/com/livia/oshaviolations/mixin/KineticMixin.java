package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.livia.oshaviolations.AllTags.*;

@Mixin(KineticBlockEntity.class)
public abstract class KineticMixin {
    boolean setFireTick = false;
    int fireTickDelay;
    @Shadow
    public abstract boolean isOverStressed();

    //Big one wow
    @Inject(method = "tick", at = @At("TAIL"))
    private void oshaviolation$kinetictick(CallbackInfo ci){
        KineticBlockEntity kineticBlock = (KineticBlockEntity) (Object)this;
        BlockPos pos = kineticBlock.getBlockPos();
        Block currentBlock = kineticBlock.getBlockState().getBlock();
        BlockState fire = Blocks.FIRE.defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        Level level = kineticBlock.getLevel();
        int ChanceNumber = Math.abs(RandomSource.create().nextInt()%100);

        //Rewrite
        // 1) check if overstressed and assign a delay
        if (isOverStressed() && Config.COMPONENT_FIRE.get() && fireTickDelay <= 0 && !setFireTick){
            //Check if its considered a vital block
            if (currentBlock.defaultBlockState().is(VITAL_COMPONENT) && Config.KEEP_VITAL_COMPONENTS.get())return;
            fireTickDelay = Math.abs(RandomSource.create().nextInt()%500);//Create a random number
            setFireTick = true;
            //CreateOSHAviolation.LOGGER.info("Firetickdelay set as {}",fireTickDelay);
        } else if (!isOverStressed()){
            fireTickDelay = 0;
            setFireTick = false;
        }

        // 2) check if fire tick should fire
        if (fireTickDelay <= 0 && Config.COMPONENT_FIRE.get() && isOverStressed()){
            setFireTick = false;
            //CreateOSHAviolation.LOGGER.info("Attempted fire with chance {} > {}",ChanceNumber,Config.COMPONENT_FIRE_CHANCE.getAsInt());
            if (ChanceNumber > Config.COMPONENT_FIRE_CHANCE.getAsInt())return;
            // Burns or shears
            if (currentBlock.defaultBlockState().is(BURNS_ON_OVERSTRESS)){
                level.setBlockAndUpdate(pos,fire);
            }
            else if (currentBlock.defaultBlockState().is(SHEARS_ON_OVERSTRESS)){
                level.setBlockAndUpdate(pos,air);
            }
        } else if (fireTickDelay > 0 && Config.COMPONENT_FIRE.get() && isOverStressed()) {
            fireTickDelay--;
        }
    }
}
