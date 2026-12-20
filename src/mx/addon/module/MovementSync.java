/*
 * [去混淆] 原类: a.a.a.b.a.a.g.l
 * [去混淆] 新类: mx.addon.module.MovementSync
 * [去混淆] 真实模块名: MovementSync
 * [去混淆] 角色: Movement 分类模块类（真实模块名: MovementSync）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MovementSync extends mx.addon.module.Module {

    public static MovementSync hC;

    public static boolean $skidonion$1373572873;

    public MovementSync() {
        super((String) "MovementSync", mx.addon.module.Category.Movement);
        this.aU((String) "移动同步");
        hC = this;
    }

    static {
        NativeLoader.___(82, MovementSync.class);
        NativeRegistration.___82_10(MovementSync.class);
    }

    private static native Object a(char var0);
}
