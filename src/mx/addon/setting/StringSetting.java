/*
 * [去混淆] 原类: a.a.a.b.a.b.b.h
 * [去混淆] 新类: mx.addon.setting.StringSetting
 * [去混淆] 角色: StringSetting - 文本设置（含变更回调）
 */
package mx.addon.setting;

import java.util.function.BooleanSupplier;

public class StringSetting extends mx.addon.setting.Setting {

    private TextChangeCallback I;

    private Runnable t = null;

    private String H;

    private final String G;

    private boolean u = false;

    public String ae() {
        return this.G;
    }

    public StringSetting ah(String chinese) {
        super.l(chinese);
        return this;
    }

    public StringSetting ag(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public StringSetting af(TextChangeCallback task) {
        this.I = task;
        return this;
    }

    public void ac(String text) {
        this.H = text;
    }

    public StringSetting(String name, String value) {
        super(name);
        this.H = value;
        this.G = value;
    }

    public StringSetting(String name, String value, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.H = value;
        this.G = value;
    }

    public void ad(String text) {
        if (this.I != null) {
            this.I.a(this.H, text);
        }
        this.H = text;
        if (this.u) {
            this.t.run();
        }
    }

    public String ab() {
        return this.H;
    }
}
