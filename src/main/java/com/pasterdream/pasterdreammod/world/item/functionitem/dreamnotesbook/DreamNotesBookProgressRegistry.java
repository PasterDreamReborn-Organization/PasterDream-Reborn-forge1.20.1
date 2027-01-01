package com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook;

import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamTaskType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DreamNotesBookProgressRegistry
{
    private static Map<String, String> NOTES_TASK_TYPE = new ConcurrentHashMap<>();
    private static Map<String, List<String>> SINGLE_TASK_NOTES = new ConcurrentHashMap<>();
    private static List<String> ALL_TASK_TYPE = new CopyOnWriteArrayList<>();
    private static Map<String, DreamNotesTaskTypeInfo> TASK_TYPE_INFO = new ConcurrentHashMap<>();


    public static void notesTaskTypeRegister(String contentName, String taskType)
    {
        if(NOTES_TASK_TYPE.containsKey(contentName))
        {
            throw new IllegalArgumentException("重复的寻梦者笔记（书）任务类型绑定：" + contentName);
        }
        NOTES_TASK_TYPE.put(contentName, taskType);
        SINGLE_TASK_NOTES.computeIfAbsent(taskType, string -> new CopyOnWriteArrayList<>()).add(contentName);
    }

    public static void taskTypeListRegister(String taskType)
    {
        ALL_TASK_TYPE.add(taskType);
    }

    public static void taskTypeInfoRegister(String taskType, Component taskTypeName, ResourceLocation GUI, int color, IPasterDreamTaskType singleTypeTask)
    {
        if(TASK_TYPE_INFO.containsKey(taskType))
        {
            throw new IllegalArgumentException("重复的维度GUI绑定：" + taskType);
        }
        TASK_TYPE_INFO.put(taskType, new DreamNotesTaskTypeInfo(taskTypeName, GUI, color, singleTypeTask));
    }

    public static List<String> getAllTaskType()
    {
        return ALL_TASK_TYPE;
    }

    public static String getTaskTypeByNotes(String contentName)
    {
        return NOTES_TASK_TYPE.getOrDefault(contentName, null);
    }

    public static List<String> getNotesByTaskType(String taskType)
    {
        return SINGLE_TASK_NOTES.getOrDefault(taskType, new CopyOnWriteArrayList<>());
    }

    public static Component getTaskTypeNameByTaskType(String taskType)
    {
        return TASK_TYPE_INFO.get(taskType).taskTypeName();
    }

    public static ResourceLocation getResourceLocationByTaskType(String taskType)
    {
        return TASK_TYPE_INFO.get(taskType).GUI();
    }

    public static int getColorByTaskType(String taskType)
    {
        return TASK_TYPE_INFO.get(taskType).color();
    }

    public static IPasterDreamTaskType getTaskByTaskType(String taskType)
    {
        return TASK_TYPE_INFO.get(taskType).singleTypeTask();
    }
}
