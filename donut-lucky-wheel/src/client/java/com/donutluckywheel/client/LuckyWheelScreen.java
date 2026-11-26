package com.donutluckywheel.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.math.Axis;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Random;

public final class LuckyWheelScreen extends Screen {
    private static final Random RANDOM = new Random();
    private static final long SPIN_DURATION_MS = 4_500L;
    private static final List<String> PRIZES = List.of(
            "16 Diamond Blocks",
            "8 Netherite Ingots",
            "1 Elytra",
            "1 Beacon",
            "1 Netherite Block",
            "1 Dragon Egg"
    );
    private static final int[] WHEEL_COLORS = {
            0xFFE74C3C, 0xFFF39C12, 0xFFF1C40F, 0xFF2ECC71,
            0xFF1ABC9C, 0xFF3498DB, 0xFF5B6EE1, 0xFF9B59B6,
            0xFFE84393, 0xFF16A085, 0xFF27AE60, 0xFFD35400
    };

    private long spinStartedAt;
    private boolean spinning;
    private boolean finished;
    private boolean won;
    private String prize = "";
    private float wheelAngle;
    private Button spinButton;

    public LuckyWheelScreen() {
        super(Component.literal("Donut Lucky Wheel"));
    }

    @Override
    protected void init() {
        int buttonWidth = 190;
        int buttonX = (this.width - buttonWidth) / 2;
        this.spinButton = this.addRenderableWidget(Button.builder(
                Component.literal("SPIN  •  2,000,000 COINS"), button -> startSpin()
        ).bounds(buttonX, this.height - 48, buttonWidth, 25).build());
    }

    private void startSpin() {
        if (spinning) return;
        // This is a local entertainment/record-keeping roll, not a server payment check.
        won = RANDOM.nextInt(100) < 30;
        prize = won ? PRIZES.get(RANDOM.nextInt(PRIZES.size())) : "No prize this time";
        spinning = true;
        finished = false;
        spinStartedAt = System.currentTimeMillis();
        wheelAngle = 0.0f;
        spinButton.active = false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        long elapsed = spinning ? System.currentTimeMillis() - spinStartedAt : 0L;
        float progress = spinning ? Math.min(1.0f, elapsed / (float) SPIN_DURATION_MS) : 0.0f;
        float eased = 1.0f - (float) Math.pow(1.0f - progress, 4.0);
        wheelAngle = eased * 1_440.0f;

        int centerX = this.width / 2;
        graphics.drawCenteredString(this.font, Component.literal("DONUT LUCKY WHEEL"), centerX, 22, 0xFFFFD45A);
        graphics.drawCenteredString(this.font, Component.literal("2,000,000 COIN ENTRY  •  30% WIN  •  70% LOSE"), centerX, 40, 0xFFE7E7E7);

        int wheelCenterY = Math.max(130, this.height / 2 - 18);
        drawWheel(graphics, centerX, wheelCenterY, wheelAngle);
        graphics.drawCenteredString(this.font, Component.literal("▼"), centerX, wheelCenterY - 91, 0xFFFFFFFF);

        if (spinning && progress >= 1.0f) {
            spinning = false;
            finished = true;
            spinButton.active = true;
            spinButton.setMessage(Component.literal("SPIN AGAIN  •  2,000,000 COINS"));
        }

        if (spinning) {
            graphics.drawCenteredString(this.font, Component.literal("GOOD LUCK..."), centerX, wheelCenterY + 102, 0xFFFFFFFF);
        } else if (finished) {
            int resultColor = won ? 0xFF55FF77 : 0xFFFF6666;
            graphics.drawCenteredString(this.font, Component.literal(won ? "YOU WON!" : "YOU LOST!"), centerX, wheelCenterY + 96, resultColor);
            graphics.drawCenteredString(this.font, Component.literal(prize), centerX, wheelCenterY + 112, 0xFFFFFFFF);
        } else {
            graphics.drawCenteredString(this.font, Component.literal("Pay first, then press spin. Payment is not verified by this mod."), centerX, wheelCenterY + 102, 0xFFFFD45A);
        }

        graphics.drawCenteredString(this.font, Component.literal("WIN PRIZES: 16 Diamond Blocks  •  8 Netherite Ingots  •  Elytra  •  Beacon  •  Netherite Block  •  Dragon Egg"), centerX, this.height - 68, 0xFFCCCCCC);
        super.render(graphics, mouseX, mouseY, delta);
    }

    private void drawWheel(GuiGraphics graphics, int centerX, int centerY, float angle) {
        // Draw the rotating wheel with ordinary 2D fills. Minecraft 1.21.11 uses
        // a 2D matrix stack here, so avoid the older pushPose/mulPose API.
        final int outerRadius = 82;
        final int innerRadius = 17;

        // Colored radial spokes, rotated mathematically around the wheel center.
        for (int i = 0; i < WHEEL_COLORS.length; i++) {
            double radians = Math.toRadians(angle + i * 30.0);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            for (int r = innerRadius; r <= outerRadius; r += 2) {
                int x = centerX + (int) Math.round(cos * r);
                int y = centerY + (int) Math.round(sin * r);
                graphics.fill(x - 3, y - 3, x + 4, y + 4, WHEEL_COLORS[i]);
            }
        }

        // Dark hub and center cap.
        graphics.fill(centerX - 15, centerY - 15, centerX + 16, centerY + 16, 0xFF20202A);
        graphics.fill(centerX - 10, centerY - 10, centerX + 11, centerY + 11, 0xFFFFD45A);
        graphics.fill(centerX - 5, centerY - 5, centerX + 6, centerY + 6, 0xFF292936);

        // Small pointer and outer accent marks.
        graphics.fill(centerX - 5, centerY - outerRadius - 10,
                centerX + 6, centerY - outerRadius + 2, 0xFFFFFFFF);
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyEvent event) {
        if (event.key() == InputConstants.KEY_ESCAPE) {
            this.onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
