/*
 * [去混淆] 原类: skidonion.ZZovm.n
 * [去混淆] 新类: mx.addon.protection.NativeJsonReader
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Reader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonReader {

    private static final int a = 1000;

    private static final int b = 10;

    private static final int c = 1024;

    private final NativeJsonParser<?, ?> d;

    private Reader e;

    private char[] f;

    private int g;

    private int h;

    private int i;

    private int j;

    private int k;

    private int l;

    private StringBuilder m;

    private int n;

    private int o;

    public NativeJsonReader(NativeJsonParser<?, ?> var1) {
        if (var1 == null) {
            throw new NullPointerException("handler is null");
        } else {
            this.d = var1;
            var1.b = this;
        }
    }

    public native void a(String var1);

    public native void b(Reader var1) throws IOException;

    public native void c(Reader var1, int var2) throws IOException;

    private native void d() throws IOException;

    private native void e() throws IOException;

    private native void f() throws IOException;

    private native String g() throws IOException;

    private native void h() throws IOException;

    private native void i() throws IOException;

    private native void j() throws IOException;

    private native void k(char var1) throws IOException;

    private native void l() throws IOException;

    private native String m() throws IOException;

    private native void n() throws IOException;

    private native void o() throws IOException;

    private native boolean p() throws IOException;

    private native boolean q() throws IOException;

    private native boolean r(char var1) throws IOException;

    private native boolean s() throws IOException;

    private native void t() throws IOException;

    private native void u() throws IOException;

    private native void v();

    private native void w();

    private native String x();

    native NativeJsonPosition y();

    private native NativeJsonSyntaxException z(String var1);

    private native NativeJsonSyntaxException A(String var1);

    private native boolean B();

    private native boolean C();

    private native boolean D();

    private native boolean E();

    static {
        NativeLoader.___(491, NativeJsonReader.class);
        NativeRegistration.___491_320(NativeJsonReader.class);
    }
}
