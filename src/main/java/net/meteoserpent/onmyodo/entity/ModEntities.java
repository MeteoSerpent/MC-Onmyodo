package net.meteoserpent.onmyodo.entity;

import net.meteoserpent.onmyodo.MCOnmyodo;
import net.meteoserpent.onmyodo.entity.projectile.ElementSigilEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<ElementSigilEntity> FIRE_SIGIL = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(MCOnmyodo.MOD_ID, "fire_sigil"),
            EntityType.Builder.<ElementSigilEntity>create(ElementSigilEntity::new, SpawnGroup.MISC)
                    .dimensions(0.5f, 0.5f)
                    .build());

    public static void registerModEntites() {
        MCOnmyodo.LOGGER.info("Registering Mod Entities for "+ MCOnmyodo.MOD_ID);
    }
}
