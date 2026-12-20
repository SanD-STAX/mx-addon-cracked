/*
 * [去混淆] 原类: a.a.a.b.a.a.i.x
 * [去混淆] 新类: mx.addon.module.IrcUserData
 * [去混淆] 运行语义名: IrcUserData（module；依据: IRC user data: IrcPosition, name, map, state fields）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import mx.addon.MxAddon;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.entity.player.Player;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class IrcUserData {

    public IrcPosition k;

    public String h;

    public static String f;

    public Map r;

    public String g;

    public int i;

    public boolean q;

    public IrcPosition j;

    public float l;

    public boolean n;

    public static String c;

    public static String a;

    public boolean m = true;

    public String p;

    public static String e;

    public static int b;

    public Map s;

    public boolean o;

    public static String d;

    public static boolean $skidonion$1598971809;

    static {
        NativeLoader.___(212, IrcUserData.class);
        NativeRegistration.___212_00(IrcUserData.class);
    }

    private static Map c() {
        try {
            if (IRC.Rv == null || MxAddon.r == null || !MxAddon.r.d()) {
                return null;
            } else if (MxAddon.r.l().isEmpty()) {
                return null;
            } else {
                LinkedHashMap var0 = new LinkedHashMap();
                for (String var2 : (java.lang.Iterable<String>) (MxAddon.r.l().keySet())) {
                    var0.put(var2, MxAddon.r.k(var2));
                }
                return var0;
            }
        } catch (Throwable var3) {
            return null;
        }
    }

    public IrcUserData(String name, String uuid, int worldId, IrcPosition pos, IrcPosition prevPos, float health) {
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.r = null;
        this.s = null;
        this.g = name;
        this.h = uuid;
        this.i = worldId;
        this.j = pos;
        this.k = prevPos;
        this.l = health;
    }

    public static IrcUserData e(JsonObject obj) {
        IrcUserData var1 = new IrcUserData(obj.get((String) "name").getAsString(), obj.get((String) "uuid").getAsString(), obj.get((String) "worldId").getAsInt(), mx.addon.module.IrcPosition.b(obj.getAsJsonObject((String) "pos")), mx.addon.module.IrcPosition.b(obj.getAsJsonObject((String) "prevPos")), obj.get((String) "health").getAsFloat());
        var1.m = obj.has((String) "mxaddon") && obj.get((String) "mxaddon").isJsonPrimitive() && obj.get((String) "mxaddon").getAsInt() == 1;
        var1.n = obj.has((String) "mxadmin") && obj.get((String) "mxadmin").isJsonPrimitive();
        var1.o = var1.n && obj.get((String) "mxadmin").getAsBoolean();
        var1.q = obj.has((String) "mxtitle") && obj.get((String) "mxtitle").isJsonPrimitive();
        if (var1.q) {
            String var2 = obj.get((String) "mxtitle").getAsString();
            var1.p = var2 == null ? (String) "" : var2.trim();
        }
        if (obj.has((String) "mxtitles") && obj.get((String) "mxtitles").isJsonObject()) {
            var1.r = new LinkedHashMap();
            for (Entry var3 : obj.getAsJsonObject((String) "mxtitles").entrySet()) {
                JsonElement var4 = (JsonElement) var3.getValue();
                if (var4 != null && var4.isJsonPrimitive()) {
                    var1.r.put((String) var3.getKey(), var4.getAsString());
                }
            }
        }
        if (obj.has((String) "mxtitleadmins") && obj.get((String) "mxtitleadmins").isJsonObject()) {
            var1.s = new LinkedHashMap();
            for (Entry var7 : obj.getAsJsonObject((String) "mxtitleadmins").entrySet()) {
                JsonElement var8 = (JsonElement) var7.getValue();
                if (var8 != null && var8.isJsonPrimitive()) {
                    var1.s.put((String) var7.getKey(), var8.getAsBoolean());
                }
            }
        }
        return var1;
    }

    public IrcUserData(Player player) {
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.r = null;
        this.s = null;
        this.g = player.getName().getString();
        this.h = player.getUUID().toString();
        this.i = IRC.GA();
        this.j = new IrcPosition(player.getX(), player.getY(), player.getZ());
        this.k = new IrcPosition(player.xo, player.yo, player.zo);
        this.l = player.getHealth() + player.getAbsorptionAmount();
        this.p = a(this.g);
        this.r = b();
        this.s = c();
    }

    private static String a(String name) {
        try {
            if (IRC.Rv == null || MxAddon.r == null || name == null || name.isEmpty()) {
                return null;
            } else if (!MxAddon.r.d()) {
                return null;
            } else {
                String var1 = MxAddon.r.f(name);
                return var1 == null ? (String) "" : var1;
            }
        } catch (Throwable var2) {
            return null;
        }
    }

    private static Map b() {
        try {
            if (IRC.Rv == null || MxAddon.r == null || !MxAddon.r.d()) {
                return null;
            } else {
                return IRC.Rv.RI.isEmpty() ? null : new LinkedHashMap(IRC.Rv.RI);
            }
        } catch (Throwable var1) {
            return null;
        }
    }

    public JsonObject d() {
        JsonObject var1 = new JsonObject();
        var1.addProperty((String) "name", this.g);
        var1.addProperty((String) "uuid", this.h);
        var1.addProperty((String) "worldId", this.i);
        var1.add((String) "pos", this.j.c());
        var1.add((String) "prevPos", this.k.c());
        var1.addProperty((String) "health", this.l);
        var1.addProperty((String) "mxaddon", 1);
        var1.addProperty((String) "mxadmin", MxAddon.r != null && MxAddon.r.d());
        if (this.p != null) {
            var1.addProperty((String) "mxtitle", this.p);
        }
        if (this.r != null && !this.r.isEmpty()) {
            JsonObject var2 = new JsonObject();
            for (Entry var4 : (java.lang.Iterable<Entry>) (this.r.entrySet())) {
                if (var4.getKey() != null && !((String) var4.getKey()).isEmpty()) {
                    var2.addProperty((String) var4.getKey(), var4.getValue() == null ? (String) "" : (String) var4.getValue());
                }
            }
            if (!var2.isEmpty()) {
                var1.add((String) "mxtitles", var2);
            }
        }
        if (this.s != null && !this.s.isEmpty()) {
            JsonObject var5 = new JsonObject();
            for (Entry var7 : (java.lang.Iterable<Entry>) (this.s.entrySet())) {
                if (var7.getKey() != null && !((String) var7.getKey()).isEmpty()) {
                    var5.addProperty((String) var7.getKey(), Boolean.TRUE.equals(var7.getValue()));
                }
            }
            if (!var5.isEmpty()) {
                var1.add((String) "mxtitleadmins", var5);
            }
        }
        return var1;
    }

    private static native Object f(char var0);
}
