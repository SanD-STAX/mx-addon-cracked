/*
 * [去混淆] 原类: a.a.a.b.a.a.a.j
 * [去混淆] 新类: mx.addon.module.MaceSpoofAction
 * [去混淆] 运行语义名: MaceSpoofAction（module；依据: MaceSpoof state enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MaceSpoofAction {

    fR, fQ, fS;

    private static MaceSpoofAction[] fT;

    public static boolean $skidonion$557155257;

    static {
        NativeLoader.___(195, MaceSpoofAction.class);
        NativeRegistration.___195_40(MaceSpoofAction.class);
    }

    private static native Object al(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MaceSpoofAction[] ak();
}
