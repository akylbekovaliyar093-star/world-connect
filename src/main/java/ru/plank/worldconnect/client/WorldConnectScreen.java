package ru.plank.worldconnect.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class WorldConnectScreen extends Screen {
    private String status = "Your friends list will appear here.";

    public WorldConnectScreen() {
        super(Component.literal("World Connect"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int buttonWidth = 200;
        int left = centerX - buttonWidth / 2;

        this.addRenderableWidget(Button.builder(
                Component.literal("Host World"),
                button -> status = "Hosting is not available yet. Internet relay is planned for a later build."
        ).bounds(left, this.height / 2 - 36, buttonWidth, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Join World"),
                button -> status = "Joining is not available yet. Invitations are planned for a later build."
        ).bounds(left, this.height / 2 - 10, buttonWidth, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Friends"),
                button -> status = "Friends list is coming in a future Alpha update."
        ).bounds(left, this.height / 2 + 16, buttonWidth, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Back"),
                button -> this.onClose()
        ).bounds(left, this.height / 2 + 52, buttonWidth, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 30, 0xFFFFFF);
        guiGraphics.drawCenteredString(
                this.font,
                Component.literal("Play together, wherever you are."),
                this.width / 2,
                this.height / 2 - 64,
                0xA0A0A0
        );
        guiGraphics.drawCenteredString(
                this.font,
                Component.literal(status),
                this.width / 2,
                this.height / 2 + 84,
                0xFFD36A
        );
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
