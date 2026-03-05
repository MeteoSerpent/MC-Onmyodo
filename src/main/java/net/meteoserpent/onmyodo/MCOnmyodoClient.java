package net.meteoserpent.onmyodo;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.meteoserpent.onmyodo.entity.ModEntities;
import net.meteoserpent.onmyodo.entity.client.ElementSigilProjectileRenderer;
import net.meteoserpent.onmyodo.particle.FireSigilParticle;
import net.meteoserpent.onmyodo.particle.ModParticles;


public class MCOnmyodoClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.FIRE_SIGIL, ElementSigilProjectileRenderer::new);

        ParticleFactoryRegistry.getInstance().register(ModParticles.FIRE_SIGIL_PARTICLE, FireSigilParticle.Factory::new);
    }
}
