/*
 * [去混淆] 原类: skidonion.ZZovm.g
 * [去混淆] 新类: mx.addon.protection.NativeJsonSyntaxException
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonSyntaxException extends RuntimeException {

    private final NativeJsonPosition py;

    NativeJsonSyntaxException(String var1, NativeJsonPosition var2) {
        super(var1 + " at " + var2);
        this.py = var2;
    }

    public native NativeJsonPosition cC();

    @Deprecated
    public native int cD();

    @Deprecated
    public native int cE();

    @Deprecated
    public native int cF();

    static {
        NativeLoader.___(496, NativeJsonSyntaxException.class);
        NativeRegistration.___496_50(NativeJsonSyntaxException.class);
    }
}
