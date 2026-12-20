/*
 * [去混淆] 原类: a.a.a.b.a.k
 * [去混淆] 新类: mx.addon.module.MovementCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class MovementCategory {

    static Object a;

    public String j() {
        return "8";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "8" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
