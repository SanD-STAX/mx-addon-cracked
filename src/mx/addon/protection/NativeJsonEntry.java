/*
 * [去混淆] 原类: skidonion.ZZovm.v
 * [去混淆] 新类: mx.addon.protection.NativeJsonEntry
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeJsonEntry {

    private final String a;

    private final NativeJsonElement b;

    NativeJsonEntry(String var1, NativeJsonElement var2) {
        this.a = var1;
        this.b = var2;
    }

    public native String a();

    public native NativeJsonElement b();

    @Override
    public native int hashCode();

    @Override
    public native boolean equals(Object var1);

    static {
        NativeLoader.___(489, NativeJsonEntry.class);
        NativeRegistration.___489_70(NativeJsonEntry.class);
    }

    // [native-parity] restored native declarations (missing in src, present in original class)
    static native java.lang.String c(mx.addon.protection.NativeJsonEntry var0);
    static native mx.addon.protection.NativeJsonElement d(mx.addon.protection.NativeJsonEntry var0);
}
