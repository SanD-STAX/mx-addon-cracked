/*
 * [去混淆] 原类: a.a.a.b.a.b.b.e
 * [去混淆] 新类: mx.addon.setting.HoldKeybindSetting
 * [去混淆] 角色: HoldKeybindSetting - 可 Hold/Toggle 的按键绑定设置
 */
package mx.addon.setting;

import java.util.function.BooleanSupplier;

public class HoldKeybindSetting extends KeybindSetting {

    private boolean y = false;

    public boolean L() {
        return this.y;
    }

    @Override
    public boolean G() {
        return true;
    }

    public void M(boolean wasOn) {
        this.y = wasOn;
    }

    public HoldKeybindSetting K(String chinese) {
        super.o(chinese);
        return this;
    }

    public HoldKeybindSetting(String name) {
        this(name, -1);
    }

    public HoldKeybindSetting(String name, int value) {
        super(name, value);
    }

    @Override
    public String n() {
        return super.n();
    }

    public HoldKeybindSetting(String name, int value, BooleanSupplier visibilityIn) {
        super(name, value, visibilityIn);
    }
}
