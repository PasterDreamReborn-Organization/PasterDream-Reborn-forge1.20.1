package com.pasterdream.pasterdreammod.recipe.genericrecipe.recipematchandprocess.genericprocessor;

import com.pasterdream.pasterdreammod.helper.pasterdreamingredient.FluidIngredient;
import net.minecraftforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FluidProcessor
{
    public static List<FluidStack> processor(List<FluidStack> matchedFluidStacks, List<FluidStack> machineFluidStacks, Boolean isAdd, int maxOutputTankCapacity)
    {
        List<FluidStack> remainingFluidStacks = new ArrayList<>(matchedFluidStacks);
        List<FluidStack> processedFluidStacks = new ArrayList<>(Collections.nCopies(machineFluidStacks.size(), FluidStack.EMPTY));

        for(int i = 0; i < matchedFluidStacks.size(); i++)
        {
            for(int j = 0; j < machineFluidStacks.size(); j++)
            {
                FluidStack matchedFluidStack = remainingFluidStacks.get(i);
                int matchedFluidAmount = matchedFluidStack.getAmount();

                FluidStack machineFluidStack = machineFluidStacks.get(j);
                int machineFluidAmount = machineFluidStack.getAmount();

                if(isAdd)
                {
                    if(FluidIngredient.isSameFluidSameTags(matchedFluidStack, machineFluidStack))
                    {
                        if(machineFluidAmount + matchedFluidAmount <= maxOutputTankCapacity)
                        {
                            processedFluidStacks.set(j, matchedFluidStack.copy());
                            remainingFluidStacks.set(i, FluidStack.EMPTY);
                            break;
                        }
                            else
                            {
                                FluidStack buffer = new FluidStack(matchedFluidStack.getFluid(), maxOutputTankCapacity - machineFluidAmount);
                                buffer.setTag(matchedFluidStack.getTag());
                                processedFluidStacks.set(j, buffer);
                                matchedFluidStack.shrink(maxOutputTankCapacity - machineFluidAmount);
                            }
                    }
                    else
                        if(machineFluidStack.isEmpty())
                        {
                            if(matchedFluidAmount <= maxOutputTankCapacity)
                            {
                                processedFluidStacks.set(j, matchedFluidStack.copy());
                                remainingFluidStacks.set(i, FluidStack.EMPTY);
                                break;
                            }
                                else
                                {
                                    FluidStack buffer = new FluidStack(matchedFluidStack.getFluid(), maxOutputTankCapacity = machineFluidAmount);
                                    buffer.setTag(matchedFluidStack.getTag());
                                    processedFluidStacks.set(j, buffer);
                                    matchedFluidStack.shrink(maxOutputTankCapacity);
                                }
                        }
                }
                    else
                    {
                        if(FluidIngredient.isSameFluidSameTags(matchedFluidStack, machineFluidStack))
                        {
                            if(machineFluidAmount >= matchedFluidAmount)
                            {
                                processedFluidStacks.set(j, matchedFluidStack.copy());
                                remainingFluidStacks.set(i, FluidStack.EMPTY);
                                break;
                            }
                                else
                                {
                                    processedFluidStacks.set(j, machineFluidStack.copy());
                                    matchedFluidStack.shrink(machineFluidAmount);
                                }
                        }
                    }
            }

            if (!remainingFluidStacks.get(i).isEmpty())
            {
                return null;
            }
        }

        return processedFluidStacks;
    }
}
