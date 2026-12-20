/*
 * [去混淆] 原类: a.a.a.b.a.b.a.c
 * [去混淆] 新类: mx.addon.module.enums.EventTiming
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module.enums;

public enum EventTiming {

    od, oe, of;

    private static EventTiming[] og;

    static Object oh;

    static {
        // [deobfuscated] recovered string pool (3 entries)
      oh = new Object[] { "All", "Pre", "Post" };

    }

    private static Object bM(char var0) {
        return ((Object[]) oh)[var0];
    }
}
