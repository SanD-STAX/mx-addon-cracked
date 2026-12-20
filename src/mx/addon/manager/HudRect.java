/*
 * [去混淆] 原类: a.a.a.c.a.F
 * [去混淆] 新类: mx.addon.manager.HudRect
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

public class HudRect {

    private final Runnable ab;

    private final ShaderStyle ac;

    public Runnable ai() {
        return this.ab;
    }

    public HudRect(Runnable task, ShaderStyle shader) {
        this.ab = task;
        this.ac = shader;
    }

    public ShaderStyle aj() {
        return this.ac;
    }
}
