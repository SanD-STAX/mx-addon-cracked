/*
 * [去混淆] 原类: a.a.a.a.a.a.aa
 * [去混淆] 新类: mx.addon.event.RotationRequestEvent
 * [去混淆] 运行语义名: RotationRequestEvent（event；依据: RotationMathManager request carrying yaw/pitch/speed/priority or Vec3 target）
 * [去混淆] 角色: 事件对象（MovementEvent）
 */
package mx.addon.event;

import net.minecraft.world.phys.Vec3;

public class RotationRequestEvent {

    private float g;

    private float d;

    private float e;

    private static final RotationRequestEvent a = new RotationRequestEvent();

    public float b;

    private Vec3 c;

    private boolean f;

    public void h(float yaw, float pitch, float speed, float priority) {
        if (priority >= this.b) {
            this.f = true;
            this.b = priority;
            this.d = yaw;
            this.e = pitch;
            this.g = speed;
        }
    }

    public void g(Vec3 target, float speed, float priority) {
        if (priority >= this.b) {
            this.f = false;
            this.b = priority;
            this.c = target;
            this.g = speed;
        }
    }

    private RotationRequestEvent() {
    }

    public float f() {
        return this.e;
    }

    public static RotationRequestEvent a() {
        a.b = 0.0F;
        a.c = null;
        a.d = 0.0F;
        a.e = 0.0F;
        a.f = false;
        a.g = 0.0F;
        return a;
    }

    public Vec3 b() {
        return this.c;
    }

    public float c() {
        return this.g;
    }

    public float e() {
        return this.d;
    }

    public boolean d() {
        return this.f;
    }
}
