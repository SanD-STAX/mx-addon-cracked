/*
 * [去混淆] 原类: a.a.a.b.a.a.c.D
 * [去混淆] 新类: mx.addon.module.FreeLook
 * [去混淆] 真实模块名: FreeLook
 * [去混淆] 角色: Player 分类模块类（真实模块名: FreeLook）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FreeLook extends mx.addon.module.Module {

    private float ah;

    private float ai;

    private float ag;

    public static FreeLook Xe;

    private float aj;

    public static boolean $skidonion$1457747048;

    static {
        NativeLoader.___(471, FreeLook.class);
        NativeRegistration.___471_00(FreeLook.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        this.ai = this.ag;
        this.aj = this.ah;
    }

    public native float Q();

    public FreeLook() {
        super((String) "FreeLook", mx.addon.module.Category.Player);
        this.aU((String) "自由视角");
        Xe = this;
    }

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            this.ah = Bh.player.getXRot();
            this.ag = Bh.player.getYRot();
            this.aj = this.ah;
            this.ai = this.ag;
        }
    }

    @EventSubscribe
    public void nl(mx.addon.event.ChangeLookDirectionEvent event) {
        this.ag = this.ag + (float) event.k() * 0.15F;
        this.ah = this.ah + (float) event.l() * 0.15F;
        event.p();
    }

    public native float R();

    private static native Object a(char var0);
}
