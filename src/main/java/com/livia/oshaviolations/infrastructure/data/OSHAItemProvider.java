package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllBlocks;
import com.livia.oshaviolations.AllItems;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.mojang.datafixers.TypeRewriteRule;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class OSHAItemProvider extends ItemModelProvider {
    public OSHAItemProvider(PackOutput output, ExistingFileHelper existingFileHelper){
        super(output, CreateOSHAviolation.MODID,existingFileHelper);
    }
    @Override
    protected void registerModels(){
        basicItem(AllItems.HARD_HAT.get());
        basicItem(AllItems.BRASS_TIPPED_BOOTS.get());
        basicItem(AllItems.HI_VIS.get());
        simpleBlockItem(AllBlocks.ALARM_BELL.get());
        simpleBlockItem(AllBlocks.SPRINKLER.get());
    }
}
