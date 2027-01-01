package com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.windjourneyworld;

import com.pasterdream.pasterdreammod.init.ModStats;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamSingleTask;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class PassBreakWingCurtain implements IPasterDreamSingleTask
{
    @Override
    public Component getTaskName()
    {
        return Component.translatable("task.pasterdream.穿过破风帐幕次数");
    }

    @Override
    public boolean isTaskProgressShowWithIntOrDouble()
    {
        return true;
    }

    @Override
    public double getTaskProgress(Player player)
    {
        if(player instanceof ServerPlayer serverPlayer)
        {
            return serverPlayer.getStats().getValue(ModStats.BREAK_WIND_CURTAIN_PASSES);
        }
        return 0;
    }

    @Override
    public double getTaskMaxProgress(Player player)
    {
        return 100;
    }
}
