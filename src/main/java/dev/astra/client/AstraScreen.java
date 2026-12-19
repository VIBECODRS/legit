package dev.astra.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class AstraScreen extends Screen {
    private static final int PANEL_W = 220;
    private static final int PANEL_H = 142;

    public AstraScreen() { super(Text.literal("ASTRA")); }

    @Override
    protected void init() {
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;
        addDrawableChild(ButtonWidget.builder(
                Text.literal("Rotation recorder: " + (AstraClient.MODULES.rotationRecorder().isRecording() ? "ON" : "OFF")),
                button -> {
                    AstraClient.MODULES.rotationRecorder().toggle(client);
                    button.setMessage(Text.literal("Rotation recorder: " +
                            (AstraClient.MODULES.rotationRecorder().isRecording() ? "ON" : "OFF")));
                }).dimensions(left + 12, top + 42, PANEL_W - 24, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> close())
                .dimensions(left + 12, top + 106, PANEL_W - 24, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;
        context.fill(left, top, left + PANEL_W, top + PANEL_H, 0xEE101014);
        // Draw the panel outline with four thin fills; DrawContext has no drawBorder method.
        context.fill(left, top, left + PANEL_W, top + 1, 0xFF777777);
        context.fill(left, top + PANEL_H - 1, left + PANEL_W, top + PANEL_H, 0xFF777777);
        context.fill(left, top, left + 1, top + PANEL_H, 0xFF777777);
        context.fill(left + PANEL_W - 1, top, left + PANEL_W, top + PANEL_H, 0xFF777777);
        context.drawText(textRenderer, "ASTRA  |  TEST TOOLS", left + 12, top + 13, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "O: start/stop local rotation recording", left + 12, top + 76, 0xFFBDBDBD, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
