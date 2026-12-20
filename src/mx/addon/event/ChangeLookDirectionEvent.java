/*
 * [去混淆] 原类: a.a.a.a.a.a.i
 * [去混淆] 新类: mx.addon.event.ChangeLookDirectionEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class ChangeLookDirectionEvent extends mx.addon.event.Event {

    private Entity h;

    private static final ChangeLookDirectionEvent k = new ChangeLookDirectionEvent();

    private double m;

    private double l;

    public Entity h() {
        return this.h;
    }

    public double k() {
        return this.l;
    }

    public static ChangeLookDirectionEvent j(Entity entity, double cursorDeltaX, double cursorDeltaY) {
        k.h = entity;
        k.l = cursorDeltaX;
        k.m = cursorDeltaY;
        k.r(false);
        return k;
    }

    public double l() {
        return this.m;
    }

    private ChangeLookDirectionEvent() {
    }
}
