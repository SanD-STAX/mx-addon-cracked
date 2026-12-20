/*
 * [去混淆] 原类: a.a.a.b.a.a
 * [去混淆] 新类: mx.addon.module.ClientCategory
 * [去混淆] 角色: ClientVersion - 枚举/常量，j() 返回 "7"
 */
package mx.addon.module;

class ClientCategory {

    static Object a;

    public String j() {
        return "7";
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      a = new Object[] { "7" };

    }

    private static Object k(char var0) {
        return ((Object[]) a)[var0];
    }
}
