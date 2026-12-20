/*
 * [去混淆] 原类: skidonion.ZZovm.I
 * [去混淆] 新类: mx.addon.protection.NativeLinkedTreeMap
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeLinkedTreeMap {

    private final byte[] a = new byte[32];

    NativeLinkedTreeMap() {
    }

    NativeLinkedTreeMap(NativeLinkedTreeMap var1) {
        System.arraycopy(var1.a, 0, this.a, 0, this.a.length);
    }

    native void a(String var1, int var2);

    native void b(int var1);

    native int c(Object var1);

    private native int d(Object var1);

    static {
        NativeLoader.___(488, NativeLinkedTreeMap.class);
        NativeRegistration.___488_60(NativeLinkedTreeMap.class);
    }
}
