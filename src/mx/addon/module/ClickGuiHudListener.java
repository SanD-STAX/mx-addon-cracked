/*
 * [去混淆] 原类: a.a.a.b.a.a.i.N
 * [去混淆] 新类: mx.addon.module.ClickGuiHudListener
 * [去混淆] 运行语义名: ClickGuiHudListener（module；依据: inner ClickGui this$0; @EventSubscribe RenderHudEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.RenderHudEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ClickGuiHudListener {
    // [field-restore] restored from original class
    mx.addon.module.ClickGui a;


    @EventSubscribe(c = -99999)
    public void a(RenderHudEvent event) {
        boolean var2 = this.a.mc() && HudEditor.rD != null && HudEditor.rD.bb() && mx.addon.render.MinecraftHolder.Bh.screen instanceof mx.addon.gui.ClickGuiScreen;
        boolean var3 = this.a.bb() || var2;
        boolean var4 = this.a.bb() && this.a.lt.al() == ClickGuiStyle.Hologram;
        if (this.a.mE > 0.0 || var4) {
            int var5 = Math.max(220, this.a.lJ.Q());
            this.a.mE = this.a.mF.a(var4 ? 1.0 : 0.0, var5, mx.addon.math.EasingFunction.SineInOut);
        }
        if (this.a.iu.u()) {
            if (this.a.mD > 0.0 || var3) {
                this.a.mD = this.a.mG.a(var3 ? 1.0 : 0.0, this.a.mc() ? 400L : this.a.lJ.Q(), this.a.mc() ? mx.addon.math.EasingFunction.CubicInOut : (mx.addon.math.EasingFunction) this.a.lK.al());
            }
            if (this.a.mD > 0.0 && !(mx.addon.render.MinecraftHolder.Bh.screen instanceof mx.addon.gui.ClickGuiScreen)) {
                event.b.pose().pushPose();
                event.b.pose().translate(0.0F, 0.0F, 5000.0F);
                mx.addon.gui.ClickGuiScreen.o().render(event.b, 0, 0, event.c);
                event.b.pose().popPose();
            }
        } else {
            this.a.mD = 1.0;
        }
    }

    static {
        NativeLoader.___(417, ClickGuiHudListener.class);
        NativeRegistration.___417_10(ClickGuiHudListener.class);
    }

    public ClickGuiHudListener(final ClickGui this$0) {
        this.a = this$0;
    }
}
