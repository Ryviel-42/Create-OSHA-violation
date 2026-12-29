package com.livia.oshaviolations.infrastructure.ponder;

import com.livia.oshaviolations.AllBlocks;
import com.livia.oshaviolations.infrastructure.ponder.scenes.AlarmBellScenes;
import com.livia.oshaviolations.infrastructure.ponder.scenes.SprinklerScenes;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.resources.ResourceLocation;

public class AllOSHAPonderScenes {
    public static void register(PonderSceneRegistrationHelper<ResourceLocation> helper){
        PonderSceneRegistrationHelper<ItemProviderEntry<?,?>> HELPER = helper.withKeyFunction(RegistryEntry::getId);

        HELPER.forComponents(AllBlocks.ALARM_BELL)
                .addStoryBoard("alarm_bell/intro", AlarmBellScenes::alarmBellIntro,AllOSHAPonderTags.OSHA_COMPONENTS);
        HELPER.forComponents(AllBlocks.SPRINKLER)
                .addStoryBoard("sprinkler/sprinkler_scene", SprinklerScenes::sprinklerUse,AllOSHAPonderTags.OSHA_COMPONENTS);
    }

}
