package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.press.PressingBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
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

    @Shadow
    public PressingBehaviour.PressingBehaviourSpecifics specifics;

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
        AABB areaUnderPress = new AABB(pos).move(new Vec3(0,-0.4,0)).deflate(0.1);

        List<LivingEntity> livingEntities = level.getEntitiesOfClass(
                LivingEntity.class,
                areaUnderPress,
                player -> player.isAlive() && !player.isSpectator()
        );

        if (!livingEntities.isEmpty() && Config.DO_PRESS_DAMAGE.get()){
            start(PressingBehaviour.Mode.WORLD);
            ci.cancel();
        }
    }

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

        AABB impactArea = new AABB(behaviour.getPos().below()).deflate(0.75);
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                impactArea,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )) {
            if (livingEntity.getItemBySlot(EquipmentSlot.HEAD).getItem() == AllItems.HARD_HAT.get()){
                ItemStack hardHat = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
                hardHat.hurtAndBreak(20,livingEntity,EquipmentSlot.HEAD);//break the hard hat
            } else if (!onBasin()) {
                livingEntity.hurt(level.damageSources().source(AllDamageSources.PRESS_BONK), AllDamageSources.RpmBasedDamage((int) specifics.getKineticSpeed(),30));
            } else {
                livingEntity.hurt(level.damageSources().source(AllDamageSources.PRESS_COMPACT), AllDamageSources.RpmBasedDamage((int) specifics.getKineticSpeed(),30));
            }
            
        }
    }
}

