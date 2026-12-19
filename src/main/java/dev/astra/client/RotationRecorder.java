package dev.astra.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Records the local camera's own rotation samples for offline analysis.
 * It does not select targets, move the camera, or generate attack input.
 */
public final class RotationRecorder {
    private final List<String> samples = new ArrayList<>();
    private boolean recording;
    private long lastSampleNanos;

    public boolean isRecording() { return recording; }

    public void toggle(MinecraftClient client) {
        if (recording) {
            save(client);
            recording = false;
        } else {
            samples.clear();
            recording = true;
            lastSampleNanos = 0L;
        }
    }

    public void tick(MinecraftClient client) {
        if (!recording || client.player == null) return;
        long now = System.nanoTime();
        if (now - lastSampleNanos < 50_000_000L) return;
        lastSampleNanos = now;
        ClientPlayerEntity player = client.player;
        samples.add(String.format(Locale.ROOT, "{\"t\":%d,\"yaw\":%.4f,\"pitch\":%.4f}",
                now, player.getYaw(), player.getPitch()));
    }

    private void save(MinecraftClient client) {
        if (samples.isEmpty()) return;
        Path dir = client.runDirectory.toPath().resolve("astra/rotation-recordings");
        try {
            Files.createDirectories(dir);
            Path out = dir.resolve("rotation-" + Instant.now().toEpochMilli() + ".json");
            String json = "[\n" + String.join(",\n", samples) + "\n]";
            Files.writeString(out, json, StandardCharsets.UTF_8);
            client.inGameHud.getChatHud().addMessage(
                    net.minecraft.text.Text.literal("§a[ASTRA] Saved " + samples.size() + " rotation samples."));
        } catch (IOException ex) {
            client.inGameHud.getChatHud().addMessage(
                    net.minecraft.text.Text.literal("§c[ASTRA] Could not save rotation recording: " + ex.getMessage()));
        }
    }
}
