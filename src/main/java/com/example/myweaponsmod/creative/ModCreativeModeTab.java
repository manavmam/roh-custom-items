package com.example.myweaponsmod.creative;

import com.example.myweaponsmod.myweaponsmod;
import com.example.myweaponsmod.item.ModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTab {
    public static final CreativeModeTab MY_WEAPONS_TAB = new CreativeModeTab(myweaponsmod.MOD_ID) {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.RUBY_SWORD.get());
        }
        
    };
}
