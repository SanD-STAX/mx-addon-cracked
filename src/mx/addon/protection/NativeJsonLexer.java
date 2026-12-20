/*
 * [去混淆] 原类: skidonion.ZZovm.u
 * [去混淆] 新类: mx.addon.protection.NativeJsonLexer
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonLexer extends NativeJsonScope {

    private final char[] k;

    private int l;

    private NativeJsonLexer(Writer var1, char[] var2) {
        super(var1);
        this.k = var2;
    }

    @Override
    protected native void d() throws IOException;

    @Override
    protected native void e() throws IOException;

    @Override
    protected native void f() throws IOException;

    @Override
    protected native void g() throws IOException;

    @Override
    protected native void h() throws IOException;

    @Override
    protected native void j() throws IOException;

    @Override
    protected native void k() throws IOException;

    private native boolean n() throws IOException;

    static {
        NativeLoader.___(498, NativeJsonLexer.class);
        NativeRegistration.___498_100(NativeJsonLexer.class);
    }
}
