/*
 * [去混淆] 原类: a.a.a.a.c.f
 * [去混淆] 新类: mx.addon.bridge.RenderBackendMode
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.bridge;

public enum RenderBackendMode {

    // ordinal 0..3 = original bytecode <clinit> order (nY, nZ, oa, ob);
    // runtime enum names recovered from original jar = od[0..3]
    VIRTUALIZATION, MUTATION, ULTRA, MEMORY;

    static Object od;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      od = new Object[] { "VIRTUALIZATION", "MUTATION", "ULTRA", "MEMORY" };

    }

    private static Object bL(char var0) {
        return ((Object[]) od)[var0];
    }
}
