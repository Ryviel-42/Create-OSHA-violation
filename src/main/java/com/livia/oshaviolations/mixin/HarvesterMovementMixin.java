package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.content.contraptions.actors.harvester.HarvesterDamageBehaviour;
import com.simibubi.create.content.contraptions.actors.harvester.HarvesterMovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HarvesterMovementBehaviour.class)
public class HarvesterMovementMixin {
    private static final HarvesterDamageBehaviour DAMAGE_BEHAVIOUR =
            new HarvesterDamageBehaviour();
    @Inject(method = "visitNewPosition", at = @At("HEAD"))
    protected void damageEntities(MovementContext context, BlockPos pos, CallbackInfo ci) {
        if (!Config.DO_HARVESTER_DAMAGE.get())return;
        Level world = context.world;
        DAMAGE_BEHAVIOUR.damageEntities(context,pos,world);
    }
}
