/*
 * [去混淆] 原类: a.a.a.b.a.b.b.i
 * [去混淆] 新类: mx.addon.setting.EnumSetting
 * [去混淆] 角色: EnumSetting - 枚举选择设置（含 NewStyle/Hologram 兼容）
 */
package mx.addon.setting;

import java.util.function.BooleanSupplier;
public class EnumSetting extends mx.addon.setting.Setting {

    private Enum K;

    private final Enum J;

    private boolean u;

    private Runnable t = null;

    static Object L;

    public EnumSetting ao(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public void ai(String enumString) {
        mx.addon.setting.EnumHelper var2 = new mx.addon.setting.EnumHelper();
        if (enumString == null) {
            this.K = this.J;
        } else {
            Enum var3 = var2.c(this.J, enumString);
            if (var3 == null && ("NewStyle").equalsIgnoreCase(enumString)) {
                var3 = var2.c(this.J, "Hologram");
            }
            this.K = var3 != null ? var3 : this.J;
        }
    }

    public EnumSetting(String name, Enum defaultValue) {
        super(name);
        this.u = false;
        this.K = defaultValue;
        this.J = defaultValue;
    }

    public Enum al() {
        return this.K;
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      L = new Object[] { "NewStyle", "Hologram" };

    }

    public void ak() {
        this.K = this.J;
    }

    public boolean aq(Enum mode) {
        return this.al() == mode;
    }

    public Enum ar() {
        return this.J;
    }

    public void aj() {
        this.K = mx.addon.setting.EnumHelper.b(this.K);
        if (this.u) {
            this.t.run();
        }
    }

    public EnumSetting ap(String chinese) {
        super.l(chinese);
        return this;
    }

    public void am(Enum value) {
        this.K = value;
    }

    public EnumSetting(String name, Enum defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.u = false;
        this.K = defaultValue;
        this.J = defaultValue;
    }

    public void an(String value) {
        for (Enum var5 : (Enum[]) this.K.getDeclaringClass().getEnumConstants()) {
            if (var5.name().equalsIgnoreCase(value)) {
                this.K = var5;
                if (this.u) {
                    this.t.run();
                }
            }
        }
    }

    private static Object as(char var0) {
        return ((Object[]) L)[var0];
    }
}
