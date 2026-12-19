package dev.astra.client;

import net.minecraft.client.MinecraftClient;

public final class ModuleManager {
    private final RotationRecorder rotationRecorder = new RotationRecorder();
    private boolean hudEnabled = true;

    public RotationRecorder rotationRecorder() { return rotationRecorder; }
    public boolean hudEnabled() { return hudEnabled; }
    public void toggleHud() { hudEnabled = !hudEnabled; }
    public void tick(MinecraftClient client) { rotationRecorder.tick(client); }
}
