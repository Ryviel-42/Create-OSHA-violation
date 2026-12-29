package com.livia.oshaviolations;

import com.livia.oshaviolations.content.decoration.ExitSign;
import com.livia.oshaviolations.content.fluids.sprinkler.SprinklerBlock;
import com.livia.oshaviolations.content.kinetics.alarmbell.AlarmBellBlock;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CreateOSHAviolation.MODID);
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(CreateOSHAviolation.MODID).defaultCreativeTab((ResourceKey<CreativeModeTab>) null);

    public static final DeferredBlock<ExitSign> EXIT_SIGN = BLOCKS.registerBlock(
            "exit_sign",
            ExitSign::new,
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .lightLevel(state -> 4)
    );

    public static final BlockEntry<AlarmBellBlock> ALARM_BELL = REGISTRATE.block(
            "alarm_bell",
            AlarmBellBlock::new)
            .properties(properties -> properties
                    .noOcclusion()
                    .destroyTime(1)
                    .sound(SoundType.WOOD))
            .setData(ProviderType.BLOCKSTATE, NonNullBiConsumer.noop())
            .simpleItem()
            .setData(ProviderType.ITEM_MODEL, NonNullBiConsumer.noop())
            .setData(ProviderType.LANG, NonNullBiConsumer.noop())
            .register();

    public static final BlockEntry<SprinklerBlock> SPRINKLER = REGISTRATE.block(
            "sprinkler",
            SprinklerBlock::new)
            .properties(properties -> properties
                    .noOcclusion()
                    .destroyTime(2)
                    .sound(SoundType.COPPER))
            .setData(ProviderType.BLOCKSTATE, NonNullBiConsumer.noop())
            .simpleItem()
            .setData(ProviderType.ITEM_MODEL, NonNullBiConsumer.noop())
            .setData(ProviderType.ITEM_MODEL, NonNullBiConsumer.noop())
            .setData(ProviderType.LANG, NonNullBiConsumer.noop())
            .register();

    public static final void register(IEventBus modEventBus){
        BLOCKS.register(modEventBus);
        REGISTRATE.registerEventListeners(modEventBus);
    }
}
