package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.PasterDreamTipsManager;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig.LoadingTipPosition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericDirtMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.List;
import java.util.Random;
import java.util.Set;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class LoadingTipRenderer {

    private static final int MARGIN = 10;
    private static final int LINE_HEIGHT = 10;
    private static String currentTip = "";
    private static final Random RANDOM = new Random();

    private static final Set<Class<? extends Screen>> LOADING_SCREENS = Set.of(
            ConnectScreen.class,
            LevelLoadingScreen.class,
            ProgressScreen.class,
            ReceivingLevelScreen.class
    );
    private static final Set<String> WORLD_MESSAGE_KEYS = Set.of(
            "selectWorld.data_read",
            "menu.savingLevel"
    );

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        if (PasterDreamClientConfig.LOADING_GUI_TIPS.get()) {
            MinecraftForge.EVENT_BUS.addListener(LoadingTipRenderer::onScreenRenderPost);
        }
    }

    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        Screen screen = event.getScreen();
        if (!isLoadingScreen(screen)) {
            currentTip = "";
            return;
        }

        if (currentTip.isEmpty()) {
            currentTip = PasterDreamTipsManager.INSTANCE.getRandomTip(RANDOM);
        }

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;
        Language language = Language.getInstance();
        String title = language.getOrDefault("tip.pasterdream.title");
        List<FormattedCharSequence> lines = font.split(Component.literal(language.getOrDefault(currentTip)),
                Math.max(1, screen.width - 2 * MARGIN));

        LoadingTipPosition position = PasterDreamClientConfig.loadingGuiTipsPosition;
        int right = screen.width - MARGIN;
        int y = position.isBottom() ? screen.height - MARGIN - (lines.size() + 1) * LINE_HEIGHT : MARGIN;
        graphics.drawString(font, title, position.isRight() ? right - font.width(title) : MARGIN, y, 0xFFFFFF00);
        for (FormattedCharSequence line : lines) {
            y += LINE_HEIGHT;
            graphics.drawString(font, line, position.isRight() ? right - font.width(line) : MARGIN, y, 0xFFFFFFFF);
        }
    }

    private static boolean isLoadingScreen(Screen screen) {
        return LOADING_SCREENS.contains(screen.getClass())
                || (screen instanceof GenericDirtMessageScreen
                && screen.getTitle().getContents() instanceof TranslatableContents title
                && WORLD_MESSAGE_KEYS.contains(title.getKey()));
    }
}
