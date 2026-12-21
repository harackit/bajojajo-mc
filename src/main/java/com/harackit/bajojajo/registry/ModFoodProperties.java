package com.harackit.bajojajo.registry;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties 
{
    public static final FoodProperties JAPKO = new FoodProperties.Builder()
    .nutrition(2)
    .saturationModifier(10)
    .alwaysEdible()
    .effect(() -> new MobEffectInstance(MobEffects.INVISIBILITY,11), 100)
    .build();
}
