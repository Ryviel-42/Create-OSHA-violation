package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.simibubi.create.content.kinetics.millstone.MillstoneBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MillstoneBlockEntity.class)
public class MillstoneMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolation$millstonePlayer(CallbackInfo ci){
        MillstoneBlockEntity millstoneBlockEntity = (MillstoneBlockEntity) (Object) this;
        if (millstoneBlockEntity.getSpeed() == 0){
            return;
        }
        BlockPos pos = millstoneBlockEntity.getBlockPos();
        AABB aboveBurner = new AABB(pos.above());
        Level level = millstoneBlockEntity.getLevel();
        List<Player> players = level.getEntitiesOfClass(
                Player.class,
                aboveBurner,
                player -> player.isAlive()
                        && !player.isSpectator()
                        && player.onGround()
        );
        if (!players.isEmpty()){
            for (Player player : level.getEntitiesOfClass(
                    Player.class,
                    aboveBurner,
                    player -> player.isAlive() && !player.isSpectator()
            )) {
                if (Config.DO_MILLSTONE_DAMAGE.get()) {
                    player.hurt(level.damageSources().source(AllDamageSources.MILLED), 2);
                }
            }
        }
    }
}
