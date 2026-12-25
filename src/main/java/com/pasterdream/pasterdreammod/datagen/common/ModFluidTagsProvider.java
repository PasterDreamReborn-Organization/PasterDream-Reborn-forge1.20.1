package com.pasterdream.pasterdreammod.datagen.common;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.tag.ModFluidTags;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.potion.CauldronPotionFluidTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagsProvider extends FluidTagsProvider
{
    public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper)
    {
        super(output, lookupProvider, PasterDreamMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {

        tag(ModFluidTags.createForgeTag("tea"))
                .add(ModFluids.DYEDREAM_FLOWER_TEA.get())
                .add(ModFluids.GOLDENROD_TEA.get())
                .add(ModFluids.UNCOOKED_DYEDREAM_FLOWER_TEA.get());

        tag(ModFluidTags.createForgeTag("tea"))
                .add(ModFluids.APPLE_JUICE.get())
                .add(ModFluids.DREAM_JUICE.get())
                .add(ModFluids.DYEDREAM_JUICE.get())
                .add(ModFluids.HONEY_JUICE.get())
                .add(ModFluids.WATERMELON_JUICE.get());

        tag(ModFluidTags.createForgeTag("apple_juice"))
                .add(ModFluids.APPLE_JUICE.get());

        tag(ModFluidTags.createForgeTag("melon_juice"))
                .add(ModFluids.WATERMELON_JUICE.get());

        tag(ModFluidTags.createForgeTag("honey"))
                .add(ModFluids.HONEY_JUICE.get());

        tag(ModFluidTags.createForgeTag("ink"))
                .add(ModFluids.INK.get());

        // 法术工厂（融梦釜）药水模块流体标签
        tag(CauldronPotionFluidTags.SPRING)
                .add(ModFluids.MELT_DREAM_LIQUID.get());
        tag(CauldronPotionFluidTags.POTION)
                .add(ModFluids.POTION.get());
    }
}
