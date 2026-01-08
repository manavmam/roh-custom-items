package com.example.myweaponsmod;

import com.example.myweaponsmod.item.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(myweaponsmod.MOD_ID)
public class myweaponsmod {
    public static final String MOD_ID = "myweaponsmod";

    public myweaponsmod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(bus);
    }
}
