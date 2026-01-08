package com.example.myweaponsmod.item;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;


public class CustomShockSwordItem extends SwordItem {
    public CustomShockSwordItem(Tier tier, int attackDamageModifier, float attackSpeedModifier, Item.Properties properties) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Get the Apocalypse Now effect
        MobEffect electricalDamage = ForgeRegistries.MOB_EFFECTS.getValue(
            new ResourceLocation("apocalypsenow", "eletricaldamage")
        );

        if (electricalDamage != null) {
            // Apply for 5 seconds
            target.addEffect(new MobEffectInstance(electricalDamage, 60, 0));
        }

        // Deal damage and durability as normal
        return super.hurtEnemy(stack, target, attacker);
    }
    
}

