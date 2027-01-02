package com.livia.oshaviolations;

import com.livia.oshaviolations.content.equiptment.HiVisJacket;
import com.livia.oshaviolations.infrastructure.data.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mod(CreateOSHAviolation.MODID)
public class CreateOSHAviolation {

    public static final String MODID = "createoshaviolation";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateOSHAviolation(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(CreateOSHAviolation::gatherData);
        NeoForge.EVENT_BUS.addListener(HiVisJacket::onPlayerTick);
        AllArmorMaterials.register(modEventBus);
        AllBlockEntities.register(modEventBus);
        AllEntityTypes.register(modEventBus);
        AllBlocks.register(modEventBus);
        AllItems.register(modEventBus);
        AllCreativeTabs.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();

        generator.addProvider(
                event.includeClient(),
                new OSHABlockStateProvider(output, existingFileHelper)
        );

        generator.addProvider(
                event.includeServer(),
                new OSHARecipeProvider(output,event.getLookupProvider())
        );

        generator.addProvider(
                event.includeClient(),
                new OSHAItemProvider(output,existingFileHelper)
        );

        generator.addProvider(
                event.includeServer(),
                new OSHAAdvancementProvider(output,registries,existingFileHelper)
        );

        generator.addProvider(
                event.includeServer(),
                new OSHADamageTagsProvider(output,registries,existingFileHelper)
        );

        generator.addProvider(
                event.includeServer(),
                new DatapackBuiltinEntriesProvider(output, event.getLookupProvider(), OSHAEnchantmentProvider.createBuilder(), Set.of(CreateOSHAviolation.MODID))
        );


    }


}
