/*
 * [去混淆] 原类: skidonion.ZZovm.c
 * [去混淆] 新类: mx.addon.protection.NativeJsonElement
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

public abstract class NativeJsonElement implements Serializable {

    @Deprecated
    public static NativeJsonElement pv;

    @Deprecated
    public static NativeJsonElement pw;

    @Deprecated
    public static NativeJsonElement px;

    NativeJsonElement() {
    }

    @Deprecated
    public static native NativeJsonElement cg(Reader var0) throws IOException;

    @Deprecated
    public static native NativeJsonElement ch(String var0);

    @Deprecated
    public static native NativeJsonElement ci(int var0);

    @Deprecated
    public static native NativeJsonElement cj(long var0);

    @Deprecated
    public static native NativeJsonElement ck(float var0);

    @Deprecated
    public static native NativeJsonElement cl(double var0);

    @Deprecated
    public static native NativeJsonElement cm(String var0);

    @Deprecated
    public static native NativeJsonElement cn(boolean var0);

    public native boolean co();

    public native boolean cp();

    public native boolean cb();

    public native boolean cq();

    public native boolean cr();

    public native boolean cs();

    public native boolean ct();

    public native boolean cu();

    public native NativeJsonObject cv();

    public native NativeJsonArray cw();

    public native int cc();

    public native long cd();

    public native float ce();

    public native double cf();

    public native String cx();

    public native boolean cy();

    public native void cz(Writer var1) throws IOException;

    public native void cA(Writer var1, NativeJsonWriterBase var2) throws IOException;

    @Override
    public native String toString();

    public native String cB(NativeJsonWriterBase var1);

    @Override
    public native boolean equals(Object var1);

    @Override
    public native int hashCode();

    abstract void ca(NativeJsonScope var1) throws IOException;

    static {
        NativeLoader.___(493, NativeJsonElement.class);
        NativeRegistration.___493_320(NativeJsonElement.class);
    }
}
