package com.livia.oshaviolations;

import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.List;
import java.util.Optional;

public class AllEnchantments {
    public static final ResourceKey<Enchantment> TOECAPS =
            ResourceKey.create(
                    Registries.ENCHANTMENT,
                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"toecaps")
            );
    public static final ResourceKey<Enchantment> VISIBILITY =
            ResourceKey.create(
                    Registries.ENCHANTMENT,
                    ResourceLocation.fromNamespaceAndPath(CreateOSHAviolation.MODID,"visibility")
            );

    public static void bootstrap(BootstrapContext<Enchantment> context){
        context.register(
                TOECAPS,
                new Enchantment(
                        Component.translatable("enchantment.oshaviolation.toecaps"),
                        new Enchantment.EnchantmentDefinition(
                                context.lookup(Registries.ITEM).getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE),
                                Optional.empty(),
                                10,
                                1,
                                new Enchantment.Cost(3,4),
                                new Enchantment.Cost(6,4),
                                1,
                                List.of(EquipmentSlotGroup.FEET)
                        ),
                        HolderSet.empty(),
                        DataComponentMap.EMPTY
                )
        );

        context.register(
                VISIBILITY,
                new Enchantment(
                        Component.translatable("enchantment.oshaviolation.visibility"),
                        new Enchantment.EnchantmentDefinition(
                                context.lookup(Registries.ITEM).getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                                Optional.empty(),
                                14,
                                1,
                                new Enchantment.Cost(5,4),
                                new Enchantment.Cost(9,4),
                                3,
                                List.of(EquipmentSlotGroup.CHEST)
                        ),
                        HolderSet.empty(),
                        DataComponentMap.EMPTY
                )
        );
    }
}
