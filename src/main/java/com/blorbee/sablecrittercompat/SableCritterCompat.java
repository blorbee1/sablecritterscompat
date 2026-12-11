package com.blorbee.sablecrittercompat;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(SableCritterCompat.MOD_ID)
public class SableCritterCompat {
    public static final String MOD_ID = "sablecrittercompat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SableCritterCompat(IEventBus modEventBus, ModContainer modContainer) {


        LOGGER.info("Sable Critters Compat started");
    }

    public static Component lang(String path, Object... args) {
        return Component.translatable(MOD_ID + "." + path, args);
    }

    public static ResourceLocation path(final String path) {
        return ResourceLocation.tryBuild(MOD_ID, path);
    }
}
