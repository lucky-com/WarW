package com.war.item;



import com.war.skill.Power;
import com.war.skill.WindSwordSkill;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


public class WindSword extends Item {
    public WindSword(Properties properties) {
        super(properties);
    }

    public Power POWER = new Power(200F);

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel serverLevel, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
        // 只有当这个物品在主手时才执行

        if (entity instanceof Player && equipmentSlot == EquipmentSlot.MAINHAND) {
            // 执行你的逻辑，比如每刻更新状态、播放粒子等
            POWER.setPower(POWER.getPower() + 0.6);



        }
    }

    public static boolean isNoPower = false;


    public @NotNull InteractionResult use(Level level, Player player, InteractionHand interactionHand){


        if(POWER.getPower()>40){
            if(!level.isClientSide)
                POWER.setPower(POWER.getPower()-40);

            ItemStack itemStack = player.getItemInHand(interactionHand);
            player.getCooldowns().addCooldown(itemStack,40);
            player.swing(interactionHand);
            return WindSwordSkill.skill(level,player);
        }else{
            isNoPower = true;
            System.out.println("能量不足");
        }


        return InteractionResult.SUCCESS;
    }

}
