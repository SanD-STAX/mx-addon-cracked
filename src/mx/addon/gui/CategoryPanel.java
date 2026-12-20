/*
 * [去混淆] 原类: a.a.a.b.c.f
 * [去混淆] 新类: mx.addon.gui.CategoryPanel
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import mx.addon.gui.setting.EnumSettingWidget;
import mx.addon.MxAddon;

class CategoryPanel extends mx.addon.gui.setting.SettingsPanel {
    // [field-restore] restored from original class
    mx.addon.module.Category MI;


    @Override
    public void sn() {
        for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
            if (var2.aZ().equals(this.MI)) {
                this.sr(new EnumSettingWidget(var2));
            }
        }
    }

    CategoryPanel(final ClickGuiScreen this$0, String name, mx.addon.module.Category category, int x, int y, boolean open, final mx.addon.module.Category param7) {
        super(name, category, x, y, open);
        this.MI = param7;
        // super() invokes the overridden sn() before MI is assigned; repopulate now (original assigned MI before super)
        this.sn();
    }
}
