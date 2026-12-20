/*
 * [去混淆] 原类: a.a.a.b.a.a.g.B
 * [去混淆] 新类: mx.addon.module.EntityControl
 * [去混淆] 真实模块名: EntityControl
 * [去混淆] 角色: Movement 分类模块类（真实模块名: EntityControl）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EntityControl extends mx.addon.module.Module {

    public static EntityControl Ax;

    public static boolean $skidonion$1464989883;

    public EntityControl() {
        super((String) "EntityControl", mx.addon.module.Category.Movement);
        this.aU((String) "骑行控制");
        Ax = this;
    }

    static {
        NativeLoader.___(205, EntityControl.class);
        NativeRegistration.___205_10(EntityControl.class);
    }

    private static native Object a(char var0);
}
