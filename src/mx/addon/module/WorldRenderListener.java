/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aJ
 * [去混淆] 新类: mx.addon.module.WorldRenderListener
 * [去混淆] 运行语义名: WorldRenderListener（module；依据: @EventSubscribe WorldRenderEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class WorldRenderListener {
    // [field-restore] restored from original class
    mx.addon.module.AutoCrystal a;


    @EventSubscribe
    public void a(mx.addon.event.WorldRenderEvent event) {
        BlockPos var2 = this.a.sync.u() && AutoCrystal.ja != null ? this.a.iZ : AutoCrystal.ja;
        if (var2 != null) {
            this.a.xE = var2.below().getCenter();
        }
        if (this.a.xE != null) {
            if (this.a.fadeSpeed.O() >= 1.0) {
                this.a.jg = this.a.iV.e((long) (this.a.startFade.O() * 1000.0)) ? 0.0 : 0.5;
            } else {
                this.a.jg = mx.addon.math.InterpolationUtils.uW(this.a.jg, this.a.iV.e((long) (this.a.startFade.O() * 1000.0)) ? 0.0 : 0.5, this.a.fadeSpeed.O() / 10.0);
            }
            if (this.a.jg == 0.0) {
                this.a.xF = null;
            } else {
                if (this.a.xF != null && !(this.a.sliderSpeed.O() >= 1.0)) {
                    this.a.xF = new Vec3(mx.addon.math.InterpolationUtils.uW(this.a.xF.x, this.a.xE.x, this.a.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(this.a.xF.y, this.a.xE.y, this.a.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(this.a.xF.z, this.a.xE.z, this.a.sliderSpeed.O() / 10.0));
                } else {
                    this.a.xF = this.a.xE;
                }
                if (this.a.render.u()) {
                    AABB var3 = new AABB(this.a.xF, this.a.xF);
                    if (this.a.shrink.u()) {
                        var3 = var3.inflate(this.a.jg);
                    } else {
                        var3 = var3.inflate(0.5);
                    }
                    PoseStack var4 = event.b;
                    if (this.a.fill.f) {
                        mx.addon.render.WorldRenderHelper.Dn(var4, var3, mx.addon.render.ColorGradientUtils.d(this.a.fill.a(), (int) (this.a.fill.a().getAlpha() * this.a.jg * 2.0)));
                    }
                    if (this.a.box.f) {
                        mx.addon.render.WorldRenderHelper.Dp(var4, var3, mx.addon.render.ColorGradientUtils.d(this.a.box.a(), (int) (this.a.box.a().getAlpha() * this.a.jg * 2.0)), this.a.lineWidth.P());
                    }
                }
                if (this.a.text.f && this.a.jd > 0.0F && !this.a.iV.e((long) (this.a.startFade.O() * 1000.0))) {
                    mx.addon.render.WorldRenderHelper.Di(this.a.dT.format(this.a.jd), this.a.xF, this.a.text.a());
                }
            }
        }
    }

    static {
        NativeLoader.___(437, WorldRenderListener.class);
        NativeRegistration.___437_10(WorldRenderListener.class);
    }

    public WorldRenderListener(final AutoCrystal param1) {
        this.a = param1;
    }
}
