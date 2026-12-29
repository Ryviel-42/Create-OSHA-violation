package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.fluids.FluidTransportBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidTransportBehaviour.class)
public class FluidPropagatorMixin {
    public int damageCooldown = 0;
    @Inject(method = "tick",at = @At("TAIL"))
    private void oshavion$pipedamage(CallbackInfo ci){
        if (!Config.DO_HOT_PIPE_DAMAGE.get())return;
        FluidTransportBehaviour transportBehaviour = (FluidTransportBehaviour)(Object)this;
        Level world = transportBehaviour.getWorld();
        if (!(world instanceof ServerLevel level))return;
        BlockPos pipePos = transportBehaviour.getPos();
        BlockEntity blockEntity = level.getBlockEntity(pipePos);
        if (!(blockEntity instanceof SmartBlockEntity smartBlock))return;
        FluidTransportBehaviour transport = BlockEntityBehaviour.get(world,pipePos,FluidTransportBehaviour.TYPE);
        if (transport == null)return;
        boolean hasHotFluid = false;
        for (Direction direction: Direction.values()){
            FluidStack fluid = transport.getProvidedOutwardFluid(direction);
            if (!fluid.isEmpty() && fluid.is(Fluids.LAVA)){
                hasHotFluid = true;
                //CreateOSHAviolation.LOGGER.info("LAVA");
                break;
            }
        }
        if (!hasHotFluid)return;
        AABB pipeArea = new AABB(
                pipePos.getX(),pipePos.getY(),pipePos.getZ(),
                pipePos.getX()+1,pipePos.getY()+1,pipePos.getZ()+1);
        for (LivingEntity livingEntity: level.getEntitiesOfClass(Player.class,pipeArea)){
            if (livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() == AllItems.BRASS_TIPPED_BOOTS.get()){
                ItemStack brassBoots = livingEntity.getItemBySlot(EquipmentSlot.FEET);
                if (damageCooldown <= 0) {
                    brassBoots.hurtAndBreak(1, livingEntity, EquipmentSlot.FEET);
                    damageCooldown = 10;
                } else {
                    damageCooldown = (int) (damageCooldown - 1);
                }
                return;
            } else {
                livingEntity.hurt(level.damageSources().source(AllDamageSources.HOT_PIPE), 3);
                livingEntity.setRemainingFireTicks(40);
            }
        }
    }
}
