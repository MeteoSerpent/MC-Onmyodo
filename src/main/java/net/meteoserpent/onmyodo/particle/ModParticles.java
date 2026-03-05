package net.meteoserpent.onmyodo.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.meteoserpent.onmyodo.MCOnmyodo;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {

    public static final SimpleParticleType FIRE_SIGIL_PARTICLE =
            registerParticle("fire_sigil_particle", FabricParticleTypes.simple());

    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MCOnmyodo.MOD_ID, name), particleType);
    }

    public static void registerParticles() {
        MCOnmyodo.LOGGER.info("Registering Particles for "+MCOnmyodo.MOD_ID);
    }
}
