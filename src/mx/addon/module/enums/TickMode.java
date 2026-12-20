/*
 * [去混淆] 原类: a.a.a.b.a.b.a.d
 * [去混淆] 新类: mx.addon.module.enums.TickMode
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module.enums;

public enum TickMode {

    os, ot, ou;

    private static TickMode[] ov;

    static Object ow;

    static {
        // [deobfuscated] recovered string pool (3 entries)
      ow = new Object[] { "Tick", "Force", "None" };

    }

    private static Object bQ(char var0) {
        return ((Object[]) ow)[var0];
    }
}
