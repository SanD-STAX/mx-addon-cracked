/*
 * [去混淆] 原类: a.a.a.a.a.a.R
 * [去混淆] 新类: mx.addon.event.TimerEvent
 * [去混淆] 运行语义名: TimerEvent（event；依据: DeltaTrackerTimerMixin beginRenderTick event controlling timer speed）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class TimerEvent extends mx.addon.event.Event {

    private float aa;

    private boolean ab;

    private static final TimerEvent Z = new TimerEvent();

    public float ah() {
        return this.aa;
    }

    public void ai(float timer) {
        this.ab = true;
        this.aa = timer;
    }

    public static TimerEvent ag() {
        Z.aa = 1.0F;
        Z.ab = false;
        Z.r(false);
        return Z;
    }

    public boolean aj() {
        return this.ab;
    }

    private TimerEvent() {
    }
}
