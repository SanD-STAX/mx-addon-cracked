/*
 * [去混淆] 原类: a.a.a.b.a.a.i.M
 * [去混淆] 新类: mx.addon.module.EnvironmentTestMode
 * [去混淆] 运行语义名: EnvironmentTestMode（module；依据: EnvironmentTest setting enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum EnvironmentTestMode {

    mj;

    public static boolean $skidonion$1533354204;

    static {
        NativeLoader.___(398, EnvironmentTestMode.class);
        NativeRegistration.___398_40(EnvironmentTestMode.class);
    }

    private static native Object bu(char var0);
}
