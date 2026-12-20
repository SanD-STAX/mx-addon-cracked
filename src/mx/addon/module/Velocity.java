/*
 * [去混淆] 原类: a.a.a.b.a.a.g.n
 * [去混淆] 新类: mx.addon.module.Velocity
 * [去混淆] 真实模块名: Velocity
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Velocity）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Velocity extends mx.addon.module.Module {

    private boolean jW;

    private final mx.addon.setting.DoubleSetting vertical;

    public final mx.addon.setting.BooleanSetting jT;

    public final mx.addon.setting.BooleanSetting jL;

    public final mx.addon.setting.BooleanSetting jU;

    public final mx.addon.setting.BooleanSetting jM;

    public final mx.addon.math.CooldownTimer jV;

    private final mx.addon.math.CooldownTimer dW;

    public final mx.addon.setting.BooleanSetting whileLiquid;

    private final mx.addon.setting.DoubleSetting phaseTime;

    private final mx.addon.setting.DoubleSetting horizontal;

    public final mx.addon.setting.BooleanSetting flagInWall;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", VelocityMode.iN));

    public final mx.addon.setting.BooleanSetting noClimb;

    public final mx.addon.setting.BooleanSetting jS;

    static boolean jX;

    public final mx.addon.setting.BooleanSetting jP;

    public final mx.addon.setting.BooleanSetting jG;

    public final mx.addon.setting.BooleanSetting jI;

    public final mx.addon.setting.BooleanSetting jR;

    public final mx.addon.setting.BooleanSetting whilePushOut;

    private final mx.addon.setting.DoubleSetting lagPause = this.bz(new mx.addon.setting.DoubleSetting((String) "LagPause", 50, 0, 500, () -> this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)));

    public static Velocity jE;

    public static boolean $skidonion$747901820;

    static {
        NativeLoader.___(87, Velocity.class);
        NativeRegistration.___87_00(Velocity.class);
    }

    public Velocity() {
        super((String) "Velocity", mx.addon.module.Category.Movement);
        this.jG = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnorePearlLag", true, () -> this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)).B());
        this.phaseTime = this.bz(new mx.addon.setting.DoubleSetting((String) "PhaseTime", 250, 0, 1000, () -> (this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)) && this.jG.y()));
        this.jI = this.bA(new mx.addon.setting.BooleanSetting((String) "NoRotation", false, () -> this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)));
        this.flagInWall = this.bA(new mx.addon.setting.BooleanSetting((String) "FlagInWall", false, () -> this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)).B());
        this.whilePushOut = this.bA(new mx.addon.setting.BooleanSetting((String) "WhilePushOut", false, () -> (this.mode.aq(VelocityMode.iO) || this.mode.aq(VelocityMode.iP)) && this.flagInWall.y()));
        this.jL = this.bA(new mx.addon.setting.BooleanSetting((String) "Static", false, () -> this.mode.aq(VelocityMode.iO)));
        this.jM = this.bA(new mx.addon.setting.BooleanSetting((String) "CancelAll", false, () -> !this.mode.aq(VelocityMode.iQ)));
        this.horizontal = this.bz(new mx.addon.setting.DoubleSetting((String) "Horizontal", 0.0, 0.0, 100.0, 1.0, () -> !this.mode.aq(VelocityMode.iQ) && !this.jM.u()));
        this.vertical = this.bz(new mx.addon.setting.DoubleSetting((String) "Vertical", 0.0, 0.0, 100.0, 1.0, () -> !this.mode.aq(VelocityMode.iQ) && !this.jM.u()));
        this.whileLiquid = this.bA(new mx.addon.setting.BooleanSetting((String) "WhileLiquid", false));
        this.jP = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", false));
        this.noClimb = this.bA(new mx.addon.setting.BooleanSetting((String) "NoClimb", false));
        this.jR = this.bA(new mx.addon.setting.BooleanSetting((String) "NoWaterPush", false));
        this.jS = this.bA(new mx.addon.setting.BooleanSetting((String) "NoEntityPush", true));
        this.jT = this.bA(new mx.addon.setting.BooleanSetting((String) "NoBlockPush", true));
        this.jU = this.bA(new mx.addon.setting.BooleanSetting((String) "NoFishBob", true));
        this.jV = new mx.addon.math.CooldownTimer();
        this.dW = new mx.addon.math.CooldownTimer();
        this.aU((String) "反击退");
        jE = this;
    }

    @EventSubscribe
    public void kL(mx.addon.event.EntityVelocityEvent event) {
        if (!bG()) {
            if (event.h() == Bh.player) {
                if (!this.mode.aq(VelocityMode.iQ)) {
                    if (!Bh.player.isInLiquid() || this.whileLiquid.u()) {
                        if (!Bh.player.isFallFlying() || this.jP.u()) {
                            switch((VelocityMode) this.mode.al()) {
                                case iQ:
                                    if (!this.dW.e(this.lagPause.O())) {
                                        return;
                                    }
                                    if (!mx.addon.nativebridge.NativeBridge02.zn() && this.kO() == null && (!this.jL.u() || !mx.addon.nativebridge.NativeBridge01.W())) {
                                        return;
                                    }
                                    if (event.K() != 0.0 || event.M() != 0.0) {
                                        this.jW = true;
                                    }
                                    break;
                                case iO:
                                    if (!this.dW.e(this.lagPause.O())) {
                                        return;
                                    }
                                    if (!mx.addon.nativebridge.NativeBridge02.zn()) {
                                        return;
                                    }
                                    if (event.K() != 0.0 || event.M() != 0.0) {
                                        this.jW = true;
                                    }
                            }
                            if (this.jM.u()) {
                                event.p();
                            } else {
                                double var2 = this.horizontal.Q() / 100.0;
                                double var4 = this.vertical.Q() / 100.0;
                                event.N(event.K() * var2);
                                event.P(event.M() * var2);
                                event.O(event.L() * var4);
                            }
                        }
                    }
                }
            }
        }
    }

    public native boolean kK();

    @EventSubscribe
    public void L(mx.addon.event.RotationApplyEvent event) {
        if (this.kK()) {
            event.g(MxAddon.m.MU, 89.0F);
        }
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket && (!this.jG.u() || this.jV.h(this.phaseTime.Q()))) {
            this.dW.a();
        }
        if (!bG()) {
            if (!Bh.player.isInLiquid() || this.whileLiquid.u()) {
                if (this.jU.u() && event.o() instanceof ClientboundEntityEventPacket) {
                    ClientboundEntityEventPacket var2 = (ClientboundEntityEventPacket) event.o();
                    if (var2.getEventId() == 31 && var2.getEntity(Bh.level) instanceof FishingHook var4 && var4.getHookedIn() == Bh.player) {
                        event.r(true);
                    }
                }
            }
        }
    }

    private static native boolean kQ(BlockPos pos);

    @EventSubscribe
    public void kN(mx.addon.event.PlayerTickEvent event) {
        if (!bG()) {
            if (!event.s() && (!Bh.player.isInLiquid() || this.whileLiquid.u())) {
                if (this.flagInWall.u()) {
                    jX = false;
                    kP(Bh.player.getX() - Bh.player.getBbWidth() * 0.35, Bh.player.getZ() + Bh.player.getBbWidth() * 0.35);
                    kP(Bh.player.getX() - Bh.player.getBbWidth() * 0.35, Bh.player.getZ() - Bh.player.getBbWidth() * 0.35);
                    kP(Bh.player.getX() + Bh.player.getBbWidth() * 0.35, Bh.player.getZ() - Bh.player.getBbWidth() * 0.35);
                    kP(Bh.player.getX() + Bh.player.getBbWidth() * 0.35, Bh.player.getZ() + Bh.player.getBbWidth() * 0.35);
                }
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    if (this.jW) {
                        if (this.dW.e(this.lagPause.O()) && (this.flagInWall.u() && (!jX || this.whilePushOut.u()) || !mx.addon.nativebridge.NativeBridge02.zn())) {
                            Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), MxAddon.m.MU, MxAddon.m.Eb, Bh.player.onGround()));
                            BlockPos var2 = this.kO();
                            if (var2 != null) {
                                Bh.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var2, Bh.player.getDirection().getOpposite()));
                            }
                        }
                        this.jW = false;
                    }
                }
            }
        }
    }

    private static native void kP(double x, double z);

    public native BlockPos kO();

    @Override
    public String ak() {
        return this.mode.aq(VelocityMode.iQ) ? null : ((VelocityMode) this.mode.al()).name() + ", " + (this.jM.u() ? (String) "Cancel" : this.horizontal.Q() + "%, " + this.vertical.Q() + "%");
    }

    private static native Object kR(char var0);
}
