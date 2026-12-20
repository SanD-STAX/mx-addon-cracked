/*
 * [去混淆] 原类: a.a.a.b.a.b.b.d
 * [去混淆] 新类: mx.addon.setting.BooleanSetting
 * [去混淆] 角色: BooleanSetting - 布尔开关设置
 */
package mx.addon.setting;

import java.util.function.BooleanSupplier;

public class BooleanSetting extends mx.addon.setting.Setting {

    private boolean u;

    private boolean r = false;

    private boolean s = false;

    private boolean q;

    private Runnable t = null;

    private final boolean p;

    public boolean E() {
        return this.p;
    }

    public BooleanSetting C(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public void w(boolean value) {
        this.q = value;
    }

    public boolean y() {
        return this.r ? this.s : true;
    }

    public void x(boolean value) {
        this.q = value;
    }

    public boolean A() {
        return this.r;
    }

    public BooleanSetting(String name, boolean defaultValue) {
        super(name);
        this.u = false;
        this.p = defaultValue;
        this.q = defaultValue;
    }

    public BooleanSetting D(String chinese) {
        super.l(chinese);
        return this;
    }

    public BooleanSetting(String name, boolean defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.u = false;
        this.p = defaultValue;
        this.q = defaultValue;
    }

    public void z(boolean open) {
        this.s = open;
    }

    public void v(boolean value) {
        this.q = value;
        if (this.u) {
            this.t.run();
        }
    }

    public boolean u() {
        return this.q;
    }

    public BooleanSetting B() {
        this.r = true;
        return this;
    }
}
