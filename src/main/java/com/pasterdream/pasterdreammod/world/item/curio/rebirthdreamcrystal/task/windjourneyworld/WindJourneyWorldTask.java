package com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.windjourneyworld;

import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.playerdata.PasterDreamPlayerDreamNoteProgressData;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamTaskType;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamSingleTask;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class WindJourneyWorldTask implements IPasterDreamTaskType
{
    @Override
    public List<IPasterDreamSingleTask> getAllTasks(Player player)
    {
        List<IPasterDreamSingleTask> tasks = new CopyOnWriteArrayList<>();

        tasks.add(new Read7WindJourneyWorldDreamNotes());
        tasks.add(new TailWindFlight());
        tasks.add(new DeadWindFlight());
        tasks.add(new PassBreakWingCurtain());

        return tasks;
    }

    @Override
    public ItemStack getUploadItemStack(Player player)
    {
        return new ItemStack(ModItems.PULSE_WIND_RUNNER_CRYSTAL.get());
    }

    @Override
    public Runnable completeTask(Player player)
    {
        return () -> PasterDreamPlayerDreamNoteProgressData.setTaskStatus(player, "wind_journey_world", true);
    }
}
