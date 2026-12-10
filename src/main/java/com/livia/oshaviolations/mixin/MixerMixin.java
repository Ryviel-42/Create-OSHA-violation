package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.kinetics.mixer.MechanicalMixerBlockEntity;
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

@Mixin(MechanicalMixerBlockEntity.class)
public abstract class MixerMixin {//Lol funny name
    @Shadow
    public int runningTicks;

    @Shadow
    public abstract void tickAudio();

    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolations$damagePlayer(CallbackInfo ci){
        MechanicalMixerBlockEntity mixerBlockEntity = (MechanicalMixerBlockEntity) (Object) this;
        //CreateOSHAviolation.LOGGER.info("{}",mixerBlockEntity.isSpeedRequirementFulfilled());
        if (mixerBlockEntity.isSpeedRequirementFulfilled()){
            //find players under and deal damage
            BlockPos pos = mixerBlockEntity.getBlockPos();
            AABB areaUnderMixer = new AABB(pos.below()).deflate(0.125);
            Level level = mixerBlockEntity.getLevel();
            List<Player> players = level.getEntitiesOfClass(
                    Player.class,
                    areaUnderMixer,
                    player -> player.isAlive() && !player.isSpectator()
            );
            if (!players.isEmpty()){
                AABB ImpactArea = new AABB(mixerBlockEntity.getBlockPos().below());
                for (Player player : level.getEntitiesOfClass(
                        Player.class,
                        ImpactArea,
                        player -> player.isAlive() && !player.isSpectator()
                )) {
                    //CreateOSHAviolation.LOGGER.info("Ding ding");
                    //BLEND!
                    if (!Config.DO_MIXER_DAMAGE.get()){
                        return;
                    }
                    if (runningTicks >= 40) {
                        runningTicks = 0;
                    }
                    if (runningTicks != 20) {
                        runningTicks++;
                    }
                    player.hurt(level.damageSources().source(AllDamageSources.MIXER_BLEND),10);
                    tickAudio();
                }
            }
        }
    }
}
