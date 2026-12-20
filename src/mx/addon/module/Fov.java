/*
 * [去混淆] 原类: a.a.a.b.a.a.f.b
 * [去混淆] 新类: mx.addon.module.Fov
 * [去混淆] 真实模块名: Fov
 * [去混淆] 角色: Render 分类模块类（真实模块名: Fov）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Fov extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting dA = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 90.0, 30.0, 170.0, 1.0));

    public final mx.addon.setting.DoubleSetting dB = this.bz(new mx.addon.setting.DoubleSetting((String) "ItemFov", 70.0, 30.0, 170.0, 1.0));

    public static Fov dz;

    public static boolean $skidonion$191967349;

    public Fov() {
        super((String) "Fov", mx.addon.module.Category.Render);
        this.aU((String) "自定义视角");
        dz = this;
    }

    static {
        NativeLoader.___(47, Fov.class);
        NativeRegistration.___47_10(Fov.class);
    }

    private static native Object a(char var0);
}
