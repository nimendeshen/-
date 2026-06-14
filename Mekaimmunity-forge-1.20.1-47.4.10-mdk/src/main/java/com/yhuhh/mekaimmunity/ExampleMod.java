package com.yhuhh.mekaimmunity;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "mekaimmunity";

    public ExampleMod() {
        MinecraftForge.EVENT_BUS.register(new EffectImmunityHandler());
    }
}