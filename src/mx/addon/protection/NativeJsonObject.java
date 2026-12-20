/*
 * [去混淆] 原类: skidonion.ZZovm.K
 * [去混淆] 新类: mx.addon.protection.NativeJsonObject
 * [去混淆] 角色: NativeJsonObject - Gson 风格 JSON 对象 API 的 native 重打包实现
 */
package mx.addon.protection;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonObject extends NativeJsonElement implements Iterable<NativeJsonEntry> {

    private final List<String> pS;

    private final List<NativeJsonElement> pz;

    private transient NativeLinkedTreeMap pT;

    public NativeJsonObject() {
        this.pS = new ArrayList<>();
        this.pz = new ArrayList<>();
        this.pT = new NativeLinkedTreeMap();
    }

    public NativeJsonObject(NativeJsonObject var1) {
        this(var1, false);
    }

    private NativeJsonObject(NativeJsonObject var1, boolean var2) {
        if (var1 == null) {
            throw new NullPointerException("object is null");
        } else {
            if (var2) {
                this.pS = Collections.unmodifiableList(var1.pS);
                this.pz = Collections.unmodifiableList(var1.pz);
            } else {
                this.pS = new ArrayList<>(var1.pS);
                this.pz = new ArrayList<>(var1.pz);
            }
            this.pT = new NativeLinkedTreeMap();
            this.ee();
        }
    }

    @Deprecated
    public static native NativeJsonObject dB(Reader var0) throws IOException;

    @Deprecated
    public static native NativeJsonObject dC(String var0);

    public static native NativeJsonObject dD(NativeJsonObject var0);

    public native NativeJsonObject dE(String var1, int var2);

    public native NativeJsonObject dF(String var1, long var2);

    public native NativeJsonObject dG(String var1, float var2);

    public native NativeJsonObject dH(String var1, double var2);

    public native NativeJsonObject dI(String var1, boolean var2);

    public native NativeJsonObject dJ(String var1, String var2);

    public native NativeJsonObject dK(String var1, NativeJsonElement var2);

    public native NativeJsonObject dL(String var1, int var2);

    public native NativeJsonObject dM(String var1, long var2);

    public native NativeJsonObject dN(String var1, float var2);

    public native NativeJsonObject dO(String var1, double var2);

    public native NativeJsonObject dP(String var1, boolean var2);

    public native NativeJsonObject dQ(String var1, String var2);

    public native NativeJsonObject dR(String var1, NativeJsonElement var2);

    public native NativeJsonObject dS(String var1);

    public native boolean dT(String var1);

    public native NativeJsonObject dU(NativeJsonObject var1);

    public native NativeJsonElement dV(String var1);

    public native int dW(String var1, int var2);

    public native long dX(String var1, long var2);

    public native float dY(String var1, float var2);

    public native double dZ(String var1, double var2);

    public native boolean ea(String var1, boolean var2);

    public native String eb(String var1, String var2);

    public native int size();

    public native boolean isEmpty();

    public native List<String> ec();

    @Override
    public native Iterator<NativeJsonEntry> iterator();

    @Override
    native void ca(NativeJsonScope var1) throws IOException;

    @Override
    public native boolean co();

    @Override
    public native NativeJsonObject cv();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    native int ed(String var1);

    private synchronized native void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException;

    private native void ee();

    static {
        NativeLoader.___(490, NativeJsonObject.class);
        NativeRegistration.___490_420(NativeJsonObject.class);
    }
}
