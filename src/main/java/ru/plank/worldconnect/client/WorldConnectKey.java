package ru.plank.worldconnect.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

public final class WorldConnectKey {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("worldconnect", "main"));

    private static final Lazy<KeyMapping> OPEN_MENU = Lazy.of(() -> new KeyMapping(
            "key.worldconnect.open_menu",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            CATEGORY
    ));

    private WorldConnectKey() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(WorldConnectKey::registerKeyMappings);
        NeoForge.EVENT_BUS.addListener(WorldConnectKey::onClientTick);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(OPEN_MENU.get());
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        while (OPEN_MENU.get().consumeClick()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.screen == null && minecraft.player != null) {
                minecraft.setScreen(new WorldConnectScreen());
            }
        }
    }
}
