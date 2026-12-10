package com.livia.oshaviolations.mixin;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.Config;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(BlazeBurnerBlockEntity.class)
public class BlazeBurnerMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void oshaviolations$burnPlayer(CallbackInfo ci){
        BlazeBurnerBlockEntity burnerBlockEntity = (BlazeBurnerBlockEntity) (Object) this;
        //FIND THE PLAYER
        BlockPos pos = burnerBlockEntity.getBlockPos();
        AABB aboveBurner = new AABB(pos.above());
        Level level = burnerBlockEntity.getLevel();
        List<Player> players = level.getEntitiesOfClass(
                Player.class,
                aboveBurner,
                player -> player.isAlive()
                        && !player.isSpectator()
                        && player.onGround()
        );
        if (!players.isEmpty() && Config.DO_BURNER_DAMAGE.get()){
            for (Player player : level.getEntitiesOfClass(
                    Player.class,
                    aboveBurner,
                    player -> player.isAlive() && !player.isSpectator()
            )) {
                //check for frost walker
                var frostWalker = level.registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.FROST_WALKER);
                boolean hasFrostWalker = EnchantmentHelper.getItemEnchantmentLevel(
                        frostWalker,
                        player.getItemBySlot(EquipmentSlot.FEET)
                ) > 0;
                //CreateOSHAviolation.LOGGER.info("{}",burnerBlockEntity.getHeatLevelFromBlock());
                //if (burnerBlockEntity.getHeatLevelFromBlock())
                if (burnerBlockEntity.getHeatLevelFromBlock() == BlazeBurnerBlock.HeatLevel.KINDLED
                        || burnerBlockEntity.getHeatLevelFromBlock() == BlazeBurnerBlock.HeatLevel.FADING){
                    if (!hasFrostWalker){
                        player.hurt(level.damageSources().source(AllDamageSources.KINDLED_BURNER_BURN),2);
                    }
                } else if (burnerBlockEntity.getHeatLevelFromBlock() == BlazeBurnerBlock.HeatLevel.SEETHING){
                    player.hurt(level.damageSources().source(AllDamageSources.SEETHING_BURNER_BURN),4);
                } //Why does it fling player, figure out later
            }
        }
    }
}
