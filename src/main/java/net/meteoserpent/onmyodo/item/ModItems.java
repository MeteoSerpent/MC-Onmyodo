package net.meteoserpent.onmyodo.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.meteoserpent.onmyodo.MCOnmyodo;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item BLANK_SIGIL = registerItem("blank_sigil", new Item(new Item.Settings()));
    public static final Item FIRE_SIGIL = registerItem("fire_sigil", new Item(new Item.Settings()));
    public static final Item ICE_SIGIL = registerItem("ice_sigil", new Item(new Item.Settings()));
    public static final Item POISON_SIGIL = registerItem("poison_sigil", new Item(new Item.Settings()));
    public static final Item EARTH_SIGIL = registerItem("earth_sigil", new Item(new Item.Settings()));
    public static final Item WARD_SIGIL = registerItem("ward_sigil", new Item(new Item.Settings()));
    public static final Item SHIKIGAMI_SIGIL = registerItem("shikigami_sigil", new Item(new Item.Settings()));
    public static final Item EXPLOSION_SIGIL = registerItem("explosion_sigil", new Item(new Item.Settings()));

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
            fabricItemGroupEntries.add(EXPLOSION_SIGIL);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(WARD_SIGIL);
        });
    }
}
