/*
 * [去混淆] 原类: a.a.a.c.a.C
 * [去混淆] 新类: mx.addon.manager.FriendManager
 * [去混淆] 角色: FriendManager - friends.txt / forced_friends.txt / friend 分组管理
 */
package mx.addon.manager;

import mx.addon.MxAddon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.world.entity.player.Player;
import org.apache.commons.io.IOUtils;

public class FriendManager extends mx.addon.config.MxPaths {

    public final List B;

    public final mx.addon.compat.FriendGroupEntry A = new mx.addon.compat.FriendGroupEntry("default");

    private static String E;

    public static String D;

    public static List C;

    private static String F;

    public static int G;

    public static String z;

    public boolean y;

    static Object H;

    public FriendManager() {
        this.B = new FriendGroupList(this);
        this.J();
        this.ay();
    }

    private static String az(String name) {
        return name == null ? "" : name.trim();
    }

    public boolean at(String name) {
        if (("_XiaoMiaoMiao_").equals(name)) {
            return false;
        } else if (am(name)) {
            return true;
        } else {
            boolean var2 = false;
            for (mx.addon.compat.FriendGroupEntry var4 : (java.lang.Iterable<mx.addon.compat.FriendGroupEntry>) (this.B)) {
                if (var4.c()) {
                    Iterator var5 = var4.d().iterator();
                    while (true) {
                        if (var5.hasNext()) {
                            mx.addon.compat.NamedBooleanFlag var6 = (mx.addon.compat.NamedBooleanFlag) var5.next();
                            if (!Objects.equals(name, var6.a()) || !var6.c()) {
                                continue;
                            }
                            var2 = true;
                        }
                        if (var2) {
                            return this.y ^ var2;
                        }
                        break;
                    }
                }
            }
            return this.y ^ var2;
        }
    }

    public void J() {
        try {
            File[] var1 = c("friend").listFiles(file -> file.isFile() && file.getName().endsWith(".txt"));
            if (var1 == null) {
                throw new RuntimeException("Friend Folder Does Not Exist");
            }
            this.B.clear();
            this.B.add(this.A);
            HashMap var2 = new HashMap();
            File var3 = a("friends.txt");
            if (var3.exists()) {
                try (FileInputStream var4 = new FileInputStream(var3)) {
                    for (String var7 : IOUtils.readLines(var4, StandardCharsets.UTF_8)) {
                        String[] var8 = var7.split(":", 2);
                        var2.put(var8[0], var8[1]);
                    }
                }
            } else {
                var3.createNewFile();
            }
            for (File var23 : var1) {
                String var24 = var23.getName();
                if (var24.endsWith(".txt")) {
                    var24 = var24.split(".txt", 2)[0];
                    mx.addon.compat.FriendGroupEntry var9;
                    if (var24.equals("default")) {
                        var9 = this.A;
                        var9.d().clear();
                    } else {
                        var9 = new mx.addon.compat.FriendGroupEntry(var24);
                        this.B.add(var9);
                    }
                    try (FileInputStream var10 = new FileInputStream(var23)) {
                        for (String var13 : IOUtils.readLines(var10, StandardCharsets.UTF_8)) {
                            if (!("_XiaoMiaoMiao_").equals(var13)) {
                                mx.addon.compat.NamedBooleanFlag var14 = new mx.addon.compat.NamedBooleanFlag(var13);
                                var14.b(this.R(var2, var14.a() + "_state"));
                                var9.d().add(var14);
                            }
                        }
                    }
                    var9.b(this.R(var2, var24 + "_group_state"));
                }
            }
        } catch (Exception var19) {
            var19.printStackTrace();
        }
    }

    public void I(String name) {
        this.A.g(name);
    }

    public void K() {
        try {
            File var1 = a("friends.txt");
            PrintWriter var2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var1), StandardCharsets.UTF_8));
            for (mx.addon.compat.FriendGroupEntry var4 : (java.lang.Iterable<mx.addon.compat.FriendGroupEntry>) (this.B)) {
                var2.println(var4.e() + "_group_state:" + var4.c());
                for (mx.addon.compat.NamedBooleanFlag var6 : (java.lang.Iterable<mx.addon.compat.NamedBooleanFlag>) (var4.d())) {
                    var2.println(var6.a() + "_state:" + var6.c());
                }
                File var10 = new File(c("friend"), var4.e() + ".txt");
                PrintWriter var11 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var10), StandardCharsets.UTF_8));
                for (mx.addon.compat.NamedBooleanFlag var8 : (java.lang.Iterable<mx.addon.compat.NamedBooleanFlag>) (var4.d())) {
                    var11.println(var8.a());
                }
                var11.close();
            }
            var2.close();
        } catch (Exception var9) {
            var9.printStackTrace();
            System.out.println("[MXTOP] Failed to save friends");
        }
    }

    public static boolean ao(String name) {
        return am(name);
    }

    public void aw(String name) {
        this.A.i(name);
    }

    public static boolean am(String name) {
        if (name != null && !name.isEmpty()) {
            String var1 = name.trim();
            for (String var3 : (java.lang.Iterable<String>) (C)) {
                if (var3.equalsIgnoreCase(var1)) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    public static boolean ar(String name) {
        if (name != null && !name.trim().isEmpty()) {
            String var1 = name.trim();
            synchronized (C) {
                if (am(var1)) {
                    return false;
                } else {
                    C.add(var1);
                    return true;
                }
            }
        } else {
            return false;
        }
    }

    static {
        // [deobfuscated] recovered string pool (19 entries)
      H = new Object[] { ".txt", "default", "", "_XiaoMiaoMiao_", "friend", "Friend Folder Does Not Exist", "friends.txt", ":", "[MXTOP] Failed to save friends", "force_friends.txt", "forced_friends.txt", "一個人", "MC_haha_one", "Nemophilist2009", "DPisGOD", "INK___", "_Qmmy", "maomiben", "MC_Linxi" };

        G = -7278960;
        F = "force_friends.txt";
        E = "forced_friends.txt";
        D = "_XiaoMiaoMiao_";
        z = "friend";
        C = new ArrayList<>(List.of("一個人", "MC_haha_one", "Nemophilist2009", "DPisGOD", "INK___", "_Qmmy", "maomiben", "MC_Linxi"));
    }

    public boolean au(Player entity) {
        return this.at(entity.getGameProfile().getName());
    }

    public void Q(String name) {
        if (!name.equals("default")) {
            this.B.removeIf(x -> ((mx.addon.compat.FriendGroupEntry) x).e().equals(name));
        }
    }

    private boolean R(Map map, String key) {
        String var3 = (String) map.get(key);
        return var3 != null ? Boolean.parseBoolean(var3) : true;
    }

    public void av(Player entity) {
        this.A.h(entity);
    }

    public static boolean aq() {
        return MxAddon.r != null && MxAddon.r.d();
    }

    public static boolean as(String name) {
        if (name != null && !name.trim().isEmpty()) {
            String var1 = name.trim();
            synchronized (C) {
                return C.removeIf(s -> ((String) s).equalsIgnoreCase(var1));
            }
        } else {
            return false;
        }
    }

    public void H(String name) {
        this.A.f(name);
    }

    private void ay() {
        try {
            Files.deleteIfExists(a("forced_friends.txt").toPath());
            Files.deleteIfExists(a("force_friends.txt").toPath());
        } catch (Exception var2) {
            MxAddon.d.warning("[MXTOP] 无法删除旧强制好友文件: " + var2.getMessage());
        }
    }

    public static Set an() {
        synchronized (C) {
            return Collections.unmodifiableSet(new LinkedHashSet(C));
        }
    }

    public mx.addon.compat.FriendGroupEntry ax(String name) {
        for (mx.addon.compat.FriendGroupEntry var3 : (java.lang.Iterable<mx.addon.compat.FriendGroupEntry>) (this.B)) {
            if (var3.e().equals(name)) {
                return var3;
            }
        }
        return null;
    }

    public boolean ap() {
        return aq();
    }

    private static Object aD(char var0) {
        return ((Object[]) H)[var0];
    }
}
