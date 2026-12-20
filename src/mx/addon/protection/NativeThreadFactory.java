/*
 * [去混淆] 原类: skidonion.ZZovm.q
 * [去混淆] 新类: mx.addon.protection.NativeThreadFactory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeThreadFactory {

    public static boolean $skidonion$1662002328;

    private static native Thread a(Runnable var0);

    private static native void b();

    static {
        NativeLoader.___(512, NativeThreadFactory.class);
        NativeRegistration.___512_30(NativeThreadFactory.class);
    }
}
