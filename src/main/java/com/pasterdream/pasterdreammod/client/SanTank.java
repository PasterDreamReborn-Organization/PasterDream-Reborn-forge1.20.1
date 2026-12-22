package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.pasterdream.pasterdreammod.capability.ModCapabilities;
import com.pasterdream.pasterdreammod.capability.san.ISan;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public class SanTank
{
    private static final int BAR_WIDTH = 28;
    private static final int BAR_HEIGHT = 26;
    /** 总变化率低于该值（每 tick，等价原作 SAN_VARIABILITY 的 5）时箭头缩小显示。 */
    private static final double SAN_ARROW_SMALL_RATE = 5.0 / 1200.0;

    private static ISan trackedSan;
    private static double accumulatedChange;
    private static Integer lastTriggerTick;

    /** 在客户端写入新值前统计每次同步的变化。登录或重生后的首次同步只建立基准。 */
    public static void onSanSync(Player player, ISan san, double newValue)
    {
        if (trackedSan != san || player.isSpectator() || !san.getIsSanEnabled()
                || PasterDreamClientConfig.sanBarPreset != 1 || !PasterDreamClientConfig.sanBarPreset1ShowOnChange) {
            trackedSan = san;
            accumulatedChange = 0;
            lastTriggerTick = null;
            return;
        }

        accumulatedChange += Math.abs(newValue - san.getSanValue());
        double threshold = PasterDreamClientConfig.sanBarPreset1ChangeThreshold;
        if (accumulatedChange >= threshold) {
            accumulatedChange %= threshold;
            lastTriggerTick = player.tickCount;
        }
    }

    private static boolean shouldShowPreset1(Player player, ISan san)
    {
        boolean onSneak = PasterDreamClientConfig.sanBarPreset1SneakShowBar;
        boolean onChange = PasterDreamClientConfig.sanBarPreset1ShowOnChange;
        return (!onSneak && !onChange)
                || (onSneak && player.isShiftKeyDown())
                || (onChange && trackedSan == san && lastTriggerTick != null
                    && player.tickCount - lastTriggerTick < PasterDreamClientConfig.sanBarPreset1ChangeDisplayTicks);
    }

    public static final IGuiOverlay SAN_TANK = (gui, guiGraphics, partialTick, width, height) ->
    {
        var player = Minecraft.getInstance().player;
        if (player == null || Minecraft.getInstance().options.hideGui) return;
        if (player.isSpectator()) return;

        player.getCapability(ModCapabilities.SAN).ifPresent(capability ->
        {
            if (!capability.getIsSanEnabled()) return;

            double sanValue = capability.getSanValue();
            double maxSanValue = capability.getMaxSanValue();
            double sanRate = capability.getSanRate();
            var attr = player.getAttribute(ModAttributes.MAX_SAN_EXTRA.get());
            if (attr != null) {
                maxSanValue += attr.getValue();
            }

            if (maxSanValue != 0)
            {
                if (PasterDreamClientConfig.sanBarPreset == 2) {
                    renderPreset2(guiGraphics, width, height, sanValue, maxSanValue);
                } else if (shouldShowPreset1(player, capability)) {
                    renderPreset1(guiGraphics, width, height, sanValue, maxSanValue, sanRate, player.isShiftKeyDown());
                }
            }
        });
    };

    /** 预设1：默认右下角，数值可单独限制为仅下蹲时显示。 */
    private static void renderPreset1(GuiGraphics guiGraphics, int width, int height, double sanValue, double maxSanValue, double sanRate, boolean sneaking)
    {
        RenderSystem.enableBlend();
        int barX = width - PasterDreamClientConfig.sanBarXFromRight;
        int barY = height - PasterDreamClientConfig.sanBarYFromBottom;
        GUIBackGroundRender.rendSanBar(guiGraphics, barX, barY);
        GUIBackGroundRender.rendSanAmountBar(guiGraphics, barX, barY, sanValue / maxSanValue);

        if (PasterDreamClientConfig.sanBarPreset1ShowChangeArrow && sanRate != 0)
        {
            boolean small = Math.abs(sanRate) < SAN_ARROW_SMALL_RATE;
            int arrowX = barX + 14 + (small ? 3 : 0);
            int arrowY = barY + 10 + (small ? 8 : 0);
            GUIBackGroundRender.rendSanChangeArrow(guiGraphics, arrowX, arrowY, sanRate > 0, small);
        }

        if (PasterDreamClientConfig.sanBarPreset1SneakPrecise && !sneaking) {
            RenderSystem.disableBlend();
            return;
        }

        String sanString = String.format("%." + PasterDreamClientConfig.sanBarPreset1DecimalPlaces + "f", sanValue)
                + "/" + String.format("%.0f", maxSanValue);
        if (Minecraft.getInstance().font.width(sanString) <= 38)
        {
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, barX + 14, barY - 8, 0xFFFFFFFF);
        }
        else
        {
            guiGraphics.pose().pushPose();
            guiGraphics.pose().scale(0.5f, 0.5f, 1f);
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, (barX + 14) * 2, (barY - 4) * 2, 0xFFFFFF);
            guiGraphics.pose().popPose();
        }
        RenderSystem.disableBlend();
    }

    /** 预设2：紧凑模式，居中于血量与饥饿值之间，缩小比例，仅显示整数。低SAN时数字变红、bar抖动（数字可随bar抖动） */
    private static void renderPreset2(GuiGraphics guiGraphics, int width, int height, double sanValue, double maxSanValue)
    {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        if (PasterDreamClientConfig.sanBarPreset2SneakShowInCreative && player.isCreative() && !player.isShiftKeyDown()) return;

        RenderSystem.enableBlend();
        float scale = (float) PasterDreamClientConfig.sanBarPreset2Scale;
        int scaledWidth = (int) (BAR_WIDTH * scale);
        int barX = width / 2 - scaledWidth / 2;
        int barY = height - 48 - (player.isCreative() ? 14 : 0);
        double ratio = sanValue / maxSanValue;
        boolean lowSan = ratio < PasterDreamClientConfig.sanBarPreset2LowThreshold;

        int sx = (int) (barX / scale);
        int syBase = (int) (barY / scale);
        int sy = syBase;
        if (lowSan) {
            sy += (int) ((Math.random() - 0.5) * 4);
        }

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, 200);
        guiGraphics.pose().scale(scale, scale, 1f);
        GUIBackGroundRender.rendSanBar(guiGraphics, sx, sy);
        GUIBackGroundRender.rendSanAmountBar(guiGraphics, sx, sy, ratio);

        String sanString = String.format("%.0f%%", ratio * 100);
        int textX = sx + BAR_WIDTH / 2;
        int textBarY = PasterDreamClientConfig.sanBarPreset2TextShake ? sy : syBase;
        int textY = textBarY + BAR_HEIGHT / 2 - 4;
        int color = lowSan ? 0xFFFF5555 : 0xFFFFFFFF;
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, textX + 1, textY, color);
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, sanString, textX, textY, color);
        guiGraphics.pose().popPose();
        RenderSystem.disableBlend();
    }
}
