package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.fluids.OpenEndedPipe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(OpenEndedPipe.class)
public abstract class PipeMixin {
    @Shadow
    private Level world;

    @Shadow
    private BlockPos outputPos;

    @Inject(method = "removeFluidFromSpace", at = @At("HEAD"))
    private FluidStack oshaviolation$deltaP(boolean simulate, CallbackInfoReturnable<FluidStack> cir){
        FluidStack empty = FluidStack.EMPTY;
        OpenEndedPipe pipe = (OpenEndedPipe) (Object) this;
        if (world == null)return empty;
        if (!world.isLoaded(outputPos)) return empty;
        if (!Config.DO_PIPE_DAMAGE.get()) return empty;
        Level level = pipe.getWorld();
        AABB hurtArea = new AABB(outputPos).deflate(0.2);
        for (Entity entity : level.getEntitiesOfClass(
                Entity.class,
                hurtArea,
                entity -> entity.isAlive() && !entity.isSpectator())
        ){
            entity.hurt(level.damageSources().source(AllDamageSources.DELTA_P),10);
        }
        return empty;
    }

}
