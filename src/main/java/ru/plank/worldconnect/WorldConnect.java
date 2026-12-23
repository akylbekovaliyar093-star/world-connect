package ru.plank.worldconnect;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(WorldConnect.MOD_ID)
public final class WorldConnect {
    public static final String MOD_ID = "worldconnect";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public WorldConnect(ModContainer modContainer) {
        LOGGER.info("World Connect Alpha 0.1.1 initialized.");
        LOGGER.info("The friends menu is available with the O key.");
        LOGGER.info("Internet relay and resource synchronization are planned for later alpha builds.");
    }
}
