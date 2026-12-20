/*
 * [去混淆] 原类: a.a.a.b.a.b.b.b
 * [去混淆] 新类: mx.addon.setting.KeybindSetting
 * [去混淆] 角色: KeybindSetting - 按键绑定设置（GLFW 键码/鼠标键）
 */
package mx.addon.setting;

import java.lang.reflect.Field;
import java.util.function.BooleanSupplier;
import org.lwjgl.glfw.GLFW;

public class KeybindSetting extends mx.addon.setting.Setting {

    private int m;

    private boolean n;

    public boolean l = false;

    private final int k;

    private boolean o;

    static Object p;

    public int t() {
        return this.k;
    }

    public boolean p() {
        return this.n;
    }

    public void s(boolean holdEnable) {
        this.o = holdEnable;
    }

    public String n() {
        if (this.m == -1) {
            return "None";
        } else if (this.m < -1) {
            return "Mouse" + (Math.abs(this.m) - 1);
        } else {
            String var1 = this.m > 0 ? GLFW.glfwGetKeyName(this.m, GLFW.glfwGetKeyScancode(this.m)) : "None";
            if (var1 == null) {
                try {
                    for (Field var6 : GLFW.class.getDeclaredFields()) {
                        if (var6.getName().startsWith("GLFW_KEY_") && (Integer) var6.get(null) == this.m) {
                            String var7 = var6.getName().substring(("GLFW_KEY_").length());
                            var1 = var7.substring(0, 1).toUpperCase() + var7.substring(1).toLowerCase();
                        }
                    }
                } catch (Exception var8) {
                    var1 = "None";
                }
            }
            return var1 == null ? "Unknown " + this.m : var1.toUpperCase();
        }
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      p = new Object[] { "None", "GLFW_KEY_" };

    }

    public KeybindSetting(String name, int value) {
        super(name);
        this.n = false;
        this.o = false;
        this.k = value;
        this.m = value;
    }

    public void c(int value) {
        this.m = value;
    }

    public KeybindSetting(String name, int value, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.n = false;
        this.o = false;
        this.k = value;
        this.m = value;
    }

    public KeybindSetting o(String chinese) {
        super.l(chinese);
        return this;
    }

    public boolean r() {
        return this.o;
    }

    public int m() {
        return this.m;
    }

    public void q(boolean pressed) {
        this.n = pressed;
    }

    private static Object u(char var0) {
        return ((Object[]) p)[var0];
    }
}
