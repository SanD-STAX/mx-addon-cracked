/*
 * [去混淆] 原类: a.a.a.b.a.a.h.m
 * [去混淆] 新类: mx.addon.module.AntiCrawlWhile
 * [去混淆] 枚举语义名: AntiCrawlWhile（设置标签: While）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AntiCrawlWhile {

    bd, bc, be;

    private static AntiCrawlWhile[] bf;

    public static boolean $skidonion$413644952;

    static {
        NativeLoader.___(72, AntiCrawlWhile.class);
        NativeRegistration.___72_40(AntiCrawlWhile.class);
    }

    private static native Object C(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiCrawlWhile[] B();
}
