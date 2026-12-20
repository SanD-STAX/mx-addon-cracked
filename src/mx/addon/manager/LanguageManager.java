/*
 * [去混淆] 原类: a.a.a.c.a.u
 * [去混淆] 新类: mx.addon.manager.LanguageManager
 * [去混淆] 角色: LanguageManager - language.txt 翻译键值加载/保存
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
import org.apache.commons.io.IOUtils;

public class LanguageManager extends mx.addon.config.MxPaths {

    public static File t;

    private final Hashtable u = new Hashtable();

    static Object v;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      v = new Object[] { "language.txt", "[MXTOP] Failed to write language file", "null", "[MXTOP] Failed to load languages" };

        t = a("language.txt");
    }

    public void V() {
        PrintWriter var1 = null;
        try {
            var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(t), StandardCharsets.UTF_8));
            for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AT())) {
                for (mx.addon.setting.Setting var5 : (java.lang.Iterable<mx.addon.setting.Setting>) (var3.bF())) {
                    if (var5 != var3.bp && var5 != var3.ba()) {
                        String var6 = var3.gR() + "_" + var5.H();
                        var1.println(var6 + ":" + var5.I());
                    }
                }
            }
        } catch (Exception var10) {
            MxAddon.d.warning("[MXTOP] Failed to write language file");
        } finally {
            IOUtils.closeQuietly(var1);
        }
    }

    public void W() {
        Splitter var1 = Splitter.on(':');
        try {
            if (!t.exists()) {
                this.V();
                return;
            }
            try (FileInputStream var2 = new FileInputStream(t)) {
                for (String var5 : IOUtils.readLines(var2, StandardCharsets.UTF_8)) {
                    try {
                        Iterator var6 = var1.limit(2).split(var5).iterator();
                        String var7 = (String) var6.next();
                        String var8 = (String) var6.next();
                        if (!("null").equals(var8)) {
                            this.u.put(var7, var8);
                        }
                    } catch (Exception var10) {
                        MxAddon.d.warning("Skipping bad language: " + var5);
                    }
                }
            }
        } catch (Exception var12) {
            MxAddon.d.warning("[MXTOP] Failed to load languages");
        }
    }

    public void U() {
        for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AT())) {
            for (mx.addon.setting.Setting var4 : (java.lang.Iterable<mx.addon.setting.Setting>) (var2.bF())) {
                if (var4 != var2.bp && var4 != var2.ba()) {
                    String var5 = var2.gR() + "_" + var4.H();
                    if (this.u.containsKey(var5)) {
                        var4.l((String) this.u.get(var5));
                    } else {
                        MxAddon.d.warning("[MXTOP] Failed to load language: " + var5);
                    }
                }
            }
        }
    }

    public String X(String setting, String defaultValue) {
        return this.u.get(setting) != null && !((String) this.u.get(setting)).isBlank() ? (String) this.u.get(setting) : defaultValue;
    }

    public LanguageManager() {
        this.W();
    }

    private static Object Y(char var0) {
        return ((Object[]) v)[var0];
    }
}
