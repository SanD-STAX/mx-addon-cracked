/*
 * [去混淆] 原类: a.a.a.a.a.a.e
 * [去混淆] 新类: mx.addon.event.EntityRenderEvent
 * [去混淆] 运行语义名: EntityRenderEvent（event；依据: EntityRenderDispatcherMixin fires with Entity）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class EntityRenderEvent extends mx.addon.event.Event {

    private static final EntityRenderEvent g = new EntityRenderEvent();

    private Entity h;

    public static EntityRenderEvent g(Entity entity) {
        g.h = entity;
        g.r(false);
        return g;
    }

    private EntityRenderEvent() {
    }

    public Entity h() {
        return this.h;
    }
}
