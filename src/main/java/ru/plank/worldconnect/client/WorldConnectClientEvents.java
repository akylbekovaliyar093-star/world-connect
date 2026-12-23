package ru.plank.worldconnect.client;

import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import ru.plank.worldconnect.WorldConnect;

@EventBusSubscriber(modid = WorldConnect.MOD_ID)
public final class WorldConnectClientEvents {
    private WorldConnectClientEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        while (WorldConnectKey.OPEN_MENU.consumeClick()) {
            if (minecraft.screen == null) {
                minecraft.setScreen(new WorldConnectScreen());
            }
        }
    }
}
