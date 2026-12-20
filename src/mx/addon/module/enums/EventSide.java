/*
 * [去混淆] 原类: a.a.a.b.a.b.a.a
 * [去混淆] 新类: mx.addon.module.enums.EventSide
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module.enums;

public enum EventSide {

    ax, ay, az, aA;

    static Object aC;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      aC = new Object[] { "All", "Client", "Server", "None" };

    }

    private static Object w(char var0) {
        return ((Object[]) aC)[var0];
    }
}
