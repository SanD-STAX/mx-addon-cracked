/*
 * [去混淆] 原类: a.a.a.b.a.a.i.R
 * [去混淆] 新类: mx.addon.module.ClientSetting
 * [去混淆] 真实模块名: ClientSetting
 * [去混淆] 角色: Client 分类模块类（真实模块名: ClientSetting）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.RenderHudEvent;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ClientSetting extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting hideIndicator;

    private final List XW;

    public final mx.addon.setting.DoubleSetting bannerOffset;

    public final mx.addon.setting.BooleanSetting Dt;

    public final mx.addon.setting.StringSetting windowTitle;

    public final mx.addon.setting.StringSetting prefix;

    public final mx.addon.setting.BooleanSetting fuckFpsLimit;

    public final mx.addon.setting.DoubleSetting XN;

    public final mx.addon.setting.DoubleSetting wN;

    public final mx.addon.setting.EnumSetting XK;

    public final mx.addon.setting.DoubleSetting offset;

    public final mx.addon.setting.BooleanSetting caughtException;

    public final mx.addon.setting.BooleanSetting cancelChat;

    public final mx.addon.setting.BooleanSetting wH;

    public final mx.addon.setting.BooleanSetting Xq;

    public final mx.addon.setting.BooleanSetting titleFix;

    public static ClientSetting Xp;

    public final mx.addon.setting.BooleanSetting iu;

    public final mx.addon.setting.ColorSetting H;

    public final mx.addon.setting.BooleanSetting darkening;

    public final mx.addon.setting.EnumSetting XE;

    public final mx.addon.setting.BooleanSetting moduleToggle;

    public final mx.addon.setting.DoubleSetting XP;

    public final mx.addon.setting.DoubleSetting XM;

    public final mx.addon.setting.BooleanSetting titleOverride;

    public final mx.addon.setting.BooleanSetting keepHistory;

    private final Map XX;

    private final mx.addon.setting.BooleanSetting hotbarAnim;

    public final mx.addon.setting.BooleanSetting redirect;

    public final mx.addon.setting.BooleanSetting showRotations;

    public static mx.addon.math.EasingAnimator mG;

    public final mx.addon.setting.StringSetting notification;

    public final mx.addon.setting.BooleanSetting bannerSound;

    private final mx.addon.setting.BooleanSetting blockTickNausea;

    public final mx.addon.setting.EnumSetting style;

    public final mx.addon.setting.BooleanSetting log;

    public final mx.addon.setting.DoubleSetting hotbarTime;

    public final mx.addon.setting.BooleanSetting mioCompatible;

    public final mx.addon.setting.BooleanSetting chinese;

    public final mx.addon.setting.EnumSetting wO;

    public final mx.addon.setting.BooleanSetting toggleBanner;

    public final mx.addon.setting.BooleanSetting infiniteChat;

    public final mx.addon.setting.BooleanSetting debugException;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", ClientSettingPage.dk));

    public final mx.addon.setting.BooleanSetting optimizedCalc;

    public static boolean $skidonion$657044702;

    public ClientSetting() {
        super((String) "ClientSetting", mx.addon.module.Category.Client);
        this.Xq = this.bA(new mx.addon.setting.BooleanSetting((String) "1.12", false, () -> this.ec.aq(ClientSettingPage.dk)));
        this.showRotations = this.bA(new mx.addon.setting.BooleanSetting((String) "ShowRotations", true, () -> this.ec.aq(ClientSettingPage.dk)).B());
        this.wH = this.bA(new mx.addon.setting.BooleanSetting((String) "Sync", false, () -> this.ec.aq(ClientSettingPage.dk) && this.showRotations.y()));
        this.titleFix = this.bA(new mx.addon.setting.BooleanSetting((String) "TitleFix", true, () -> this.ec.aq(ClientSettingPage.dk)));
        this.fuckFpsLimit = this.bA(new mx.addon.setting.BooleanSetting((String) "FuckFPSLimit", true, () -> this.ec.aq(ClientSettingPage.dk)));
        this.blockTickNausea = this.bA(new mx.addon.setting.BooleanSetting((String) "BlockTickNausea", true, () -> this.ec.aq(ClientSettingPage.dk)));
        this.optimizedCalc = this.bA(new mx.addon.setting.BooleanSetting((String) "OptimizedCalc", false, () -> this.ec.aq(ClientSettingPage.dk)));
        this.mioCompatible = this.bA(new mx.addon.setting.BooleanSetting((String) "MioCompatible", false, () -> this.ec.aq(ClientSettingPage.dk)));
        this.prefix = this.bx(new mx.addon.setting.StringSetting((String) "Prefix", (String) ";", () -> this.ec.aq(ClientSettingPage.dm)));
        this.chinese = this.bA(new mx.addon.setting.BooleanSetting((String) "Chinese", false, () -> this.ec.aq(ClientSettingPage.dm)));
        this.titleOverride = this.bA(new mx.addon.setting.BooleanSetting((String) "TitleOverride", true, () -> this.ec.aq(ClientSettingPage.dm)).B());
        this.windowTitle = this.bx(new mx.addon.setting.StringSetting((String) "WindowTitle", (String) "MXTOP", () -> this.ec.aq(ClientSettingPage.dm) && this.titleOverride.y()));
        this.debugException = this.bA(new mx.addon.setting.BooleanSetting((String) "DebugException", true, () -> this.ec.aq(ClientSettingPage.dm)));
        this.caughtException = this.bA(new mx.addon.setting.BooleanSetting((String) "CaughtException", false, () -> this.ec.aq(ClientSettingPage.dm)).B());
        this.log = this.bA(new mx.addon.setting.BooleanSetting((String) "Log", true, () -> this.ec.aq(ClientSettingPage.dm) && this.caughtException.y()));
        this.hotbarAnim = this.bA(new mx.addon.setting.BooleanSetting((String) "HotbarAnim", true, () -> this.ec.aq(ClientSettingPage.dl)));
        this.hotbarTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HotbarTime", 100, 0, 1000, () -> this.ec.aq(ClientSettingPage.dl)));
        this.XE = this.bB(new mx.addon.setting.EnumSetting((String) "AnimEase", mx.addon.math.EasingFunction.CubicInOut, () -> this.ec.aq(ClientSettingPage.dl)));
        this.darkening = this.bA(new mx.addon.setting.BooleanSetting((String) "Darkening", true, () -> this.ec.aq(ClientSettingPage.dl)));
        this.notification = this.bx(new mx.addon.setting.StringSetting((String) "Notification", (String) "[MXTOP]", () -> this.ec.al() == ClientSettingPage.dn));
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 38, 38), () -> this.ec.al() == ClientSettingPage.dn));
        this.style = this.bB(new mx.addon.setting.EnumSetting((String) "Style", ClientSettingStyle.gl, () -> this.ec.al() == ClientSettingPage.dn));
        this.moduleToggle = this.bA(new mx.addon.setting.BooleanSetting((String) "ModuleToggle", true, () -> this.ec.al() == ClientSettingPage.dn).B());
        this.Dt = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyOne", false, () -> this.ec.al() == ClientSettingPage.dn && this.moduleToggle.y()));
        this.toggleBanner = this.bA(new mx.addon.setting.BooleanSetting((String) "ToggleBanner", true, () -> this.ec.al() == ClientSettingPage.dn).B());
        this.XK = this.bB(new mx.addon.setting.EnumSetting((String) "BannerStack", BannerStack.kJ, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y()));
        this.bannerOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "BannerOffset", 5, 0, 1000, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y()));
        this.XM = this.bz(new mx.addon.setting.DoubleSetting((String) "BannerFade", 160, 0, 1000, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y()));
        this.XN = this.bz(new mx.addon.setting.DoubleSetting((String) "BannerHold", 1000, 0, 3000, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y()));
        this.bannerSound = this.bA(new mx.addon.setting.BooleanSetting((String) "BannerSound", true, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y()).B());
        this.XP = this.bz(new mx.addon.setting.DoubleSetting((String) "BannerPitch", 1.0, 0.5, 2.0, 0.05, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y() && this.bannerSound.u()));
        this.redirect = this.bA(new mx.addon.setting.BooleanSetting((String) "Redirect", false, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y())).D((String) "聊天跳转");
        this.cancelChat = this.bA(new mx.addon.setting.BooleanSetting((String) "CancelChat", false, () -> this.ec.al() == ClientSettingPage.dn && this.toggleBanner.y() && this.redirect.u())).D((String) "取消聊天");
        this.keepHistory = this.bA(new mx.addon.setting.BooleanSetting((String) "KeepHistory", true, () -> this.ec.al() == ClientSettingPage.do_));
        this.infiniteChat = this.bA(new mx.addon.setting.BooleanSetting((String) "InfiniteChat", true, () -> this.ec.al() == ClientSettingPage.do_));
        this.hideIndicator = this.bA(new mx.addon.setting.BooleanSetting((String) "HideIndicator", true, () -> this.ec.al() == ClientSettingPage.do_));
        this.wN = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimationTime", 300, 0, 1000, () -> this.ec.al() == ClientSettingPage.do_));
        this.wO = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut, () -> this.ec.al() == ClientSettingPage.do_));
        this.offset = this.bz(new mx.addon.setting.DoubleSetting((String) "Offset", -40, -200, 100, () -> this.ec.al() == ClientSettingPage.do_));
        this.iu = this.bA(new mx.addon.setting.BooleanSetting((String) "Fade", true, () -> this.ec.al() == ClientSettingPage.do_));
        this.XW = new LinkedList();
        this.XX = new ConcurrentHashMap();
        this.aU((String) "客户端设置");
        Xp = this;
        MxAddon.e.d(this);
    }

    private void KS(GuiGraphics context) {
        if (Bh.getWindow() != null) {
            int var2 = Bh.getWindow().getGuiScaledWidth() / 2;
            int var3 = HUD.rV.oS();
            int var4 = (int) (var3 + 3.5) * (this.XK.aq(BannerStack.kJ) ? 1 : -1);
            int var5 = 0;
            ListIterator var6 = this.XW.listIterator(this.XW.size());
            while (var6.hasPrevious()) {
                ClientSettingAnimator var7 = (ClientSettingAnimator) var6.previous();
                if (var7.d()) {
                    this.XX.remove(var7.d);
                    var6.remove();
                } else {
                    var7.a(var5, var4);
                    var5++;
                }
            }
            Iterator var15 = this.XW.iterator();
            while (var15.hasNext()) {
                ClientSettingAnimator var8 = (ClientSettingAnimator) var15.next();
                double var9 = var8.c();
                float var11 = (float) (var8.e + var9 + this.bannerOffset.Q());
                int var12 = var2 - HUD.rV.oO(var8.f) / 2;
                float var13 = (float) var8.b();
                if (var13 < 0.1) {
                    this.XX.remove(var8.d);
                    var15.remove();
                }
                Color var14 = mx.addon.render.ColorGradientUtils.d(this.H.a(), (int) (this.H.a().getAlpha() * var13));
                mx.addon.render.TextRenderer.zM(context, var8.f, var12, (int) var11, var14.getRGB(), HUD.rV.jZ.u(), HUD.rV.aZ.u());
            }
        }
    }

    static {
        NativeLoader.___(476, ClientSetting.class);
        NativeRegistration.___476_100(ClientSetting.class);
    }

    @Override
    public boolean bb() {
        return true;
    }

    @Override
    public void bk() {
        this.bu = true;
    }

    public boolean KQ() {
        return this.bb() && this.hotbarAnim.u();
    }

    @EventSubscribe
    private void KR(RenderHudEvent event) {
        if (this.toggleBanner.u()) {
            this.KS(event.b);
        }
    }

    @EventSubscribe
    public void KT(mx.addon.event.ClientChatMessageEvent event) {
        if (this.toggleBanner.u() && Bh.getWindow() != null) {
            if (this.bannerSound.u() && Bh.player != null) {
                Bh.player.playSound(SoundEvents.UI_TOAST_IN, 1.0F, this.XP.P());
            }
            if (event.z()) {
                ClientSettingAnimator var2 = (ClientSettingAnimator) this.XX.putIfAbsent(event.A(), new ClientSettingAnimator(this, event.B(), event.A()));
                if (var2 == null) {
                    this.XW.add((ClientSettingAnimator) this.XX.get(event.A()));
                } else {
                    var2.f = event.B();
                }
            } else {
                this.XW.add(new ClientSettingAnimator(this, event.B(), -1));
            }
        }
    }

    public boolean KP() {
        return this.bb() && this.blockTickNausea.u();
    }

    @Override
    public void bl() {
        this.bu = true;
    }

    private static native Object KU(char var0);
}
