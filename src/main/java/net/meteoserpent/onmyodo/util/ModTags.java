package net.meteoserpent.onmyodo.util;

import net.meteoserpent.onmyodo.MCOnmyodo;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {
        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(MCOnmyodo.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> ICE_ITEMS = createTag("ice_items");
        public static final TagKey<Item> POSION_ITEMS = createTag("poison_items");
        public static final TagKey<Item> EARTH_ITEMS = createTag("earth_items");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(MCOnmyodo.MOD_ID, name));
        }
    }
}
