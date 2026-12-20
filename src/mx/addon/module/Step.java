/*
 * [去混淆] 原类: a.a.a.b.a.a.g.z
 * [去混淆] 新类: mx.addon.module.Step
 * [去混淆] 真实模块名: Step
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Step）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Step extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting pathingPause;

    private final mx.addon.setting.BooleanSetting surroundPause;

    private final mx.addon.setting.BooleanSetting sneakingPause;

    private final mx.addon.setting.BooleanSetting fast;

    int yp;

    public static Step yf;

    boolean yo;

    private final mx.addon.setting.BooleanSetting timer;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", StepMode.nR));

    private final mx.addon.setting.BooleanSetting onlyMoving;

    private final mx.addon.setting.BooleanSetting inBlockPause;

    private final mx.addon.setting.DoubleSetting height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 1.0, 0.0, 5.0, 0.5));

    private final mx.addon.setting.BooleanSetting inWebPause;

    public static boolean $skidonion$1947075819;

    @EventSubscribe
    public void rV(mx.addon.event.PlayerTickEvent event) {
        if (event.s()) {
            this.yp--;
        } else {
            if (this.yo && this.yp <= 0) {
                MxAddon.s.b();
                this.yo = false;
            }
            boolean var2 = this.mode.al() == StepMode.nT;
            if (((StepMode) this.mode.al()).equals(StepMode.nS) || var2) {
                double var4 = Bh.player.getY() - Bh.player.yo;
                if (var4 <= 0.75 || var4 > this.height.O()) {
                    return;
                }
                double[] var6 = this.rX(var4);
                if (var6 != null && var6.length > 1) {
                    if (this.timer.u()) {
                        MxAddon.s.a((float) this.rW(var4));
                        this.yo = true;
                        this.yp = 2;
                    }
                    for (double var10 : var6) {
                        Bh.getConnection().send(new Pos(Bh.player.xo, Bh.player.yo + var10, Bh.player.zo, false));
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(182, Step.class);
        NativeRegistration.___182_10(Step.class);
    }

    public native double[] rX(double height);

    public native double rW(double height);

    @Override
    public String ak() {
        return ((StepMode) this.mode.al()).name();
    }

    public Step() {
        super((String) "Step", (String) "Steps up blocks.", mx.addon.module.Category.Movement);
        this.timer = this.bA(new mx.addon.setting.BooleanSetting((String) "Timer", true, () -> this.mode.al() == StepMode.nS || this.mode.al() == StepMode.nT));
        this.fast = this.bA(new mx.addon.setting.BooleanSetting((String) "Fast", true, () -> this.mode.al() == StepMode.nT && this.timer.u()));
        this.onlyMoving = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyMoving", true));
        this.surroundPause = this.bA(new mx.addon.setting.BooleanSetting((String) "SurroundPause", true));
        this.inWebPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InWebPause", true));
        this.inBlockPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InBlockPause", true));
        this.sneakingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "SneakingPause", true));
        this.pathingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "PathingPause", true));
        this.yp = 0;
        this.aU((String) "步行辅助");
        yf = this;
    }

    public static native void rU(float v);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if ((!this.pathingPause.u() || !mx.addon.compat.BaritoneBridge.mF()) && (!this.sneakingPause.u() || !Bh.player.isShiftKeyDown()) && (!this.inBlockPause.u() || !mx.addon.nativebridge.NativeBridge02.zn()) && !Bh.player.isInLava() && !Bh.player.isInWater() && (!this.inWebPause.u() || !MxAddon.g.iA(Bh.player)) && Bh.player.onGround() && (!this.onlyMoving.u() || mx.addon.nativebridge.NativeBridge01.V()) && (!this.surroundPause.u() || !mx.addon.module.Surround.fj.bb() && !mx.addon.module.SelfTrap.oo.bb())) {
            rU(this.height.P());
        } else {
            rU(0.6F);
        }
    }

    @Override
    public void z() {
        if (!bG()) {
            rU(0.6F);
            MxAddon.s.b();
        }
    }

    private static native Object rY(char var0);
}
