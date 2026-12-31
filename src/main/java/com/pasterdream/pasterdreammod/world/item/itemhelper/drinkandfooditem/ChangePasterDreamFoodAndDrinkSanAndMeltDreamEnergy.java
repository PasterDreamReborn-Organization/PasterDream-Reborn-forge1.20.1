package com.pasterdream.pasterdreammod.world.item.itemhelper.drinkandfooditem;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ChangePasterDreamFoodAndDrinkSanAndMeltDreamEnergy
{
    //如果希望修改PDR本体的食物的san和融梦能量，请在FLMCommonSetup阶段调用这些内容
    public void changeItemSan(Item item, double san)
    {
        if(item instanceof PasterDreamFoodItem pasterDreamFoodItem)
        {
            pasterDreamFoodItem.sanAdd = san;
        }
            else
            {
                throw new IllegalArgumentException("Item:" + item.getName(new ItemStack(item)).getString() + "不是PasterDreamFoodItem，不能修改sanAdd");
            }
    }

    public void changeItemMeltDreamEnergy(Item item, double meltDreamEnergy)
    {
        if(item instanceof PasterDreamFoodItem pasterDreamFoodItem)
        {
            pasterDreamFoodItem.meltDreamEnergyAdd = meltDreamEnergy;
        }
            else
            {
                throw new IllegalArgumentException("Item:" + item.getName(new ItemStack(item)).getString() + "不是PasterDreamFoodItem，不能修改meltDreamEnergyAdd");
            }
    }

    //如果希望修改可饮用流体的san和融梦能量，请直接mixin到对应的class中，处理sanAdd()和meltDreamEnergyAdd()的返回值
}
