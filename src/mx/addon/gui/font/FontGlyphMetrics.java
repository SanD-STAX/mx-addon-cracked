/*
 * [去混淆] 原类: a.a.a.b.c.c.e
 * [去混淆] 新类: mx.addon.gui.font.FontGlyphMetrics
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.font;

class FontGlyphMetrics {

    private final FontAtlas X;

    private final int U;

    private final int V;

    private final int T;

    private final char W;

    private final int S;

    public int aa() {
        return this.T;
    }

    public char ad() {
        return this.W;
    }

    public int ac() {
        return this.V;
    }

    public FontAtlas ae() {
        return this.X;
    }

    public int ab() {
        return this.U;
    }

    FontGlyphMetrics(int u, int v, int width, int height, char value, FontAtlas owner) {
        this.S = u;
        this.T = v;
        this.U = width;
        this.V = height;
        this.W = value;
        this.X = owner;
    }

    public int Z() {
        return this.S;
    }
}
