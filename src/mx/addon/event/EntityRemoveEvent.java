/*
 * [去混淆] 原类: a.a.a.a.a.a.o
 * [去混淆] 新类: mx.addon.event.EntityRemoveEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;

public class EntityRemoveEvent {

    private Entity b;

    private RemovalReason c;

    public static final EntityRemoveEvent a = new EntityRemoveEvent();

    public Entity b() {
        return this.b;
    }

    public RemovalReason c() {
        return this.c;
    }

    public static EntityRemoveEvent a(Entity entity, RemovalReason removalReason) {
        a.b = entity;
        a.c = removalReason;
        return a;
    }

    private EntityRemoveEvent() {
    }
}
