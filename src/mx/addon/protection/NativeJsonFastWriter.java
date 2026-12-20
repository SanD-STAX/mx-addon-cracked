/*
 * [去混淆] 原类: skidonion.ZZovm.l
 * [去混淆] 新类: mx.addon.protection.NativeJsonFastWriter
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonFastWriter extends Writer {

    private final Writer aJ;

    private final char[] aK;

    private int aL = 0;

    NativeJsonFastWriter(Writer var1) {
        this(var1, 16);
    }

    NativeJsonFastWriter(Writer var1, int var2) {
        this.aJ = var1;
        this.aK = new char[var2];
    }

    @Override
    public native void write(int var1) throws IOException;

    @Override
    public native void write(char[] var1, int var2, int var3) throws IOException;

    @Override
    public native void write(String var1, int var2, int var3) throws IOException;

    @Override
    public native void flush() throws IOException;

    @Override
    public native void close() throws IOException;

    static {
        NativeLoader.___(502, NativeJsonFastWriter.class);
        NativeRegistration.___502_70(NativeJsonFastWriter.class);
    }
}
