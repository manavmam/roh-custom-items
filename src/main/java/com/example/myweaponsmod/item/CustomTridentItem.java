package com.example.myweaponsmod.item;

import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.TieredItem;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap;


public class CustomTridentItem extends TridentItem {
    private final float attackDamage;

    public CustomTridentItem(float attackDamage, Item.Properties properties) {
        super(properties);
        this.attackDamage = attackDamage;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Don't call super.hurtEnemy() because it does the default 8 damage
        if (attacker instanceof Player player) {
            target.hurt(DamageSource.playerAttack(player), attackDamage);
        } else {
            target.hurt(DamageSource.mobAttack(attacker), attackDamage);
        }
        // Damage the item durability
        stack.hurtAndBreak(1, attacker, (e) -> e.broadcastBreakEvent(attacker.getUsedItemHand()));
        return true;
    }
    
    @Override
    public Multimap<net.minecraft.world.entity.ai.attributes.Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAINHAND) {
            ImmutableMultimap.Builder<net.minecraft.world.entity.ai.attributes.Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
            builder.put(Attributes.ATTACK_DAMAGE,
                new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", attackDamage, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED,
                new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", -2.9F, AttributeModifier.Operation.ADDITION)); // same as vanilla trident
            return builder.build();
        }

        return super.getDefaultAttributeModifiers(slot);
    }

}
