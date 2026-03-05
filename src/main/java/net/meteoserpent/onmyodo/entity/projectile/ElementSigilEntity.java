package net.meteoserpent.onmyodo.entity.projectile;

import net.meteoserpent.onmyodo.entity.ModEntities;
import net.meteoserpent.onmyodo.item.ModItems;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.function.Consumer;

public class ElementSigilEntity extends ProjectileEntity implements FlyingItemEntity {

    private World world;
    private Vec3d startPos;
    private Consumer<LivingEntity> effect;
    private ParticleEffect particle;

    public ElementSigilEntity(EntityType<? extends ProjectileEntity> entityType, World world) {
        super(entityType, world);
        this.world = world;
    }

    public ElementSigilEntity(World world, Vec3d startPos) {
        this(ModEntities.FIRE_SIGIL, world);
        this.setPosition(startPos);
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity entity = entityHitResult.getEntity();
        if (entity instanceof LivingEntity livingEntity) {
            livingEntity.damage(this.getDamageSources().thrown(this, this.getOwner()), 4);
            doEffect(livingEntity);
        }


        if (!this.getWorld().isClient()) {
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    private void doEffect(LivingEntity entity) {
        if (effect != null) effect.accept(entity);
    }

    public void setEffect(Consumer<LivingEntity> effect) {
        this.effect = effect;
    }

    public void setParticle(ParticleEffect particle) {
        this.particle = particle;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
    }


    @Override
    public void tick() {
        super.tick();
        Vec3d velocity = this.getVelocity();
        Vec3d vec = velocity.normalize();
        double d = this.getX() + velocity.x;
        double e = this.getY() + velocity.y;
        double f = this.getZ() + velocity.z;

        if (this.startPos == null) {
            this.startPos = getPos();
        }
        if (this.world != null) {
            if (this.world.isClient()) {
                this.world.addParticle(this.particle, this.getX(), this.getY(), this.getZ(), vec.x,
                        vec.y, vec.z);
            }
        }


        Vec3d newPos = new Vec3d(d, e, f);

        // Check for entity collisions along the movement path
        EntityHitResult hitResult = ProjectileUtil.getEntityCollision(
                this.getWorld(),
                this,
                this.getPos(),
                newPos,
                this.getBoundingBox().stretch(velocity).expand(1.0D),
                (entity) -> !entity.isSpectator() && entity.isAlive() && entity != this.getOwner() && entity instanceof LivingEntity
        );

        if (hitResult != null) {
            this.onEntityHit(hitResult);
        }

        this.setPosition(newPos);

        if (this.startPos.distanceTo(this.getPos()) > 4.0f) {
            this.discard();
        }


    }

    @Override
    public ItemStack getStack() {
        return new ItemStack(ModItems.FIRE_SIGIL);
    }
}
