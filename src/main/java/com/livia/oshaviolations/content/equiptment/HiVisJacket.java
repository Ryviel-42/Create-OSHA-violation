package com.livia.oshaviolations.content.equiptment;

import com.livia.oshaviolations.AllItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class HiVisJacket {
    public static void onPlayerTick(PlayerTickEvent.Post event){
        Player player = event.getEntity();
        if (player.level().isClientSide())return;
        ItemStack chestplate = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chestplate.is(AllItems.HI_VIS.get())){
            player.addEffect(new MobEffectInstance(
                    MobEffects.GLOWING,
                    2,
                    0,
                    false,
                    false,
                    false
            ));
        }

    }
}
