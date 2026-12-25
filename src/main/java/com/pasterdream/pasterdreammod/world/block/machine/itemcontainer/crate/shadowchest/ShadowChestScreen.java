package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest;

import com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class ShadowChestScreen extends CrateScreen<ShadowChestMenu>
{
    public ShadowChestScreen(ShadowChestMenu menu, Inventory inv, Component title)
    {
        super(menu, inv, title);
    }

    @Override
    protected void renderContainerBackground(GuiGraphics guiGraphics, int leftPos, int topPos)
    {
        GUIBackGroundRender.rendShadowChestGUI(guiGraphics, leftPos + 36, topPos + 14);
    }
}
