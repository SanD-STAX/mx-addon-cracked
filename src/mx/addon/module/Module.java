/*
 * [去混淆] 原类: a.a.a.b.a.b
 * [去混淆] 新类: mx.addon.module.Module
 * [去混淆] 角色: Module - 所有功能模块的抽象基类，持有名称、分类、设置、启用状态、事件回调
 */
package mx.addon.module;

import mx.addon.event.ClientChatMessageEvent;
import mx.addon.module.NotificationEntry;
import mx.addon.module.Colors;
import mx.addon.module.AntiCheat;
import mx.addon.module.ClientSetting;
import mx.addon.module.Baritone;
import mx.addon.module.HUD;
import mx.addon.module.ClientSettingStyle;
import mx.addon.manager.CommandManager;
import mx.addon.MxAddon;
import java.awt.Color;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;

public abstract class Module extends mx.addon.module.NamedObject {

    private String bv;

    private final Category bs;

    private final mx.addon.setting.KeybindSetting key;

    public final mx.addon.setting.BooleanSetting bp;

    private final List bq = new ArrayList();

    private final String br;

    protected boolean bu;

    static Object bw;

    public Category aZ() {
        return this.bs;
    }

    public void bi() {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            mx.addon.module.DynamicIsland.zw.clear();
        }
    }

    public void z() {
    }

    public void bh(String icon, String message, int time, Boolean reversed, String id) {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            NotificationEntry var6 = new NotificationEntry(icon, message, time, reversed, id);
            mx.addon.module.DynamicIsland.zw.put(var6.e != null ? var6.e : String.valueOf(var6.hashCode()), var6);
        }
    }

    public void bn(String message) {
        MxAddon.e.b(new ClientChatMessageEvent(message));
    }

    public static boolean bH() {
        return mx.addon.nativebridge.NativeBridge02.bH();
    }

    public mx.addon.setting.ActionSetting bE(mx.addon.setting.ActionSetting setting) {
        this.bw(setting);
        return setting;
    }

    public List bF() {
        return this.bq;
    }

    public void bt() {
    }

    private boolean aR() {
        return this instanceof mx.addon.module.ClickGui;
    }

    public void v() {
    }

    public mx.addon.setting.KeybindSetting bC(mx.addon.setting.KeybindSetting setting) {
        this.bw(setting);
        return setting;
    }

    public void bk() {
        if (!this.bu) {
            if (!bG() && this.bp.u() && ClientSetting.Xp.moduleToggle.u() && !this.aT()) {
                int var1 = ClientSetting.Xp.Dt.u() ? this.hashCode() : -1;
                switch((ClientSettingStyle) ClientSetting.Xp.style.al()) {
                    case gl:
                        CommandManager.HP("§2[+] §f" + this.aX(), var1);
                        break;
                    case gm:
                        CommandManager.HP(this.aZ().name().toLowerCase() + "." + this.aX().toLowerCase() + ".§aenable", var1);
                        break;
                    case gn:
                        CommandManager.HP(this.aX().toLowerCase() + " §aenabled", var1);
                        break;
                    case gs:
                        CommandManager.HP("§b" + this.aX() + " §aEnabled.", var1);
                        break;
                    case go:
                        CommandManager.HP("§f" + this.aX() + " §aEnabled", var1);
                        break;
                    case gp:
                        CommandManager.HP("§7" + this.aX() + " toggled §aon", var1);
                        break;
                    case gt:
                        CommandManager.HP(this.aX() + " §a开启", var1);
                        break;
                    case gr:
                        CommandManager.HQ("§f[§b" + ClientSetting.Xp.notification.ab() + "§f] [§3" + this.aX() + "§f] §7toggled §aon", var1);
                        break;
                    case gq:
                        CommandManager.HQ("§l" + this.aX() + " §aenabled.", var1);
                }
                this.bg("V", this.aX() + " has been §aEnabled§f!", true, String.valueOf(var1));
            }
            if (MxAddon.j != null) {
                MxAddon.j.AZ(this, true);
            }
            this.bu = true;
            MxAddon.x.ti(this, this::bq, this::bl);
            MxAddon.e.d(this);
            try {
                this.br();
                this.v();
            } catch (NullPointerException var2) {
                MxAddon.d.log(Level.SEVERE, String.format("A NPE occurred at %s", this.gR()), (Throwable) var2);
            }
        }
    }

    public void aU(String chinese) {
        this.bv = chinese;
    }

    public void bu() {
        for (Object var2 : this.bF()) {
            String var3 = this.gR() + "_" + ((mx.addon.setting.Setting) var2).H();
            Objects.requireNonNull(var2);
            switch(var2) {
                case mx.addon.setting.BooleanSetting var6:
                    var6.x(MxAddon.l.ai(var3, var6.E()));
                    break;
                case mx.addon.setting.DoubleSetting var7:
                    var7.R(MxAddon.l.ag(var3, (float) var7.N()));
                    break;
                case mx.addon.setting.HoldKeybindSetting var8:
                    var8.c(MxAddon.l.af(var3, var8.t()));
                    break;
                case mx.addon.setting.KeybindSetting var9:
                    var9.c(MxAddon.l.af(var3, var9.t()));
                    var9.s(MxAddon.l.ah(var3 + "_hold"));
                    break;
                case mx.addon.setting.EnumSetting var10:
                    var10.ai(MxAddon.l.aj(var3));
                    break;
                case mx.addon.setting.ColorSetting var11:
                    var11.b(new Color(MxAddon.l.af(var3, var11.i().getRGB()), true));
                    boolean var14;
                    if (MxAddon.l.aj(var3 + "Rainbow") != null) {
                        var14 = MxAddon.l.ai(var3 + "Rainbow", var11.k());
                    } else {
                        var14 = MxAddon.l.ai(var3 + "Sync", var11.k());
                    }
                    var11.d(var14);
                    if (var11.e) {
                        var11.f = MxAddon.l.ai(var3 + "Boolean", var11.j());
                    }
                    break;
                case mx.addon.setting.StringSetting var12:
                    var12.ac(MxAddon.l.X(var3, var12.ae()));
                    break;
                default:
            }
        }
        boolean var13 = MxAddon.l.ai(this.gR() + "_state", this instanceof HUD);
        if (var13 != this.bu) {
            this.bo(var13);
        }
    }

    public mx.addon.setting.StringSetting bx(mx.addon.setting.StringSetting setting) {
        this.bw(setting);
        return setting;
    }

    public String aW() {
        return this.ak() == null ? "" : " §7[§f" + this.ak() + "§7]";
    }

    public void bl() {
        if (this.bu) {
            if (!bG() && this.bp.u() && ClientSetting.Xp.moduleToggle.u() && !this.aT()) {
                int var1 = ClientSetting.Xp.Dt.u() ? this.hashCode() : -1;
                switch((ClientSettingStyle) ClientSetting.Xp.style.al()) {
                    case gl:
                        CommandManager.HP("§4[-] §f" + this.aX(), var1);
                        break;
                    case gm:
                        CommandManager.HP(this.aZ().name().toLowerCase() + "." + this.aX().toLowerCase() + ".§cdisable", var1);
                        break;
                    case gn:
                        CommandManager.HP(this.aX().toLowerCase() + " §cdisabled", var1);
                        break;
                    case gs:
                        CommandManager.HP("§b" + this.aX() + " §cDisabled.", var1);
                        break;
                    case go:
                        CommandManager.HP("§f" + this.aX() + " §cDisabled", var1);
                        break;
                    case gp:
                        CommandManager.HP("§7" + this.aX() + " toggled §coff", var1);
                        break;
                    case gt:
                        CommandManager.HP(this.aX() + " §c关闭", var1);
                        break;
                    case gr:
                        CommandManager.HQ("§f[§b" + ClientSetting.Xp.notification.ab() + "§f] [§3" + this.aX() + "§f] §7toggled §coff", var1);
                        break;
                    case gq:
                        CommandManager.HQ("§l" + this.aX() + " §cdisabled.", var1);
                }
                this.bg("X", this.aX() + " has been §cDisabled§f!", true, String.valueOf(var1));
            }
            if (MxAddon.j != null) {
                MxAddon.j.AZ(this, false);
            }
            this.bu = false;
            MxAddon.x.tj(this);
            MxAddon.e.j(this);
            this.br();
            this.z();
        }
    }

    public void am() {
    }

    public String aX() {
        return ClientSetting.Xp.chinese.u() && this.bv != null ? this.bv : this.gR();
    }

    public mx.addon.setting.HoldKeybindSetting bD(mx.addon.setting.HoldKeybindSetting setting) {
        this.bw(setting);
        return setting;
    }

    public boolean bb() {
        return this.bu;
    }

    public boolean aT() {
        return false;
    }

    public Module(String name, Category category) {
        this(name, "", category);
    }

    public void D(GuiGraphics drawContext, float tickDelta) {
    }

    private boolean aS() {
        return this instanceof Colors || this instanceof Baritone || this instanceof AntiCheat || this instanceof ClientSetting || this instanceof HUD;
    }

    public void br() {
    }

    public void bs() {
    }

    public void bw(mx.addon.setting.Setting setting) {
        this.bq.add(setting);
    }

    public void bf(String title, String message) {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            NotificationEntry var3 = new NotificationEntry(title, message);
            mx.addon.module.DynamicIsland.zw.put(var3.e != null ? var3.e : String.valueOf(var3.hashCode()), var3);
        }
    }

    public mx.addon.setting.DoubleSetting bz(mx.addon.setting.DoubleSetting setting) {
        this.bw(setting);
        return setting;
    }

    public Module(String name, String description, Category category) {
        super(name);
        this.bs = category;
        this.br = description;
        this.key = this.bC(new mx.addon.setting.KeybindSetting("Key", this.aR() ? 344 : -1)).o("按键");
        this.bp = this.bA(new mx.addon.setting.BooleanSetting("Drawn", !this.aS())).D("显示");
    }

    public String aV() {
        return this.aX() + this.aW();
    }

    public mx.addon.setting.EnumSetting bB(mx.addon.setting.EnumSetting setting) {
        this.bw(setting);
        return setting;
    }

    public void bj() {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            mx.addon.module.DynamicIsland.zw.entrySet().removeIf(entry -> ((NotificationEntry) ((java.util.Map.Entry) entry).getValue()).a == mx.addon.module.NotificationType.bn);
        }
    }

    public boolean bp(String rkey) {
        if (rkey.equalsIgnoreCase("none")) {
            this.key.c(-1);
            return true;
        } else {
            int var2;
            try {
                var2 = InputConstants.getKey("key.keyboard." + rkey.toLowerCase()).getValue();
            } catch (NumberFormatException var4) {
                if (!bG()) {
                    this.bm("§4Bad bind!");
                }
                return false;
            }
            if (rkey.equalsIgnoreCase("none")) {
                var2 = -1;
            }
            if (var2 == 0) {
                return false;
            } else {
                this.key.c(var2);
                return true;
            }
        }
    }

    public boolean bc() {
        return !this.bb();
    }

    public void bd() {
        if (this.bb()) {
            this.bl();
        } else {
            this.bk();
        }
    }

    public String aY() {
        return this.br;
    }

    public String ak() {
        return null;
    }

    public void be(String message) {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            NotificationEntry var2 = new NotificationEntry(message);
            mx.addon.module.DynamicIsland.zw.put(var2.e != null ? var2.e : String.valueOf(var2.hashCode()), var2);
        }
    }

    static {
        // [deobfuscated] recovered string pool (10 entries)
      bw = new Object[] { "V", "A NPE occurred at %s", "", "X", "Key", "按键", "Drawn", "显示", "none", "§4Bad bind!" };

    }

    public void bm(String message) {
        CommandManager.bm(message);
    }

    public void bo(boolean state) {
        if (this.bu != state) {
            if (state) {
                this.bk();
            } else {
                this.bl();
            }
        }
    }

    public mx.addon.setting.KeybindSetting ba() {
        return this.key;
    }

    public mx.addon.setting.ColorSetting by(mx.addon.setting.ColorSetting setting) {
        this.bw(setting);
        return setting;
    }

    public void bg(String icon, String message, Boolean isIcon, String id) {
        if (mx.addon.module.DynamicIsland.zt.bb()) {
            NotificationEntry var5 = new NotificationEntry(icon, message, isIcon, id);
            mx.addon.module.DynamicIsland.zw.put(var5.e != null ? var5.e : String.valueOf(var5.hashCode()), var5);
        }
    }

    public mx.addon.setting.BooleanSetting bA(mx.addon.setting.BooleanSetting setting) {
        this.bw(setting);
        return setting;
    }

    public static void bI(PredictiveAction packetCreator) {
        if (Bh.getConnection() != null && Bh.level != null) {
            BlockStatePredictionHandler var1 = Bh.level.getBlockStatePredictionHandler().startPredicting();
            try {
                int var2 = var1.currentSequence();
                Bh.getConnection().send(packetCreator.predict(var2));
            } catch (Throwable var5) {
                if (var1 != null) {
                    try {
                        var1.close();
                    } catch (Throwable var4) {
                        var5.addSuppressed(var4);
                    }
                }
                throw var5;
            }
            if (var1 != null) {
                var1.close();
            }
        }
    }

    public static boolean bG() {
        return Bh.player == null || Bh.player.input == null || Bh.level == null;
    }

    public void bq() {
    }

    public void bv(PrintWriter options, PrintWriter bindings) {
        for (Object var4 : this.bF()) {
            String var5 = this.gR() + "_" + ((mx.addon.setting.Setting) var4).H();
            Objects.requireNonNull(var4);
            switch(var4) {
                case mx.addon.setting.BooleanSetting var8:
                    options.println(var5 + ":" + var8.u());
                    break;
                case mx.addon.setting.DoubleSetting var9:
                    options.println(var5 + ":" + var9.O());
                    break;
                case mx.addon.setting.HoldKeybindSetting var10:
                    bindings.println(var5 + ":" + var10.m());
                    break;
                case mx.addon.setting.KeybindSetting var11:
                    bindings.println(var5 + ":" + var11.m());
                    bindings.println(var5 + "_hold:" + var11.r());
                    break;
                case mx.addon.setting.EnumSetting var12:
                    options.println(var5 + ":" + var12.al().name());
                    break;
                case mx.addon.setting.ColorSetting var13:
                    options.println(var5 + ":" + var13.a().getRGB());
                    options.println(var5 + "Rainbow:" + var13.d);
                    if (var13.e) {
                        options.println(var5 + "Boolean:" + var13.f);
                    }
                    break;
                case mx.addon.setting.StringSetting var14:
                    options.println(var5 + ":" + var14.ab());
                    break;
                default:
            }
        }
        options.println(this.gR() + "_state:" + this.bb());
    }

    public void M(PoseStack matrixStack) {
    }

    private static Object bK(char var0) {
        return ((Object[]) bw)[var0];
    }
}
