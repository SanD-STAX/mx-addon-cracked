/*
 * [去混淆] 原类: a.a.a.b.c.f.b
 * [去混淆] 新类: mx.addon.gui.screen.CustomWindowsManager
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.screen;

import mx.addon.math.InterpolationUtils;
import mx.addon.render.RenderUtils;
import mx.addon.render.ColorGradientUtils;
import mx.addon.module.ClickGui;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.GuiGraphics;

public class CustomWindowsManager {

    private float o;

    private float i;

    private final String g;

    private float l;

    private boolean t = true;

    private float k;

    private boolean q;

    private boolean r;

    private float j;

    private boolean p;

    private float m;

    private final ResourceLocation h;

    private float n;

    private boolean s;

    static Object u;

    protected float k() {
        return this.i;
    }

    public boolean v() {
        return this.t;
    }

    protected void u(float maxElementsHeight) {
        this.o = maxElementsHeight;
    }

    protected float s() {
        return this.n;
    }

    protected void i(int i) {
        if (this.q) {
            this.m += i * 2;
            this.m = mx.addon.math.GeometryUtils.a(this.m, -this.o + (this.q() - 40.0F), 0.0F);
        }
    }

    protected void c(int keyCode, int scanCode, int modifiers) {
    }

    protected float o() {
        return this.k;
    }

    protected void d(char key, int keyCode) {
    }

    protected void r(float height) {
        this.l = height;
    }

    protected float q() {
        return this.l;
    }

    protected void n(float y) {
        this.j = y;
    }

    protected CustomWindowsManager(float x, float y, float width, float height) {
        this.l(x);
        this.n(y);
        this.p(width);
        this.r(height);
        this.g = "Items";
        this.h = null;
    }

    protected void l(float x) {
        this.i = x;
    }

    protected void p(float width) {
        this.k = width;
    }

    public void j(double mouseX, double mouseY, int button) {
        this.p = false;
        this.r = false;
        this.s = false;
        CustomWindowsScreen.h = null;
    }

    public ResourceLocation x() {
        return this.h;
    }

    protected float m() {
        return this.j;
    }

    public void w(boolean visible) {
        this.t = visible;
    }

    protected void t() {
        this.n = 0.0F;
        this.m = 0.0F;
    }

    protected void a(GuiGraphics context, int mouseX, int mouseY) {
        this.n = InterpolationUtils.uV(this.n, this.m, 12.0F);
        Color var4 = new Color(-983868581, true);
        RenderSystem.enableBlend();
        RenderUtils.dH(context.pose(), this.i, this.j, this.k + 10.0F, this.l, -1072689136);
        RenderUtils.dI(context.pose(), this.i + 0.5F, this.j, this.k + 9.0F, 16.0F, new Color(1593835520, true));
        Color var5 = mx.addon.module.ClickGui.lH().lV(((double) this.i + this.j) / 20.0);
        RenderUtils.dB(context.pose(), this.i + 2.0F, this.j + 16.0F, this.i + 2.0F + this.k / 2.0F - 2.0F, this.j + 16.5F, mx.addon.render.ColorGradientUtils.d(var5, 0), var5);
        RenderUtils.dB(context.pose(), this.i + 2.0F + this.k / 2.0F - 2.0F, this.j + 16.0F, this.i + 2.0F + this.k - 4.0F, this.j + 16.5F, var5, mx.addon.render.ColorGradientUtils.d(var5, 0));
        mx.addon.manager.FontManager.a.P(context.pose(), this.g, this.i + 4.0F, this.j + 5.5F, -1);
        boolean var6 = RenderUtils.dM(mouseX, mouseY, this.i + this.k - 4.0F, this.j + 3.0F, 10.0, 10.0);
        RenderUtils.dG(context.pose(), this.i + this.k - 4.0F, this.j + 3.0F, 10.0F, 10.0F, var6 ? new Color(-982026377, true) : new Color(-984131753, true), var4);
        float var7 = (this.q() - 35.0F) / this.o;
        boolean var8 = RenderUtils.dM(mouseX, mouseY, this.i + this.k, this.j + 19.0F, 6.0, this.q() - 34.0F);
        RenderUtils.dG(context.pose(), this.i + this.k, this.j + 19.0F, 6.0F, this.q() - 34.0F, var8 ? new Color(1595085587, true) : new Color(1593835520, true), var4);
        RenderUtils.dI(context.pose(), this.i + this.k, Math.max(this.j + 19.0F - this.m * var7, this.j + 19.0F), 6.0F, Math.min((this.q() - 34.0F) * var7, this.q() - 34.0F), new Color(-1590611663, true));
        RenderUtils.dF(context.pose(), this.i + this.k - 2.0F, this.j + 5.0F, this.i + this.k + 4.0F, this.j + 11.0F, -1);
        RenderUtils.dF(context.pose(), this.i + this.k - 2.0F, this.j + 11.0F, this.i + this.k + 4.0F, this.j + 5.0F, -1);
        RenderSystem.disableBlend();
        if (this.s) {
            float var9 = (mouseY - this.j - 19.0F) / (this.q() - 34.0F);
            this.m = -(var9 * this.o);
            this.m = mx.addon.math.GeometryUtils.a(this.m, -this.o + (this.q() - 40.0F), 0.0F);
        }
        this.q = RenderUtils.dM(mouseX, mouseY, this.k(), this.m(), this.o(), this.q());
        RenderUtils.dF(context.pose(), this.k() + this.o(), this.m() + this.q() - 3.0F, this.k() + this.o() + 7.0F, this.m() + this.q() - 10.0F, var4.getRGB());
        RenderUtils.dF(context.pose(), this.k() + this.o() + 5.0F, this.m() + this.q() - 3.0F, this.k() + this.o() + 7.0F, this.m() + this.q() - 5.0F, var4.getRGB());
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      u = new Object[] { "Items" };

    }

    protected void b(double mouseX, double mouseY, int button) {
        if (RenderUtils.dM(mouseX, mouseY, this.i + this.k - 4.0F, this.j + 3.0F, 10.0, 10.0)) {
            this.w(false);
        } else if (RenderUtils.dM(mouseX, mouseY, this.i, this.j, this.k, 10.0)) {
            if (CustomWindowsScreen.h == null) {
                this.p = true;
            }
            if (CustomWindowsScreen.h == null) {
                CustomWindowsScreen.h = this;
            }
            CustomWindowsScreen.g = this;
        } else if (RenderUtils.dM(mouseX, mouseY, this.i + this.k, this.j + this.l - 10.0F, 10.0, 10.0)) {
            CustomWindowsScreen.g = this;
            this.r = true;
        } else {
            if (RenderUtils.dM(mouseX, mouseY, this.i + this.k, this.j + 19.0F, 6.0, this.q() - 34.0F)) {
                CustomWindowsScreen.g = this;
                this.s = true;
            }
        }
    }

    private static Object y(char var0) {
        return ((Object[]) u)[var0];
    }
}
