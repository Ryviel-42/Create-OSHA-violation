package com.livia.oshaviolations;

import com.livia.oshaviolations.content.fluids.sprinkler.SprinklerDropEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AllEntityTypes {
    public static final DeferredRegister<EntityType<?>> EMTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CreateOSHAviolation.MODID);

    public static final Supplier<EntityType<SprinklerDropEntity>> SPRINKLER_DROP =
            EMTITY_TYPES.register("sprinkler_drop", () ->
                    EntityType.Builder.<SprinklerDropEntity>of(
                            SprinklerDropEntity::new,
                            MobCategory.MISC
                    )
                            .sized(0.1f,0.1f)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build("sprinkler_drop"));

    public static void register(IEventBus modEventBus){
        EMTITY_TYPES.register(modEventBus);
    }
}

