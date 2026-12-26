package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.compat.LegacyElixirBottleCompat;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** 注册表重映射后两种旧瓶都指向同一物品，必须在构造物品栈前根据原 ID 恢复瓶内流体。 */
@Mixin(ItemStack.class)
public abstract class ItemStackLegacyElixirBottleMixin {

    @ModifyVariable(method = "of", at = @At("HEAD"), argsOnly = true, require = 1)
    private static CompoundTag pasterdream$migrateElixirBottle(CompoundTag stack) {
        return LegacyElixirBottleCompat.migrate(stack);
    }
}
