package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EncasedFanBlockEntity.class)
public class FanMixin {
    public float fanHurtboxDistance = 4;
    @Inject(method = "tick",at = @At("HEAD"))
    private void oshaviolation$fanbladehurt(CallbackInfo ci){
        EncasedFanBlockEntity fanBlockEntity = (EncasedFanBlockEntity) (Object) this;
        Direction direction = fanBlockEntity.getAirflowOriginSide();
        BlockPos pos = fanBlockEntity.getBlockPos();
        Level level = fanBlockEntity.getLevel();
        //CreateOSHAviolation.LOGGER.info("step X:{},step Y:{},step Z:{}",direction.getStepX(),direction.getStepY(),direction.getStepZ());
        AABB fanhurtbox = new AABB(pos).expandTowards(direction.getStepX()/fanHurtboxDistance,direction.getStepY()/fanHurtboxDistance,direction.getStepZ()/fanHurtboxDistance);
        for (Player player : level.getEntitiesOfClass(
                Player.class,
                fanhurtbox,
                player -> player.isAlive() && !player.isSpectator()
        )){
            if (Config.DO_FAN_DAMAGE.get() && fanBlockEntity.getSpeed() != 0){
                player.hurt(level.damageSources().source(AllDamageSources.FAN_BLADE),2);
            }
        }
    }
}
