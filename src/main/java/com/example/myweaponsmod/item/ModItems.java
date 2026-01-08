package com.example.myweaponsmod.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.Item.Properties;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;
import com.example.myweaponsmod.creative.ModCreativeModeTab;


import com.example.myweaponsmod.myweaponsmod;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, myweaponsmod
    		.MOD_ID);

    public static final RegistryObject<Item> RUBY_SWORD = ITEMS.register("ruby_sword",
        () -> new SwordItem(Tiers.DIAMOND, 4, -2.4f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
    
    public static final RegistryObject<Item> LAST_WISH = ITEMS.register("last_wish",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));

    
    public static final RegistryObject<Item> THE_SIPHON = ITEMS.register("the_siphon",
            () -> new SwordItem(Tiers.DIAMOND, 3, -1.2f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
    
    public static final RegistryObject<Item> WALKING_STICK = ITEMS.register("walking_stick",
    	    () -> new CustomSwordItem(
    	        Tiers.DIAMOND,
    	         0, // Because vanilla Diamond Sword base = 3 + attackDamageModifier (3 + 8 = 11 total damage)
    	        -3.0f,
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));

    
    public static final RegistryObject<Item> NYMPHAEA = ITEMS.register("nymphaea",
    	    () -> new CustomTridentItem(
    	        10.0f,  // custom melee damage
    	        new Item.Properties()
    	            .tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	            .stacksTo(1)  // ⬅ THIS fixes both throwing and stacking
    	            .durability(250)  // optional: set durability
    	    ));
    
    public static final RegistryObject<Item> ROSA = ITEMS.register("rosa",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));

    public static final RegistryObject<Item> SKULLFRYER = ITEMS.register("skullfryer",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));
    
    public static final RegistryObject<Item> SHELTERS = ITEMS.register("shelters",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));

    public static final RegistryObject<Item> FRAGMENTOFHOPE = ITEMS.register("fragmentofhope",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));
    
    public static final RegistryObject<Item> FRAGMENTOFLIGHT = ITEMS.register("fragmentoflight",
            () -> new SwordItem(Tiers.DIAMOND, 3, -1.2f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
    public static final RegistryObject<Item> YORU = ITEMS.register("yoru",
            () -> new SwordItem(Tiers.DIAMOND, 3, -1.2f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
    public static final RegistryObject<Item> BRIK = ITEMS.register("brik",
            () -> new SwordItem(Tiers.DIAMOND, 3, -1.2f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
   
    
    public static final RegistryObject<Item> ZAPPER = ITEMS.register(
    	    "zapper",
    	    () -> new CustomShockSwordItem(
    	        Tiers.DIAMOND,   // Base tier (diamond durability & mining speed)
    	        7,               // Attack damage modifier (3 + 6 = 9 damage total)
    	        -2.0f, // Attack speed
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    )
    	);

    
    public static final RegistryObject<Item> FORGIVE_SMALL = ITEMS.register("forgive_small",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));
    
    public static final RegistryObject<Item> FORGIVE_BIG = ITEMS.register("forgive_big",
    	    () -> new CustomReachSwordItem(
    	        Tiers.DIAMOND,
    	        7,     // damage modifier
    	        -2.0f, // attack speed
    	        3.75,   // reach distance in blocks
    	        new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)
    	    ));
    
    public static final RegistryObject<Item> FORESHADOWING = ITEMS.register("foreshadowing",
            () -> new SwordItem(Tiers.DIAMOND, 16, -3.3f, new Item.Properties().tab(ModCreativeModeTab.MY_WEAPONS_TAB)));
    
    
    


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
