/*
 * [去混淆] 原类: a.a.a.b.a.a.h.F
 * [去混淆] 新类: mx.addon.module.AntiRegearPlusStage
 * [去混淆] 运行语义名: AntiRegearPlusStage（module；依据: AntiRegearPlus state enum (field KP)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AntiRegearPlusStage {

    fn,
    fo,
    fk,
    fl,
    fm,
    fp;

    private static AntiRegearPlusStage[] fq;

    public static boolean $skidonion$150843022;

    static {
        NativeLoader.___(180, AntiRegearPlusStage.class);
        NativeRegistration.___180_40(AntiRegearPlusStage.class);
    }

    private static native Object ag(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiRegearPlusStage[] af();
}
