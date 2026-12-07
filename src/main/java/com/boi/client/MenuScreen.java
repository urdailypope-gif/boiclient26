package com.boi.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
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
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        int cy = this.height / 2;
        center(g, "BOI CLIENT", cy - 24, 0xFF3B82F6);
        center(g, "26.3 base loaded", cy - 6, 0xFFFFFFFF);
        center(g, "features porting in next", cy + 10, 0xFF8FA0C0);
        center(g, "Press Esc to close", cy + 28, 0xFF8FA0C0);
    }

    private void center(GuiGraphicsExtractor g, String s, int y, int color) {
        g.text(this.font, s, (this.width - this.font.width(s)) / 2, y, color, true);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
