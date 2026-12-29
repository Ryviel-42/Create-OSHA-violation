package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllDamageSources;
import com.livia.oshaviolations.AllTags;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.sun.jna.platform.win32.WinNT;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class OSHADamageTagsProvider extends DamageTypeTagsProvider {
    public OSHADamageTagsProvider(
            PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper){
        super(output,lookupProvider, CreateOSHAviolation.MODID,existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider){
        tag(AllTags.PRESS_DAMAGE)
                .add(AllDamageSources.PRESS_BONK)
                .add(AllDamageSources.PRESS_COMPACT);
        tag(AllTags.KINDLED_BLAZE_DAMAGE)
                .add(AllDamageSources.KINDLED_BURNER_BURN);
        tag(AllTags.SEETHING_BLAZE_DAMAGE)
                .add(AllDamageSources.SEETHING_BURNER_BURN);
        tag(AllTags.CHUTE_DAMAGE)
                .add(AllDamageSources.CHUTE_FALL);
        tag(AllTags.COG_DAMAGE)
                .add(AllDamageSources.COG_GRIND);
        tag(AllTags.SHAFT_DAMAGE)
                .add(AllDamageSources.SHAFT_LATHE);
        tag(AllTags.FAN_DAMAGE)
                .add(AllDamageSources.FAN_BLADE);
        tag(AllTags.HOT_PIPE_DAMAGE)
                .add(AllDamageSources.HOT_PIPE);
        tag(AllTags.HARVESTER_DAMAGE)
                .add(AllDamageSources.HARVESTER);
        tag(AllTags.WATERWHEEL_DAMAGE)
                .add(AllDamageSources.WATERWHEEL_DRAG);
        tag(AllTags.ARM_DAMAGE)
                .add(AllDamageSources.ARM_GRAB);
        tag(AllTags.MILLSTONE_DAMAGE)
                .add(AllDamageSources.MILLED);
        tag(AllTags.MIXER_DAMAGE)
                .add(AllDamageSources.MIXER_BLEND);
        tag(AllTags.PIPE_DAMAGE)
                .add(AllDamageSources.DELTA_P);
        tag(AllTags.TANK_DAMAGE)
                .add(AllDamageSources.HOT_ENGINE);
    }
}
