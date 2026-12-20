/*
 * [去混淆] 原类: a.a.a.b.c.b
 * [去混淆] 新类: mx.addon.gui.GuiParticle
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

final class GuiParticle {

    public final float f;

    public final float c;

    public final float d;

    public float b;

    public final float e;

    public float a;

    public GuiParticle(float x, float y, float phase, float drift, float speedMul, float sizeMul) {
        this.a = x;
        this.b = y;
        this.c = phase;
        this.d = drift;
        this.e = speedMul;
        this.f = sizeMul;
    }
}
