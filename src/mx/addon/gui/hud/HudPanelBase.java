/*
 * [去混淆] 原类: a.a.a.b.c.e.a
 * [去混淆] 新类: mx.addon.gui.hud.HudPanelBase
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class HudPanelBase {

    protected Minecraft g = Minecraft.getInstance();

    protected int d;

    protected int e;

    protected int c;

    protected int f;

    public static final int b = 15;

    public void n(int width) {
        this.e = width;
    }

    public int j() {
        return this.f;
    }

    public void m(int y) {
        this.d = y;
    }

    public int h() {
        return this.c;
    }

    public void o(int height) {
        this.f = height;
    }

    public void g(int x, int y) {
        this.c -= x;
        this.d -= y;
    }

    public abstract void a(double var1, double var3);

    public int i() {
        return this.d;
    }

    public void l(int x) {
        this.c = x;
    }

    public abstract void b(GuiGraphics var1, float var2, Color var3);

    public int k() {
        return this.e;
    }
}
