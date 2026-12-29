package com.livia.oshaviolations.infrastructure.ponder;


import com.livia.oshaviolations.AllBlocks;
import com.livia.oshaviolations.AllItems;
import com.simibubi.create.Create;
import com.simibubi.create.compat.Mods;
import com.tterrag.registrate.util.entry.RegistryEntry;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class AllOSHAPonderTags {
    public static final ResourceLocation
    OSHA_COMPONENTS = loc("osha_components");

    private static ResourceLocation loc(String id){
        return Create.asResource(id);
    }

    public static void register(PonderTagRegistrationHelper<ResourceLocation> helper){
        PonderTagRegistrationHelper<RegistryEntry<?,?>> HELPER = helper.withKeyFunction(RegistryEntry::getId);
        PonderTagRegistrationHelper<ItemLike> itemHelper = helper.withKeyFunction(
                RegisteredObjectsHelper::getKeyOrThrow);
        helper.registerTag(OSHA_COMPONENTS)
                .addToIndex()
                .item(AllBlocks.ALARM_BELL, true,false)
                .title("OSHA components")
                .description("All the OSHA components")
                .register();

        HELPER.addToTag(OSHA_COMPONENTS)
                .add(AllBlocks.ALARM_BELL);
    }
}
