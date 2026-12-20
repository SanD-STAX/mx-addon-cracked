/*
 * [去混淆] 原类: a.a.a.b.a.a.h.e
 * [去混淆] 新类: mx.addon.module.BlockForHead
 * [去混淆] 枚举语义名: BlockForHead（设置标签: BlockForHead）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum BlockForHead {

    aa, ab, Z, Y;

    public static boolean $skidonion$1523574385;

    static {
        NativeLoader.___(30, BlockForHead.class);
        NativeRegistration.___30_40(BlockForHead.class);
    }

    private static native Object p(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.BlockForHead[] o();
}
