package net.tier1234.elemental_weaponry.powers.fire;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

public class FireBlastPower extends ElementalPower {

    @Override
    public ItemStack getIcon()  {
        return null;
        //TODO fix
        //        return new ItemStack(Items.FIRE_CHARGE);
    }
    @Override
    public String  getName() {
        return "Fire Blast";
    }
    @Override
    public int getCooldownTicks(){
        return 20 * 60;
    }

    @Override
    public ResourceLocation getIconLocation() {
        return null;
    }

    @Override
    public void onActivate(Player player) {
      /*  player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                ModEffects.FIRE_BLAST.get(),
                20 * 30,
                0,
                false, true, true
        ));*/

        player.displayClientMessage(
                Component.literal("§c§lFire Blast §r§7— 30s active"),
                true
        );
    }


    public static void shootFireball(Player player) {
        Level level = player.level();
        if (level.isClientSide()) return;

        Vec3 look   = player.getLookAngle();
        Vec3 origin = player.getEyePosition().add(look.scale(1.5));

        /*LargeFireball fireball = new LargeFireball(
                level,
                player,
                look.x, look.y, look.z,
                2
        );
        fireball.setPos(origin.x, origin.y, origin.z);*/
       // level.addFreshEntity(fireball);
    }
}