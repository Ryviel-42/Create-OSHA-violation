package com.livia.oshaviolations;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB,CreateOSHAviolation.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> CREATE_OSHA_TAB =
            TABS.register("create_osha_tab", ()-> CreativeModeTab.builder()
                    .title(Component.translatable("itemgroup.createoshaviolation.tab"))
                    .icon(() -> new ItemStack(AllItems.HARD_HAT.get()))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(AllItems.BRASS_TIPPED_BOOTS.get());
                        output.accept(AllItems.EXIT_SIGN.get());
                        output.accept(AllItems.HARD_HAT.get());
                        output.accept(AllItems.HI_VIS.get());
                        output.accept(AllBlocks.ALARM_BELL.get());
                        output.accept(AllBlocks.SPRINKLER.get());
                    })
                    .build());
    public static void register(IEventBus modEventBus){
        TABS.register(modEventBus);
    }
}
