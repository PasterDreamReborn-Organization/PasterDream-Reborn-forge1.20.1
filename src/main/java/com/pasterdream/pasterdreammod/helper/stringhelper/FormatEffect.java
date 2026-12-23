package com.pasterdream.pasterdreammod.helper.stringhelper;

import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;

public class FormatEffect
{
    public static MutableComponent formate(MobEffectInstance instance)
    {
        MutableComponent line = Component.literal("· ");
        line.append(Component.translatable(instance.getDescriptionId()));
        if (instance.getAmplifier() > 0)
        {
            line.append(" ").append(Component.literal(PotionHelper.toRoman(instance.getAmplifier() + 1)));
        }

        if(instance.getDuration() > 1 && instance.getDuration() < 20)
        {
            line.append(" (" + instance.getDuration() + "ticks)");
        }
        else
            if (instance.getDuration() >= 20)
            {
                line.append(" (").append(MobEffectUtil.formatDuration(instance, 1.0F)).append(")");
            }
            else
                if(instance.getDuration() == -1)
                {
                    line.append(" (∞)");
                }

        line.withStyle(instance.getEffect().getCategory().getTooltipFormatting());
        return line;
    }
}
