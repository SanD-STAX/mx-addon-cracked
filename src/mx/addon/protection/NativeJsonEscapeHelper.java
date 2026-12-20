/*
 * [去混淆] 原类: skidonion.ZZovm.f
 * [去混淆] 新类: mx.addon.protection.NativeJsonEscapeHelper
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.util.BitSet;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonEscapeHelper {

    static BitSet a;

    static final int b = 32;

    private NativeJsonEscapeHelper() {
    }

    public static native String a(String var0);

    static {
        NativeLoader.___(513, NativeJsonEscapeHelper.class);
        NativeRegistration.___513_20(NativeJsonEscapeHelper.class);
    }
}
