package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DyedreamPerfumeFluid extends _125mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.DYEDREAM_PERFUME_TYPE.get();
    }

    @Override
    public boolean isCanDrink(LivingEntity livingEntity, FluidStack fluidStack)
    {
        return fluidStack.getAmount() >= 125;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.DYEDREAM_PERFUME.get(), 12000, 0), 1.0f).alwaysEat().build();
    }

    @Override
    public void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (livingEntity instanceof ServerPlayer serverPlayer)
        {
            serverPlayer.getStats().setValue(serverPlayer, Stats.CUSTOM.get(Stats.TIME_SINCE_REST), 0);
            AABB range = livingEntity.getBoundingBox().inflate(64.0D);
            for (Phantom phantom : level.getEntitiesOfClass(Phantom.class, range))
            {
                if (phantom.getTarget() == livingEntity)
                {
                    phantom.setTarget(null);
                }
            }
        }
    }

    @Override
    public void onDrinkFail(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (!level.isClientSide() && livingEntity instanceof Player player)
        {
            player.displayClientMessage(Component.translatable("fluid.pasterdream.流体不足，需要").append("125mB"), false);
        }
    }

    @Override
    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdreammod.dyedream_perfume"));
        tooltip.add(Component.translatable("tooltip.pasterdreammod.dyedream_perfume.flavor.1"));
        tooltip.add(Component.translatable("tooltip.pasterdreammod.dyedream_perfume.flavor.2"));
    }
}
