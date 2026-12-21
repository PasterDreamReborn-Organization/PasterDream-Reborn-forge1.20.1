package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.client.LoadingTipRenderer;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.minecraft.world.level.storage.LevelSummary;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldSelectionList.WorldListEntry.class)
public abstract class WorldListEntryMixin {
    @Shadow @Final private LevelSummary summary;

    // Forge 的屏幕事件拿不到存档 ID。仅在进入世界时预读，编辑、重建也会调用 queueLoadScreen。
    @Inject(method = "loadWorld", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screens/worldselection/WorldSelectionList$WorldListEntry;queueLoadScreen()V"))
    private void pasterdream$prepareLoadingScreen(CallbackInfo ci) {
        LoadingTipRenderer.prepareWorldLoad(summary.getLevelId());
    }
}
