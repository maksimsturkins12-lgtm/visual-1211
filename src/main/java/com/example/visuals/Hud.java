package com.example.visuals;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.event.RenderGuiEvent;

public class Hud {
    static final int ACCENT = 0xFF55FFFF;

    static void render(RenderGuiEvent.Post e) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        GuiGraphics g = e.getGuiGraphics();
        int w = g.guiWidth(), h = g.guiHeight();

        // панель: FPS, координаты, направление
        String[] lines = {
                "FPS: " + mc.getFps(),
                "XYZ: " + mc.player.blockPosition().toShortString(),
                "Facing: " + mc.player.getDirection().getName()
        };
        g.fill(4, 4, 134, 40, 0x90000000);
        g.fill(4, 4, 6, 40, ACCENT);
        for (int i = 0; i < lines.length; i++) {
            g.drawString(mc.font, lines[i], 10, 8 + i * 11, 0xFFFFFFFF);
        }

        // красный экран, когда HP меньше 30%
        float part = mc.player.getHealth() / mc.player.getMaxHealth();
        if (part < 0.3f && mc.player.isAlive()) {
            float danger = 1 - part / 0.3f;
            float beat = (float) Math.abs(Math.sin(System.currentTimeMillis() % 100000L / (280.0 - danger * 140)));
            int alpha = (int) (Math.min(1f, 0.25f + 0.3f * danger + 0.15f * beat) * 200);
            int red = (alpha << 24) | 0xD00010;
            int clear = 0x00D00010;
            int edge = Math.max(30, Math.min(w, h) / 3);
            g.fillGradient(0, 0, w, edge, red, clear);
            g.fillGradient(0, h - edge, w, h, clear, red);
            g.fill(0, 0, edge / 3, h, red & 0x80FFFFFF);
            g.fill(w - edge / 3, 0, w, h, red & 0x80FFFFFF);
        }
    }
}
