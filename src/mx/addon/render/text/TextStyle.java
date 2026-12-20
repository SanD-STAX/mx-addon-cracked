/*
 * [去混淆] 原类: a.a.a.a.b.c.a
 * [去混淆] 新类: mx.addon.render.text.TextStyle
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

class TextStyle {
    // [field-restore] restored from original class
    public float b;


    public final TextMetrics f;

    public final float c;

    public final float d;

    public final float e;

    public final float a;

    TextStyle(float atX, float atY, float r, float g, float b, TextMetrics toDraw) {
        this.a = atX;
        this.b = atY;
        this.c = r;
        this.d = g;
        this.e = b;
        this.f = toDraw;
    }
}
