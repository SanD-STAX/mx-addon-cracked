/*
 * [去混淆] 原类: skidonion.ZZovm.h
 * [去混淆] 新类: mx.addon.protection.NativeJsonScope
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonScope {

    private static final int a = 31;

    private static char[] b;

    private static char[] c;

    private static char[] d;

    private static char[] e;

    private static char[] f;

    private static char[] g;

    private static char[] h;

    private static char[] i;

    protected final Writer j;

    NativeJsonScope(Writer var1) {
        this.j = var1;
    }

    protected native void a(String var1) throws IOException;

    protected native void b(String var1) throws IOException;

    protected native void c(String var1) throws IOException;

    protected native void d() throws IOException;

    protected native void e() throws IOException;

    protected native void f() throws IOException;

    protected native void g() throws IOException;

    protected native void h() throws IOException;

    protected native void i(String var1) throws IOException;

    protected native void j() throws IOException;

    protected native void k() throws IOException;

    protected native void l(String var1) throws IOException;

    private static native char[] m(char var0);

    static {
        NativeLoader.___(494, NativeJsonScope.class);
        NativeRegistration.___494_140(NativeJsonScope.class);
    }
}
