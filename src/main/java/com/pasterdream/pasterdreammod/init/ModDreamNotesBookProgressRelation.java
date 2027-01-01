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

        DreamNotesBookProgressRegistry.taskTypeListRegister(OVERWORLD);
        DreamNotesBookProgressRegistry.taskTypeListRegister(DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.taskTypeListRegister(LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.taskTypeListRegister(WIND_JOURNEY_WORLD);

        DreamNotesBookProgressRegistry.taskTypeInfoRegister(OVERWORLD, Component.translatable("task_type.pasterdream.主世界任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_OVERWORLD_GUI, 0xFF000000, null);
        DreamNotesBookProgressRegistry.taskTypeInfoRegister(DYEDREAM_WORLD, Component.translatable("task_type.pasterdream.染梦世界任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_DYEDREAM_WORLD_GUI, 0xFF000000, new DyedreamWorldTask());
        DreamNotesBookProgressRegistry.taskTypeInfoRegister(LAMP_SHADOW_WORLD, Component.translatable("task_type.pasterdream.灯影之下任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_LAMP_SHADOW_WORLD_GUI, 0xFFFFFFFF, new LampShadowWorldTask());
        DreamNotesBookProgressRegistry.taskTypeInfoRegister(WIND_JOURNEY_WORLD, Component.translatable("task_type.pasterdream.风之旅途任务"), GUIBackGroundRender.DREAM_NOTES_BOOK_WIND_JOURNEY_WORLD_GUI, 0xFF000000, new WindJourneyWorldTask());

        DreamNotesBookProgressRegistry.notesTaskTypeRegister("探求秘辛", OVERWORLD);

        DreamNotesBookProgressRegistry.notesTaskTypeRegister("花园解密:迷梦冶梦莲", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("花园解密:凛冽雪绒花", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("花园解密:九尾狐", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦裂隙", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦游记 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦游记 其二", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦游记 其三", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦教堂 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦教堂 其二", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦水晶球", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("祈愿树", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("温暖的“寒风”", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("粉顶蘑菇屋", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("融梦涌泉井", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("浮空岛日记", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("落叶归根 裂荚归冠", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("梦境漂泊", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("气泡生态球", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦实验室", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("来往于梦", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("染梦世界树", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("星河果冻和浮空岛", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("融梦釜与融梦炼金术", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("魔法使的记录 其一", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("关于美梦世界的研究", DYEDREAM_WORLD);
        //DreamNotesBookProgressRegistry.notesDimensionRegister("染梦世界跃迁石", DYEDREAM_WORLD); //TODO:构建好相关结构后启用此任务
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("梦境世界的本质", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("苍白雪莲与苍白骨针", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("逐梦列车", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("灵魂石的现世", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("灵魂石的现世（假）", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("魔法使建家记", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("侵染教堂-亮面", DYEDREAM_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("世界树调查记录", DYEDREAM_WORLD);

        DreamNotesBookProgressRegistry.notesTaskTypeRegister("研究笔记:黑金属", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("灯影游记 其二", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("黑暗之地", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("阴影小木屋", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("阴影地下工作室", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("-被阴影浸染的字迹潦草的笔记-", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("关于黑暗之手的随笔", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("与黑色双手的决战和败北", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("侵染教堂-黑面", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("暮影之笼", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("暗影图书馆", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("沉淀阴影", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("灯影游记 其一", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("暗影地牢", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("暗影地牢入口", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("欺诈", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("交易", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("破碎", LAMP_SHADOW_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("魔法使的记录 其三", LAMP_SHADOW_WORLD);

        DreamNotesBookProgressRegistry.notesTaskTypeRegister("无翼鸟也有展翅的梦", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("破风的骑士", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("清晨的新风", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("魔法使的记录 其二", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("空岛的圣诞树", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("风铃笼", WIND_JOURNEY_WORLD);
        DreamNotesBookProgressRegistry.notesTaskTypeRegister("关于风旅生物的研究笔记", WIND_JOURNEY_WORLD);
    }
}
