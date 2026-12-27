package com.pasterdream.pasterdreammod.capability.san;

import com.pasterdream.pasterdreammod.helper.PlayerHealthCost;
import net.minecraft.server.level.ServerPlayer;

public final class SanDisabledHealthCost {

    private SanDisabledHealthCost() {
    }

    public static void drain(ServerPlayer player, float amount) {
        PlayerHealthCost.pay(player, amount, 0.0F);
    }
}
