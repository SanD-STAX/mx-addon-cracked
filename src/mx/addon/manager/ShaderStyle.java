/*
 * [去混淆] 原类: a.a.a.c.a.d
 * [去混淆] 新类: mx.addon.manager.ShaderStyle
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

public enum ShaderStyle {

    aU,
    aV,
    aW,
    aX,
    aY,
    aZ;

    private static ShaderStyle[] ba;

    static Object bb;

    static {
        // [deobfuscated] recovered string pool (6 entries)
      bb = new Object[] { "Solid", "Smoke", "Gradient", "Snow", "Flow", "Rainbow" };

    }

    private static Object A(char var0) {
        return ((Object[]) bb)[var0];
    }
}
