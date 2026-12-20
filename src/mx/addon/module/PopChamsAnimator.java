/*
 * [去混淆] 原类: a.a.a.b.a.a.f.H
 * [去混淆] 新类: mx.addon.module.PopChamsAnimator
 * [去混淆] 运行语义名: PopChamsAnimator（module；依据: PopChams helper animating PlayerChamsRenderer from EasingAnimator）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.entity.player.Player;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PopChamsAnimator {
    // [field-restore] restored from original class
    mx.addon.module.PopChams c;


    final mx.addon.math.EasingAnimator b;

    public final mx.addon.render.PlayerChamsRenderer a;

    public boolean a(PoseStack matrixStack) {
        double var2 = this.b.a(1.0, this.c.fadeTime.Q(), (mx.addon.math.EasingFunction) this.c.wO.al());
        if (var2 >= 1.0) {
            return true;
        } else {
            this.a.c(matrixStack, this.c.fill, this.c.line, this.c.alpha.u() ? 1.0 - var2 : 1.0, this.c.yOffset.O() * var2, 1.0 + (this.c.scale.O() - 1.0) * var2, this.c.yaw.O() * var2, this.c.noLimb.u(), this.c.forceSneak.u());
            return false;
        }
    }

    static {
        NativeLoader.___(376, PopChamsAnimator.class);
        NativeRegistration.___376_10(PopChamsAnimator.class);
    }

    public PopChamsAnimator(final PopChams param1, Player player) {
        this.c = param1;
        this.a = new mx.addon.render.PlayerChamsRenderer(player);
        this.b = new mx.addon.math.EasingAnimator();
    }
}
