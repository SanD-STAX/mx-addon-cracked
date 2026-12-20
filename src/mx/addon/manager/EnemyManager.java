/*
 * [去混淆] 原类: a.a.a.c.a.q
 * [去混淆] 新类: mx.addon.manager.EnemyManager
 * [去混淆] 角色: EnemyManager - enemies.txt / enemy 分组管理
 */
package mx.addon.manager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.world.entity.player.Player;
import org.apache.commons.io.IOUtils;

public class EnemyManager extends mx.addon.config.MxPaths {

    public final mx.addon.render.EnemyNameList q = new mx.addon.render.EnemyNameList("default");

    public static String p;

    public static String s;

    public final List r = new ArrayList<>(List.of(this.q));

    static Object t;

    public void K() {
        try {
            File var1 = a("enemies.txt");
            PrintWriter var2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var1), StandardCharsets.UTF_8));
            for (mx.addon.render.EnemyNameList var4 : (java.lang.Iterable<mx.addon.render.EnemyNameList>) (this.r)) {
                var2.println(var4.d() + "_group_state:" + var4.b());
                for (mx.addon.render.NamedToggle var6 : (java.lang.Iterable<mx.addon.render.NamedToggle>) (var4.c())) {
                    var2.println(var4.d() + "|" + var6.a() + "_state:" + var6.c());
                }
                File var10 = new File(c("enemy"), var4.d() + ".txt");
                PrintWriter var11 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var10), StandardCharsets.UTF_8));
                for (mx.addon.render.NamedToggle var8 : (java.lang.Iterable<mx.addon.render.NamedToggle>) (var4.c())) {
                    var11.println(var8.a());
                }
                var11.close();
            }
            var2.close();
        } catch (Exception var9) {
            var9.printStackTrace();
            System.out.println("[MXTOP] Failed to save enemies");
        }
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      t = new Object[] { ".txt", "enemies.txt", "enemy", "[MXTOP] Failed to save enemies", "8zx_", "default", ":" };

        s = "8zx_";
        p = "enemy";
    }

    public void I(String name) {
        this.q.f(name);
    }

    public void O(String name) {
        this.q.h(name);
    }

    public void N(Player entity) {
        this.q.g(entity);
    }

    public void Q(String name) {
        if (!name.equals("default")) {
            this.r.removeIf(x -> ((mx.addon.render.EnemyNameList) x).d().equals(name));
        }
    }

    public EnemyManager() {
        this.J();
    }

    private boolean R(Map map, String key) {
        String var3 = (String) map.get(key);
        return var3 != null ? Boolean.parseBoolean(var3) : true;
    }

    public boolean L(String name) {
        if (("8zx_").equalsIgnoreCase(name)) {
            return true;
        } else {
            boolean var2 = false;
            for (mx.addon.render.EnemyNameList var4 : (java.lang.Iterable<mx.addon.render.EnemyNameList>) (this.r)) {
                if (var4.b()) {
                    Iterator var5 = var4.c().iterator();
                    while (true) {
                        if (var5.hasNext()) {
                            mx.addon.render.NamedToggle var6 = (mx.addon.render.NamedToggle) var5.next();
                            if (!Objects.equals(name, var6.a()) || !var6.c()) {
                                continue;
                            }
                            var2 = true;
                        }
                        if (var2) {
                            return var2;
                        }
                        break;
                    }
                }
            }
            return var2;
        }
    }

    public mx.addon.render.EnemyNameList P(String name) {
        for (mx.addon.render.EnemyNameList var3 : (java.lang.Iterable<mx.addon.render.EnemyNameList>) (this.r)) {
            if (var3.d().equals(name)) {
                return var3;
            }
        }
        return null;
    }

    public void H(String name) {
        this.q.e(name);
    }

    public boolean M(Player entity) {
        return this.L(entity.getGameProfile().getName());
    }

    public void J() {
        try {
            File[] var1 = c("enemy").listFiles(file -> file.isFile() && file.getName().endsWith(".txt"));
            this.r.clear();
            this.r.add(this.q);
            HashMap var2 = new HashMap();
            File var3 = a("enemies.txt");
            if (var3.exists()) {
                try (FileInputStream var4 = new FileInputStream(var3)) {
                    for (String var7 : IOUtils.readLines(var4, StandardCharsets.UTF_8)) {
                        if (var7 != null && var7.contains(":")) {
                            String[] var8 = var7.split(":", 2);
                            var2.put(var8[0], var8[1]);
                        }
                    }
                }
            } else {
                var3.createNewFile();
            }
            for (File var23 : var1) {
                String var24 = var23.getName();
                if (var24.endsWith(".txt")) {
                    var24 = var24.split(".txt", 2)[0];
                    mx.addon.render.EnemyNameList var9;
                    if (var24.equals("default")) {
                        var9 = this.q;
                        var9.c().clear();
                    } else {
                        var9 = new mx.addon.render.EnemyNameList(var24);
                        this.r.add(var9);
                    }
                    try (FileInputStream var10 = new FileInputStream(var23)) {
                        for (String var13 : IOUtils.readLines(var10, StandardCharsets.UTF_8)) {
                            mx.addon.render.NamedToggle var14 = new mx.addon.render.NamedToggle(var13);
                            var14.b(this.R(var2, var24 + "|" + var14.a() + "_state"));
                            var9.c().add(var14);
                        }
                    }
                    var9.a(this.R(var2, var24 + "_group_state"));
                }
            }
        } catch (Exception var19) {
            var19.printStackTrace();
        }
    }

    private static Object U(char var0) {
        return ((Object[]) t)[var0];
    }
}
