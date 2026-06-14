package com.war.skill;

import com.war.entity.Wind;
import com.war.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class WindSwordSkill {

    public static InteractionResult skill(Level level, Player player){
        //  获取玩家的位置和视线方向
        Vec3 playerEyePos = player.getEyePosition(1.0f); // 获取玩家眼睛的位置
        Vec3 lookVec = player.getLookAngle(); // 获取玩家的视线向量 (x, y, z)

        //  计算玩家眼前的生成点 (稍微偏移，避免卡在方块里)
        Vec3 spawnPos = playerEyePos.add(lookVec.scale(2.0));

        if (level.isClientSide) {
            for (int i = 0; i < 5; i++) {
                level.addParticle(
                        ParticleTypes.CLOUD,
                        spawnPos.x, spawnPos.y, spawnPos.z,
                        // 给一点随机速度，让粒子散开
                        (Math.random() - 0.5) * 0.2,
                        (Math.random() - 0.5) * 0.2,
                        (Math.random() - 0.5) * 0.2
                );
            }

        }

        // 生成风实体
        Wind wind = new Wind(ModEntities.WIND, level);
        wind.setOwner(player);
        wind.setPos(spawnPos.x, spawnPos.y-0.14, spawnPos.z);

        // 给风实体设置初始速度 (让它像箭一样飞出去)
        // 这里的 1.5 是发射的力度/速度系数
        double speedMultiplier = 1.5;
        Vec3 motion = lookVec.scale(speedMultiplier);
        wind.setDeltaMovement(motion);

        // 关键：让实体面向移动方向
        // 计算 Yaw (左右旋转角) 和 Pitch (上下俯仰角)
        double dx = motion.x();
        double dy = motion.y();
        double dz = motion.z();

        // 计算 Yaw: 使用 atan2 处理 X 和 Z 轴
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90f;

        // 计算 Pitch: 计算垂直角度
        // 注意：Minecraft 的 Pitch 计算方式比较特殊，0度是水平，90度是向下
        float pitch = -(float) Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

        // 应用旋转到实体
        wind.setYRot(yaw);      // 设置水平朝向
        wind.setXRot(pitch);   // 设置垂直朝向 (通常需要取反)

        // 将实体加入世界
        level.addFreshEntity(wind);

        return InteractionResult.SUCCESS;
    }
}
