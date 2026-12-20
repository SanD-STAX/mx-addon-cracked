/*
 * [去混淆] 原类: a.a.a.a.a.a.A
 * [去混淆] 新类: mx.addon.event.EntityVelocityEvent
 * [去混淆] 运行语义名: EntityVelocityEvent（event；依据: ClientPacketListenerMixin velocity/explosion hook with x/y/z and explosion flag）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.Entity;

public class EntityVelocityEvent extends mx.addon.event.Event {

    private boolean K;

    private double H;

    private double I;

    private Entity h;

    private double J;

    private static final EntityVelocityEvent G = new EntityVelocityEvent();

    public double L() {
        return this.I;
    }

    public Entity h() {
        return this.h;
    }

    public boolean R() {
        return this.K;
    }

    public double M() {
        return this.J;
    }

    public void O(double y) {
        this.I = y;
    }

    public void Q(Entity entity) {
        this.h = entity;
    }

    public void N(double x) {
        this.H = x;
    }

    public void P(double z) {
        this.J = z;
    }

    public static EntityVelocityEvent J(Entity entity, double x, double y, double z, boolean explosion) {
        G.h = entity;
        G.H = x;
        G.I = y;
        G.J = z;
        G.K = explosion;
        G.r(false);
        return G;
    }

    public double K() {
        return this.H;
    }

    private EntityVelocityEvent() {
    }
}
