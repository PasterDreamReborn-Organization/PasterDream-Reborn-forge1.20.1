package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._250mb;

import com.pasterdream.pasterdreammod.helper.potionhelper.GenericMobEffect;
import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import com.pasterdream.pasterdreammod.helper.stringhelper.FormatEffect;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.world.item.fluidcontainer.elixirbottle.ElixirBottleItem;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PotionFluid extends _250mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.POTION_TYPE.get();
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEat().build();
    }

    @Override
    public void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if (!level.isClientSide)
        {
            FluidStack fluidStack = ElixirBottleItem.getElixirBottleFluidStack(livingEntity.getUseItem());
            List<GenericMobEffect> effectList = PotionHelper.getEffectType(fluidStack);

            for (GenericMobEffect effect : effectList)
            {
                if(fluidStack.getAmount() >= 250)
                {
                    livingEntity.addEffect(new MobEffectInstance(effect.effectType(), effect.time(), effect.level()));
                }
                    else
                    {
                        livingEntity.addEffect(new MobEffectInstance(effect.effectType(), effect.time() * fluidStack.getAmount() / 250, effect.level()));
                    }
            }
        }
    }

    @Override
    public boolean isShowFluidName()
    {
        return false;
    }

    @Override
    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        FluidStack fluidStack = ElixirBottleItem.getElixirBottleFluidStack(itemStack);
        for (GenericMobEffect effect : PotionHelper.getEffectType(fluidStack))
        {
            MobEffectInstance instance = GenericMobEffect.fromGenericMobEffectToEffectInstance(effect);
            if(instance != null)
            {
                tooltip.add(FormatEffect.formate(instance));
            }
        }
    }
}
