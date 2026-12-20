/*
 * [去混淆] 原类: a.a.a.b.a.a.f.F
 * [去混淆] 新类: mx.addon.module.JumpCirclePhase
 * [去混淆] 运行语义名: JumpCirclePhase（module；依据: JumpCircle enum type）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum JumpCirclePhase {

    kV, kU, kW;

    private static JumpCirclePhase[] kX;

    public static boolean $skidonion$993504362;

    static {
        NativeLoader.___(371, JumpCirclePhase.class);
        NativeRegistration.___371_40(JumpCirclePhase.class);
    }

    private static native Object bl(char var0);
}
