/*
 * [去混淆] 原类: a.a.a.c.a.a
 * [去混淆] 新类: mx.addon.manager.ConfigStore
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

import java.nio.file.Files;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ConfigStore extends mx.addon.config.MxPaths {

    private static final String c = "";

    public static final String[] b = new String[0];

    private final Set e;

    private final Map d = new ConcurrentHashMap();

    public static boolean $skidonion$952036150;

    public void j(String name) {
        if (name != null && !name.isEmpty()) {
            this.e.remove(name);
        }
    }

    public boolean u(String name, String title, boolean hasAdminField, boolean admin) {
        if (name != null && !name.isEmpty()) {
            String var5 = title == null ? (String) "" : title.trim();
            String var6 = (String) this.d.get(name);
            boolean var7 = hasAdminField && this.v(name, admin);
            if (var5.isEmpty()) {
                boolean var8 = var6 != null && this.d.remove(name) != null;
                return var8 || var7;
            } else if (var5.equals(var6)) {
                return var7;
            } else {
                this.d.put(name, var5);
                return true;
            }
        } else {
            return false;
        }
    }

    public boolean t(String name, String title, boolean admin) {
        return this.u(name, title, true, admin);
    }

    public void r(String name, String title, boolean hasAdminField, boolean admin) {
        this.o(name, title, hasAdminField, admin);
    }

    public boolean h(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        } else {
            return this.e.contains(name) ? true : this.d() && a.player != null && name.equals(a.player.getName().getString());
        }
    }

    public String f(String name) {
        if (name != null && !name.isEmpty()) {
            String var2 = (String) this.d.get(name);
            return var2 != null && !var2.isEmpty() ? var2 : null;
        } else {
            return null;
        }
    }

    public void n(String name, String title, boolean admin) {
        this.o(name, title, true, admin);
    }

    public String g(String name) {
        String var2 = this.f(name);
        if (var2 == null) {
            return (String) "";
        } else {
            String var3 = this.h(name) ? (String) "§c" : (String) "§e";
            return var3 + "[" + var2 + "]§r ";
        }
    }

    public void q(String name, String title, boolean admin) {
        this.r(name, title, true, admin);
    }

    public void p(String name, String title) {
        this.r(name, title, false, false);
    }

    public void m(String name, String title) {
        if (name != null && !name.isEmpty()) {
            String var3 = title == null ? (String) "" : title.trim();
            if (var3.isEmpty()) {
                this.d.remove(name);
            } else {
                this.d.put(name, var3);
            }
        }
    }

    public ConfigStore() {
        this.e = ConcurrentHashMap.newKeySet();
        mx.addon.hardware.HardwareIdProvider.b();
        this.w();
    }

    public boolean k(String name) {
        return name != null && this.e.contains(name);
    }

    public void o(String name, String title, boolean hasAdminField, boolean admin) {
        if (name != null && !name.isEmpty()) {
            String var5 = title == null ? (String) "" : title.trim();
            if (var5.isEmpty()) {
                this.d.remove(name);
            } else {
                this.d.put(name, var5);
            }
            if (hasAdminField) {
                this.i(name, admin);
            }
        }
    }

    public void i(String name, boolean admin) {
        if (name != null && !name.isEmpty()) {
            if (admin) {
                this.e.add(name);
            } else {
                this.e.remove(name);
            }
        }
    }

    private void w() {
        try {
            Files.deleteIfExists(a((String) "admin.txt").toPath());
        } catch (Exception var2) {
        }
    }

    public Map l() {
        return this.d;
    }

    private boolean v(String name, boolean admin) {
        return admin ? this.e.add(name) : this.e.remove(name);
    }

    public boolean s(String name, String title) {
        return this.u(name, title, false, false);
    }

    public boolean d() {
        return true;
    }

    static {
        NativeLoader.___(46, ConfigStore.class);
        NativeRegistration.___46_200(ConfigStore.class);
    }

    public static native boolean e(String hwid);

    private static native Object x(char var0);
}
