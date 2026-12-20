/*
 * [去混淆] 原类: a.a.a.b.c.b.b
 * [去混淆] 新类: mx.addon.gui.setting.SettingSection
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.module.ClickGui;
import mx.addon.manager.FontManager;
import java.awt.Color;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvents;

public class SettingSection extends mx.addon.module.NamedObject {

    private final EasingAnimator Bi = new EasingAnimator();

    protected int yV;

    protected int yW;

    public static GuiGraphics yJ;

    protected float U;

    protected float V;

    private boolean yX;

    public void sC(boolean hidden) {
        this.yX = hidden;
    }

    public void oj(char typedChar, int keyCode) {
    }

    public int lj() {
        return this.yW;
    }

    public void ce() {
    }

    public float uw() {
        return this.U;
    }

    public void ok(int key) {
    }

    public SettingSection(String name) {
        super(name);
    }

    public void oa(int mouseX, int mouseY, int releaseButton) {
    }

    public void sz(int width) {
        this.yV = width;
    }

    protected double sq() {
        return this.V / 10.0;
    }

    protected void sN(String text, double x, double y, int color) {
        boolean var7 = FontManager.b();
        if (FontManager.a()) {
            FontManager.a.R(yJ.pose(), text, (int) x, (int) y, color, var7);
        } else {
            yJ.drawString(Bh.font, text, (int) x, (int) y, color, var7);
        }
    }

    public int sy() {
        return this.yV;
    }

    public double uy() {
        double var1 = this.yX ? 0.0 : this.lj();
        return this.Bi.a(var1, 200L, EasingFunction.CubicInOut);
    }

    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
    }

    public void cf(int mouseX, int mouseY, int mouseButton) {
    }

    public static void uv() {
        if (ClickGui.lH().lw.u()) {
            Bh.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, ClickGui.lH().lx.P()));
        }
    }

    public void uz() {
        double var1 = this.yX ? 0.0 : this.lj();
        this.Bi.b = var1;
        this.Bi.c = var1;
        this.Bi.b();
        this.Bi.b = var1;
        this.Bi.c = var1;
    }

    public float ux() {
        return this.V;
    }

    protected int oS() {
        return FontManager.a() ? (int) FontManager.a.aa() : 9;
    }

    public boolean sB() {
        return this.yX;
    }

    protected float uA(float baseY, float boxHeight) {
        return baseY + (boxHeight - this.oS()) / 2.0F + ClickGui.lH().lD.Q();
    }

    public void sA(int height) {
        this.yW = height;
    }

    public void uu(float x, float y) {
        this.U = x;
        this.V = y;
    }

    protected int oO(String s) {
        return FontManager.a() ? (int) FontManager.a.Y(s) : Bh.font.width(s);
    }

    protected void sM(String text, double x, double y, Color color) {
        this.sN(text, x, y, color.hashCode());
    }
}
