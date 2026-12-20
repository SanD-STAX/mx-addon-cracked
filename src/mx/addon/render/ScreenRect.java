/*
 * [去混淆] 原类: a.a.a.a.b.b.p
 * [去混淆] 新类: mx.addon.render.ScreenRect
 * [去混淆] 运行语义名: ScreenRect（render；依据: float rectangle with x/y/x1/y1 bounds, contains and getters）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ScreenRect {

    public final float G;

    public final float F;

    public final float I;

    public final float H;

    public float P() {
        return this.I;
    }

    static {
        NativeLoader.___(365, ScreenRect.class);
        NativeRegistration.___365_10(ScreenRect.class);
    }

    public float O() {
        return this.H;
    }

    public ScreenRect(float x, float y, float x1, float y1) {
        this.F = x;
        this.G = y;
        this.H = x1;
        this.I = y1;
    }

    public float N() {
        return this.G;
    }

    public boolean L(double x, double y) {
        return x >= this.F && x <= this.H && y >= this.G && y <= this.I;
    }

    public float M() {
        return this.F;
    }
}
