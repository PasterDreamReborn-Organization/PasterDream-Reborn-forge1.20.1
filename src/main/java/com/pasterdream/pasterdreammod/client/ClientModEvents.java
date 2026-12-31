package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.client.renderer.AngelWingRenderer;
import com.pasterdream.pasterdreammod.client.renderer.ForsakensWingRenderer;
import com.pasterdream.pasterdreammod.client.renderer.MachineLightWingRenderer;
import com.pasterdream.pasterdreammod.init.ModItemModels;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModEntityRenderer;
import com.pasterdream.pasterdreammod.init.ModBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleRegistry;
import com.pasterdream.pasterdreammod.world.item.curio.RedDewRingItem;
import com.pasterdream.pasterdreammod.world.item.curio.StrikeRingItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

import java.util.Locale;

/**
 * 仅客户端注册的模组事件（MOD 总线）。
 * 持有客户端类引用的监听器必须放在这里，
 * 避免在专用服务器加载 PasterDreamMod 时触发客户端类加载。
 */
@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents
{
    @SubscribeEvent
    public static void registerItemModels(ModelEvent.ModifyBakingResult event)
    {
        ModItemModels.register(event);
    }

    @SubscribeEvent
    public static void getItemModels(ModelEvent.BakingCompleted event)
    {
        ModItemModels.getBakedModel(event);
        CuriosRendererRegistry.register(ModItems.ANGEL_WING.get(), AngelWingRenderer::new);
        CuriosRendererRegistry.register(ModItems.FORSAKENS_WING.get(), ForsakensWingRenderer::new);
        CuriosRendererRegistry.register(ModItems.MACHINE_LIGHT_WING.get(), MachineLightWingRenderer::new);
    }

    @SubscribeEvent
    public static void AddOverlays(RegisterGuiOverlaysEvent event)
    {
        event.registerAboveAll("melt_dream_energy", MeltDreamEnergyTank.MELT_DREAM_ENERGY_TANK);
        event.registerAboveAll("san", SanTank.SAN_TANK);
        event.registerBelowAll("lose_mind", LoseMind.GUI_OVERLAY);
        event.registerAboveAll("aaroncos_hand_boss_bar", AaroncosHandBossBar.OVERLAY);
        event.registerAboveAll("wind_knight_boss_bar", WindKnightBossBar.OVERLAY);
        event.registerBelowAll("cloud_mist_hud", CloudMistHud.GUI_OVERLAY);
        event.registerAbove(VanillaGuiOverlay.PLAYER_HEALTH.id(), "pd_health", new PlayerHealthHud());
    }

    @SubscribeEvent
    public static void AddEntityRenderersEvent(EntityRenderersEvent.RegisterRenderers event)
    {
        ModBlockEntityRenderer.EntityRenderersEventRegister(event);
        ModEntityRenderer.registerRenderers(event);
    }

    @SubscribeEvent
    public static void AddRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        ModEntityRenderer.registerLayerDefinitions(event);
    }

    public static void registerItemProperties()
    {
        // 星者祈愿钓竿出杆切换模型（原版 cast predicate 仅注册在 Items.FISHING_ROD 上）
        ItemProperties.register(
                ModItems.STAR_WISH_ROD.get(),
                ResourceLocation.parse("cast"),
                (stack, level, entity, seed) -> {
                    if (entity == null) return 0.0F;
                    boolean held = entity.getMainHandItem() == stack || entity.getOffhandItem() == stack;
                    if (entity instanceof net.minecraft.world.entity.player.Player player) {
                        return held && player.fishing != null ? 1.0F : 0.0F;
                    }
                    return 0.0F;
                }
        );

        // 融梦弓拉弓切换模型（原版 pull/pulling predicate 仅注册在 Items.BOW 上）
        ItemProperties.register(
                ModItems.MELT_DREAM_BOW.get(),
                ResourceLocation.parse("pulling"),
                (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
        );
        ItemProperties.register(
                ModItems.MELT_DREAM_BOW.get(),
                ResourceLocation.parse("pull"),
                (stack, level, entity, seed) -> {
                    if (entity == null) return 0.0F;
                    return entity.getUseItem() != stack ? 0.0F
                            : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 20.0F;
                }
        );

        // 萦风弓拉弓切换模型（原版 pull/pulling predicate 仅注册在 Items.BOW 上）
        ItemProperties.register(
                ModItems.FLUFFY_WIND_BOW.get(),
                ResourceLocation.parse("pulling"),
                (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
        );
        ItemProperties.register(
                ModItems.FLUFFY_WIND_BOW.get(),
                ResourceLocation.parse("pull"),
                (stack, level, entity, seed) -> {
                    if (entity == null) return 0.0F;
                    return entity.getUseItem() != stack ? 0.0F
                            : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 20.0F;
                }
        );

        // 暗影合金弩装填/拉弦切换模型（原版 pull/pulling/charged/firework predicate 仅注册在 Items.CROSSBOW 上）
        ItemProperties.register(
                ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                ResourceLocation.parse("pull"),
                (stack, level, entity, seed) -> {
                    if (entity == null) return 0.0F;
                    return CrossbowItem.isCharged(stack) ? 0.0F
                            : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks())
                            / CrossbowItem.getChargeDuration(stack);
                }
        );
        ItemProperties.register(
                ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                ResourceLocation.parse("pulling"),
                (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack
                                && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F
        );
        ItemProperties.register(
                ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                ResourceLocation.parse("charged"),
                (stack, level, entity, seed) -> CrossbowItem.isCharged(stack) ? 1.0F : 0.0F
        );
        ItemProperties.register(
                ModItems.SHADOW_ALLOY_CROSSBOW.get(),
                ResourceLocation.parse("firework"),
                (stack, level, entity, seed) ->
                        CrossbowItem.isCharged(stack)
                                && CrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F
        );

        ItemProperties.register(
                ModItems.RED_DEW_RING.get(),
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lv"),
                (stack, level, entity, seed) -> RedDewRingItem.getPredicateValue(RedDewRingItem.getLv(stack))
        );

        ItemProperties.register(
                ModItems.STRIKE_RING.get(),
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lv"),
                (stack, level, entity, seed) -> StrikeRingItem.getPredicateValue(StrikeRingItem.getLv(stack))
        );

        // 预言卡：按 NBT Type 切换纹理
        ItemProperties.register(
                ModItems.PROPHECY_CARD.get(),
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "type"),
                (stack, level, entity, seed) -> ProphecyCardItem.getPredicateValue(stack)
        );

        // 巧克力：被重命名为含「存储元件」/「storage cell」时切换为存储元件纹理
        ItemProperties.register(
                ModItems.CHOCOLATE.get(),
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "storage_cell"),
                (stack, level, entity, seed) -> isChocolateStorageCell(stack) ? 1.0F : 0.0F
        );

        // 药剂瓶：按 NBT PotionType 切换纹理
        ItemProperties.register(
                PotionBottleRegistry.POTION_BOTTLE.get(),
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "type"),
                (stack, level, entity, seed) -> PotionBottleItem.getPredicateValue(stack)
        );
    }

    /**
     * 判断巧克力是否被重命名为存储元件（名称含「存储元件」或「storage cell」，大小写不敏感）。
     */
    private static boolean isChocolateStorageCell(ItemStack stack)
    {
        if (stack == null || stack.isEmpty() || !stack.hasCustomHoverName())
        {
            return false;
        }
        String name = stack.getHoverName().getString().toLowerCase(Locale.ROOT);
        return name.contains("存储元件") || name.contains("storage cell");
    }
}
