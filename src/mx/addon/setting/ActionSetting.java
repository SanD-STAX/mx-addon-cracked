/*
 * [去混淆] 原类: a.a.a.b.a.b.b.g
 * [去混淆] 新类: mx.addon.setting.ActionSetting
 * [去混淆] 角色: ActionSetting - 按钮/动作设置（Runnable）
 */
package mx.addon.setting;

public class ActionSetting extends mx.addon.setting.Setting {

    private final Runnable F;

    public ActionSetting(String name, String chinese, Runnable action) {
        super(name);
        this.l(chinese);
        this.F = action;
    }

    public ActionSetting(String name, Runnable action) {
        super(name);
        this.F = action;
    }

    public void aa() {
        if (this.F != null) {
            this.F.run();
        }
    }
}
