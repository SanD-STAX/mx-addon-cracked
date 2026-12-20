/*
 * [去混淆] 原类: a.a.a.b.a.a.f.r
 * [去混淆] 新类: mx.addon.module.AspectRatio
 * [去混淆] 真实模块名: AspectRatio
 * [去混淆] 角色: Render 分类模块类（真实模块名: AspectRatio）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AspectRatio extends mx.addon.module.Module {

    public static AspectRatio Bf;

    public final mx.addon.setting.DoubleSetting ratio = this.bz(new mx.addon.setting.DoubleSetting((String) "Ratio", 1.78, 0.0, 5.0, 0.01));

    public static boolean $skidonion$1293860411;

    public AspectRatio() {
        super((String) "AspectRatio", mx.addon.module.Category.Render);
        this.aU((String) "分辨率");
        Bf = this;
    }

    static {
        NativeLoader.___(223, AspectRatio.class);
        NativeRegistration.___223_10(AspectRatio.class);
    }

    private static native Object a(char var0);
}
