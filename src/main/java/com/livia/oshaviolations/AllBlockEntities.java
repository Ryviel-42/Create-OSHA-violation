package com.livia.oshaviolations;

import com.livia.oshaviolations.content.fluids.sprinkler.SprinklerBlockEntity;
import com.livia.oshaviolations.content.kinetics.alarmbell.AlarmBellBlock;
import com.livia.oshaviolations.content.kinetics.alarmbell.AlarmBellBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AllBlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> REGISTER =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE,CreateOSHAviolation.MODID);

    public static final Supplier<BlockEntityType<AlarmBellBlockEntity>> ALARM_BELL = REGISTER.register(
            "alarm_bell",
            ()-> BlockEntityType.Builder.of(
                    AlarmBellBlockEntity::new,
                    AllBlocks.ALARM_BELL.get()
            ).build(null)
    );

    public static Supplier<BlockEntityType<SprinklerBlockEntity>> SPRINKLER = REGISTER.register(
            "sprinkler",
            () -> BlockEntityType.Builder.of(
                    SprinklerBlockEntity::new,
                    AllBlocks.SPRINKLER.get()
            ).build(null)
    );

    public static void register(IEventBus modEventBus){
        REGISTER.register(modEventBus);
    }
}
