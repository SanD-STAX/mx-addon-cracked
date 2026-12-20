/*
 * [去混淆] 原类: a.a.a.a.a.a.G
 * [去混淆] 新类: mx.addon.event.EntityTickEvent
 * [去混淆] 运行语义名: EntityTickEvent（event；依据: ClientLevelMixin tickEntity HEAD cancellable event with Entity）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class EntityTickEvent extends mx.addon.event.Event {

    private static final EntityTickEvent O = new EntityTickEvent();

    private Entity h;

    public static EntityTickEvent X(Entity entity) {
        O.h = entity;
        O.r(false);
        return O;
    }

    private EntityTickEvent() {
    }

    public Entity h() {
        return this.h;
    }
}
