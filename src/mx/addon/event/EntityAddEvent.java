/*
 * [去混淆] 原类: a.a.a.a.a.a.n
 * [去混淆] 新类: mx.addon.event.EntityAddEvent
 * [去混淆] 运行语义名: EntityAddEvent（event；依据: ClientLevelMixin addEntity HEAD cancellable event with Entity）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class EntityAddEvent extends mx.addon.event.Event {

    private static final EntityAddEvent s = new EntityAddEvent();

    private Entity h;

    public static EntityAddEvent v(Entity entity) {
        s.h = entity;
        s.r(false);
        return s;
    }

    private EntityAddEvent() {
    }

    public Entity h() {
        return this.h;
    }
}
