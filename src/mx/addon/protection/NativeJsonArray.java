/*
 * [去混淆] 原类: skidonion.ZZovm.m
 * [去混淆] 新类: mx.addon.protection.NativeJsonArray
 * [去混淆] 角色: NativeJsonArray - Gson 风格 JSON 数组 API 的 native 重打包实现
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonArray extends NativeJsonElement implements Iterable<NativeJsonElement> {

    private final List<NativeJsonElement> pz;

    public NativeJsonArray() {
        this.pz = new ArrayList<>();
    }

    public NativeJsonArray(NativeJsonArray var1) {
        this(var1, false);
    }

    private NativeJsonArray(NativeJsonArray var1, boolean var2) {
        if (var1 == null) {
            throw new NullPointerException("array is null");
        } else {
            if (var2) {
                this.pz = Collections.unmodifiableList(var1.pz);
            } else {
                this.pz = new ArrayList<>(var1.pz);
            }
        }
    }

    @Deprecated
    public static native NativeJsonArray cG(Reader var0) throws IOException;

    @Deprecated
    public static native NativeJsonArray cH(String var0);

    public static native NativeJsonArray cI(NativeJsonArray var0);

    public native NativeJsonArray cJ(int var1);

    public native NativeJsonArray cK(long var1);

    public native NativeJsonArray cL(float var1);

    public native NativeJsonArray cM(double var1);

    public native NativeJsonArray cN(boolean var1);

    public native NativeJsonArray cO(String var1);

    public native NativeJsonArray cP(NativeJsonElement var1);

    public native NativeJsonArray cQ(int var1, int var2);

    public native NativeJsonArray cR(int var1, long var2);

    public native NativeJsonArray cS(int var1, float var2);

    public native NativeJsonArray cT(int var1, double var2);

    public native NativeJsonArray cU(int var1, boolean var2);

    public native NativeJsonArray cV(int var1, String var2);

    public native NativeJsonArray cW(int var1, NativeJsonElement var2);

    public native NativeJsonArray cX(int var1);

    public native int size();

    public native boolean isEmpty();

    public native NativeJsonElement cY(int var1);

    public native List<NativeJsonElement> cZ();

    @Override
    public native Iterator<NativeJsonElement> iterator();

    @Override
    native void ca(NativeJsonScope var1) throws IOException;

    @Override
    public native boolean cp();

    @Override
    public native NativeJsonArray cw();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(483, NativeJsonArray.class);
        NativeRegistration.___483_310(NativeJsonArray.class);
    }
}
