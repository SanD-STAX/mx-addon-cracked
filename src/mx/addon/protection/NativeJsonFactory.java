/*
 * [去混淆] 原类: skidonion.ZZovm.E
 * [去混淆] 新类: mx.addon.protection.NativeJsonFactory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Reader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class NativeJsonFactory {

    public static NativeJsonElement a;

    public static NativeJsonElement b;

    public static NativeJsonElement c;

    private NativeJsonFactory() {
    }

    public static native NativeJsonElement a(int var0);

    public static native NativeJsonElement b(long var0);

    public static native NativeJsonElement c(float var0);

    public static native NativeJsonElement d(double var0);

    public static native NativeJsonElement e(String var0);

    public static native NativeJsonElement f(boolean var0);

    public static native NativeJsonArray g();

    public static native NativeJsonArray h(int... var0);

    public static native NativeJsonArray i(long... var0);

    public static native NativeJsonArray j(float... var0);

    public static native NativeJsonArray k(double... var0);

    public static native NativeJsonArray l(boolean... var0);

    public static native NativeJsonArray m(String... var0);

    public static native NativeJsonObject n();

    public static native NativeJsonElement o(String var0);

    public static native NativeJsonElement p(Reader var0) throws IOException;

    private static native String q(String var0);

    static {
        NativeLoader.___(481, NativeJsonFactory.class);
        NativeRegistration.___481_180(NativeJsonFactory.class);
    }
}
