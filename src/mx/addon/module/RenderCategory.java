/*
 * [去混淆] 原类: a.a.a.b.a.g
 * [去混淆] 新类: mx.addon.module.RenderCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class RenderCategory {

    static Object a;

    public String j() {
        return "a";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "a" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
