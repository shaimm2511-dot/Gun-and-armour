package com.gunarmor;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.AbstractArrowEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.util.*;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;

public class PistolItem extends Item {
    public PistolItem(Properties properties) { super(properties); }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack gun = player.getItemInHand(hand);
        ItemStack ammo = ItemStack.EMPTY;
        for (int i = 0; i < player.inventory.getContainerSize(); i++) {
            ItemStack s = player.inventory.getItem(i);
            if (s.getItem() == ModItems.BULLET.get()) { ammo = s; break; }
        }
        if (ammo.isEmpty() && !player.abilities.instabuild) return ActionResult.fail(gun);

        if (!world.isClientSide) {
            ArrowEntity shot = new ArrowEntity(world, player);
            shot.shootFromRotation(player, player.xRot, player.yRot, 0.0F, 4.0F, 0.5F);
            shot.setBaseDamage(2.0D);
            shot.pickup = AbstractArrowEntity.PickupStatus.DISALLOWED;
            world.addFreshEntity(shot);
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.4F, 2.0F);
            Vector3d look = player.getLookAngle();
            ((ServerWorld) world).sendParticles(ParticleTypes.SMOKE,
                    player.getX() + look.x, player.getEyeY() - 0.15 + look.y, player.getZ() + look.z,
                    8, 0.05, 0.05, 0.05, 0.01);
            if (!player.abilities.instabuild) ammo.shrink(1);
            gun.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        if (world.isClientSide) player.xRot -= 3.0F; // recoil
        player.getCooldowns().addCooldown(this, 10);
        return ActionResult.success(gun);
    }
}
