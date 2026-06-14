package com.war.entity;


import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;


public class Wind extends Projectile {

    private int life = 0;
    private boolean isDiscard;
    private static Boolean HIT_FLAG = false;

    public Wind(EntityType<? extends Wind> type, Level level) {
        super(type, level);
        HIT_FLAG = false;
    }

    private static final EntityDataAccessor<Integer> DATA_WIND_LEVEL =
            SynchedEntityData.defineId(Wind.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        // 3. 使用 builder.define 注册数据
        builder.define(DATA_WIND_LEVEL, 0); // 0 是默认值
    }

    @Override
    public void tick(){
        super.tick();
        this.hit();

        boolean bl = !this.isNoPhysics();// 检查此箭矢是否禁用了物理（碰撞）
        Vec3 vec3 = this.getDeltaMovement();
        BlockPos blockPos = this.blockPosition();// 获取箭矢当前所在的方块坐标
        BlockState blockState = this.level().getBlockState(blockPos);// 获取箭矢所在方块的状态

        this.tickDespawn();

        if(this.isDiscard){
            this.discard();
        }

        if (HIT_FLAG) {
            // 生成粒子效果
            this.makeParticle();
            this.isDiscard = true;
        }

        if (!blockState.isAir() && bl){// 如果当前位置不是空气，并且启用了物理...
            VoxelShape voxelShape = blockState.getCollisionShape(this.level(), blockPos); // 获取该方块的碰撞形状
            if (!voxelShape.isEmpty()) { // 如果该方块有碰撞形状（不为空）...

                Vec3 vec32 = this.position(); // 获取箭矢当前位置

                for (AABB aABB : voxelShape.toAabbs()) { // 遍历该方块的所有碰撞箱（AABB）。
                    if (aABB.move(blockPos).contains(vec32)) { // 检查箭矢位置是否在任意一个碰撞箱内。
                        this.makeParticle();
                        this.isDiscard = true;
                    }
                }
            }
        }
        if(this.isInWater()){
            this.makeParticle();
            this.isDiscard = true;

        }else{
            Vec3 vec33 = this.position(); // 获取当前位置。
            this.setPos(vec33.add(vec3));
        }

    }

    protected void hit(){

        // 获取当前实体的碰撞箱
        AABB aabb = this.getBoundingBox();

        // 查找周围实体
        // 使用 getEntities 而不是 getEntitiesOfClass，因为 Projectile 可以击中任何实体（包括掉落物、船等）
        List<Entity> list = this.level().getEntities(this, aabb, Entity::isPickable);

        if (!list.isEmpty()) {
            // 我们只处理第一个碰到的实体
            Entity target = list.get(0);

            // 防止打到自己（如果是自己发射的）
            if (target != this.getOwner()) {
                // 这一步是为了骗过 onHitEntity，让它以为这是物理引擎自动检测到的
                EntityHitResult hitResult = new EntityHitResult(target);

                // 手动调用 onHitEntity
                this.onHitEntity(hitResult);
                // 【关键修改】伤害成功后，设置标记为 true
                // 这个操作会触发数据同步，客户端会立刻收到通知
                HIT_FLAG = true;
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {

        System.out.println("Wind 击中了实体: " + entityHitResult.getEntity().getName());

        super.onHitEntity(entityHitResult); // 通常不需要调用 super，除非你想保留父类逻辑

        if (this.level() instanceof ServerLevel serverLevel) {
            // 获取被击中的实体
            Entity entity = entityHitResult.getEntity();

            LivingEntity attacker = this.getOwner() instanceof LivingEntity livingEntity ? livingEntity : null;

            // 设置最后伤害来源（用于仇恨机制，让生物攻击打它的人）
            if (attacker != null) {
                attacker.setLastHurtMob(entity);
            }

            LivingEntity livingEntity2 = this.getOwner() instanceof LivingEntity livingEntity ? livingEntity : null;
            if (livingEntity2 != null) {
                livingEntity2.setLastHurtMob(entity);
            }

            // 获取伤害来源：这是一个抛射物伤害，由这个 Wind 实体造成
            DamageSource damageSource = this.damageSources().windCharge(this, livingEntity2);

            final float FIXED_DAMAGE = 6.0F;
            if (entity.hurtServer(serverLevel, damageSource, FIXED_DAMAGE) && entity instanceof LivingEntity livingEntity3) {
                EnchantmentHelper.doPostAttackEffects(serverLevel, livingEntity3, damageSource);
            }

        }
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        // 确保不击中自己（如果是自己发射的）
        if (entity == this.getOwner()) {
            return false;
        }
        // 其他情况允许击中
        return super.canHitEntity(entity);
    }


    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }


    public boolean isNoPhysics() {
        return !this.level().isClientSide ? this.noPhysics : (this.entityData.get(DATA_WIND_LEVEL) & 2) != 0;
    }

    protected void tickDespawn() {
        this.life++;
        if (this.life >= 1200) {
            this.discard();
        }
    }

    protected void makeParticle(){

        Vec3 pos = this.position();

        if (this.level().isClientSide) {

            this.level().addParticle(
                    ParticleTypes.EXPLOSION,
                    pos.x, pos.y + 0.1, pos.z,
                    // 给一点随机速度，让粒子散开
                    (Math.random() - 0.5) * 0.2,
                    (Math.random() - 0.5) * 0.2,
                    (Math.random() - 0.5) * 0.2
            );

            System.out.println(654);
        }
    }


}
