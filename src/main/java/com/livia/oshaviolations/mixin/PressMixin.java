package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.press.PressingBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PressingBehaviour.class)
public abstract class PressMixin { //Mixins are hell
    @Shadow
    public abstract void start(PressingBehaviour.Mode mode);

    @Shadow
    public abstract boolean onBasin();

    @Inject(method = "tick", at = @At(
                value = "INVOKE",
                target = "Lcom/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour;get",
                remap = false),
            cancellable = true)
    private void oshaviolations$detectPlayer(CallbackInfo ci){

        com.simibubi.create.content.kinetics.press.PressingBehaviour behaviour = (PressingBehaviour) (Object) this;

        Level level = behaviour.getWorld();
        if (level == null || level.isClientSide){
            return;
        }
        BlockPos pos = behaviour.getPos();
        AABB areaUnderPress = new AABB(pos.below()).deflate(0.125);

        List<Player> players = level.getEntitiesOfClass(
                Player.class,
                areaUnderPress,
                player -> player.isAlive() && !player.isSpectator()
        );

        if (!players.isEmpty() && Config.DO_PRESS_DAMAGE.get()){
            start(PressingBehaviour.Mode.WORLD);
            ci.cancel();
        }
    }
    //add injections to apply to belt and basin presses

    @Inject(method = "applyInWorld", at = @At("HEAD"))
    private void oshaviolations$damagePlayer(CallbackInfo ci){
        PressingBehaviour behaviour = (PressingBehaviour) (Object) this;
        if (!Config.DO_PRESS_DAMAGE.get()){
            return;
        }
        Level level = behaviour.getWorld();
        if (level == null || level.isClientSide){
            return;
        }

        AABB impactArea = new AABB(behaviour.getPos().below());
        for (Player player : level.getEntitiesOfClass(
                Player.class,
                impactArea,
                player -> player.isAlive() && !player.isSpectator()
        )) {
            if (!onBasin()) {
                player.hurt(level.damageSources().source(AllDamageSources.PRESS_BONK), 30.0f);
            } else {
                player.hurt(level.damageSources().source(AllDamageSources.PRESS_COMPACT), 40.0f);
            }
        }
    }
}

