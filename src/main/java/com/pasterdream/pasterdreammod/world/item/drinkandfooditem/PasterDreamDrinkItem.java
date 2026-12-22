package com.pasterdream.pasterdreammod.world.item.drinkandfooditem;

import com.mojang.datafixers.util.Pair;
import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.capability.san.SanHelper;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.FluidContainerRegistry;
import com.pasterdream.pasterdreammod.helper.drinkandfoodproperties.FoodValueTooltips;
import com.pasterdream.pasterdreammod.helper.stringhelper.FormatEffect;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class PasterDreamDrinkItem extends Item
{
    public PasterDreamDrinkItem(Item.Properties properties)
    {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        super.appendHoverText(itemStack, level, tooltip, flag);

        if(getFluidStack(itemStack).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            FoodValueTooltips.appendSanTooltip(tooltip, iDrinkableFluid.sanAdd());
            FoodValueTooltips.appendMeltDreamEnergyTooltip(tooltip, iDrinkableFluid.meltDreamEnergyAdd());
            if(iDrinkableFluid.getFoodProperties() != null)
            {
                FoodValueTooltips.appendFoodNutritionTooltip(tooltip, iDrinkableFluid.getFoodProperties().getNutrition());
                FoodValueTooltips.appendFoodSaturationTooltip(tooltip, 2 * iDrinkableFluid.getFoodProperties().getNutrition() * iDrinkableFluid.getFoodProperties().getSaturationModifier());
                for (Pair<MobEffectInstance, Float> effectPair : iDrinkableFluid.getFoodProperties().getEffects())
                {
                    tooltip.add(FormatEffect.formate(effectPair.getFirst()));
                }
            }
            iDrinkableFluid.addonTooltip(itemStack, level, tooltip, flag);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand)
    {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        FluidStack fluidStack = getFluidStack(itemStack);

        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            if (iDrinkableFluid.isCanDrink(player, fluidStack))
            {
                player.startUsingItem(interactionHand);
                return InteractionResultHolder.consume(itemStack);
            }
                else
                {
                    iDrinkableFluid.onDrinkFail(itemStack, player, level);
                    return InteractionResultHolder.fail(itemStack);
                }
        }
            else
            {
                //未绑定可饮用流体（或仍是旧的静态食物属性物品）时保留原版行为
                return super.use(level, player, interactionHand);
            }
    }

    @Override
    public int getUseDuration(ItemStack itemStack)
    {
        FluidStack fluidStack = getFluidStack(itemStack);
        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            int time = iDrinkableFluid.getSingleDrinkTicks();
            int drinkAmount = iDrinkableFluid.getSingleDrinkAmount();
            return fluidStack.getAmount() >= drinkAmount ? time : (time * fluidStack.getAmount() / drinkAmount);
        }
            else
            {
                return 32;
            }
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack)
    {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity)
    {
        if (!level.isClientSide)
        {
            FluidStack fluidStack = getFluidStack(itemStack);
            if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid iDrinkableFluid)
            {
                int fluidAmountInElixirBottle = fluidStack.getAmount();
                int drinkAmount = iDrinkableFluid.getSingleDrinkAmount();
                FoodProperties foodProperties = iDrinkableFluid.getFoodProperties();
                boolean needConsume = true;
                double magnification = fluidAmountInElixirBottle >= drinkAmount ? 1 : (double)fluidAmountInElixirBottle / drinkAmount;

                if(livingEntity instanceof Player player)
                {
                    if (foodProperties != null)
                    {
                        player.getFoodData().eat((int)(foodProperties.getNutrition() * magnification), (float)(foodProperties.getSaturationModifier() * magnification));
                    }

                    if (player instanceof ServerPlayer serverPlayer)
                    {
                        if (iDrinkableFluid.sanAdd() != 0)
                        {
                            SanHelper.addPlayerSanAndSync(serverPlayer, iDrinkableFluid.sanAdd() * magnification);
                        }

                        if (iDrinkableFluid.meltDreamEnergyAdd() != 0)
                        {
                            MeltDreamEnergyHelper.addPlayerMeltDreamEnergyAndSync(serverPlayer, iDrinkableFluid.meltDreamEnergyAdd() * magnification);
                        }
                    }

                    if(player.isCreative())
                    {
                        needConsume = false;
                    }
                }

                if (foodProperties != null)
                {
                    for (Pair<MobEffectInstance, Float> possibleEffect : foodProperties.getEffects())
                    {
                        MobEffectInstance mobEffectInstance = possibleEffect.getFirst();
                        Float probability = possibleEffect.getSecond();

                        if (livingEntity.getRandom().nextFloat() < probability)
                        {
                            livingEntity.addEffect(new MobEffectInstance(mobEffectInstance.getEffect(), (int)(mobEffectInstance.getDuration() * magnification), mobEffectInstance.getAmplifier()));
                        }
                    }
                }

                if (needConsume)
                {
                    Item emptyContainer = null;
                    FluidContainerRegistry.ContainerEntry entry = FluidContainerRegistry.getEntryForFillToEmpty(new ItemStack(this));
                    if (entry != null)
                    {
                        emptyContainer = entry.emptyContainerItemStack.getItem();
                    }
                        else
                        {
                            ItemStack remainder = itemStack.getItem().getCraftingRemainingItem(itemStack);
                            if (!remainder.isEmpty())
                            {
                                emptyContainer = remainder.getItem();
                            }
                        }
                    itemStack.shrink(1);

                    if (itemStack.isEmpty())
                    {
                        if (emptyContainer != null)
                        {
                            itemStack = new ItemStack(emptyContainer);
                        }
                            else
                            {
                                itemStack = ItemStack.EMPTY;
                            }
                    }
                    else
                        if (emptyContainer != null)
                        {
                            ItemStack containerStack = new ItemStack(emptyContainer);
                            if (livingEntity instanceof Player player)
                            {
                                if (!player.getInventory().add(containerStack))
                                {
                                    player.drop(containerStack, false);
                                }
                            }
                                else
                                {
                                    var handler = livingEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).resolve();
                                    if (handler.isPresent())
                                    {
                                        ItemStack remainder = ItemHandlerHelper.insertItemStacked(handler.get(), containerStack, false);
                                        if (!remainder.isEmpty())
                                        {
                                            livingEntity.spawnAtLocation(remainder);
                                        }
                                    }
                                        else
                                        {
                                            livingEntity.spawnAtLocation(containerStack);
                                        }
                                }
                        }
                }

                iDrinkableFluid.onDrinkSuccess(itemStack, livingEntity, level);
            }
        }
        return itemStack;
    }

    @Override
    public FoodProperties getFoodProperties(ItemStack itemStack, LivingEntity livingEntity)
    {
        FluidStack fluidStack = getFluidStack(itemStack);
        if (!fluidStack.isEmpty() && fluidStack.getFluid() instanceof IDrinkableFluid drinkableFluid)
        {
            return drinkableFluid.getFoodProperties();
        }
        return null;
    }

    public double getSanAdd()
    {
        double san = 0;
        if(getFluidStack(new ItemStack(this)).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            san = iDrinkableFluid.sanAdd();
        }
        return san;
    }

    public double getMeltDreamEnergyAdd()
    {
        double meltDreamEnergy = 0;
        if(getFluidStack(new ItemStack(this)).getFluid() instanceof IDrinkableFluid iDrinkableFluid)
        {
            meltDreamEnergy = iDrinkableFluid.meltDreamEnergyAdd();
        }
        return meltDreamEnergy;
    }

    public static FluidStack getFluidStack(ItemStack itemStack)
    {
        AtomicReference<FluidStack> atomicReferenceFluidStack = new AtomicReference<>(FluidStack.EMPTY);
        itemStack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).ifPresent(handler -> atomicReferenceFluidStack.set(handler.getFluidInTank(0)));
        return atomicReferenceFluidStack.get();
    }
}
