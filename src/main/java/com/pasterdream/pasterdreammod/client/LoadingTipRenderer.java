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
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.Random;
import java.util.Set;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
public class LoadingTipRenderer {

    private static final int MARGIN = 10;
    private static final int LINE_HEIGHT = 10;
    private static String currentTip = "";
    private static DimensionLoadingRenderer dimensionRenderer;
    private static boolean joiningSingleplayerWorld;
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

    private static boolean useSavedWorldTheme() {
        return PasterDreamClientConfig.DIMENSION_LOADING_SCREEN.get()
                && PasterDreamClientConfig.DIMENSION_LOADING_SCREEN_ON_WORLD_LOAD.get();
    }

    public static void prepareWorldLoad(String levelId) {
        currentTip = "";
        dimensionRenderer = null;
        if (!useSavedWorldTheme()) return;
        var directory = Minecraft.getInstance().getLevelSource().getBaseDir().resolve(levelId);
        dimensionRenderer = DimensionLoadingRenderer.forDimension(SavedPlayerDimension.read(directory), null);
    }

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (event.getScreen().getClass() != ProgressScreen.class) return;
        // 在旧界面关闭后、首帧之前识别回程，即使首帧被覆盖也不会丢失来源维度。
        Minecraft minecraft = Minecraft.getInstance();
        // 首次加入时还没有旧世界，记到接收地形结束，避免按实际维度重新启用已关闭的读档主题。
        joiningSingleplayerWorld = minecraft.level == null && minecraft.hasSingleplayerServer();
        if (minecraft.level != null) {
            dimensionRenderer = DimensionLoadingRenderer.forTransition(minecraft.level, minecraft.getConnection());
        }
    }

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        if (!(event.getNewScreen() instanceof LevelLoadingScreen)) return;
        // 此时原版已读取并升级存档。重新核对实际玩家数据，也覆盖快速启动、备份恢复等入口。
        IntegratedServer server = Minecraft.getInstance().getSingleplayerServer();
        if (server == null || !useSavedWorldTheme()) {
            dimensionRenderer = null;
            return;
        }
        var saved = SavedPlayerDimension.fromPlayer(server.getWorldData().getLoadedPlayerTag());
        dimensionRenderer = DimensionLoadingRenderer.forDimension(saved, dimensionRenderer);
    }

    @SubscribeEvent
    public static void onScreenRenderPre(ScreenEvent.Render.Pre event) {
        Screen screen = event.getScreen();
        dimensionRenderer = joiningSingleplayerWorld && !useSavedWorldTheme()
                ? null : DimensionLoadingRenderer.forScreen(screen, dimensionRenderer);
        if (dimensionRenderer != null) {
            event.setCanceled(true);
            List<FormattedCharSequence> tips = PasterDreamClientConfig.DIMENSION_LOADING_TIPS.get()
                    ? tipLines(screen) : List.of();
            dimensionRenderer.render(event.getGuiGraphics(), screen, tips);
        }
    }

    @SubscribeEvent
    public static void onScreenClosing(ScreenEvent.Closing event) {
        if (event.getScreen() instanceof ReceivingLevelScreen) {
            joiningSingleplayerWorld = false;
            dimensionRenderer = null;
            currentTip = "";
        }
    }

    @SubscribeEvent
    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        // Forge 在取消 Pre 后仍会发 Post，专属页面即使关闭提示也要跳过普通提示。
        if (dimensionRenderer != null) return;
        Screen screen = event.getScreen();
        if (!isLoadingScreen(screen) || !PasterDreamClientConfig.loadingGuiTips) {
            currentTip = "";
            return;
        }

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;
        String title = Language.getInstance().getOrDefault("tip.pasterdream.title");
        List<FormattedCharSequence> lines = tipLines(screen);

        LoadingTipPosition position = PasterDreamClientConfig.loadingGuiTipsPosition;
        int right = screen.width - MARGIN;
        int y = position.isBottom() ? screen.height - MARGIN - (lines.size() + 1) * LINE_HEIGHT : MARGIN;
        graphics.drawString(font, title, position.isRight() ? right - font.width(title) : MARGIN, y, 0xFFFFFF00);
        for (FormattedCharSequence line : lines) {
            y += LINE_HEIGHT;
            graphics.drawString(font, line, position.isRight() ? right - font.width(line) : MARGIN, y, 0xFFFFFFFF);
        }
    }

    private static List<FormattedCharSequence> tipLines(Screen screen) {
        if (currentTip.isEmpty()) {
            currentTip = PasterDreamTipsManager.INSTANCE.getRandomTip(RANDOM);
        }
        return Minecraft.getInstance().font.split(Component.literal(Language.getInstance().getOrDefault(currentTip)),
                Math.max(1, screen.width - 2 * MARGIN));
    }

    private static boolean isLoadingScreen(Screen screen) {
        return LOADING_SCREENS.contains(screen.getClass())
                || (screen instanceof GenericDirtMessageScreen
                && screen.getTitle().getContents() instanceof TranslatableContents title
                && WORLD_MESSAGE_KEYS.contains(title.getKey()));
    }
}
