/*
 * [去混淆] 原类: a.a.a.a.a.a.z
 * [去混淆] 新类: mx.addon.event.EntityAddedEvent
 * [去混淆] 运行语义名: EntityAddedEvent（event；依据: ClientLevelMixin addEntity TAIL event with Entity）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class EntityAddedEvent {

    private static final EntityAddedEvent a = new EntityAddedEvent();

    private Entity b;

    public static EntityAddedEvent a(Entity player) {
        a.b = player;
        return a;
    }

    private EntityAddedEvent() {
    }

    public Entity b() {
        return this.b;
    }
}
