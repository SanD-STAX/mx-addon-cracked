/*
 * [去混淆] 原类: a.a.a.a.a.b
 * [去混淆] 新类: mx.addon.event.EventPhase
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

public enum EventPhase {

    ev, ew;

    private static EventPhase[] ex;

    static Object ey;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      ey = new Object[] { "Pre", "Post" };

    }

    private static Object X(char var0) {
        return ((Object[]) ey)[var0];
    }
}
