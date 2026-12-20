/*
 * [去混淆] 原类: a.a.a.a.b.a.J
 * [去混淆] 新类: mx.addon.math.Triple
 * [去混淆] 运行语义名: Triple（helper；依据: three Object fields a/b/c）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Triple {

    public Object b;

    public Object c;

    public Object a;

    public Triple(Object first, Object second, Object third) {
        this.a = first;
        this.b = second;
        this.c = third;
    }

    static {
        NativeLoader.___(429, Triple.class);
        NativeRegistration.___429_10(Triple.class);
    }
}
