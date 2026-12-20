/*
 * [去混淆] 原类: a.a.a.a.b.h.b
 * [去混淆] 新类: mx.addon.compat.BaritonePathType
 * [去混淆] 运行语义名: BaritonePathType（compat；依据: enum with recovered constants Legacy/New and native name lookup）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

public enum BaritonePathType {

    es, et;

    private static BaritonePathType[] eu;

    static Object ev;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      ev = new Object[] { "Legacy", "New" };

    }

    private static Object W(char var0) {
        return ((Object[]) ev)[var0];
    }
}
