package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllBlocks;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.livia.oshaviolations.content.decoration.ExitSign;
import com.mojang.datafixers.TypeRewriteRule;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static net.minecraft.core.Direction.*;

public class OSHABlockStateProvider extends BlockStateProvider {
    public OSHABlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CreateOSHAviolation.MODID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ModelFile exitSignModelLeft = models().getExistingFile(this.modLoc("block/exit_sign_left"));
        ModelFile exitSignModelRight = models().getExistingFile(this.modLoc("block/exit_sign_right"));

        getVariantBuilder(AllBlocks.EXIT_SIGN.get()).forAllStates(state -> {
            int yRot = switch (state.getValue(ExitSign.FACING)) {
                case NORTH -> 0;
                case SOUTH -> 180;
                case EAST -> 90;
                case WEST -> 270;
                default -> 0;
            };
            ModelFile exitSignModel = state.getValue(ExitSign.RIGHT_ARROW) ? exitSignModelRight : exitSignModelLeft;
            return ConfiguredModel.builder()
                    .modelFile(exitSignModel)
                    .rotationY(yRot)
                    .build();
        });
        simpleBlockItem(AllBlocks.EXIT_SIGN.get(), exitSignModelRight);
        directionalBlock(AllBlocks.ALARM_BELL.get(),models().getExistingFile(this.modLoc("block/alarm_bell")));
        simpleBlock(AllBlocks.SPRINKLER.get());
    }
}