package ru.plank.worldconnect.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;
import ru.plank.worldconnect.WorldConnect;

@EventBusSubscriber(modid = WorldConnect.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class WorldConnectKey {
    public static final KeyMapping OPEN_MENU = new KeyMapping(
            "key.worldconnect.open_menu",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            "key.categories.worldconnect"
    );

    private WorldConnectKey() {
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
    }
}
