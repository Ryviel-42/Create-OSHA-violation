package com.livia.oshaviolations;

import com.simibubi.create.AllItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class AllArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL,CreateOSHAviolation.MODID);

    public static final Holder<ArmorMaterial> BRASS_TIPPED_ARMOR_MATERIAL =
            ARMOR_MATERIALS.register("brass_tipped",()-> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map ->{
                        map.put(ArmorItem.Type.BOOTS,4);
                    }),
                    20,
                    SoundEvents.ARMOR_EQUIP_GENERIC,
                    ()-> Ingredient.of(AllItems.BRASS_INGOT),
                    List.of(
                            new ArmorMaterial.Layer(
                                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"brass_tipped")
                            )
                    ),
                    0,
                    2
            ));

    public static final Holder<ArmorMaterial> HARD_HAT_MATERIAL =
            ARMOR_MATERIALS.register("hard_hat", ()-> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map ->{
                        map.put(ArmorItem.Type.HELMET,20);
                    }),
                    3,
                    SoundEvents.ARMOR_EQUIP_GENERIC,
                    () -> Ingredient.of(ItemStack.EMPTY),
                    List.of(
                            new ArmorMaterial.Layer(
                                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"hard_hat")
                            ),
                            new ArmorMaterial.Layer(
                                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"hard_hat"),"_overlay",false
                            )
                    ),
                    0,
                    4
            ));

    public static final Holder<ArmorMaterial> HI_VIS_MATERIAL =
            ARMOR_MATERIALS.register("hi_vis", ()-> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map ->{
                        map.put(ArmorItem.Type.CHESTPLATE,0);
                    }),
                    0,
                    SoundEvents.ARMOR_EQUIP_GENERIC,
                    () -> Ingredient.of(Items.YELLOW_WOOL),
                    List.of(
                            new ArmorMaterial.Layer(
                                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"hi_vis")
                            )
                    ),
                    0,
                    0
            ));
    public static void register(IEventBus modEventBus){
        ARMOR_MATERIALS.register(modEventBus);
    }
}
