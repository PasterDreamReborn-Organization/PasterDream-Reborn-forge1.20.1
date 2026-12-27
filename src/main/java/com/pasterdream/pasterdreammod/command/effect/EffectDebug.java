package com.pasterdream.pasterdreammod.command.effect;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.world.effect.ProtectedEffects;
import com.pasterdream.pasterdreammod.world.effect.ProtectedRemovalEffect;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

/** 仅供管理员撤销误加的永久效果，普通 /effect clear 仍受保护。 */
public final class EffectDebug {
    private EffectDebug() {
    }

    public static LiteralArgumentBuilder<CommandSourceStack> command() {
        var root = Commands.literal("effectclean").requires(source -> source.hasPermission(2));
        var effects = ModEffects.EFFECTS.getEntries().stream()
                .filter(entry -> entry.get() instanceof ProtectedRemovalEffect)
                .toList();
        root.then(option("all", effects));
        for (var effect : effects) {
            root.then(option(effect.getId().toString(), List.of(effect)));
        }
        return root;
    }

    private static LiteralArgumentBuilder<CommandSourceStack> option(String name, List<RegistryObject<MobEffect>> effects) {
        return Commands.literal(name)
                .executes(ctx -> clear(ctx.getSource(), ctx.getSource().getPlayerOrException(), effects))
                .then(Commands.argument("player", EntityArgument.player())
                        .executes(ctx -> clear(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), effects)));
    }

    private static int clear(CommandSourceStack source, ServerPlayer player, List<RegistryObject<MobEffect>> effects) {
        List<String> removed = new ArrayList<>();
        for (var entry : effects) {
            if (ProtectedEffects.clearInfinite(player, entry.get())) removed.add(entry.getId().toString());
        }
        if (removed.isEmpty()) {
            source.sendFailure(Component.translatable("command.pasterdream.effect.none", player.getDisplayName()));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("command.pasterdream.effect.cleared",
                player.getDisplayName(), String.join(", ", removed)), true);
        return removed.size();
    }
}
