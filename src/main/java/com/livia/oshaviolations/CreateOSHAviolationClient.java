package com.livia.oshaviolations;

import com.livia.oshaviolations.content.fluids.sprinkler.SprinklerDropRenderer;
import com.livia.oshaviolations.foundation.ponder.OSHAPonderPlugin;
import net.createmod.ponder.foundation.PonderIndex;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(
        modid = CreateOSHAviolation.MODID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class CreateOSHAviolationClient {
    @SubscribeEvent
    public static void clientInit(final FMLClientSetupEvent event){
        PonderIndex.addPlugin(new OSHAPonderPlugin());
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(
                AllEntityTypes.SPRINKLER_DROP.get(),
                SprinklerDropRenderer::new
        );
    }
}
