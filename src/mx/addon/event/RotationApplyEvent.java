/*
 * [去混淆] 原类: a.a.a.a.a.a.W
 * [去混淆] 新类: mx.addon.event.RotationApplyEvent
 * [去混淆] 运行语义名: RotationApplyEvent（event；依据: RotationMathManager fires mutable yaw/pitch rotation update）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class RotationApplyEvent {

    private float b;

    private static final RotationApplyEvent a = new RotationApplyEvent();

    private boolean d;

    private float c;

    public void e(float pitch) {
        this.d = true;
        this.i(pitch);
    }

    public void h(float yaw) {
        this.b = yaw;
    }

    public void g(float yaw, float pitch) {
        this.c(yaw);
        this.e(pitch);
    }

    public void i(float pitch) {
        this.c = pitch;
    }

    public boolean f() {
        return this.d;
    }

    public void c(float yaw) {
        this.d = true;
        this.h(yaw);
    }

    private RotationApplyEvent() {
    }

    public static RotationApplyEvent a(float yaw, float pitch) {
        a.b = yaw;
        a.c = pitch;
        a.d = false;
        return a;
    }

    public float d() {
        return this.c;
    }

    public float b() {
        return this.b;
    }
}
