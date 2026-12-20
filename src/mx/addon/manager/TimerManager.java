/*
 * [去混淆] 原类: a.a.a.c.a.p
 * [去混淆] 新类: mx.addon.manager.TimerManager
 * [去混淆] 角色: TimerManager - 全局计时倍率 get/set
 */
package mx.addon.manager;

public class TimerManager {

    public float a = 1.0F;

    public float b;

    public void c() {
        if (this.b != this.e()) {
            this.b();
        }
    }

    public float d() {
        return this.a;
    }

    public void a(float factor) {
        if (factor < 0.1F) {
            factor = 0.1F;
        }
        this.a = factor;
    }

    public void b() {
        this.b = this.a = this.e();
    }

    public float e() {
        return mx.addon.module.Timer.AQ.bb() ? (mx.addon.module.Timer.AQ.AR.p() ? mx.addon.module.Timer.AQ.AS.P() : mx.addon.module.Timer.AQ.hd.P()) : 1.0F;
    }
}
