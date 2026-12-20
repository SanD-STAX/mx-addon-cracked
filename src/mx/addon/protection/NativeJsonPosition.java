/*
 * [去混淆] 原类: skidonion.ZZovm.J
 * [去混淆] 新类: mx.addon.protection.NativeJsonPosition
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonPosition {

    public final int a;

    public final int b;

    public final int c;

    NativeJsonPosition(int var1, int var2, int var3) {
        this.a = var1;
        this.c = var3;
        this.b = var2;
    }

    @Override
    public native String toString();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(495, NativeJsonPosition.class);
        NativeRegistration.___495_40(NativeJsonPosition.class);
    }
}
