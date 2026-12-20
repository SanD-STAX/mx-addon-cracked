/*
 * [去混淆] 原类: a.a.a.b.a.a.c.i
 * [去混淆] 新类: mx.addon.module.MaceDodge
 * [去混淆] 真实模块名: MaceDodge
 * [去混淆] 角色: Player 分类模块类（真实模块名: MaceDodge）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MaceDodge extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting maxY;

    private final mx.addon.setting.BooleanSetting checkMace;

    private final mx.addon.setting.DoubleSetting minY;

    private final mx.addon.setting.DoubleSetting minDelay;

    private final mx.addon.setting.DoubleSetting xz = this.bz(new mx.addon.setting.DoubleSetting((String) "XZ", 3.5, 0.0, 10.0, 0.1)).Z((String) "XZ");

    public static boolean $skidonion$941791668;

    static {
        NativeLoader.___(137, MaceDodge.class);
        NativeRegistration.___137_00(MaceDodge.class);
    }

    private native void nN();

    private native void nO();

    @Override
    public void am() {
        if (this.nP() && this.O.e(this.minDelay.O())) {
            this.O.a();
            this.nN();
        }
    }

    public native boolean nP();

    public MaceDodge() {
        super((String) "MaceDodge", mx.addon.module.Category.Player);
        this.minY = this.bz(new mx.addon.setting.DoubleSetting((String) "MinY", 10, 0, 320)).Z((String) "最小Y");
        this.maxY = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxY", 320, 0, 320)).Z((String) "最大Y");
        this.checkMace = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckMace", true)).D((String) "检测重锤");
        this.minDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "MinDelay", 100, 0, 1000)).X((String) "ms").Z((String) "最小延迟");
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "重锤躲避");
    }

    private static native Object nQ(char var0);
}
