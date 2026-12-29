package com.livia.oshaviolations;

import com.livia.oshaviolations.content.decoration.ExitSign;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AllItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateOSHAviolation.MODID);

    public static final Supplier<BlockItem> EXIT_SIGN = ITEMS.registerSimpleBlockItem(
            "exit_sign",
            AllBlocks.EXIT_SIGN, new Item.Properties()
    );

    /*public static final Supplier<BlockItem> ALARM_BELL = ITEMS.registerSimpleBlockItem(
            "alarm_bell",
            AllBlocks.ALARM_BELL,new Item.Properties()
    );*/

    public static final Supplier<ArmorItem> BRASS_TIPPED_BOOTS = ITEMS.register(
            "brass_tipped_boots",
            () -> new ArmorItem(
                    AllArmorMaterials.BRASS_TIPPED_ARMOR_MATERIAL,
                    ArmorItem.Type.BOOTS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.BOOTS.getDurability(13))
            )
    );

    public static final Supplier<ArmorItem> HARD_HAT = ITEMS.register(
            "hard_hat",
            () -> new ArmorItem(
                    AllArmorMaterials.HARD_HAT_MATERIAL,
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                            .durability(20)
            )
    );

    public static final Supplier<ArmorItem> HI_VIS = ITEMS.register(
            "hi_vis",
            () -> new ArmorItem(
                    AllArmorMaterials.HI_VIS_MATERIAL,
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                            .durability(130)
            )
    );


    public static void register(IEventBus modEventBus){
        ITEMS.register(modEventBus);
    }
}
