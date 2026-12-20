/*
 * [去混淆] 原类: a.a.a.b.a.a.i.d
 * [去混淆] 新类: mx.addon.module.ClientSettingAnimator
 * [去混淆] 运行语义名: ClientSettingAnimator（module；依据: ClientSetting helper with CooldownTimer/EasingAnimator and banner scroll state）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class ClientSettingAnimator {
    // [field-restore] restored from original class
    mx.addon.module.ClientSetting g;


    public final int d;

    public double e;

    public final mx.addon.math.CooldownTimer a;

    public final mx.addon.math.EasingAnimator b;

    public final mx.addon.math.EasingAnimator c;

    public String f;

    static {
        NativeLoader.___(73, ClientSettingAnimator.class);
        NativeRegistration.___73_00(ClientSettingAnimator.class);
    }

    public double b() {
        return this.a.b() > this.g.XN.Q() ? 1.0 - this.b.a(1.0, this.g.XM.Q(), (mx.addon.math.EasingFunction) this.g.XE.al()) : 1.0;
    }

    public double c() {
        return (1.0 - this.c.a(1.0, 300L, (mx.addon.math.EasingFunction) this.g.XE.al())) * 20.0 * (this.g.XK.aq(BannerStack.kJ) ? -1 : 1);
    }

    public void a(int index, int yOffset) {
        this.e = this.e + (index * yOffset - this.e) * 0.3;
    }

    public boolean d() {
        long var1 = this.a.b();
        long var3 = this.g.XN.Q();
        long var5 = this.g.XM.Q();
        return var1 >= var3 + var5;
    }

    public ClientSettingAnimator(final ClientSetting param1, String message, int id) {
        this.g = param1;
        this.a = new mx.addon.math.CooldownTimer();
        this.b = new mx.addon.math.EasingAnimator();
        this.c = new mx.addon.math.EasingAnimator();
        this.e = 0.0;
        this.f = message;
        this.d = id;
        this.a.a();
    }
}
