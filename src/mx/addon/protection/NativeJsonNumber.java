/*
 * [去混淆] 原类: skidonion.ZZovm.b
 * [去混淆] 新类: mx.addon.protection.NativeJsonNumber
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonNumber extends NativeJsonElement {

    private final String pu;

    NativeJsonNumber(String var1) {
        if (var1 == null) {
            throw new NullPointerException("string is null");
        } else {
            this.pu = var1;
        }
    }

    @Override
    public native String toString();

    @Override
    native void ca(NativeJsonScope var1) throws IOException;

    @Override
    public native boolean cb();

    @Override
    public native int cc();

    @Override
    public native long cd();

    @Override
    public native float ce();

    @Override
    public native double cf();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(486, NativeJsonNumber.class);
        NativeRegistration.___486_100(NativeJsonNumber.class);
    }
}
