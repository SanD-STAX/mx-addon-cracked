/*
 * [去混淆] 原类: a.a.a.b.a.a.f.E
 * [去混淆] 新类: mx.addon.module.ZoomRenderListener
 * [去混淆] 运行语义名: ZoomRenderListener（module；依据: inner Zoom this$0; @EventSubscribe WorldRenderEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ZoomRenderListener {
    // [field-restore] restored from original class
    mx.addon.module.Zoom a;


    @EventSubscribe
    public void a(mx.addon.event.WorldRenderEvent event) {
        if (this.a.bb()) {
            this.a.Cy = this.a.mG.a(this.a.dA.O(), this.a.animTime.Q(), (mx.addon.math.EasingFunction) this.a.wO.al());
            Zoom.Cw = true;
        } else if (Zoom.Cw) {
            this.a.Cy = this.a.mG.a(0.0, this.a.animTime.Q(), (mx.addon.math.EasingFunction) this.a.wO.al());
            if ((int) this.a.Cy == 0) {
                Zoom.Cw = false;
            }
        }
    }

    static {
        NativeLoader.___(368, ZoomRenderListener.class);
        NativeRegistration.___368_10(ZoomRenderListener.class);
    }

    public ZoomRenderListener(final Zoom this$0) {
        this.a = this$0;
    }
}
