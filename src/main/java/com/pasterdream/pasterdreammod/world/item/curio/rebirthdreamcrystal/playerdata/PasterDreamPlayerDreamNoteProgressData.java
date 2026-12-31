package com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.playerdata;

import com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook.DreamNotesBookProgressRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasterDreamPlayerDreamNoteProgressData
{
    public static ItemStack getItem(Player player)
    {
        CompoundTag persistentData = player.getPersistentData();
        if(persistentData.contains("pasterdream_player_dream_note_progress_data", Tag.TAG_COMPOUND))
        {
            CompoundTag compoundTag = persistentData.getCompound("pasterdream_player_dream_note_progress_data");
            if(compoundTag.contains("uploadSlot"))
            {
                return ItemStack.of(compoundTag.getCompound("uploadSlot"));
            }
        }

        return ItemStack.EMPTY;
    }

    public static void setItem(Player player, ItemStack itemStack)
    {
        CompoundTag persistentData = player.getPersistentData();

        CompoundTag pasterDreamPlayerDreamNoteProgressData;
        if(persistentData.contains("pasterdream_player_dream_note_progress_data"))
        {
            pasterDreamPlayerDreamNoteProgressData = persistentData.getCompound("pasterdream_player_dream_note_progress_data");
        }
            else
            {
                pasterDreamPlayerDreamNoteProgressData = new CompoundTag();
                persistentData.put("pasterdream_player_dream_note_progress_data", pasterDreamPlayerDreamNoteProgressData);
            }

        CompoundTag itemCompoundTag = itemStack.isEmpty() ? new CompoundTag() : itemStack.save(new CompoundTag());
        pasterDreamPlayerDreamNoteProgressData.put("uploadSlot", itemCompoundTag);
    }

    public static List<Boolean> getProgressData(Player player, String dimension)
    {
        List<String> singleDimensionBooks = DreamNotesBookProgressRegistry.getNotesByDimension(dimension);
        List<Boolean> progressData = new ArrayList<>(Collections.nCopies(singleDimensionBooks.size(), Boolean.FALSE));

        CompoundTag singleDimension = getSingleDimensionCompoundTag(player, dimension);

        if(singleDimension.getString("dimension").equals(dimension))
        {
            ListTag singleDimensionProgress = singleDimension.getList("single_dimension_progress", Tag.TAG_COMPOUND);
            for(int j = 0; j < singleDimensionBooks.size(); j++)
            {
                boolean singleProgress = false;
                for(int k = 0; k < singleDimensionProgress.size(); k++)
                {
                    CompoundTag singleProgressCompoundTag = singleDimensionProgress.getCompound(k);

                    if(singleProgressCompoundTag.getString("name").equals(singleDimensionBooks.get(j)))
                    {
                        singleProgress = singleProgressCompoundTag.getBoolean("is_read");
                        break;
                    }
                }
                progressData.set(j, singleProgress);
            }
        }
        return progressData;
    }

    public static void setProgressData(Player player, String dimension, String dreamNotesName, boolean isRead)
    {
        CompoundTag singleDimension = getSingleDimensionCompoundTag(player, dimension);

        ListTag singleDimensionProgress;
        if(singleDimension.contains("single_dimension_progress"))
        {
            singleDimensionProgress = singleDimension.getList("single_dimension_progress", Tag.TAG_COMPOUND);
        }
            else
            {
                singleDimensionProgress = new ListTag();
                singleDimension.put("single_dimension_progress", singleDimensionProgress);
            }

        CompoundTag singleProgress = null;
        for(int i = 0; i < singleDimensionProgress.size(); i++)
        {
            CompoundTag singleProgressBuffer = singleDimensionProgress.getCompound(i);
            if(singleProgressBuffer.contains("name") && singleProgressBuffer.getString("name").equals(dreamNotesName))
            {
                singleProgress = singleProgressBuffer;
                break;
            }
        }

        if(singleProgress == null)
        {
            singleProgress = new CompoundTag();
            singleProgress.putString("name", dreamNotesName);
            singleDimensionProgress.add(singleProgress);
        }

        singleProgress.putBoolean("is_read", isRead);
    }

    public static boolean getTaskStatus(Player player, String dimension)
    {
        CompoundTag singleDimension = getSingleDimensionCompoundTag(player, dimension);

        if(singleDimension.getString("dimension").equals(dimension))
        {
            if(singleDimension.contains("task_progress"))
            {
                return singleDimension.getBoolean("task_progress");
            }
        }
        return false;
    }

    public static void setTaskStatus(Player player, String dimension, boolean status)
    {
        getSingleDimensionCompoundTag(player, dimension).putBoolean("task_progress", status);
    }

    public static CompoundTag getSingleDimensionCompoundTag(Player player, String dimension)
    {
        CompoundTag persistentData = player.getPersistentData();

        CompoundTag pasterDreamPlayerDreamNoteProgressData;
        if(persistentData.contains("pasterdream_player_dream_note_progress_data"))
        {
            pasterDreamPlayerDreamNoteProgressData = persistentData.getCompound("pasterdream_player_dream_note_progress_data");
        }
            else
            {
                pasterDreamPlayerDreamNoteProgressData = new CompoundTag();
                persistentData.put("pasterdream_player_dream_note_progress_data", pasterDreamPlayerDreamNoteProgressData);
            }

        ListTag progress;
        if(pasterDreamPlayerDreamNoteProgressData.contains("progress"))
        {
            progress = pasterDreamPlayerDreamNoteProgressData.getList("progress", Tag.TAG_COMPOUND);
        }
            else
            {
                progress = new ListTag();
                pasterDreamPlayerDreamNoteProgressData.put("progress", progress);
            }

        CompoundTag singleDimension = null;
        for(int i = 0; i < progress.size(); i++)
        {
            CompoundTag singleDimensionBuffer = progress.getCompound(i);
            if(singleDimensionBuffer.contains("dimension") && singleDimensionBuffer.getString("dimension").equals(dimension))
            {
                singleDimension = singleDimensionBuffer;
                break;
            }
        }

        if(singleDimension == null)
        {
            singleDimension = new CompoundTag();
            singleDimension.putString("dimension", dimension);
            progress.add(singleDimension);
        }

        return singleDimension;
    }
}
