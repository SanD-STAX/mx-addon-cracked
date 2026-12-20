/*
 * [去混淆] 原类: a.a.a.b.a.a.c.b
 * [去混淆] 新类: mx.addon.module.Freecam
 * [去混淆] 真实模块名: Freecam
 * [去混淆] 角色: Player 分类模块类（真实模块名: Freecam）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.event.RotationApplyEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Freecam extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting vSpeed;

    private double al;

    private float ah;

    private final mx.addon.setting.DoubleSetting hSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "HSpeed", 1.0, 0.0, 3.0));

    private float ar;

    public static Freecam ac;

    private float ai;

    private double ak;

    private double am;

    private float ag;

    private final mx.addon.setting.BooleanSetting rotate;

    private double ap;

    private double ao;

    private float aj;

    private float aq;

    private double an;

    public static boolean $skidonion$784281558;

    public native float Q();

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.rotate.u() && Bh.hitResult != null && Bh.hitResult.getLocation() != null) {
            float[] var2 = mx.addon.manager.RotationMathManager.CF(Bh.hitResult.getLocation());
            this.aq = var2[0];
            this.ar = var2[1];
        }
        if (mx.addon.compat.BaritoneBridge.mB()) {
            double[] var3 = mx.addon.nativebridge.NativeBridge01.aa(this.hSpeed.O());
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
            this.ak = this.ak + var3[0];
            this.am = this.am + var3[1];
            if (Bh.options.keyJump.isDown()) {
                this.al = this.al + this.vSpeed.O();
            }
            if (Bh.options.keyShift.isDown()) {
                this.al = this.al - this.vSpeed.O();
            }
        }
    }

    public Freecam() {
        super((String) "Freecam", mx.addon.module.Category.Player);
        this.vSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "VSpeed", 0.42, 0.0, 3.0));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.aU((String) "自由相机");
        ac = this;
    }

    private native float N();

    static {
        NativeLoader.___(21, Freecam.class);
        NativeRegistration.___21_40(Freecam.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        this.ai = this.ag;
        this.aj = this.ah;
        this.ag = this.N();
        this.ah = this.O();
    }

    public native double S();

    public native double T();

    @EventSubscribe(c = 200)
    public void L(RotationApplyEvent event) {
        if (!mx.addon.compat.BaritoneBridge.mB()) {
            if (!event.f()) {
                event.h(this.aq);
                event.i(this.ar);
            }
        }
    }

    public native float R();

    private native float O();

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            this.aq = this.N();
            this.ar = this.O();
            this.ah = this.O();
            this.ag = this.N();
            this.aj = this.ah;
            this.ai = this.ag;
            this.ak = Bh.player.getX();
            this.al = Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose());
            this.am = Bh.player.getZ();
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
        }
    }

    @EventSubscribe
    public void P(mx.addon.event.KeyboardInputEvent event) {
        if (Bh.player != null) {
            double[] var2 = mx.addon.nativebridge.NativeBridge01.aa(this.hSpeed.O());
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
            this.ak = this.ak + var2[0];
            this.am = this.am + var2[1];
            if (Bh.options.keyJump.isDown()) {
                this.al = this.al + this.vSpeed.O();
            }
            if (Bh.options.keyShift.isDown()) {
                this.al = this.al - this.vSpeed.O();
            }
            Bh.player.input.forwardImpulse = 0.0F;
            Bh.player.input.leftImpulse = 0.0F;
            Bh.player.input.jumping = false;
            Bh.player.input.shiftKeyDown = false;
        }
    }

    public native double U();

    private static native Object V(char var0);
}
