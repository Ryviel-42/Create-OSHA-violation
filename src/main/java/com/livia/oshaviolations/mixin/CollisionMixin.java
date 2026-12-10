package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Function;

@Mixin(BlockBehaviour.class)
public class CollisionMixin {
    @Inject(method = "entityInside",at = @At("HEAD"))
    private void oshaviolation$kineticdetection(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci){
        if (!(level instanceof ServerLevel serverLevel)) return;
        if (!(entity instanceof Player player)||!player.isAlive()||player.isSpectator())return;
        Block block = state.getBlock();
        if (!(block instanceof ShaftBlock || block instanceof CogWheelBlock)) return;
        if (!(serverLevel.getBlockEntity(pos) instanceof KineticBlockEntity kinetic)) return;
        if (Math.abs(kinetic.getSpeed())< Config.KINETIC_DAMAGE_SPEED.getAsInt()) return;
        if ((block instanceof ShaftBlock) && Config.DO_SHAFT_DAMAGE.get()){
            player.hurt(level.damageSources().source(AllDamageSources.SHAFT_LATHE),1);
        } else if (Config.DO_COG_DAMAGE.get()){
            player.hurt(level.damageSources().source(AllDamageSources.COG_GRIND),2);
        }
    }
}
