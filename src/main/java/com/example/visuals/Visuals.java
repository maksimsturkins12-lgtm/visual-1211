package com.example.visuals;

import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Visuals.ID)
public class Visuals {
    public static final String ID = "visuals";

    public Visuals(FMLJavaModLoadingContext context) {
        RenderGuiEvent.Post.BUS.addListener(Hud::render);
    }
}
