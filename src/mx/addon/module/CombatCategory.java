/*
 * [去混淆] 原类: a.a.a.b.a.c
 * [去混淆] 新类: mx.addon.module.CombatCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class CombatCategory {

    static Object a;

    public String j() {
        return "b";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "b" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
