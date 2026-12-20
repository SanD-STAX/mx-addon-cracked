/*
 * [去混淆] 原类: a.a.a.b.a.a.i.k
 * [去混淆] 新类: mx.addon.module.ClickGui
 * [去混淆] 真实模块名: ClickGui
 * [去混淆] 角色: Client 分类模块类（真实模块名: ClickGui）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.event.WindowResizeEvent;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import com.mojang.blaze3d.platform.NativeImage.Format;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ClickGui extends mx.addon.module.Module {

    public final mx.addon.setting.EnumSetting mn;

    public final mx.addon.setting.DoubleSetting mb;

    public final mx.addon.setting.ColorSetting mv;

    public final mx.addon.setting.DoubleSetting ms;

    public final mx.addon.setting.DoubleSetting lY;

    public final mx.addon.setting.BooleanSetting lZ;

    public final mx.addon.setting.EnumSetting mk;

    public static ResourceLocation mK;

    public final mx.addon.setting.EnumSetting lK;

    public final mx.addon.setting.DoubleSetting lA;

    public final mx.addon.setting.DoubleSetting lz;

    public final mx.addon.setting.DoubleSetting me;

    public int mN;

    public final mx.addon.setting.DoubleSetting lB;

    public final mx.addon.setting.DoubleSetting lM;

    public static String mH;

    public final mx.addon.setting.DoubleSetting md;

    public final mx.addon.setting.BooleanSetting mi;

    public final mx.addon.setting.EnumSetting lt = this.bB(new mx.addon.setting.EnumSetting((String) "Style", ClickGuiStyle.Static).ao(this::mb));

    public final mx.addon.setting.BooleanSetting lO;

    public final mx.addon.setting.ColorSetting mu;

    public final mx.addon.setting.ColorSetting mz;

    public final mx.addon.setting.DoubleSetting mq;

    public final mx.addon.setting.BooleanSetting guiSound;

    public final mx.addon.setting.BooleanSetting mm;

    public final mx.addon.setting.DoubleSetting lV;

    public final mx.addon.setting.ColorSetting mA;

    public final mx.addon.setting.BooleanSetting mh;

    public double mE;

    public final mx.addon.setting.ColorSetting mr;

    public final mx.addon.setting.DoubleSetting lD;

    public final mx.addon.setting.BooleanSetting iu;

    public final mx.addon.setting.DoubleSetting lE;

    public final mx.addon.setting.DoubleSetting mp;

    public final mx.addon.setting.EnumSetting lX;

    public NativeImage mL;

    public final mx.addon.setting.DoubleSetting lI;

    public final mx.addon.setting.BooleanSetting lL;

    public final mx.addon.setting.DoubleSetting lJ;

    public final mx.addon.setting.DoubleSetting mf;

    public final mx.addon.setting.DoubleSetting lG;

    public final mx.addon.setting.ColorSetting textColor;

    public final mx.addon.setting.DoubleSetting mo;

    public final mx.addon.setting.EnumSetting ma;

    public final mx.addon.setting.EnumSetting lu = this.bB(new mx.addon.setting.EnumSetting((String) "BackgroundStyle", BackgroundStyle.iV).ao(this::ma));

    public final mx.addon.setting.ColorSetting H;

    public boolean mI;

    public final mx.addon.setting.DoubleSetting lF;

    public final mx.addon.setting.BooleanSetting lw;

    public final mx.addon.setting.BooleanSetting lR;

    public final mx.addon.math.EasingAnimator mF;

    public final mx.addon.setting.DoubleSetting lS;

    public final mx.addon.setting.EnumSetting lN;

    public final mx.addon.setting.DoubleSetting topAlpha;

    public final mx.addon.setting.ColorSetting mB;

    public final mx.addon.setting.BooleanSetting ml;

    public final mx.addon.setting.DoubleSetting lQ;

    public final mx.addon.setting.BooleanSetting mC;

    public final mx.addon.setting.BooleanSetting mg;

    public final mx.addon.setting.BooleanSetting lv = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableNotification", false));

    public final mx.addon.setting.DoubleSetting lx;

    public final mx.addon.math.EasingAnimator mG;

    public double mD;

    public final mx.addon.setting.DoubleSetting lT;

    public final mx.addon.setting.ColorSetting mw;

    public final mx.addon.setting.DoubleSetting lP;

    public final mx.addon.setting.BooleanSetting lW;

    public final mx.addon.setting.DoubleSetting lC;

    public static ClickGui ls;

    public final mx.addon.setting.ColorSetting mj;

    public int mJ;

    public final mx.addon.setting.DoubleSetting counter;

    public final mx.addon.setting.DoubleSetting mc;

    public final mx.addon.setting.DoubleSetting lU;

    public DynamicTexture mM;

    public final mx.addon.setting.ColorSetting my;

    public static boolean $skidonion$1450678954;

    public ClickGui() {
        super((String) "ClickGui", mx.addon.module.Category.Client);
        this.lw = this.bA(new mx.addon.setting.BooleanSetting((String) "Sound", true).B());
        this.lx = this.bz(new mx.addon.setting.DoubleSetting((String) "SoundPitch", 1.6, 0.0, 2.0, 0.1, this.lw::y));
        this.guiSound = this.bA(new mx.addon.setting.BooleanSetting((String) "GuiSound", true));
        this.lz = this.bz(new mx.addon.setting.DoubleSetting((String) "ModuleButtonHeight", 13, 10, 25).Y(this::lL));
        this.lA = this.bz(new mx.addon.setting.DoubleSetting((String) "ModuleButtonWidth", 93, 60, 160).Y(this::lL));
        this.lB = this.bz(new mx.addon.setting.DoubleSetting((String) "CategoryWidth", 95, 60, 200).Y(this::lL));
        this.lC = this.bz(new mx.addon.setting.DoubleSetting((String) "CategoryBarHeight", 17, 8, 30).Y(this::lL));
        this.lD = this.bz(new mx.addon.setting.DoubleSetting((String) "TextOffset", 0.0, -5.0, 5.0, 1.0));
        this.lE = this.bz(new mx.addon.setting.DoubleSetting((String) "TitleOffset", 1.0, -5.0, 5.0, 1.0));
        this.lF = this.bz(new mx.addon.setting.DoubleSetting((String) "Alpha", 150, 0, 255));
        this.lG = this.bz(new mx.addon.setting.DoubleSetting((String) "HoverAlpha", 220, 0, 255));
        this.topAlpha = this.bz(new mx.addon.setting.DoubleSetting((String) "TopAlpha", 210, 0, 255));
        this.lI = this.bz(new mx.addon.setting.DoubleSetting((String) "BackgroundAlpha", 236, 0, 255));
        this.iu = this.bA(new mx.addon.setting.BooleanSetting((String) "Fade", true).B());
        this.lJ = this.bz(new mx.addon.setting.DoubleSetting((String) "Length", 400, 0, 1000, this.iu::y));
        this.lK = this.bB(new mx.addon.setting.EnumSetting((String) "Easing", mx.addon.math.EasingFunction.BackInOut, this.iu::y));
        this.lL = this.bA(new mx.addon.setting.BooleanSetting((String) "ScrollAnim", true).B());
        this.lM = this.bz(new mx.addon.setting.DoubleSetting((String) "ScrollAnimLength", 220, 1, 1000, this.lL::y));
        this.lN = this.bB(new mx.addon.setting.EnumSetting((String) "ScrollAnimEasing", mx.addon.math.EasingFunction.SineOut, this.lL::y));
        this.lO = this.bA(new mx.addon.setting.BooleanSetting((String) "MouseMove", true).B());
        this.lP = this.bz(new mx.addon.setting.DoubleSetting((String) "MouseMoveStrength", 16.0, 0.0, 30.0, 0.5, this.lO::y));
        this.lQ = this.bz(new mx.addon.setting.DoubleSetting((String) "MouseMoveSmooth", 10.0, 0.0, 30.0, 0.5, this.lO::y));
        this.lR = this.bA(new mx.addon.setting.BooleanSetting((String) "WalkShake", true).B());
        this.lS = this.bz(new mx.addon.setting.DoubleSetting((String) "WalkShakeStrength", 8.0, 0.0, 20.0, 0.5, this.lR::y));
        this.lT = this.bz(new mx.addon.setting.DoubleSetting((String) "WalkShakeSpeed", 12.0, 0.0, 30.0, 0.5, this.lR::y));
        this.lU = this.bz(new mx.addon.setting.DoubleSetting((String) "WalkShakeSmooth", 14.0, 0.0, 30.0, 0.5, this.lR::y));
        this.lV = this.bz(new mx.addon.setting.DoubleSetting((String) "WalkShakeMax", 8.0, 0.0, 30.0, 0.5, this.lR::y));
        this.lW = this.bA(new mx.addon.setting.BooleanSetting((String) "Blur", true).B());
        this.lX = this.bB(new mx.addon.setting.EnumSetting((String) "BlurType", BlurType.fv, this.lW::y));
        this.lY = this.bz(new mx.addon.setting.DoubleSetting((String) "Radius", 5.0, 0.0, 100.0, this.lW::y));
        this.lZ = this.bA(new mx.addon.setting.BooleanSetting((String) "Snow", true).B());
        this.ma = this.bB(new mx.addon.setting.EnumSetting((String) "SnowShape", SnowShape.nV, this.lZ::y));
        this.mb = this.bz(new mx.addon.setting.DoubleSetting((String) "SnowAmount", 120, 0, 600, this.lZ::y));
        this.mc = this.bz(new mx.addon.setting.DoubleSetting((String) "SnowSpeed", 38.0, 1.0, 160.0, 1.0, this.lZ::y));
        this.md = this.bz(new mx.addon.setting.DoubleSetting((String) "SnowSize", 1.8, 0.5, 5.0, 0.1, this.lZ::y));
        this.me = this.bz(new mx.addon.setting.DoubleSetting((String) "SnowAlpha", 160, 0, 255, this.lZ::y));
        this.mf = this.bz(new mx.addon.setting.DoubleSetting((String) "SnowWind", 10.0, -80.0, 80.0, 1.0, this.lZ::y));
        this.mg = this.bA(new mx.addon.setting.BooleanSetting((String) "Tips", true));
        this.mh = this.bA(new mx.addon.setting.BooleanSetting((String) "Elements", false).B().C(this::lI));
        this.mi = this.bA(new mx.addon.setting.BooleanSetting((String) "Line", true, this.mh::y));
        this.mj = this.by(new mx.addon.setting.ColorSetting((String) "Gear", -1, this.mh::y).f(false));
        this.mk = this.bB(new mx.addon.setting.EnumSetting((String) "ExpandIcon", ExpandIcon.fM, this.mh::y));
        this.ml = this.bA(new mx.addon.setting.BooleanSetting((String) "RecenterLayout", false, this.mh::y).C(this::lK));
        this.mm = this.bA(new mx.addon.setting.BooleanSetting((String) "Colors", false).B().C(this::lJ));
        this.mn = this.bB(new mx.addon.setting.EnumSetting((String) "ColorMode", ClickGuiColorMode.dy, this.mm::y));
        this.mo = this.bz(new mx.addon.setting.DoubleSetting((String) "RainbowSpeed", 1.0, 1.0, 10.0, 0.1, () -> this.mm.y() && (this.mn.al() == ClickGuiColorMode.dA || this.mn.al() == ClickGuiColorMode.dB)));
        this.mp = this.bz(new mx.addon.setting.DoubleSetting((String) "Saturation", 220.0, 1.0, 255.0, () -> this.mm.y() && (this.mn.al() == ClickGuiColorMode.dA || this.mn.al() == ClickGuiColorMode.dB)));
        this.mq = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 50, 0, 1000, () -> this.mm.y() && (this.mn.al() == ClickGuiColorMode.dA || this.mn.al() == ClickGuiColorMode.dB)));
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "FirstColor", new Color(0, 120, 212), () -> this.mm.y() && this.mn.al() == ClickGuiColorMode.dy));
        this.mr = this.by(new mx.addon.setting.ColorSetting((String) "SecondColor", new Color(255, 0, 0, 255), () -> this.mm.y() && this.mn.al() == ClickGuiColorMode.dz).f(true));
        this.ms = this.bz(new mx.addon.setting.DoubleSetting((String) "PulseSpeed", 1.0, 0.0, 5.0, 0.1, () -> this.mm.y() && this.mn.al() == ClickGuiColorMode.dz));
        this.counter = this.bz(new mx.addon.setting.DoubleSetting((String) "Counter", 10, 1, 50, () -> this.mm.y() && this.mn.al() == ClickGuiColorMode.dz));
        this.mu = this.by(new mx.addon.setting.ColorSetting((String) "ActiveColor", new Color(0, 120, 212), () -> this.mm.y() && this.mn.al() == ClickGuiColorMode.dy));
        this.mv = this.by(new mx.addon.setting.ColorSetting((String) "HoverColor", new Color(50, 50, 50, 200), this.mm::y));
        this.mw = this.by(new mx.addon.setting.ColorSetting((String) "DefaultColor", new Color(30, 30, 30, 236), this.mm::y));
        this.textColor = this.by(new mx.addon.setting.ColorSetting((String) "DefaultTextColor", new Color(220, 220, 220), this.mm::y));
        this.my = this.by(new mx.addon.setting.ColorSetting((String) "EnableTextColor", new Color(255, 255, 255), this.mm::y));
        this.mz = this.by(new mx.addon.setting.ColorSetting((String) "BackGround", new Color(30, 30, 30, 236), this.mm::y).f(true));
        this.mA = this.by(new mx.addon.setting.ColorSetting((String) "Tint", new Color(255, 0, 0, 80)).e(true).f(true));
        this.mB = this.by(new mx.addon.setting.ColorSetting((String) "End", new Color(255, 0, 0, 50), () -> this.mA.f));
        this.mC = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoSearchFocus", true)).D((String) "自动搜索聚焦");
        this.mE = 0.0;
        this.mF = new mx.addon.math.EasingAnimator();
        this.mG = new mx.addon.math.EasingAnimator();
        this.mI = false;
        this.mJ = -1;
        this.mN = -1;
        this.aU((String) "点击界面");
        ls = this;
        MxAddon.e.d(new ClickGuiHudListener(this));
    }

    public static int lT(int argb) {
        int var1 = argb >> 24 & 0xFF;
        int var2 = argb >> 16 & 0xFF;
        int var3 = argb >> 8 & 0xFF;
        int var4 = argb & 0xFF;
        return var1 << 24 | var4 << 16 | var3 << 8 | var2;
    }

    public Color lW() {
        return this.lX(0.0);
    }

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            this.lO();
            if (this.guiSound.u() && Bh.getSoundManager() != null) {
                Bh.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, this.lx.P()));
            }
            this.lL();
            Bh.setScreen(mx.addon.gui.ClickGuiScreen.o());
            mx.addon.gui.ClickGuiScreen.o().z();
        }
    }

    public int mn() {
        return Math.round(this.topAlpha.Q() * this.mk());
    }

    public void lO() {
        mx.addon.gui.setting.SettingBaseWidget.Io = this.mv.a().getRGB();
        mx.addon.gui.setting.SettingBaseWidget.Iq = this.textColor.a().getRGB();
        mx.addon.gui.setting.SettingBaseWidget.Ip = this.mw.a().getRGB();
        mx.addon.gui.setting.SettingBaseWidget.Ir = this.my.a().getRGB();
    }

    public void ma() {
        BackgroundStyle var1 = (BackgroundStyle) this.lu.al();
        if (var1 == null) {
            var1 = BackgroundStyle.iV;
        }
        if (var1 == BackgroundStyle.iV) {
            this.mz.b(new Color(30, 30, 30, 236));
            this.mz.f = true;
            this.lI.R(236.0);
        } else {
            if (var1 == BackgroundStyle.iW) {
                this.mz.f = false;
                this.mw.b(new Color(0, 0, 0, 50));
                this.lI.R(0.0);
            }
        }
    }

    public Color lX(double delay) {
        return this.lY(this.mu.a(), delay);
    }

    public boolean md() {
        return this.mi() || this.mc();
    }

    public float mk() {
        if (this.mc()) {
            return (float) Math.clamp(this.mD, 0.0, 1.0);
        } else if (this.lt.al() != ClickGuiStyle.Hologram) {
            return 1.0F;
        } else {
            float var1 = (float) this.mE;
            if (var1 < 0.0F) {
                return 0.0F;
            } else {
                return var1 > 1.0F ? 1.0F : var1;
            }
        }
    }

    static {
        NativeLoader.___(107, ClickGui.class);
        NativeRegistration.___107_100(ClickGui.class);
    }

    public void lS(int scaledHeight) {
        if (Bh != null) {
            if (this.mM != null) {
                Bh.getTextureManager().release(mK);
                this.mM = null;
            }
            if (this.mL != null) {
                this.mL.close();
                this.mL = null;
            }
            this.mN = scaledHeight;
            this.mL = new NativeImage(Format.RGBA, 1, scaledHeight, false);
            this.mM = new DynamicTexture(this.mL);
            if (RenderSystem.isOnRenderThread()) {
                this.mM.upload();
                Bh.getTextureManager().register(mK, this.mM);
            } else {
                RenderSystem.recordRenderCall(() -> {
                    this.mM.upload();
                    Bh.getTextureManager().register(mK, this.mM);
                });
            }
        }
    }

    public int ml() {
        return Math.round(this.lF.Q() * this.mk());
    }

    public int mg() {
        return this.mc() ? 8 : 1;
    }

    public double mj() {
        return this.lt.al() == ClickGuiStyle.Hologram ? this.mE : this.mD;
    }

    public boolean mc() {
        return this.lt.al() == ClickGuiStyle.LiquidGlass;
    }

    public void lL() {
        ArrayList var1 = mx.addon.gui.ClickGuiScreen.o().A();
        int var2 = this.lB.Q();
        int var3 = this.lA.Q();
        int var4 = Math.max(var2, var3);
        boolean var5 = this.mJ != var4;
        this.mJ = var4;
        int var6 = var4 + this.mg();
        int var7 = var1.size();
        int var8 = 10;
        int var9 = 4;
        if (Bh != null && Bh.getWindow() != null) {
            int var10 = Bh.getWindow().getGuiScaledWidth();
            int var11 = Bh.getWindow().getGuiScaledHeight();
            int var12 = var7 * var4 + (var7 - 1) * this.mg();
            var8 = Math.round(((float) var10 - var12) / 2.0F);
            var9 = Math.round(var11 / 6.0F);
        }
        boolean var20 = true;
        int var21 = Math.round(((float) var4 - var3) / 2.0F);
        int var22 = var8 + var21;
        for (mx.addon.gui.setting.SettingsPanel var14 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (var1)) {
            if (var14.ss() != var22 || var14.sv() != var9) {
                var20 = false;
                break;
            }
            var22 += var6;
        }
        boolean var23 = var5 && Bh != null && Bh.screen instanceof mx.addon.gui.ClickGuiScreen;
        int var24 = this.mf() + 5;
        int var15 = var8 + var21;
        for (mx.addon.gui.setting.SettingsPanel var17 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (var1)) {
            var17.sz(var3);
            var17.sA(var24);
            if (var20 || var23) {
                var17.su(var15);
                var17.sx(var9);
                var15 += var6;
            }
            for (mx.addon.gui.setting.SettingSection var19 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (var17.sH())) {
                var19.sA(this.me());
            }
        }
    }

    public int mo() {
        return Math.round(this.lI.Q() * this.mk());
    }

    public void lJ() {
        this.mm.x(false);
        this.mm.z(!this.mm.y());
    }

    public Color mh(int delay) {
        return this.lZ(delay);
    }

    public void lI() {
        this.mh.x(false);
        this.mh.z(!this.mh.y());
    }

    public int me() {
        return this.mc() ? Math.max(20, this.lz.Q()) : this.lz.Q();
    }

    public int lQ() {
        return this.mN;
    }

    public int mm() {
        return Math.round(this.lG.Q() * this.mk());
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.lO();
        if (!(Bh.screen instanceof mx.addon.gui.ClickGuiScreen)) {
            this.bl();
        }
    }

    public Color lY(Color customColor, double delay) {
        if (this.mc()) {
            return mx.addon.render.ColorMultiplier.k;
        } else {
            return this.mn.al() == ClickGuiColorMode.dy ? customColor : this.lZ(delay);
        }
    }

    @EventSubscribe
    public void lN(WindowResizeEvent event) {
    }

    public boolean mi() {
        return this.lt.al() == ClickGuiStyle.Hologram;
    }

    public void lR(int scaledHeight) {
        if (scaledHeight > 0 && Bh != null) {
            if (this.mM == null || this.mL == null || this.mN != scaledHeight) {
                this.lS(scaledHeight);
            }
            if (this.mM != null && this.mL != null && this.mN > 0) {
                long var2 = System.currentTimeMillis();
                double var4 = this.mo.O();
                double var6 = this.mq.O();
                float var8 = this.mp.P() / 255.0F;
                int var9 = this.mN;
                for (int var10 = 0; var10 < var9; var10++) {
                    double var11 = var10 * 0.25;
                    double var13 = Math.ceil((var2 * var4 + var11 * var6) / 20.0);
                    int var15 = Color.getHSBColor((float) (var13 % 360.0 / 360.0), var8, 1.0F).getRGB();
                    this.mL.setPixelRGBA(0, var10, lT(var15));
                }
                if (RenderSystem.isOnRenderThread()) {
                    this.mM.upload();
                } else {
                    RenderSystem.recordRenderCall(() -> this.mM.upload());
                }
            }
        }
    }

    public int mf() {
        return this.mc() ? Math.max(36, this.lC.Q()) : this.lC.Q();
    }

    public Color lZ(double delay) {
        if (this.mn.al() == ClickGuiColorMode.dz) {
            return this.mr.f ? mx.addon.render.ColorGradientUtils.f(this.H.a(), this.mr.a(), delay, this.counter.Q(), this.ms.O()) : mx.addon.render.ColorGradientUtils.g(this.H.a(), delay, this.counter.Q(), this.ms.O());
        } else if (this.mn.al() != ClickGuiColorMode.dA && this.mn.al() != ClickGuiColorMode.dB) {
            return this.H.a();
        } else {
            double var3 = Math.ceil((System.currentTimeMillis() * this.mo.O() + delay * this.mq.O()) / 20.0);
            return Color.getHSBColor((float) (var3 % 360.0 / 360.0), this.mp.P() / 255.0F, 1.0F);
        }
    }

    public void lM() {
        ArrayList var1 = mx.addon.gui.ClickGuiScreen.o().A();
        int var2 = this.lB.Q();
        int var3 = this.lA.Q();
        int var4 = Math.max(var2, var3);
        int var5 = var4 + this.mg();
        int var6 = var1.size();
        if (Bh != null && Bh.getWindow() != null) {
            int var7 = Bh.getWindow().getGuiScaledWidth();
            int var8 = Bh.getWindow().getGuiScaledHeight();
            int var9 = var6 * var4 + (var6 - 1) * this.mg();
            int var10 = Math.round(((float) var7 - var9) / 2.0F);
            int var11 = Math.round(var8 / 6.0F);
            int var12 = this.mf() + 5;
            int var13 = Math.round(((float) var4 - var3) / 2.0F);
            int var14 = var10 + var13;
            for (mx.addon.gui.setting.SettingsPanel var16 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (var1)) {
                var16.sz(var3);
                var16.sA(var12);
                var16.su(var14);
                var16.sx(var11);
                var14 += var5;
                for (mx.addon.gui.setting.SettingSection var18 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (var16.sH())) {
                    var18.sA(this.me());
                }
            }
        }
    }

    public void mb() {
        ClickGuiStyle var1 = (ClickGuiStyle) this.lt.al();
        if (var1 == null) {
            var1 = ClickGuiStyle.Static;
        }
        if (mx.addon.gui.ClickGuiScreen.n()) {
            this.lL();
        }
        this.H.b(new Color(0, 120, 212));
        this.mu.b(new Color(0, 120, 212));
        this.mv.b(new Color(50, 50, 50, 200));
        this.mw.b(new Color(30, 30, 30, 236));
        this.textColor.b(new Color(220, 220, 220));
        this.my.b(new Color(255, 255, 255));
        this.mz.b(new Color(30, 30, 30, 236));
        this.mz.f = true;
        this.H.d = false;
        this.mu.d = false;
        this.mA.d = false;
        this.mB.d = false;
        this.lF.R(150.0);
        this.lG.R(220.0);
        this.topAlpha.R(210.0);
        this.lI.R(236.0);
        if (var1 == ClickGuiStyle.LiquidGlass) {
            this.mm.x(false);
            this.mm.z(false);
            this.mn.am(ClickGuiColorMode.dy);
            this.H.b(mx.addon.render.ColorMultiplier.k);
            this.mu.b(mx.addon.render.ColorMultiplier.k);
            this.mv.b(mx.addon.render.ColorMultiplier.f);
            this.mw.b(mx.addon.render.ColorMultiplier.a);
            this.textColor.b(mx.addon.render.ColorMultiplier.i);
            this.my.b(mx.addon.render.ColorMultiplier.h);
            this.mz.b(mx.addon.render.ColorMultiplier.m);
            this.mA.b(mx.addon.render.ColorMultiplier.n);
            this.mB.b(mx.addon.render.ColorMultiplier.o);
            this.mr.f = false;
            this.lO();
            mx.addon.gui.ClickGuiController.a().j();
            if (mx.addon.gui.ClickGuiScreen.n()) {
                this.lL();
            }
        } else if (var1 == ClickGuiStyle.Static) {
            this.mm.x(false);
            this.mm.z(false);
            this.mn.am(ClickGuiColorMode.dy);
            this.mA.f = true;
            this.mA.d = false;
            this.mA.b(new Color(0, 120, 212, 36));
            this.mB.d = false;
            this.mB.b(new Color(0, 0, 255, 50));
            this.mr.f = false;
            this.ma();
        } else {
            this.mm.x(true);
            this.mm.z(true);
            if (var1 == ClickGuiStyle.RainbowDelay) {
                this.mn.am(ClickGuiColorMode.dA);
                this.mo.R(1.0);
                this.mp.R(210.0);
                this.mq.R(50.0);
                this.textColor.b(new Color(255, 255, 255));
                this.mA.f = true;
                this.mA.d = true;
                this.mB.d = false;
                this.mB.b(new Color(255, 255, 255, 50));
                this.mr.f = false;
                this.ma();
            } else if (var1 == ClickGuiStyle.SimpleRainbow) {
                this.mn.am(ClickGuiColorMode.dy);
                this.H.d = true;
                this.mu.d = true;
                this.mA.f = true;
                this.mA.d = true;
                this.mB.d = false;
                this.mB.b(new Color(255, 255, 255, 50));
                this.mr.f = false;
                this.ma();
            } else if (var1 == ClickGuiStyle.Spectrum) {
                this.mn.am(ClickGuiColorMode.dB);
                this.mo.R(1.0);
                this.mp.R(210.0);
                this.mq.R(50.0);
                this.mA.f = true;
                this.mA.d = true;
                this.mB.d = false;
                this.mB.b(new Color(255, 255, 255, 50));
                this.mr.f = false;
                this.ma();
            } else if (var1 == ClickGuiStyle.Pulse) {
                this.mn.am(ClickGuiColorMode.dz);
                this.ms.R(1.15);
                this.counter.R(14.0);
                this.H.b(new Color(0, 120, 212));
                this.mu.b(new Color(0, 120, 212));
                this.mr.b(new Color(255, 0, 0, 255));
                this.mr.f = true;
                this.mA.f = true;
                this.mA.d = false;
                this.mA.b(new Color(0, 120, 212, 36));
                this.mB.d = false;
                this.mB.b(new Color(255, 0, 0, 24));
                this.ma();
            } else {
                if (var1 == ClickGuiStyle.Hologram) {
                    this.mm.x(false);
                    this.mm.z(false);
                    this.mn.am(ClickGuiColorMode.dy);
                    this.H.b(new Color(0, 229, 255));
                    this.mu.b(new Color(0, 229, 255));
                    this.mv.b(new Color(14, 51, 64, 230));
                    this.mw.b(new Color(8, 26, 38, 200));
                    this.textColor.b(new Color(200, 244, 255));
                    this.my.b(new Color(0, 229, 255));
                    this.mz.f = false;
                    this.mz.b(new Color(10, 22, 32, 180));
                    this.H.d = false;
                    this.mu.d = false;
                    this.mA.f = true;
                    this.mA.d = false;
                    this.mA.b(new Color(0, 229, 255, 40));
                    this.mB.d = false;
                    this.mB.b(new Color(0, 128, 255, 25));
                    this.mr.f = false;
                    this.lF.R(150.0);
                    this.lG.R(225.0);
                    this.topAlpha.R(220.0);
                    this.lI.R(180.0);
                    this.lu.am(BackgroundStyle.iW);
                    this.ma();
                    mx.addon.gui.ClickGuiController.a().g();
                    mx.addon.gui.ClickGuiController.a().j();
                }
            }
        }
    }

    @Override
    public void z() {
        if (Bh.screen instanceof mx.addon.gui.ClickGuiScreen) {
            Bh.screen.onClose();
        }
        if (this.guiSound.u() && Bh.getSoundManager() != null) {
            Bh.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, this.lx.P()));
        }
        if (this.mM != null) {
            Bh.getTextureManager().release(mK);
            this.mM = null;
        }
        if (this.mL != null) {
            this.mL.close();
            this.mL = null;
        }
        this.mN = -1;
    }

    public Color lV(double delay) {
        return this.lY(this.H.a(), delay);
    }

    public ResourceLocation lP() {
        return mK;
    }

    public Color lU() {
        return this.lV(0.0);
    }

    public static ClickGui lH() {
        return ls;
    }

    public void lK() {
        this.ml.x(false);
        this.lM();
    }

    public static native Object mr(char var0);
}
