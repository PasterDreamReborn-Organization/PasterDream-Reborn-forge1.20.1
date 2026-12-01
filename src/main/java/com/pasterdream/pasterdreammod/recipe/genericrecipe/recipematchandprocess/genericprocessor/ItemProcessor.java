package com.pasterdream.pasterdreammod.recipe.genericrecipe.recipematchandprocess.genericprocessor;

import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ItemProcessor
{
    public static List<ItemStack> processor(List<ItemStack> matchedItemStacks, List<ItemStack> machineItemStacks, Boolean isAdd)
    {
        List<ItemStack> remainingItemStacks = new ArrayList<>(matchedItemStacks);
        List<ItemStack> processedItemStacks = new ArrayList<>(Collections.nCopies(machineItemStacks.size(), ItemStack.EMPTY));

        for(int i = 0; i < matchedItemStacks.size(); i++)
        {
            for(int j = 0; j < machineItemStacks.size(); j++)
            {
                ItemStack matchedItemStack = remainingItemStacks.get(i);
                int matchedItemCount = matchedItemStack.getCount();

                ItemStack machineItemStack = machineItemStacks.get(j);
                int machineItemCount = machineItemStack.getCount();

                if(isAdd)
                {
                    if(ItemStack.isSameItemSameTags(matchedItemStack, machineItemStack))
                    {
                        int itemMaxStackSize = matchedItemStack.getMaxStackSize();
                        if(machineItemCount + matchedItemCount <= itemMaxStackSize)
                        {
                            processedItemStacks.set(j, matchedItemStack.copy());
                            remainingItemStacks.set(i, ItemStack.EMPTY);
                            break;
                        }
                            else
                            {
                                ItemStack buffer = new ItemStack(matchedItemStack.getItem(), itemMaxStackSize - machineItemCount);
                                buffer.setTag(matchedItemStack.getTag());
                                processedItemStacks.set(j, buffer);
                                matchedItemStack.shrink(itemMaxStackSize - machineItemCount);
                            }
                    }
                    else
                        if(machineItemStack.isEmpty())
                        {
                            processedItemStacks.set(j, matchedItemStack.copy());
                            remainingItemStacks.set(i, ItemStack.EMPTY);
                            break;
                        }
                }
                    else
                    {
                        if(ItemStack.isSameItem(matchedItemStack, machineItemStack))
                        {
                            if(machineItemCount >= matchedItemCount)
                            {
                                processedItemStacks.set(j, matchedItemStack.copy());
                                remainingItemStacks.set(i, ItemStack.EMPTY);
                                break;
                            }
                                else
                                {
                                    processedItemStacks.set(j, machineItemStack.copy());
                                    matchedItemStack.shrink(machineItemCount);
                                }
                        }
                    }
            }

            if (!remainingItemStacks.get(i).isEmpty())
            {
                return null;
            }
        }

        return processedItemStacks;
    }
}
