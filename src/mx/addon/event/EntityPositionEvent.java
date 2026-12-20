/*
 * [去混淆] 原类: a.a.a.a.a.a.K
 * [去混淆] 新类: mx.addon.event.EntityPositionEvent
 * [去混淆] 运行语义名: EntityPositionEvent（event；依据: LivingEntityMixin fires with entity, x/y/z, yaw/pitch and lerp flag）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.LivingEntity;

public class EntityPositionEvent {

    private long h;

    private double d;

    private double e;

    private float g;

    private static final EntityPositionEvent a = new EntityPositionEvent();

    private LivingEntity b;

    private double c;

    private float f;

    public long h() {
        return this.h;
    }

    public float g() {
        return this.g;
    }

    private EntityPositionEvent() {
    }

    public float f() {
        return this.f;
    }

    public static EntityPositionEvent a(LivingEntity entity, double x, double y, double z, float yRot, float xRot, long lastLerp) {
        a.b = entity;
        a.c = x;
        a.d = y;
        a.e = z;
        a.f = yRot;
        a.g = xRot;
        a.h = lastLerp;
        return a;
    }

    public double b() {
        return this.c;
    }

    public double c() {
        return this.d;
    }

    public LivingEntity e() {
        return this.b;
    }

    public double d() {
        return this.e;
    }
}
