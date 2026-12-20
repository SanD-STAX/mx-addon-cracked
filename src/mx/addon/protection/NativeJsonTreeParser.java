/*
 * [去混淆] 原类: skidonion.ZZovm.j
 * [去混淆] 新类: mx.addon.protection.NativeJsonTreeParser
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonTreeParser extends NativeJsonParser<NativeJsonArray, NativeJsonObject> {

    protected NativeJsonElement a;

    public native NativeJsonArray a();

    public native NativeJsonObject b();

    @Override
    public native void c();

    @Override
    public native void d(boolean var1);

    @Override
    public native void e(String var1);

    @Override
    public native void f(String var1);

    public native void g(NativeJsonArray var1);

    public native void h(NativeJsonObject var1);

    public native void i(NativeJsonArray var1);

    public native void j(NativeJsonObject var1, String var2);

    native NativeJsonElement k();

    static {
        NativeLoader.___(480, NativeJsonTreeParser.class);
        NativeRegistration.___480_180(NativeJsonTreeParser.class);
    }
}
