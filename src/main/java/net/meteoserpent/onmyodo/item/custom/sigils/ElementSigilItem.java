package net.meteoserpent.onmyodo.item.custom.sigils;

import net.meteoserpent.onmyodo.entity.projectile.ElementSigilEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.function.Consumer;

public class ElementSigilItem extends SigilItem{
    private SoundEvent sound;
    private Consumer<LivingEntity> projEffect;
    private float pitch;
    private ParticleEffect particle;

    public ElementSigilItem(Settings settings) {
        super(settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
    }

    public static Vec3d dirFromYawPitch(double yawDeg, double pitchDeg) {
        double yaw = Math.toRadians(yawDeg);
        double pitch = Math.toRadians(pitchDeg);

        double x = -Math.sin(yaw) * Math.cos(pitch);
        double y = -Math.sin(pitch);
        double z =  Math.cos(yaw) * Math.cos(pitch);

        return new Vec3d(x, y, z);
    }

    private void playSound(World world, PlayerEntity user) {
        world.playSound(null, user.getX(), user.getY(), user.getZ(), sound, SoundCategory.NEUTRAL, 0.5f, pitch);

    }

    public ElementSigilItem setSound(SoundEvent sound) {
        this.sound = sound;
        this.pitch = 1.0f;
        return this;
    }

    public ElementSigilItem setSound(SoundEvent sound, float pitch) {
        this.sound = sound;
        this.pitch = pitch;
        return this;
    }

    @Override
    public void effect(ItemStack itemStack, World world, PlayerEntity user) {
        playSound(world, user);
        for (int i = 0; i < 20; i++) {
            Vec3d dir = user.getRotationVec(1.0f).add(new Vec3d(getRandom(world), getRandom(world), getRandom(world)));

            ElementSigilEntity proj = new ElementSigilEntity(world, user.getEyePos().add(user.getRotationVec(1.0f)));
            proj.setOwner(user);
            proj.setVelocity(dir);
            proj.setEffect(this.projEffect);
            proj.setParticle(this.particle);
            world.spawnEntity(proj);
        }
    }

    private double getRandom(World world) {
        double factor = 1;

        return (world.random.nextDouble()*factor)-(factor/2);
    }

    public ElementSigilItem setEffect(Consumer<LivingEntity> projEffect) {
        this.projEffect = projEffect;
        return this;
    }

    public ElementSigilItem setParticle(ParticleEffect particle) {
        this.particle = particle;
        return this;
    }
}
