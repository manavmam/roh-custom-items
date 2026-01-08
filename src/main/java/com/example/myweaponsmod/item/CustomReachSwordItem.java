package com.example.myweaponsmod.item;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;

import java.util.List;

public class CustomReachSwordItem extends SwordItem {
    private final double reachDistance;

    public CustomReachSwordItem(Tier tier, int attackDamageModifier, float attackSpeedModifier, double reachDistance, Item.Properties properties) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.reachDistance = reachDistance;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            Vec3 eyePos = player.getEyePosition(1.0f);
            Vec3 lookVec = player.getLookAngle();
            Vec3 reachVec = eyePos.add(lookVec.scale(reachDistance));

            AABB aabb = player.getBoundingBox().expandTowards(lookVec.scale(reachDistance)).inflate(1.0);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb, e -> e != player && e.isAlive());

            LivingEntity closest = null;
            double closestDistance = reachDistance * reachDistance;

            for (LivingEntity target : entities) {
                AABB targetAABB = target.getBoundingBox().inflate(0.3);
                if (targetAABB.clip(eyePos, reachVec).isPresent()) {
                    double distSq = player.distanceToSqr(target);
                    if (distSq < closestDistance) {
                        closest = target;
                        closestDistance = distSq;
                    }
                }
            }

            if (closest != null) {
                closest.hurt(DamageSource.playerAttack(player), this.getDamage());
                player.getCooldowns().addCooldown(this, 10); // cooldown (10 ticks = 0.5 sec)
                player.swing(hand, true);
            }
        }

        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }
}
