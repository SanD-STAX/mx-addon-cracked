/*
 * [去混淆] 原类: a.a.a.b.a.d
 * [去混淆] 新类: mx.addon.module.MaceCategory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

class MaceCategory {

    static Object a;

    public String j() {
        return "m";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "m" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
