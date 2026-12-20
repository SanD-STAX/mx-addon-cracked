/*
 * [去混淆] 原类: a.a.a.a.b.a.e
 * [去混淆] 新类: mx.addon.math.Pair
 * [去混淆] 运行语义名: Pair（helper；依据: two Object fields a/b）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Pair {

    public Object a;

    public Object b;

    public Pair(Object first, Object second) {
        this.a = first;
        this.b = second;
    }

    static {
        NativeLoader.___(36, Pair.class);
        NativeRegistration.___36_10(Pair.class);
    }
}
