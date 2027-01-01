package com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook;

import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task.IPasterDreamTaskType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public record DreamNotesTaskTypeInfo(Component taskTypeName, ResourceLocation GUI, int color, IPasterDreamTaskType singleTypeTask){}
