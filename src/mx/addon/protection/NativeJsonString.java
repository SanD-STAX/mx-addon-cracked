/*
 * [去混淆] 原类: skidonion.ZZovm.F
 * [去混淆] 新类: mx.addon.protection.NativeJsonString
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonString extends NativeJsonElement {

    private final String pA;

    private final boolean pB;

    private final boolean pC;

    private final boolean pD;

    NativeJsonString(String var1) {
        this.pA = var1;
        this.pB = "null".equals(var1);
        this.pC = "true".equals(var1);
        this.pD = "false".equals(var1);
    }

    @Override
    native void ca(NativeJsonScope var1) throws IOException;

    @Override
    public native String toString();

    @Override
    public native int hashCode();

    @Override
    public native boolean cu();

    @Override
    public native boolean cs();

    @Override
    public native boolean ct();

    @Override
    public native boolean cr();

    @Override
    public native boolean cy();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(485, NativeJsonString.class);
        NativeRegistration.___485_100(NativeJsonString.class);
    }
}
