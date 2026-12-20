/*
 * [去混淆] 原类: skidonion.ZZovm.w
 * [去混淆] 新类: mx.addon.protection.NativeStringCodec
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeStringCodec {

    public static native String a(byte[] var0);

    public static native byte[] b(String var0);

    public static final native byte[] c(byte[] var0);

    public static native String d(byte[] var0);

    public static final native byte[] e(String var0);

    public static final native byte[] f(byte[] var0) throws IllegalArgumentException;

    static {
        NativeLoader.___(515, NativeStringCodec.class);
        NativeRegistration.___515_70(NativeStringCodec.class);
    }
}
