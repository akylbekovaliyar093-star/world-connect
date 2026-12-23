package ru.plank.worldconnect.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class WorldConnectScreen extends Screen {
    private String status = "Your friends list will appear here.";

    public WorldConnectScreen() {
        super(Component.translatable("screen.worldconnect.title"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 100;
        int centerY = this.height / 2;

        this.addRenderableWidget(Button.builder(Component.translatable("screen.worldconnect.host"),
                button -> status = "Hosting is not available yet.").bounds(left, centerY - 36, 200, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("screen.worldconnect.join"),
                button -> status = "Joining is not available yet.").bounds(left, centerY - 10, 200, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("screen.worldconnect.friends"),
                button -> status = "Friends list is coming in a future Alpha update.").bounds(left, centerY + 16, 200, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("gui.back"),
                button -> this.onClose()).bounds(left, centerY + 52, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 30, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Play together, wherever you are.",
                this.width / 2, this.height / 2 - 64, 0xA0A0A0);
        graphics.drawCenteredString(this.font, status, this.width / 2,
                this.height / 2 + 84, 0xFFD36A);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
