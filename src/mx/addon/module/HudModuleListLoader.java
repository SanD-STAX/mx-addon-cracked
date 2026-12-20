/*
 * [去混淆] 原类: a.a.a.b.a.a.i.y
 * [去混淆] 新类: mx.addon.module.HudModuleListLoader
 * [去混淆] 运行语义名: HudModuleListLoader（helper；依据: EventMarker handler populates HUD.sF with ModuleSupport178 entries for modules）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HudModuleListLoader {
    // [field-restore] restored from original class
    mx.addon.module.HUD a;


    @EventSubscribe
    public void a(mx.addon.event.EventMarker event) {
        for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
            this.a.sF.add(new HudArrayListEntry(this.a, var3::aV, () -> var3.bb() && var3.bp.u()));
        }
        MxAddon.e.j(this);
    }

    public HudModuleListLoader(final HUD this$0) {
        this.a = this$0;
    }

    static {
        NativeLoader.___(214, HudModuleListLoader.class);
        NativeRegistration.___214_20(HudModuleListLoader.class);
    }
}
