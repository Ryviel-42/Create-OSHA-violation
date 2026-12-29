package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EncasedFanBlockEntity.class)
public abstract class FanMixin {
    public float fanHurtboxDistance = 4;
    @Inject(method = "tick",at = @At("HEAD"))
    private void oshaviolation$fanbladehurt(CallbackInfo ci){
        EncasedFanBlockEntity fanBlockEntity = (EncasedFanBlockEntity) (Object) this;
        if (!Config.DO_FAN_DAMAGE.get() || fanBlockEntity.getSpeed() == 0)return;
        Direction direction = fanBlockEntity.getAirflowOriginSide();
        BlockPos pos = fanBlockEntity.getBlockPos();
        Level level = fanBlockEntity.getLevel();
        AABB fanhurtbox = new AABB(pos).expandTowards(direction.getStepX()/fanHurtboxDistance,direction.getStepY()/fanHurtboxDistance,direction.getStepZ()/fanHurtboxDistance);
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                fanhurtbox,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )){
            livingEntity.hurt(level.damageSources().source(AllDamageSources.FAN_BLADE),AllDamageSources.RpmBasedDamage((int)fanBlockEntity.getSpeed(),2));//2
        }
    }
}
