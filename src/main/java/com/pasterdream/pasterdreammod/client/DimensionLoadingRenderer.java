package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.helper.DreamDimensionHelper;
import com.pasterdream.pasterdreammod.world.dimension.AaroncosArenaWorldDimension;
import com.pasterdream.pasterdreammod.world.dimension.DyedreamDimension;
import com.pasterdream.pasterdreammod.world.dimension.LampShadowDimension;
import com.pasterdream.pasterdreammod.world.dimension.WindJourneyDimension;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.GenericDirtMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeConfigSpec;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** 只接管过渡画面，原版仍负责接收地形、超时和关闭界面。 */
final class DimensionLoadingRenderer {
    private static final int TILE_SIZE = 32;
    // 染梦保留原有粉边，其余描边与 travelerstitles.pasterdream.*.color 一致。
    private static final Map<ResourceLocation, Theme> THEMES = Map.of(
            DyedreamDimension.DYEDREAM_WORLD.location(),
            new Theme("THE DYEDREAM WORLD", 0xFF90BD, 0xA63769,
                    LoadingProgressBar.DYEDREAM, PasterDreamClientConfig.DYEDREAM_BACKGROUND),
            LampShadowDimension.LAMP_SHADOW_WORLD.location(),
            new Theme("UNDER THE LAMP SHADOW", 0xBDBDBD, 0x595963,
                    LoadingProgressBar.LAMP_SHADOW, PasterDreamClientConfig.LAMP_SHADOW_BACKGROUND),
            AaroncosArenaWorldDimension.AARONCOS_ARENA_WORLD.location(),
            new Theme("AARONCOS ARENA", 0x900A0A, 0x490610,
                    LoadingProgressBar.AARONCOS_ARENA, PasterDreamClientConfig.AARONCOS_ARENA_BACKGROUND),
            WindJourneyDimension.WIND_JOURNEY_WORLD.location(),
            new Theme("WIND JOURNEY WORLD", 0x7CE8AB, 0x26795B,
                    LoadingProgressBar.WIND_JOURNEY, PasterDreamClientConfig.WIND_JOURNEY_BACKGROUND)
    );
    // 只用于梦境回程，不加入 THEMES，避免主世界读档和普通跨维度传送触发。
    private static final Theme REALITY = new Theme("REALITY", 0xFFDF48, 0xB27210,
            LoadingProgressBar.REALITY, PasterDreamClientConfig.REALITY_BACKGROUND);

    private record Theme(LoadingTitle modTitle, LoadingTitle title, LoadingProgressBar bar,
                         ForgeConfigSpec.ConfigValue<String> background) {
        Theme(String name, int outline, int shadow, LoadingProgressBar bar, ForgeConfigSpec.ConfigValue<String> background) {
            this(new LoadingTitle("PASTER DREAM", outline, shadow), new LoadingTitle(name, outline, shadow),
                    bar, background);
        }
    }

    private final Theme theme;
    private final long startedAt = Util.getMillis();
    private final ResourceLocation background;

    private DimensionLoadingRenderer(Theme theme) {
        this.theme = theme;
        ResourceLocation configured = ResourceLocation.tryParse(theme.background.get().trim());
        this.background = configured != null ? configured : ResourceLocation.parse(theme.background.getDefault());
    }

    @Nullable
    static DimensionLoadingRenderer forDimension(@Nullable ResourceLocation dimension, @Nullable DimensionLoadingRenderer current) {
        if (dimension == null) return null;
        Theme theme = THEMES.get(dimension);
        if (theme == null) return null;
        return current != null && current.theme == theme ? current : new DimensionLoadingRenderer(theme);
    }

    @Nullable
    static DimensionLoadingRenderer forTransition(ClientLevel source, @Nullable ClientPacketListener connection) {
        // setLevel 打开进度页时尚未替换 Minecraft.level，连接已指向新世界。
        ClientLevel target = connection == null ? null : connection.getLevel();
        if (target == null || target == source || !PasterDreamClientConfig.DIMENSION_LOADING_SCREEN.get()) return null;
        if (target.dimension() == Level.OVERWORLD && DreamDimensionHelper.isDreamDimension(source)) {
            return new DimensionLoadingRenderer(REALITY);
        }
        return forDimension(target.dimension().location(), null);
    }

    @Nullable
    static DimensionLoadingRenderer forScreen(Screen screen, @Nullable DimensionLoadingRenderer current) {
        ClientLevel level = Minecraft.getInstance().level;
        if (screen.getClass() == ReceivingLevelScreen.class && level != null) {
            if (!PasterDreamClientConfig.DIMENSION_LOADING_SCREEN.get()) return null;
            if (level.dimension() == Level.OVERWORLD && current != null && current.theme == REALITY) return current;
            return forDimension(level.dimension().location(), current);
        }
        if (current == null || !PasterDreamClientConfig.DIMENSION_LOADING_SCREEN.get()) return null;
        if (screen.getClass() == ProgressScreen.class) return current;
        if (level != null) return null;
        // 单人读档期间尚无本地玩家，保留存档预读的主题。
        if (screen.getClass() == LevelLoadingScreen.class) return current;
        if (screen instanceof GenericDirtMessageScreen
                && screen.getTitle().getContents() instanceof TranslatableContents title
                && "selectWorld.data_read".equals(title.getKey())) return current;
        return null;
    }

    void render(GuiGraphics graphics, Screen screen, List<FormattedCharSequence> tips) {
        int width = screen.width;
        int height = screen.height;
        drawBackground(graphics, width, height);
        long elapsed = Util.getMillis() - startedAt;
        int delay = PasterDreamClientConfig.DIMENSION_TITLE_DELAY.get();
        int fade = PasterDreamClientConfig.DIMENSION_TITLE_FADE.get();
        float t = elapsed >= delay + fade ? 1 : Mth.clamp((elapsed - delay) / (float) Math.max(1, fade), 0, 1);
        float blend = t * t * (3 - 2 * t);
        theme.modTitle.draw(graphics, width, height, 1 - blend);
        theme.title.draw(graphics, width, height, blend);
        graphics.flush();

        if (!tips.isEmpty()) drawTips(graphics, width, height, tips, elapsed);
        // 监听器在区块准备结束后仍可取到，接收地形时不能沿用上个阶段的百分比。
        var listener = screen instanceof LevelLoadingScreen ? Minecraft.getInstance().getProgressListener() : null;
        int progress = listener == null ? -1 : Mth.clamp(listener.getProgress(), 0, 100);
        theme.bar.draw(graphics, width, height * 3 / 4, elapsed, progress, loadingMessage(screen, progress));
    }

    private static Component loadingMessage(Screen screen, int progress) {
        if (screen instanceof LevelLoadingScreen) {
            // 复用原版区块进度监听器的文案，翻译中已包含百分号。
            return progress >= 0 ? Component.translatable("menu.preparingSpawn", progress)
                    : Component.translatable("menu.loadingLevel");
        }
        if (screen instanceof ReceivingLevelScreen) return Component.translatable("multiplayer.downloadingTerrain");
        // setLevel 的过渡页将标题存在私有 header 中，getTitle() 为空。
        if (screen instanceof ProgressScreen) return Component.translatable("connect.joining");
        return screen.getTitle();
    }

    private static void drawTips(GuiGraphics graphics, int width, int height, List<FormattedCharSequence> tips, long elapsed) {
        Font font = Minecraft.getInstance().font;
        // KubeJS 可以传入长文本，分屏展示以免覆盖标题和进度条。
        int lineHeight = font.lineHeight + 2;
        int maxLines = Math.max(1, height / (5 * lineHeight));
        int pages = (tips.size() + maxLines - 1) / maxLines;
        int first = (int) (elapsed / 4000 % pages) * maxLines;
        int end = Math.min(first + maxLines, tips.size());
        int y = height / 2 - (end - first) * lineHeight / 2;
        for (int i = first; i < end; i++) {
            graphics.drawCenteredString(font, tips.get(i), width / 2, y, 0xFFFFFFFF);
            y += lineHeight;
        }
    }

    private void drawBackground(GuiGraphics graphics, int width, int height) {
        // 使用图集的当前帧，阴影菌核等动画纹理不会显示整张帧表。
        Function<ResourceLocation, TextureAtlasSprite> atlas = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS);
        TextureAtlasSprite sprite = atlas.apply(background);
        if (sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
            sprite = atlas.apply(ResourceLocation.parse(theme.background.getDefault()));
        }
        graphics.fill(0, 0, width, height, 0xFF211925);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, sprite.atlasLocation());
        Matrix4f pose = graphics.pose().last().pose();
        BufferBuilder buffer = Tesselator.getInstance().getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        for (int y = 0; y < height; y += TILE_SIZE) {
            for (int x = 0; x < width; x += TILE_SIZE) {
                buffer.vertex(pose, x, y, 0).uv(sprite.getU0(), sprite.getV0()).color(255, 255, 255, 255).endVertex();
                buffer.vertex(pose, x, y + TILE_SIZE, 0).uv(sprite.getU0(), sprite.getV1()).color(255, 255, 255, 255).endVertex();
                buffer.vertex(pose, x + TILE_SIZE, y + TILE_SIZE, 0).uv(sprite.getU1(), sprite.getV1()).color(255, 255, 255, 255).endVertex();
                buffer.vertex(pose, x + TILE_SIZE, y, 0).uv(sprite.getU1(), sprite.getV0()).color(255, 255, 255, 255).endVertex();
            }
        }
        BufferUploader.drawWithShader(buffer.end());
        graphics.fillGradient(0, 0, width, height, 0x89130E1C, 0xBA130E1C);
    }
}
