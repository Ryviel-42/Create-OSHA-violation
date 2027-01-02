package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.AllEnchantments;
import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.Config;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmBlockEntity;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPoint;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmBlockEntity.class)
public abstract class MechanicalArmDamageMixin {

    @Shadow
    @Nullable
    protected abstract ArmInteractionPoint getTargetedInteractionPoint();

    @Inject(method = "searchForItem", at = @At(
            value = "INVOKE",
            target = "Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPoint;isValid()Z",
            shift = At.Shift.BEFORE))
    private void oshaviolation$collectplayer(CallbackInfo ci, @Local(name = "armInteractionPoint") ArmInteractionPoint armInteractionPoint, @Local(name = "i")int i){
        ArmBlockEntity mechanicalarm = (ArmBlockEntity)(Object)this;
        if (!Config.DO_ARM_DAMAGE.get())return;
        Level level = mechanicalarm.getLevel();
        AABB playerPos = new AABB(armInteractionPoint.getPos());
        assert level != null;
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                playerPos,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )){
            ResourceKey<Enchantment> key = AllEnchantments.VISIBILITY;
            var enchantmentRegistry = livingEntity.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
            Holder<Enchantment> visible = enchantmentRegistry.getOrThrow(key);
            if (livingEntity.getItemBySlot(EquipmentSlot.CHEST).getItem() == AllItems.HI_VIS.get()||livingEntity.getItemBySlot(EquipmentSlot.CHEST).getEnchantmentLevel(visible)>0)return;
            selectIndex(true,i);
        }
    }

    @Shadow
    protected abstract void selectIndex(boolean input, int index);

    @Inject(method = "collectItem", at = @At("HEAD"))
    private void oshaviolation$dodamage(CallbackInfo ci){
        ArmBlockEntity armBlockEntity = (ArmBlockEntity) (Object)this;
        if (!Config.DO_ARM_DAMAGE.get())return;
        ArmInteractionPoint armInteractionPoint = getTargetedInteractionPoint();
        assert armInteractionPoint != null;
        BlockPos position = armInteractionPoint.getPos();
        Level level = armBlockEntity.getLevel();
        AABB interactionPointPos = new AABB(position);
        assert level != null;
        for (LivingEntity livingEntity : level.getEntitiesOfClass(
                LivingEntity.class,
                interactionPointPos,
                livingEntity -> livingEntity.isAlive() && !livingEntity.isSpectator()
        )){
            livingEntity.hurt(level.damageSources().source(AllDamageSources.ARM_GRAB),AllDamageSources.RpmBasedDamage((int)armBlockEntity.getSpeed(),30));//30
        }
    }
}
