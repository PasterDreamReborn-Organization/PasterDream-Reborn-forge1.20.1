package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.DrinkableForgeMilkFluid;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ForgeMod.class)
public class ForgeModMixin
{
    @Redirect(method = "lambda$registerFluids$37(Lnet/minecraftforge/registries/RegisterEvent$RegisterHelper;)V", at = @At(value = "NEW", target = "net/minecraftforge/fluids/ForgeFlowingFluid$Source"), remap = false)
    private static ForgeFlowingFluid.Source pasterdream$replaceMilkSource(ForgeFlowingFluid.Properties properties)
    {
        return new DrinkableForgeMilkFluid(properties);
    }
}
