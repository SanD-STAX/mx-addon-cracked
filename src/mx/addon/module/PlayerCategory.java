/*
 * [去混淆] 原类: a.a.a.b.a.f
 * [去混淆] 新类: mx.addon.module.PlayerCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class PlayerCategory {

    static Object a;

    public String j() {
        return "5";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "5" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
