/*
 * [去混淆] 原类: a.a.a.b.a.a.g.F
 * [去混淆] 新类: mx.addon.module.AutoWalk
 * [去混淆] 真实模块名: AutoWalk
 * [去混淆] 角色: Movement 分类模块类（真实模块名: AutoWalk）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoWalk extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AutoWalkMode.iD));

    boolean AH = false;

    public static AutoWalk AG;

    public static boolean $skidonion$52447927;

    static {
        NativeLoader.___(216, AutoWalk.class);
        NativeRegistration.___216_00(AutoWalk.class);
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (this.mode.aq(AutoWalkMode.iD)) {
            Bh.options.keyUp.setDown(true);
        } else if (this.mode.aq(AutoWalkMode.iE)) {
            if (!this.AH) {
                mx.addon.compat.BaritoneBridge.mA();
                this.AH = true;
            } else if (!mx.addon.compat.BaritoneBridge.mF()) {
                this.bl();
            }
        }
    }

    @Override
    public void z() {
        mx.addon.compat.BaritoneBridge.mE();
    }

    public AutoWalk() {
        super((String) "AutoWalk", mx.addon.module.Category.Movement);
        this.aU((String) "自动前进");
        AG = this;
    }

    @Override
    public void v() {
        this.AH = false;
    }

    @Override
    public void bt() {
        this.bl();
    }

    public native boolean ue();

    private static native Object uf(char var0);
}
