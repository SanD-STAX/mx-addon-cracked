/*
 * [去混淆] 原类: skidonion.ZZovm.r
 * [去混淆] 新类: mx.addon.protection.NativeJsonWriter
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonWriter extends NativeJsonWriterBase {

    private final char[] a;

    protected NativeJsonWriter(char[] var1) {
        this.a = var1;
    }

    public static native NativeJsonWriter a();

    public static native NativeJsonWriter b(int var0);

    public static native NativeJsonWriter c();

    @Override
    protected native NativeJsonScope d(Writer var1);

    static {
        NativeLoader.___(499, NativeJsonWriter.class);
        NativeRegistration.___499_50(NativeJsonWriter.class);
    }
}
