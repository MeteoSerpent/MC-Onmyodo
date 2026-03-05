package net.meteoserpent.onmyodo.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.meteoserpent.onmyodo.MCOnmyodo;
import net.meteoserpent.onmyodo.item.custom.sigils.ElementSigilItem;
import net.meteoserpent.onmyodo.item.custom.sigils.SigilItem;
import net.meteoserpent.onmyodo.particle.ModParticles;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item BLANK_SIGIL = registerItem("blank_sigil", new Item(new Item.Settings()));
    public static final Item FIRE_SIGIL = registerItem("fire_sigil",
            new ElementSigilItem(new Item.Settings())
                    .setSound(SoundEvents.ITEM_FIRECHARGE_USE)
                    .setEffect(entity -> entity.setOnFireForTicks(80))
                    .setParticle(ModParticles.FIRE_SIGIL_PARTICLE));
    public static final Item ICE_SIGIL = registerItem("ice_sigil",
            new ElementSigilItem(new Item.Settings())
                    .setSound(SoundEvents.BLOCK_GLASS_BREAK, 0.5f)
                    .setEffect(entity -> {
                        entity.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
                        entity.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 100, 1));
                    })
                    .setParticle(ParticleTypes.SNOWFLAKE));
    public static final Item POISON_SIGIL = registerItem("poison_sigil",
            new ElementSigilItem(new Item.Settings())
                    .setSound(SoundEvents.ITEM_BOTTLE_EMPTY, 1.5f)
                    .setEffect(entity -> entity.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 200))));
    public static final Item EARTH_SIGIL = registerItem("earth_sigil",
            new ElementSigilItem(new Item.Settings()));
    public static final Item METAL_SIGIL = registerItem("metal_sigil",
            new ElementSigilItem(new Item.Settings())
                    .setSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 1.5f)
                    .setEffect(livingEntity -> livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 100))));
    public static final Item WARD_SIGIL = registerItem("ward_sigil",
            new SigilItem(new Item.Settings()));
    public static final Item SHIKIGAMI_SIGIL = registerItem("shikigami_sigil",
            new SigilItem(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MCOnmyodo.MOD_ID, name), item);
    }

    public static void registerModItems() {
        MCOnmyodo.LOGGER.info("Registering Mod Items for " + MCOnmyodo.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(BLANK_SIGIL);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(FIRE_SIGIL);
            fabricItemGroupEntries.add(ICE_SIGIL);
            fabricItemGroupEntries.add(POISON_SIGIL);
            fabricItemGroupEntries.add(EARTH_SIGIL);
            fabricItemGroupEntries.add(SHIKIGAMI_SIGIL);
            fabricItemGroupEntries.add(METAL_SIGIL);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(WARD_SIGIL);
        });
    }
}
