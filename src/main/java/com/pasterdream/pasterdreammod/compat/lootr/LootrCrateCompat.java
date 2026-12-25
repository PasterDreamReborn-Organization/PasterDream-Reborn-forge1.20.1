package com.pasterdream.pasterdreammod.compat.lootr;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateMenu;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.lootr.api.LootrAPI;
import noobanidus.mods.lootr.api.blockentity.ILootBlockEntity;
import noobanidus.mods.lootr.config.ConfigManager;
import noobanidus.mods.lootr.data.ChestData;
import noobanidus.mods.lootr.data.DataStorage;

import java.util.Set;
import java.util.UUID;

/** 仅在检测到 Lootr 后加载。0.7 的计时和开启查询不在 LootrAPI 中。 */
public final class LootrCrateCompat
{
    private LootrCrateCompat() {}

    public static boolean eligible(Level level, ResourceLocation table)
    {
        return !ConfigManager.DISABLE.get() && !ConfigManager.isDimensionBlocked(level.dimension())
                && !ConfigManager.isBlacklisted(table);
    }

    public static boolean savingStructure()
    {
        return LootrAPI.shouldDiscard();
    }

    public static boolean hasInventory(CrateBlockEntity crate, ServerPlayer player, UUID id)
    {
        ChestData data = DataStorage.getContainerData(player.serverLevel(), crate.getBlockPos(), id);
        return data != null && data.getInventory(player) != null;
    }

    public static Container open(CrateBlockEntity crate, ServerPlayer player, UUID id, ResourceLocation table, long seed)
    {
        if (LootrAPI.isFakePlayer(player)) return null;
        ServerLevel level = player.serverLevel();
        BlockPos pos = crate.getBlockPos();
        LootSource source = new LootSource(id, pos, table, seed);
        if (DataStorage.isDecayed(id))
        {
            level.destroyBlock(pos, false);
            DataStorage.removeDecayed(id);
            return null;
        }
        if (DataStorage.getDecayValue(id) < 0 && ConfigManager.isDecaying(level, source))
        {
            DataStorage.setDecaying(id, ConfigManager.DECAY_VALUE.get());
        }

        boolean refresh = DataStorage.isRefreshed(id);
        if (refresh)
        {
            // 旧菜单仍持有原库存引用，刷新前先关闭，防止继续取物。
            for (ServerPlayer viewer : level.players())
            {
                if (viewer.containerMenu instanceof CrateMenu<?> menu && menu.getBlockEntity() == crate)
                {
                    viewer.closeContainer();
                }
            }
            DataStorage.refreshInventory(level, pos, id, player);
            DataStorage.removeRefreshed(id);
        }
        if (DataStorage.getRefreshValue(id) < 0 && ConfigManager.isRefreshing(level, source))
        {
            DataStorage.setRefreshing(id, ConfigManager.REFRESH_VALUE.get());
        }

        Container contents = LootrAPI.getInventory(level, id, pos, player, crate::getContainerSize,
                crate::getDisplayName, source::unpackLootTable, source::getTable, source::getSeed);
        if (refresh)
        {
            level.getChunkSource().chunkMap.getPlayers(new ChunkPos(pos), false).forEach(crate::syncAppearance);
        }
        else if (contents != null)
        {
            crate.syncAppearance(player);
        }
        return contents;
    }

    // 仅作为配置查询与战利品填充的适配器，开启状态由实际个人库存决定。
    private record LootSource(UUID getTileId, BlockPos getPosition, ResourceLocation getTable, long getSeed)
            implements ILootBlockEntity
    {
        @Override
        public void unpackLootTable(Player player, Container target, ResourceLocation table, long seed)
        {
            ServerPlayer opener = (ServerPlayer) player;
            ServerLevel level = opener.serverLevel();
            LootParams params = new LootParams.Builder(level)
                    .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(getPosition))
                    .withParameter(LootContextParams.THIS_ENTITY, opener)
                    .withLuck(opener.getLuck()).create(LootContextParamSets.CHEST);
            level.getServer().getLootData().getLootTable(table).fill(target, params, LootrAPI.getLootSeed(seed));
            CriteriaTriggers.GENERATE_LOOT.trigger(opener, table);
        }

        @Override
        public Set<UUID> getOpeners() { return Set.of(); }

        @Override
        public void updatePacketViaState() {}

        @Override
        public void setOpened(boolean opened) {}
    }
}
