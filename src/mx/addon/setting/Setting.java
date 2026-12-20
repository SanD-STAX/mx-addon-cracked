/*
 * [去混淆] 原类: a.a.a.b.a.b.a
 * [去混淆] 新类: mx.addon.setting.Setting
 * [去混淆] 角色: Setting - 所有设置的抽象基类（name、中文名、可见性条件）
 */
package mx.addon.setting;

import mx.addon.module.ClientSetting;
import java.util.function.BooleanSupplier;

public abstract class Setting {

    private final String w;

    private String x;

    private final BooleanSupplier v;

    public boolean F() {
        return this.v == null || this.v.getAsBoolean();
    }

    public Setting l(String chinese) {
        this.x = chinese;
        return this;
    }

    public String I() {
        return this.x;
    }

    public String H() {
        return this.w;
    }

    public boolean G() {
        return false;
    }

    public String J() {
        return ClientSetting.Xp.chinese.u() && this.x != null ? this.x : this.H();
    }

    public Setting(String name, BooleanSupplier visibilityIn) {
        this.w = name;
        this.v = visibilityIn;
    }

    public Setting(String name) {
        this.w = name;
        this.v = null;
    }
}
