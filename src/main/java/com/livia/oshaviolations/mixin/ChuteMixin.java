package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.logistics.chute.AbstractChuteBlock;
import com.simibubi.create.content.logistics.chute.ChuteBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChuteBlockEntity.class)
public class ChuteMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolation$fallChute(CallbackInfo ci) {
        ChuteBlockEntity chuteBlock = (ChuteBlockEntity)(Object)this;
        Level level = chuteBlock.getLevel();
        BlockPos pos = chuteBlock.getBlockPos();
        AABB aboveChute = new AABB(pos.above());
        for (Player player : level.getEntitiesOfClass(
                Player.class,
                aboveChute,
                player -> player.isAlive() && !player.isSpectator()
        )) {
            if (Config.DO_CHUTE_DAMAGE.get()) {
                player.hurt(level.damageSources().source(AllDamageSources.CHUTE_FALL), 6);
            }
        }
    }
}
