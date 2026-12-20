/*
 * [去混淆] 原类: a.a.a.b.a.b.a.b
 * [去混淆] 新类: mx.addon.module.enums.AntiCheatMode
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module.enums;

public enum AntiCheatMode {

    dD, dE, dF, dG;

    static Object dI;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      dI = new Object[] { "Vanilla", "NCP", "Grim", "Legit" };

    }

    private static Object O(char var0) {
        return ((Object[]) dI)[var0];
    }
}
