/*
 * [去混淆] 原类: a.a.a.b.a.a.g.C
 * [去混淆] 新类: mx.addon.module.SafeWalk
 * [去混淆] 真实模块名: SafeWalk
 * [去混淆] 角色: Movement 分类模块类（真实模块名: SafeWalk）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SafeWalk extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting legit = this.bA(new mx.addon.setting.BooleanSetting((String) "Legit", true));

    private final mx.addon.setting.BooleanSetting onlyInsideBlock = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyInsideBlock", false));

    public static SafeWalk Ay;

    public static boolean $skidonion$378015125;

    static {
        NativeLoader.___(206, SafeWalk.class);
        NativeRegistration.___206_00(SafeWalk.class);
    }

    @EventSubscribe(c = -100)
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (Bh.player.onGround() && !this.legit.u() && this.ub()) {
            double var2 = event.K();
            double var4 = event.L();
            double var6 = event.M();
            double var8 = 0.05;
            while (var2 != 0.0 && this.uc(var2, -1.0, 0.0)) {
                if (var2 < var8 && var2 >= -var8) {
                    var2 = 0.0;
                } else if (var2 > 0.0) {
                    var2 -= var8;
                } else {
                    var2 += var8;
                }
            }
            while (var6 != 0.0 && this.uc(0.0, -1.0, var6)) {
                if (var6 < var8 && var6 >= -var8) {
                    var6 = 0.0;
                } else if (var6 > 0.0) {
                    var6 -= var8;
                } else {
                    var6 += var8;
                }
            }
            while (var2 != 0.0 && var6 != 0.0 && this.uc(var2, -1.0, var6)) {
                if (var2 < var8 && var2 >= -var8) {
                    double var10000 = 0.0;
                } else {
                    var2 = var2 > 0.0 ? var2 - var8 : var2 + var8;
                }
                if (var6 < var8 && var6 >= -var8) {
                    var6 = 0.0;
                } else if (var6 > 0.0) {
                    var6 -= var8;
                } else {
                    var6 += var8;
                }
            }
            event.N(var2);
            event.O(var4);
            event.P(var6);
        }
    }

    public native boolean ub();

    @EventSubscribe(c = -200)
    public native void ua(mx.addon.event.KeyboardInputEvent event);

    public native boolean uc(double offsetX, double offsetY, double offsetZ);

    public SafeWalk() {
        super((String) "SafeWalk", mx.addon.module.Category.Movement);
        this.aU((String) "边缘行走");
        Ay = this;
    }

    private static native Object ud(char var0);
}
