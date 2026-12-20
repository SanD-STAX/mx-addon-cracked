/*
 * [去混淆] 原类: a.a.a.b.a.a.f.d
 * [去混淆] 新类: mx.addon.module.PlaceRenderEntry
 * [去混淆] 运行语义名: PlaceRenderEntry（module；依据: PlaceRender entry: BlockPos, cooldown/animation timers, AABB render）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PlaceRenderEntry {
    // [field-restore] restored from original class
    mx.addon.module.PlaceRender e;


    public final mx.addon.math.CooldownTimer c;

    public boolean d;

    public final BlockPos b;

    public final mx.addon.math.AnimationTimer a;

    public boolean a(PoseStack matrixStack) {
        if (this.d) {
            if (!this.e.noFail.u() && mx.addon.render.MinecraftHolder.Bh.level.isEmptyBlock(this.b)) {
                if (!this.c.e(this.e.zn.O())) {
                    this.a.a();
                    AABB var2 = new AABB(this.b);
                    if (this.e.tryPlaceFill.f) {
                        mx.addon.render.WorldRenderHelper.Dn(matrixStack, var2, this.e.tryPlaceFill.a());
                    }
                    if (this.e.tryPlaceBox.f) {
                        mx.addon.render.WorldRenderHelper.Do(matrixStack, var2, this.e.tryPlaceBox.a());
                    }
                }
                return false;
            }
            this.d = false;
        }
        double var3;
        if ((var3 = this.a.g((mx.addon.math.EasingFunction) this.e.ease.al())) == 1.0) {
            return true;
        } else {
            double var5 = this.e.mode.al() != PlaceRenderMode.lj && this.e.mode.al() != PlaceRenderMode.ll ? 1.0 : 1.0 - var3;
            double var7 = this.e.mode.al() != PlaceRenderMode.lk && this.e.mode.al() != PlaceRenderMode.ll ? 0.0 : var3;
            AABB var9 = new AABB(this.b).inflate(-var7 * 0.5, -var7 * 0.5, -var7 * 0.5);
            if (this.e.fill.f) {
                mx.addon.render.WorldRenderHelper.Dn(matrixStack, var9, mx.addon.render.ColorGradientUtils.d(this.e.fill.a(), (int) (this.e.fill.a().getAlpha() * var5)));
            }
            if (this.e.box.f) {
                mx.addon.render.WorldRenderHelper.Do(matrixStack, var9, mx.addon.render.ColorGradientUtils.d(this.e.box.a(), (int) (this.e.box.a().getAlpha() * var5)));
            }
            return false;
        }
    }

    static {
        NativeLoader.___(59, PlaceRenderEntry.class);
        NativeRegistration.___59_10(PlaceRenderEntry.class);
    }

    public PlaceRenderEntry(final PlaceRender this$0, BlockPos placePos) {
        this.e = this$0;
        this.a = new mx.addon.math.AnimationTimer((long) this$0.yG.O());
        this.b = placePos;
        this.c = new mx.addon.math.CooldownTimer();
        this.d = true;
    }
}
