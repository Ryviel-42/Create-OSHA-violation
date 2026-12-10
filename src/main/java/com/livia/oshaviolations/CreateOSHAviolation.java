package com.livia.oshaviolations;

import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(CreateOSHAviolation.MODID)
public class CreateOSHAviolation {

    public static final String MODID = "createoshaviolation";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateOSHAviolation(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
