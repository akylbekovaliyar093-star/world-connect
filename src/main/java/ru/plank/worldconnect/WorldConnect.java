package ru.plank.worldconnect;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.plank.worldconnect.client.WorldConnectKey;

@Mod(WorldConnect.MOD_ID)
public final class WorldConnect {
    public static final String MOD_ID = "worldconnect";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public WorldConnect(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("World Connect Alpha 0.1.2 initialized.");
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            WorldConnectKey.register(modEventBus);
        }
    }
}
