package com.pasterdream.pasterdreammod.client;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.visitors.CollectFields;
import net.minecraft.nbt.visitors.FieldSelector;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.LevelResource;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/** 单人存档首次绘制早于原版的目录校验与加锁。仅按需读取房主的维度，不修改存档。 */
final class SavedPlayerDimension {
    private SavedPlayerDimension() {}

    @Nullable
    static ResourceLocation read(Path directory) {
        Path file = directory.resolve(LevelResource.LEVEL_DATA_FILE.getId());
        if (!Files.isDirectory(directory, LinkOption.NOFOLLOW_LINKS)
                || !Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) return null;
        CollectFields fields = new CollectFields(new FieldSelector("Data", "Player", StringTag.TYPE, "Dimension"));
        try (var input = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            NbtIo.parseCompressed(input, fields);
            if (fields.getResult() instanceof CompoundTag root) {
                return fromPlayer(root.getCompound("Data").getCompound("Player"));
            }
        } catch (IOException | RuntimeException ignored) {
            // 让原版处理损坏的存档、备份恢复和错误提示。
        }
        return null;
    }

    @Nullable
    static ResourceLocation fromPlayer(@Nullable CompoundTag player) {
        if (player == null || player.getString("Dimension").isEmpty()) return null;
        return ResourceLocation.tryParse(player.getString("Dimension"));
    }
}
