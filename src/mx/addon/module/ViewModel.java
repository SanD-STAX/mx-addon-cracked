/*
 * [去混淆] 原类: a.a.a.b.a.a.f.l
 * [去混淆] 新类: mx.addon.module.ViewModel
 * [去混淆] 真实模块名: ViewModel
 * [去混淆] 角色: Render 分类模块类（真实模块名: ViewModel）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.ItemInHandRendererAccessor;
import net.minecraft.world.InteractionHand;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ViewModel extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting swingSpeed;

    public final mx.addon.setting.DoubleSetting rotationMainZ;

    public final mx.addon.setting.DoubleSetting positionOffZ;

    public final mx.addon.setting.DoubleSetting positionMainZ;

    public final mx.addon.setting.DoubleSetting rotationOffX;

    public final mx.addon.setting.DoubleSetting tq;

    public final mx.addon.setting.DoubleSetting rotationOffY;

    public final mx.addon.setting.DoubleSetting rotationOffZ;

    public final mx.addon.setting.DoubleSetting scaleOffX;

    public final mx.addon.setting.DoubleSetting tl;

    public final mx.addon.setting.DoubleSetting tr;

    public final mx.addon.setting.DoubleSetting positionMainX;

    public final mx.addon.setting.BooleanSetting mainhandSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "MainhandSwap", true));

    public final mx.addon.setting.DoubleSetting scaleOffZ;

    public final mx.addon.setting.DoubleSetting positionOffY;

    public final mx.addon.setting.DoubleSetting value;

    public final mx.addon.setting.DoubleSetting scaleOffY;

    public final mx.addon.setting.DoubleSetting scaleMainX;

    public final mx.addon.setting.DoubleSetting tm;

    public final mx.addon.setting.DoubleSetting positionOffX;

    public final mx.addon.setting.DoubleSetting positionMainY;

    public final mx.addon.setting.BooleanSetting offhandSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "OffhandSwap", true));

    public static ViewModel th;

    public static boolean $skidonion$1815999788;

    @Override
    public void M(PoseStack matrixStack) {
        if (!this.mainhandSwap.u() && ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).getEquippedProgressMainHand() <= 1.0F) {
            ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).setEquippedProgressMainHand(1.0F);
            ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).setItemStackMainHand(Bh.player.getMainHandItem());
        }
        if (!this.offhandSwap.u() && ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).getEquippedProgressOffHand() <= 1.0F) {
            ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).setEquippedProgressOffHand(1.0F);
            ((ItemInHandRendererAccessor) Bh.getEntityRenderDispatcher().getItemInHandRenderer()).setItemStackOffHand(Bh.player.getOffhandItem());
        }
    }

    public ViewModel() {
        super((String) "ViewModel", mx.addon.module.Category.Render);
        this.scaleMainX = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleMainX", 1.0, 0.1F, 5.0, 0.01));
        this.tl = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleMainY", 1.0, 0.1F, 5.0, 0.01));
        this.tm = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleMainZ", 1.0, 0.1F, 5.0, 0.01));
        this.positionMainX = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionMainX", 0.0, -3.0, 3.0, 0.01));
        this.positionMainY = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionMainY", 0.0, -3.0, 3.0, 0.01));
        this.positionMainZ = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionMainZ", 0.0, -3.0, 3.0, 0.01));
        this.tq = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationMainX", 0.0, -180.0, 180.0, 0.01));
        this.tr = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationMainY", 0.0, -180.0, 180.0, 0.01));
        this.rotationMainZ = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationMainZ", 0.0, -180.0, 180.0, 0.01));
        this.scaleOffX = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleOffX", 1.0, 0.1F, 5.0, 0.01));
        this.scaleOffY = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleOffY", 1.0, 0.1F, 5.0, 0.01));
        this.scaleOffZ = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleOffZ", 1.0, 0.1F, 5.0, 0.01));
        this.positionOffX = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionOffX", 0.0, -3.0, 3.0, 0.01));
        this.positionOffY = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionOffY", 0.0, -3.0, 3.0, 0.01));
        this.positionOffZ = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionOffZ", 0.0, -3.0, 3.0, 0.01));
        this.rotationOffX = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationOffX", 0.0, -180.0, 180.0, 0.01));
        this.rotationOffY = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationOffY", 0.0, -180.0, 180.0, 0.01));
        this.rotationOffZ = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationOffZ", 0.0, -180.0, 180.0, 0.01));
        this.swingSpeed = this.bA(new mx.addon.setting.BooleanSetting((String) "SwingSpeed", true));
        this.value = this.bz(new mx.addon.setting.DoubleSetting((String) "Value", 6, 1, 50));
        this.aU((String) "手持模型");
        th = this;
    }

    static {
        NativeLoader.___(161, ViewModel.class);
        NativeRegistration.___161_20(ViewModel.class);
    }

    @EventSubscribe
    private void pz(mx.addon.event.RenderHandEvent event) {
        if (event.b() == InteractionHand.MAIN_HAND) {
            event.f().translate(this.positionMainX.P(), this.positionMainY.P(), this.positionMainZ.P());
            event.f().scale(this.scaleMainX.P(), this.tl.P(), this.tm.P());
            event.f().mulPose(Axis.XP.rotationDegrees(this.tq.P()));
            event.f().mulPose(Axis.YP.rotationDegrees(this.tr.P()));
            event.f().mulPose(Axis.ZP.rotationDegrees(this.rotationMainZ.P()));
        } else {
            event.f().translate(this.positionOffX.P(), this.positionOffY.P(), this.positionOffZ.P());
            event.f().scale(this.scaleOffX.P(), this.scaleOffY.P(), this.scaleOffZ.P());
            event.f().mulPose(Axis.XP.rotationDegrees(this.rotationOffX.P()));
            event.f().mulPose(Axis.YP.rotationDegrees(this.rotationOffY.P()));
            event.f().mulPose(Axis.ZP.rotationDegrees(this.rotationOffZ.P()));
        }
    }

    private static native Object pA(char var0);
}
