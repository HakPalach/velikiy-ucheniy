package dev.hakpalach.velikiyucheniy.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class QuestScreen extends Screen {
    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 250;
    private static final String[][] SPIDERS = {
            {"black_widow", "Чёрная вдова"},
            {"cellar_spider", "Пещерный паук"},
            {"giant_spider", "Кукулькания"},
            {"wolf_spider", "Паук-волк"},
            {"jumping_spider", "Паук-скакун"},
            {"goliath_birdeater", "Птицеед-голиаф"}
    };

    public QuestScreen() {
        super(Component.translatable("screen.velikiyucheniy.quests"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> this.onClose())
                .bounds(left + PANEL_WIDTH - 86, top + PANEL_HEIGHT - 28, 76, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int completed = QuestProgressClient.getCompletedCount();

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xEE171B22);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 2, 0xFFD5A642);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 12, 0xFFFFD36A);
        graphics.drawString(this.font, Component.literal("ИССЛЕДОВАТЕЛЬСКИЕ ЗАДАНИЯ"), left + 16, top + 36, 0xFFE5E5E5, false);
        graphics.fill(left + 14, top + 51, left + PANEL_WIDTH - 14, top + 52, 0xFF555B66);
        graphics.drawString(this.font, Component.literal("Охотник за восьмью лапами"), left + 16, top + 63, 0xFFFFFFFF, false);
        graphics.drawString(this.font, Component.literal("Сфотографируй каждый вид пауков из ARACHNID."), left + 16, top + 80, 0xFFBFC7D5, false);

        for (int i = 0; i < SPIDERS.length; i++) {
            boolean done = QuestProgressClient.isCompleted(SPIDERS[i][0]);
            graphics.drawString(this.font, Component.literal((done ? "[✓] " : "[ ] ") + SPIDERS[i][1]),
                    left + 22, top + 101 + i * 16, done ? 0xFF8FD19E : 0xFFBFC7D5, false);
        }

        graphics.drawString(this.font, Component.literal("Фотографии: " + completed + " / " + SPIDERS.length),
                left + 16, top + 203, 0xFFFFD36A, false);
        int barLeft = left + 150;
        int barRight = left + PANEL_WIDTH - 16;
        graphics.fill(barLeft, top + 205, barRight, top + 213, 0xFF414752);
        int fillWidth = (barRight - barLeft) * completed / SPIDERS.length;
        if (fillWidth > 0) graphics.fill(barLeft, top + 205, barLeft + fillWidth, top + 213, 0xFFD5A642);
        graphics.drawString(this.font,
                Component.literal(completed == SPIDERS.length ? "Квест выполнен!" : "Камера: Exposure"),
                left + 16, top + 224, completed == SPIDERS.length ? 0xFF8FD19E : 0xFFBFC7D5, false);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
