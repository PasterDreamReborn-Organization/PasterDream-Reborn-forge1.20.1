package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModStats {

    // 自定义统计
    private static final DeferredRegister<ResourceLocation> CUSTOM_STATS =
            DeferredRegister.create(Registries.CUSTOM_STAT, PasterDreamMod.MOD_ID);

    // 距离统计以千米显示：内部单位为米（1 格 = 1 米）
    private static final StatFormatter KILOMETERS = value -> String.format("%.2f km", value / 1000.0);

    // 顺风飞行距离
    public static final RegistryObject<ResourceLocation> WIND_FLIGHT_TAILWIND_ID =
            CUSTOM_STATS.register("wind_flight_tailwind",
                    () -> ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_flight_tailwind"));
    // 逆风飞行距离
    public static final RegistryObject<ResourceLocation> WIND_FLIGHT_DEADWIND_ID =
            CUSTOM_STATS.register("wind_flight_deadwind",
                    () -> ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_flight_deadwind"));
    // 穿过破风幕帐的次数
    public static final RegistryObject<ResourceLocation> BREAK_WIND_CURTAIN_PASSES_ID =
            CUSTOM_STATS.register("break_wind_curtain_passes",
                    () -> ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "break_wind_curtain_passes"));

    public static Stat<ResourceLocation> WIND_FLIGHT_TAILWIND;
    public static Stat<ResourceLocation> WIND_FLIGHT_DEADWIND;
    public static Stat<ResourceLocation> BREAK_WIND_CURTAIN_PASSES;

    public static void register(IEventBus eventBus) {
        CUSTOM_STATS.register(eventBus);
    }
    public static void init() {
        WIND_FLIGHT_TAILWIND = Stats.CUSTOM.get(WIND_FLIGHT_TAILWIND_ID.get(), KILOMETERS);
        WIND_FLIGHT_DEADWIND = Stats.CUSTOM.get(WIND_FLIGHT_DEADWIND_ID.get(), KILOMETERS);
        BREAK_WIND_CURTAIN_PASSES = Stats.CUSTOM.get(BREAK_WIND_CURTAIN_PASSES_ID.get(), StatFormatter.DEFAULT);
    }
}
