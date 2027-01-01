package com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook;

import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamTaskType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DreamNotesBookProgressRegistry
{
    private static Map<String, String> NOTES_NOTE_TYPE = new ConcurrentHashMap<>();
    private static Map<String, List<String>> SINGLE_NOTE_TYPE_NOTES = new ConcurrentHashMap<>();
    private static List<String> ALL_NOTE_TYPE = new CopyOnWriteArrayList<>();
    private static Map<String, DreamNotesTaskTypeInfo> NOTE_TYPE_INFO = new ConcurrentHashMap<>();


    public static void notesNoteTypeRegister(String contentName, String noteType)
    {
        if(NOTES_NOTE_TYPE.containsKey(contentName))
        {
            throw new IllegalArgumentException("重复的寻梦者笔记（书）分组类型绑定：" + contentName);
        }
        NOTES_NOTE_TYPE.put(contentName, noteType);
        SINGLE_NOTE_TYPE_NOTES.computeIfAbsent(noteType, string -> new CopyOnWriteArrayList<>()).add(contentName);
    }

    public static void noteTypeListRegister(String noteType)
    {
        ALL_NOTE_TYPE.add(noteType);
    }

    public static void noteTypeInfoRegister(String noteType, Component noteTypeName, ResourceLocation GUI, int color, IPasterDreamTaskType singleTypeTask)
    {
        if(NOTE_TYPE_INFO.containsKey(noteType))
        {
            throw new IllegalArgumentException("重复的笔记分组GUI绑定：" + noteType);
        }
        NOTE_TYPE_INFO.put(noteType, new DreamNotesTaskTypeInfo(noteTypeName, GUI, color, singleTypeTask));
    }

    public static List<String> getAllNoteType()
    {
        return ALL_NOTE_TYPE;
    }

    public static String getNoteTypeByNotes(String contentName)
    {
        return NOTES_NOTE_TYPE.getOrDefault(contentName, null);
    }

    public static List<String> getNotesByNoteType(String noteType)
    {
        return SINGLE_NOTE_TYPE_NOTES.getOrDefault(noteType, new CopyOnWriteArrayList<>());
    }

    public static Component getNoteTypeNameByNoteType(String noteType)
    {
        return NOTE_TYPE_INFO.get(noteType).noteTypeName();
    }

    public static ResourceLocation getResourceLocationByNoteType(String noteType)
    {
        return NOTE_TYPE_INFO.get(noteType).GUI();
    }

    public static int getColorByNoteType(String noteType)
    {
        return NOTE_TYPE_INFO.get(noteType).color();
    }

    public static IPasterDreamTaskType getTaskByNoteType(String noteType)
    {
        return NOTE_TYPE_INFO.get(noteType).singleTypeTask();
    }
}
