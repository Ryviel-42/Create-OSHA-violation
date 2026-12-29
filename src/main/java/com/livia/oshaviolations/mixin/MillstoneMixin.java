package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.mojang.datafixers.TypeRewriteRule;
import com.simibubi.create.content.kinetics.millstone.MillstoneBlockEntity;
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

import java.util.List;

@Mixin(MillstoneBlockEntity.class)
public abstract class MillstoneMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolation$millstonePlayer(CallbackInfo ci){
        MillstoneBlockEntity millstoneBlockEntity = (MillstoneBlockEntity) (Object) this;
        if (millstoneBlockEntity.getSpeed() == 0 || !Config.DO_MILLSTONE_DAMAGE.get()) return;
        BlockPos pos = millstoneBlockEntity.getBlockPos();
        AABB aboveBurner = new AABB(pos.above());
        Level level = millstoneBlockEntity.getLevel();
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                aboveBurner,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )) {
            livingEntity.hurt(level.damageSources().source(AllDamageSources.MILLED), AllDamageSources.RpmBasedDamage((int)millstoneBlockEntity.getSpeed(),2));//2
        }
    }
}
