package dev.hakpalach.velikiyucheniy.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class QuestScreen extends Screen {
    private static final int PANEL_WIDTH = 300;
    private static final int PANEL_HEIGHT = 190;

    public QuestScreen() {
        super(Component.translatable("screen.velikiyucheniy.quests"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.translatable("gui.done"), button -> this.onClose()
        ).bounds(left + PANEL_WIDTH - 86, top + PANEL_HEIGHT - 28, 76, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xEE171B22);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 2, 0xFFD5A642);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 12, 0xFFFFD36A);
        graphics.drawString(this.font, Component.literal("ИССЛЕДОВАТЕЛЬСКИЕ ЗАДАНИЯ"), left + 16, top + 36, 0xFFE5E5E5, false);
        graphics.fill(left + 14, top + 51, left + PANEL_WIDTH - 14, top + 52, 0xFF555B66);
        graphics.drawString(this.font, Component.literal("Охотник за восемью лапами"), left + 16, top + 64, 0xFFFFFFFF, false);
        graphics.drawString(this.font, Component.literal("Сфотографируй все виды пауков из ARACHNID."), left + 16, top + 82, 0xFFBFC7D5, false);
        graphics.drawString(this.font, Component.literal("Камера: Exposure"), left + 16, top + 99, 0xFFBFC7D5, false);
        graphics.drawString(this.font, Component.literal("Учёт фотографий: интеграция готовится"), left + 16, top + 124, 0xFFFFD36A, false);
        graphics.fill(left + 16, top + 146, left + PANEL_WIDTH - 16, top + 154, 0xFF414752);
        graphics.drawString(this.font, Component.literal("Награда: Легендарный Фотограф"), left + 16, top + 164, 0xFFFFD36A, false);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
