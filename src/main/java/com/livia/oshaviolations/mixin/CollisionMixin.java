package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.fluids.FluidTransportBehaviour;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import com.simibubi.create.content.logistics.chute.ChuteBlock;
import com.simibubi.create.content.logistics.chute.SmartChuteBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Function;

@Mixin(BlockBehaviour.class)
public class CollisionMixin {
    public int damageCooldown = 0;
    @Inject(method = "entityInside",at = @At("HEAD"))
    private void oshaviolation$kineticdetection(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci){
        if (!(level instanceof ServerLevel serverLevel)) return;
        if (!(entity instanceof LivingEntity livingEntity)||!livingEntity.isAlive()||livingEntity.isSpectator())return;
        Block block = state.getBlock();
        if (!(block instanceof ShaftBlock
                || block instanceof CogWheelBlock
                )) return;
        if (!(serverLevel.getBlockEntity(pos) instanceof KineticBlockEntity kinetic)) return;
        if (Math.abs(kinetic.getSpeed()) < Config.KINETIC_DAMAGE_SPEED.getAsInt()) return;
        if (livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() == AllItems.BRASS_TIPPED_BOOTS.get()){
            //CreateOSHAviolation.LOGGER.info("{}",damageCooldown);
            ItemStack brassBoots = livingEntity.getItemBySlot(EquipmentSlot.FEET);
            if (damageCooldown <= 0) {
                brassBoots.hurtAndBreak(1, livingEntity, EquipmentSlot.FEET);
                damageCooldown = 20;
            } else {
                damageCooldown = (int) (damageCooldown - (Math.abs(kinetic.getSpeed()) / 70));
            }
            return;
        }
        if ((block instanceof ShaftBlock) && Config.DO_SHAFT_DAMAGE.get()){
            livingEntity.hurt(level.damageSources().source(AllDamageSources.SHAFT_LATHE),AllDamageSources.RpmBasedDamage((int) kinetic.getSpeed(),2));
        } else if (Config.DO_COG_DAMAGE.get()){
            livingEntity.hurt(level.damageSources().source(AllDamageSources.COG_GRIND),AllDamageSources.RpmBasedDamage((int) kinetic.getSpeed(),3));
        }
    }
}
