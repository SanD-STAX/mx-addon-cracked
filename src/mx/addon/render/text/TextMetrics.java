/*
 * [去混淆] 原类: a.a.a.a.b.c.i
 * [去混淆] 新类: mx.addon.render.text.TextMetrics
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

class TextMetrics {

    private final TextRenderState ae;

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

    public TextRenderState am() {
        return this.ae;
    }

    public int ab() {
        return this.U;
    }

    TextMetrics(int u, int v, int width, int height, char value, TextRenderState owner) {
        this.S = u;
        this.T = v;
        this.U = width;
        this.V = height;
        this.W = value;
        this.ae = owner;
    }

    public int Z() {
        return this.S;
    }
}
