/*
 * [去混淆] 原类: a.a.a.a.a.a.L
 * [去混淆] 新类: mx.addon.event.ItemEntityEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

import net.minecraft.world.entity.projectile.FireworkRocketEntity;

public class ItemEntityEvent extends mx.addon.event.Event {

    public static final ItemEntityEvent U = new ItemEntityEvent();

    private FireworkRocketEntity V;

    public static ItemEntityEvent ab(FireworkRocketEntity entity) {
        U.V = entity;
        U.r(false);
        return U;
    }

    private ItemEntityEvent() {
    }

    public FireworkRocketEntity ac() {
        return this.V;
    }
}
