/*
 * [去混淆] 原类: a.a.a.b.a.l
 * [去混淆] 新类: mx.addon.module.HudCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class HudCategory {

    static Object a;

    public String j() {
        return "h";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "h" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
