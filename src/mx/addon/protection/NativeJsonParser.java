/*
 * [去混淆] 原类: skidonion.ZZovm.t
 * [去混淆] 新类: mx.addon.protection.NativeJsonParser
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public abstract class NativeJsonParser<A, O> {

    NativeJsonReader b;

    protected native NativeJsonPosition r();

    public native void s();

    public native void c();

    public native void t();

    public native void d(boolean var1);

    public native void u();

    public native void e(String var1);

    public native void v();

    public native void f(String var1);

    public native A q();

    public native void p(A var1);

    public native void w(A var1);

    public native void o(A var1);

    public native O n();

    public native void m(O var1);

    public native void x(O var1);

    public native void y(O var1, String var2);

    public native void z(O var1, String var2);

    public native void l(O var1, String var2);

    static {
        NativeLoader.___(484, NativeJsonParser.class);
        NativeRegistration.___484_200(NativeJsonParser.class);
    }
}
