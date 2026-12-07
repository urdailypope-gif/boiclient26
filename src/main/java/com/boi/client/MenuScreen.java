package com.boi.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Minimal 26.3 menu, proof the toolchain and naming are right. Features get ported in on top of this. */
public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("Boi Client"));
    }

    @Override
    protected void init() {
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        g.fill(0, 0, this.width, this.height, 0x99000000);
        int cx = this.width / 2, cy = this.height / 2;
        g.drawCenteredString(this.font, "BOI CLIENT", cx, cy - 24, 0xFF3B82F6);
        g.drawCenteredString(this.font, "26.3 base loaded", cx, cy - 6, 0xFFFFFFFF);
        g.drawCenteredString(this.font, "features porting in next", cx, cy + 10, 0xFF8FA0C0);
        g.drawCenteredString(this.font, "Press Esc to close", cx, cy + 28, 0xFF8FA0C0);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
