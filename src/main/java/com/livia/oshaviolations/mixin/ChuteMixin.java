package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.logistics.chute.AbstractChuteBlock;
import com.simibubi.create.content.logistics.chute.ChuteBlock;
import com.simibubi.create.content.logistics.chute.ChuteBlockEntity;
import com.simibubi.create.content.logistics.chute.SmartChuteBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChuteBlockEntity.class)
public class ChuteMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolation$fallChute(CallbackInfo ci) {
        if (!Config.DO_CHUTE_DAMAGE.get()) return;
        ChuteBlockEntity chuteBlock = (ChuteBlockEntity)(Object)this;
        if (chuteBlock.hasAttachments()) return;
        Level level = chuteBlock.getLevel();
        BlockPos pos = chuteBlock.getBlockPos();
        AABB aboveChute = new AABB(pos.above()).deflate(0.25f);
        for (Entity entity : level.getEntitiesOfClass(
                Entity.class,
                aboveChute,
                player -> player.isAlive() && !player.isSpectator()
        )) {
            if (!(entity instanceof LivingEntity))return;
            BlockState blockBelow = level.getBlockState(BlockPos.containing(new Vec3(entity.getX(),entity.getY()-0.5,entity.getZ())));
            BlockState blockInside = level.getBlockState(BlockPos.containing(new Vec3(entity.getX(),entity.getY(),entity.getZ())));
            //CreateOSHAviolation.LOGGER.info("{}",blockInside);
            if (entity.fallDistance > 0.25) {
                entity.hurt(level.damageSources().source(AllDamageSources.CHUTE_FALL), 6);
                entity.setPos(pos.getCenter().x, pos.getY(), pos.getCenter().z);
            }
            if (blockInside.getBlock() instanceof ChuteBlock){
                if (blockBelow.getBlock() instanceof ChuteBlock || blockBelow.getBlock() instanceof AirBlock || blockBelow.getBlock() instanceof SmartChuteBlock){
                    entity.setPos(pos.getCenter().x, entity.getY()-0.1, pos.getCenter().z);
                    entity.hurt(level.damageSources().source(AllDamageSources.CHUTE_FALL), 2);
                }

            }
        }
    }
}
