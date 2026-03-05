package net.meteoserpent.onmyodo.entity.client;

import net.meteoserpent.onmyodo.entity.projectile.ElementSigilEntity;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class ElementSigilProjectileRenderer extends FlyingItemEntityRenderer<ElementSigilEntity> {

    public ElementSigilProjectileRenderer(EntityRendererFactory.Context context) {
        this(context, 1.0F, false);
    }

    public ElementSigilProjectileRenderer(EntityRendererFactory.Context ctx, float scale, boolean lit) {
        super(ctx, scale, lit);
    }

    @Override
    public boolean shouldRender(ElementSigilEntity entity, Frustum frustum, double x, double y, double z) {
        return false;
    }
}
