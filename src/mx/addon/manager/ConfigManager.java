/*
 * [去混淆] 原类: a.a.a.c.a.z
 * [去混淆] 新类: mx.addon.manager.ConfigManager
 * [去混淆] 角色: ConfigManager - options.txt / bindings.txt 读写与 HUD 坐标键管理
 */
package mx.addon.manager;

import com.google.common.base.Splitter;
import mx.addon.MxAddon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

public class ConfigManager extends mx.addon.config.MxPaths {

    public static File w;

    private final Hashtable x = new Hashtable();

    public static File t;

    static Object y;

    public int af(String setting, int defaultValue) {
        String var3 = (String) this.x.get(setting);
        return var3 != null && this.ak(var3) ? Integer.parseInt(var3) : defaultValue;
    }

    public String X(String setting, String defaultValue) {
        return this.x.get(setting) == null ? defaultValue : (String) this.x.get(setting);
    }

    public boolean al(String str) {
        String var2 = "^[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?$";
        return str.matches(var2);
    }

    public float ag(String setting, float defaultValue) {
        String var3 = (String) this.x.get(setting);
        return var3 != null && this.al(var3) ? Float.parseFloat(var3) : defaultValue;
    }

    public boolean ai(String setting, boolean defaultValue) {
        if (this.x.get(setting) != null) {
            String var3 = (String) this.x.get(setting);
            return Boolean.parseBoolean(var3);
        } else {
            return defaultValue;
        }
    }

    static {
        // [deobfuscated] recovered string pool (30 entries)
      y = new Object[] { "^[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?$", "options.txt", "bindings.txt", "^[-+]?[\\d]*$", "[MXTOP] Failed to load settings", "armor_x", "armor_y", "totem_x", "totem_y", "turtle_x", "turtle_y", "ingamehud_x", "ingamehud_y", "playerinfo_x", "playerinfo_y", "targethud_x", "targethud_y", "radar_x", "radar_y", "potion_x", "potion_y", "watermark_x", "watermark_y", "playerdoll_x", "playerdoll_y", "playerdoll_w", "playerdoll_h", "inventoryviewer_x", "inventoryviewer_y", "[MXTOP] Failed to save settings" };

        t = a("options.txt");
        w = a("bindings.txt");
    }

    public boolean ak(String str) {
        Pattern var2 = Pattern.compile("^[-+]?[\\d]*$");
        return var2.matcher(str).matches();
    }

    public boolean ah(String setting) {
        String var2 = (String) this.x.get(setting);
        return Boolean.parseBoolean(var2);
    }

    public String aj(String setting) {
        return (String) this.x.get(setting);
    }

    public void U() {
        this.x.clear();
        Splitter var1 = Splitter.on(':');
        try {
            if (t.exists()) {
                try (FileInputStream var2 = new FileInputStream(t)) {
                    for (String var5 : IOUtils.readLines(var2, StandardCharsets.UTF_8)) {
                        try {
                            Iterator var6 = var1.limit(2).split(var5).iterator();
                            this.x.put((String) var6.next(), (String) var6.next());
                        } catch (Exception var10) {
                            System.out.println("Skipping bad option: " + var5);
                        }
                    }
                }
            }
            if (w.exists()) {
                try (FileInputStream var14 = new FileInputStream(w)) {
                    for (String var21 : IOUtils.readLines(var14, StandardCharsets.UTF_8)) {
                        try {
                            Iterator var22 = var1.limit(2).split(var21).iterator();
                            this.x.put((String) var22.next(), (String) var22.next());
                        } catch (Exception var9) {
                            System.out.println("Skipping bad binding: " + var21);
                        }
                    }
                }
            }
        } catch (Exception var13) {
            var13.printStackTrace();
            System.out.println("[MXTOP] Failed to load settings");
        }
        for (mx.addon.module.Module var18 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AT())) {
            var18.bu();
        }
        for (mx.addon.gui.setting.SettingsPanel var19 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
            var19.su(MxAddon.l.af(var19.gR() + "_x", var19.st()));
            var19.sx(MxAddon.l.af(var19.gR() + "_y", var19.sw()));
            var19.lk(MxAddon.l.ai(var19.gR() + "_open", var19.sF()));
        }
        MxAddon.A.OS.l(MxAddon.l.af("armor_x", MxAddon.A.OS.h()));
        MxAddon.A.OS.m(MxAddon.l.af("armor_y", MxAddon.A.OS.i()));
        MxAddon.A.OT.l(MxAddon.l.af("totem_x", MxAddon.A.OT.h()));
        MxAddon.A.OT.m(MxAddon.l.af("totem_y", MxAddon.A.OT.i()));
        MxAddon.A.OU.l(MxAddon.l.af("turtle_x", MxAddon.A.OU.h()));
        MxAddon.A.OU.m(MxAddon.l.af("turtle_y", MxAddon.A.OU.i()));
        MxAddon.A.OV.l(MxAddon.l.af("ingamehud_x", MxAddon.A.OV.h()));
        MxAddon.A.OV.m(MxAddon.l.af("ingamehud_y", MxAddon.A.OV.i()));
        MxAddon.A.OW.l(MxAddon.l.af("playerinfo_x", MxAddon.A.OW.h()));
        MxAddon.A.OW.m(MxAddon.l.af("playerinfo_y", MxAddon.A.OW.i()));
        MxAddon.A.OX.l(MxAddon.l.af("targethud_x", MxAddon.A.OX.h()));
        MxAddon.A.OX.m(MxAddon.l.af("targethud_y", MxAddon.A.OX.i()));
        MxAddon.A.OY.l(MxAddon.l.af("radar_x", MxAddon.A.OY.h()));
        MxAddon.A.OY.m(MxAddon.l.af("radar_y", MxAddon.A.OY.i()));
        MxAddon.A.OZ.l(MxAddon.l.af("potion_x", MxAddon.A.OZ.h()));
        MxAddon.A.OZ.m(MxAddon.l.af("potion_y", MxAddon.A.OZ.i()));
        MxAddon.A.Pa.l(MxAddon.l.af("watermark_x", MxAddon.A.Pa.h()));
        MxAddon.A.Pa.m(MxAddon.l.af("watermark_y", MxAddon.A.Pa.i()));
        MxAddon.A.Pb.l(MxAddon.l.af("playerdoll_x", MxAddon.A.Pb.h()));
        MxAddon.A.Pb.m(MxAddon.l.af("playerdoll_y", MxAddon.A.Pb.i()));
        MxAddon.A.Pb.n(MxAddon.l.af("playerdoll_w", MxAddon.A.Pb.k()));
        MxAddon.A.Pb.o(MxAddon.l.af("playerdoll_h", MxAddon.A.Pb.j()));
        MxAddon.A.Pc.l(MxAddon.l.af("inventoryviewer_x", MxAddon.A.Pc.h()));
        MxAddon.A.Pc.m(MxAddon.l.af("inventoryviewer_y", MxAddon.A.Pc.i()));
        mx.addon.gui.ClickGuiScreen.o().q(true);
    }

    public void K() {
        PrintWriter var1 = null;
        PrintWriter var2 = null;
        try {
            var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(t), StandardCharsets.UTF_8));
            var2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(w), StandardCharsets.UTF_8));
            for (mx.addon.gui.setting.SettingsPanel var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
                var1.println(var4.gR() + "_x:" + var4.st());
                var1.println(var4.gR() + "_y:" + var4.sw());
                var4.sp();
                var1.println(var4.gR() + "_open:" + var4.sF());
            }
            var1.println("armor_x:" + MxAddon.A.OS.h());
            var1.println("armor_y:" + MxAddon.A.OS.i());
            var1.println("totem_x:" + MxAddon.A.OT.h());
            var1.println("totem_y:" + MxAddon.A.OT.i());
            var1.println("turtle_x:" + MxAddon.A.OU.h());
            var1.println("turtle_y:" + MxAddon.A.OU.i());
            var1.println("ingamehud_x:" + MxAddon.A.OV.h());
            var1.println("ingamehud_y:" + MxAddon.A.OV.i());
            var1.println("playerinfo_x:" + MxAddon.A.OW.h());
            var1.println("playerinfo_y:" + MxAddon.A.OW.i());
            var1.println("targethud_x:" + MxAddon.A.OX.h());
            var1.println("targethud_y:" + MxAddon.A.OX.i());
            var1.println("radar_x:" + MxAddon.A.OY.h());
            var1.println("radar_y:" + MxAddon.A.OY.i());
            var1.println("potion_x:" + MxAddon.A.OZ.h());
            var1.println("potion_y:" + MxAddon.A.OZ.i());
            var1.println("watermark_x:" + MxAddon.A.Pa.h());
            var1.println("watermark_y:" + MxAddon.A.Pa.i());
            var1.println("playerdoll_x:" + MxAddon.A.Pb.h());
            var1.println("playerdoll_y:" + MxAddon.A.Pb.i());
            var1.println("playerdoll_w:" + MxAddon.A.Pb.k());
            var1.println("playerdoll_h:" + MxAddon.A.Pb.j());
            var1.println("inventoryviewer_x:" + MxAddon.A.Pc.h());
            var1.println("inventoryviewer_y:" + MxAddon.A.Pc.i());
            for (mx.addon.module.Module var11 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AT())) {
                var11.bv(var1, var2);
            }
            var1.close();
            var2.close();
        } catch (Exception var8) {
            var8.printStackTrace();
            System.out.println("[MXTOP] Failed to save settings");
        } finally {
            IOUtils.closeQuietly(var1);
            IOUtils.closeQuietly(var2);
        }
    }

    private static Object am(char var0) {
        return ((Object[]) y)[var0];
    }
}
