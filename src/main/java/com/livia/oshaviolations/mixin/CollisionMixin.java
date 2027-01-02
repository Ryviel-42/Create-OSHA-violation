package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.*;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockBehaviour.class)
public class CollisionMixin {
    @Unique
    public int create_OSHA_violation$damageCooldown = 0;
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
        ResourceKey<Enchantment> key = AllEnchantments.TOECAPS;
        var enchantmentRegistry = livingEntity.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> toecaps = enchantmentRegistry.getOrThrow(key);
        if (livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() == AllItems.BRASS_TIPPED_BOOTS.get() || livingEntity.getItemBySlot(EquipmentSlot.FEET).getEnchantmentLevel(toecaps)>0){
            //CreateOSHAviolation.LOGGER.info("{}",damageCooldown);
            ItemStack brassBoots = livingEntity.getItemBySlot(EquipmentSlot.FEET);
            if (create_OSHA_violation$damageCooldown <= 0) {
                brassBoots.hurtAndBreak(1, livingEntity, EquipmentSlot.FEET);
                create_OSHA_violation$damageCooldown = 20;
            } else {
                create_OSHA_violation$damageCooldown = (int) (create_OSHA_violation$damageCooldown - (Math.abs(kinetic.getSpeed()) / 70));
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
