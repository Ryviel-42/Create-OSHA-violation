package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.mixer.MechanicalMixerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MechanicalMixerBlockEntity.class)
public abstract class MixerMixin {//Lol funny name
    @Shadow
    public int runningTicks;

    @Shadow
    public abstract void tickAudio();

    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolations$damagePlayer(CallbackInfo ci){
        if (!Config.DO_MIXER_DAMAGE.get())return;
        MechanicalMixerBlockEntity mixerBlockEntity = (MechanicalMixerBlockEntity) (Object) this;
        //CreateOSHAviolation.LOGGER.info("{}",mixerBlockEntity.isSpeedRequirementFulfilled());
        if (mixerBlockEntity.isSpeedRequirementFulfilled()){
            //find players under and deal damage
            BlockPos pos = mixerBlockEntity.getBlockPos();
            Level level = mixerBlockEntity.getLevel();
            AABB ImpactArea = new AABB(mixerBlockEntity.getBlockPos().below());
            for (LivingEntity livingEntity : level.getEntitiesOfClass(
                    LivingEntity.class,
                    ImpactArea,
                    livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
            )) {
                //CreateOSHAviolation.LOGGER.info("Ding ding");
                //BLEND!
                if (runningTicks >= 40) {
                    runningTicks = 0;
                }
                if (runningTicks != 20) {
                    runningTicks++;
                }
                livingEntity.hurt(level.damageSources().source(AllDamageSources.MIXER_BLEND),AllDamageSources.RpmBasedDamage((int)mixerBlockEntity.getSpeed(),10));//10 b
            }
        }
    }
}
