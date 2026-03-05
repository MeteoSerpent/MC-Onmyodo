package net.meteoserpent.onmyodo.item.custom.sigils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SigilItem extends Item {
    public SigilItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getMainHandStack();
        if (!world.isClient()) {
            this.effect(itemStack, world, user);

            if (!user.isCreative() && !user.isSpectator()) {
                itemStack.decrement(1);
            }
            return TypedActionResult.success(itemStack);
        }
        return TypedActionResult.pass(itemStack);
    }

    public void effect(ItemStack itemStack, World world, PlayerEntity user) {
    }
}
