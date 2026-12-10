package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmBlockEntity;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPoint;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmBlockEntity.class)
public abstract class MechanicalArmDamageMixin {

    @Shadow
    @Nullable
    protected abstract ArmInteractionPoint getTargetedInteractionPoint();

    @Inject(method = "searchForItem", at = @At(
            value = "INVOKE",
            target = "Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPoint;isValid()Z",
            shift = At.Shift.BEFORE))
    private void oshaviolation$collectplayer(CallbackInfo ci, @Local ArmInteractionPoint armInteractionPoint,@Local(ordinal = 2)int i){
        ArmBlockEntity mechanicalarm = (ArmBlockEntity)(Object)this;
        //CreateOSHAviolation.LOGGER.info("{}",armInteractionPoint.getPos());
        Level level = mechanicalarm.getLevel();
        AABB playerPos = new AABB(armInteractionPoint.getPos());
        for (Player player : level.getEntitiesOfClass(
                Player.class,
                playerPos,
                player -> player.isAlive() && !player.isSpectator()
        )){
            if (Config.DO_ARM_DAMAGE.get()){
                selectIndex(true,i);
            }
        }
    }

    @Shadow
    protected abstract void selectIndex(boolean input, int index);

    @Inject(method = "collectItem", at = @At("HEAD"))
    private void oshaviolation$dodamage(CallbackInfo ci){
        ArmBlockEntity armBlockEntity = (ArmBlockEntity) (Object)this;
        ArmInteractionPoint armInteractionPoint = getTargetedInteractionPoint();
        BlockPos position = armInteractionPoint.getPos();
        Level level = armBlockEntity.getLevel();
        AABB interactionPointPos = new AABB(position);
        for (Player player : level.getEntitiesOfClass(
                Player.class,
                interactionPointPos,
                player -> player.isAlive() && !player.isSpectator()
        )){
            if (Config.DO_ARM_DAMAGE.get()){
                player.hurt(level.damageSources().source(AllDamageSources.ARM_GRAB),30);
            }
        }
    }
}
