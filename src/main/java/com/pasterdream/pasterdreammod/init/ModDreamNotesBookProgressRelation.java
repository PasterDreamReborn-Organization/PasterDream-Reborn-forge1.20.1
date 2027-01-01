package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.dyedreamworld.DyedreamWorldTask;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.lampshadowworld.LampShadowWorldTask;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.windjourneyworld.WindJourneyWorldTask;
import com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook.DreamNotesBookProgressRegistry;
import net.minecraft.network.chat.Component;

public class ModDreamNotesBookProgressRelation
{
    public static void registerDreamNotesBookProgressRelation()
    {
        String OVERWORLD = "overworld";
        String DYEDREAM_WORLD = "dyedream_world";
        String LAMP_SHADOW_WORLD = "lamp_shadow_world";
        String WIND_JOURNEY_WORLD = "wind_journey_world";

        DreamNotesBookProgressRegistry.noteTypeListRegister(OVERWORLD);
        DreamNotesBookProgressRegistry.noteTypeListRegister(DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.noteTypeListRegister(LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.noteTypeListRegister(WIND_JOURNEY_WORLD);

        DreamNotesBookProgressRegistry.noteTypeInfoRegister(OVERWORLD, Component.translatable("task_type.pasterdream.主世界任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_OVERWORLD_GUI, 0xFF000000, null);
        DreamNotesBookProgressRegistry.noteTypeInfoRegister(DYEDREAM_WORLD, Component.translatable("task_type.pasterdream.染梦世界任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_DYEDREAM_WORLD_GUI, 0xFF000000, new DyedreamWorldTask());
        DreamNotesBookProgressRegistry.noteTypeInfoRegister(LAMP_SHADOW_WORLD, Component.translatable("task_type.pasterdream.灯影之下任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_LAMP_SHADOW_WORLD_GUI, 0xFFFFFFFF, new LampShadowWorldTask());
        DreamNotesBookProgressRegistry.noteTypeInfoRegister(WIND_JOURNEY_WORLD, Component.translatable("task_type.pasterdream.风之旅途任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_WIND_JOURNEY_WORLD_GUI, 0xFF000000, new WindJourneyWorldTask());

        DreamNotesBookProgressRegistry.notesNoteTypeRegister("探求秘辛", OVERWORLD);

        DreamNotesBookProgressRegistry.notesNoteTypeRegister("花园解密:迷梦冶梦莲", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("花园解密:凛冽雪绒花", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("花园解密:九尾狐", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦裂隙", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦游记 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦游记 其二", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦游记 其三", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦教堂 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦教堂 其二", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦水晶球", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("祈愿树", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("温暖的“寒风”", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("粉顶蘑菇屋", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("融梦涌泉井", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("浮空岛日记", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("落叶归根 裂荚归冠", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("梦境漂泊", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("气泡生态球", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦实验室", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("来往于梦", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("染梦世界树", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("星河果冻和浮空岛", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("融梦釜与融梦炼金术", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("魔法使的记录 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("关于美梦世界的研究", DYEDREAM_WORLD);
        //DreamNotesBookProgressRegistry.notesDimensionRegister("染梦世界跃迁石", DYEDREAM_WORLD); //TODO:构建好相关结构后启用此任务
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("梦境世界的本质", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("苍白雪莲与苍白骨针", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("逐梦列车", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("灵魂石的现世", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("灵魂石的现世（假）", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("魔法使建家记", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("侵染教堂-亮面", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("世界树调查记录", DYEDREAM_WORLD);

        DreamNotesBookProgressRegistry.notesNoteTypeRegister("研究笔记:黑金属", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("灯影游记 其二", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("黑暗之地", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("阴影小木屋", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("阴影地下工作室", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("-被阴影浸染的字迹潦草的笔记-", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("关于黑暗之手的随笔", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("与黑色双手的决战和败北", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("侵染教堂-黑面", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("暮影之笼", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("暗影图书馆", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("沉淀阴影", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("灯影游记 其一", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("暗影地牢", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("暗影地牢入口", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("欺诈", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("交易", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("破碎", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("魔法使的记录 其三", LAMP_SHADOW_WORLD);

        DreamNotesBookProgressRegistry.notesNoteTypeRegister("无翼鸟也有展翅的梦", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("破风的骑士", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("清晨的新风", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("魔法使的记录 其二", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("空岛的圣诞树", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("风铃笼", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesNoteTypeRegister("关于风旅生物的研究笔记", WIND_JOURNEY_WORLD);
    }
}
