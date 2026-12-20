/*
 * [去混淆] 原类: a.a.a.b.a.a.g.T
 * [去混淆] 新类: mx.addon.module.FastWebMode
 * [去混淆] 枚举语义名: FastWebMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum FastWebMode {

    jj, jk, ji, jh;

    public static boolean $skidonion$999705426;

    static {
        NativeLoader.___(304, FastWebMode.class);
        NativeRegistration.___304_40(FastWebMode.class);
    }

    private static native Object aS(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.FastWebMode[] aR();
}
