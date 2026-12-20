/*
 * [去混淆] 原类: a.a.a.b.a.a.h.an
 * [去混淆] 新类: mx.addon.module.AutoAnchorRenderListener
 * [去混淆] 运行语义名: AutoAnchorRenderListener（module；依据: inner AutoAnchor this$0; @EventSubscribe WorldRenderEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoAnchorRenderListener {
    // [field-restore] restored from original class
    mx.addon.module.AutoAnchor a;


    @EventSubscribe
    public void a(mx.addon.event.WorldRenderEvent event) {
        BlockPos var2 = AutoAnchor.Bj.BI;
        if (var2 != null) {
            this.a.iV.a();
            AutoAnchor.xE = var2.getCenter();
        }
        if (AutoAnchor.xE != null) {
            this.a.BL = this.a.fadeSpeed.O() >= 1.0 ? (this.a.iV.h((long) (this.a.startFade.O() * 1000.0)) ? 0.0 : 0.5) : mx.addon.math.InterpolationUtils.uW(this.a.BL, this.a.iV.h((long) (this.a.startFade.O() * 1000.0)) ? 0.0 : 0.5, this.a.fadeSpeed.O() / 10.0);
            if (this.a.BL == 0.0) {
                AutoAnchor.xF = null;
            } else {
                AutoAnchor.xF = AutoAnchor.xF != null && !(this.a.sliderSpeed.O() >= 1.0) ? new Vec3(mx.addon.math.InterpolationUtils.uW(AutoAnchor.xF.x, AutoAnchor.xE.x, this.a.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(AutoAnchor.xF.y, AutoAnchor.xE.y, this.a.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(AutoAnchor.xF.z, AutoAnchor.xE.z, this.a.sliderSpeed.O() / 10.0)) : AutoAnchor.xE;
                if (this.a.render.u()) {
                    AABB var3 = new AABB(AutoAnchor.xF, AutoAnchor.xF);
                    var3 = this.a.shrink.u() ? var3.inflate(this.a.BL) : var3.inflate(0.5);
                    if (this.a.fill.f) {
                        event.c(var3, mx.addon.render.ColorGradientUtils.d(this.a.fill.a(), (int) (this.a.fill.a().getAlpha() * this.a.BL * 2.0)));
                    }
                    if (this.a.box.f) {
                        event.b(var3, mx.addon.render.ColorGradientUtils.d(this.a.box.a(), (int) (this.a.box.a().getAlpha() * this.a.BL * 2.0)));
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(337, AutoAnchorRenderListener.class);
        NativeRegistration.___337_10(AutoAnchorRenderListener.class);
    }

    public AutoAnchorRenderListener(final AutoAnchor this$0) {
        this.a = this$0;
    }
}
