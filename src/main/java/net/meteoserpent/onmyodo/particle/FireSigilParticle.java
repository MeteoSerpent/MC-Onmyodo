package net.meteoserpent.onmyodo.particle;

import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class FireSigilParticle extends SpriteBillboardParticle {
    public FireSigilParticle(ClientWorld clientWorld, double x, double y, double z,
                             SpriteProvider spriteProvider, double xSped, double ySped, double zSped) {
        super(clientWorld, x, y, z, xSped, ySped, zSped);

        this.velocityMultiplier = 0.8f;
        this.maxAge = 5;
        this.setSpriteForAge(spriteProvider);
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Factory implements ParticleFactory<SimpleParticleType>{
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }


        @Override
        public @Nullable Particle createParticle(SimpleParticleType parameters, ClientWorld world, double x, double y, double z,
                                                 double velocityX, double velocityY, double velocityZ) {
            return new FireSigilParticle(world, x, y, z, this.spriteProvider, velocityX, velocityY, velocityZ);
        }
    }
}
