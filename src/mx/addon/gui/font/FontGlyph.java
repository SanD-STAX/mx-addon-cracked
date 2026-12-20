/*
 * [去混淆] 原类: a.a.a.b.c.c.d
 * [去混淆] 新类: mx.addon.gui.font.FontGlyph
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.font;

class FontGlyph {

    public final FontGlyphMetrics A;

    public final float c;

    public final float d;

    public final float b;

    public final float z;

    public final float a;

    public float F() {
        return this.z;
    }

    public FontGlyphMetrics G() {
        return this.A;
    }

    FontGlyph(float atX, float atY, float r, float g, float elementCodec, FontGlyphMetrics toDraw) {
        this.a = atX;
        this.b = atY;
        this.c = r;
        this.d = g;
        this.z = elementCodec;
        this.A = toDraw;
    }
}
