/*
 * [去混淆] 原类: skidonion.ZZovm.p
 * [去混淆] 新类: mx.addon.protection.NativeJsonPrimitive
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.IOException;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonPrimitive extends NativeJsonElement {

    private final String pu;

    NativeJsonPrimitive(String var1) {
        if (var1 == null) {
            throw new NullPointerException("string is null");
        } else {
            this.pu = var1;
        }
    }

    @Override
    native void ca(NativeJsonScope var1) throws IOException;

    @Override
    public native boolean cq();

    @Override
    public native String cx();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(492, NativeJsonPrimitive.class);
        NativeRegistration.___492_60(NativeJsonPrimitive.class);
    }
}
