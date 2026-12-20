/*
 * [去混淆] 原类: a.a.a.b.a.a.a.o
 * [去混淆] 新类: mx.addon.module.FlightHammer
 * [去混淆] 真实模块名: FlightHammer
 * [去混淆] 角色: Mace 分类模块类（真实模块名: FlightHammer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.EntityVelocityEvent;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.PlayerMoveEvent;
import mx.addon.event.PacketSendPostEvent;
import mx.addon.module.Criticals;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import mx.addon.accessor.ClientboundSetEntityMotionPacketAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FlightHammer extends mx.addon.module.Module {

    private Vec3 cY;

    private final mx.addon.setting.BooleanSetting noVelocityUpdate;

    private boolean cX;

    private final mx.addon.setting.DoubleSetting doubleTime;

    private Player da;

    public static FlightHammer Hy;

    private double cZ;

    private final mx.addon.setting.BooleanSetting doubleAttack;

    private final mx.addon.setting.DoubleSetting fallHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "FallHeight", 3.0, 0.5, 10.0, 0.1)).Z((String) "回弹高度");

    private final mx.addon.setting.BooleanSetting ncp;

    private final mx.addon.math.CooldownTimer cW;

    private final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 300.0, 0.0, 2000.0, 10.0)).Z((String) "回弹延迟");

    private final mx.addon.math.CooldownTimer bO;

    public static boolean $skidonion$1748825358;

    @EventSubscribe
    private void C(PacketSendEvent event) {
        if (this.ncp.u() && event.o() instanceof ServerboundMovePlayerPacket) {
            ((ServerboundMovePlayerPacketAccessor) event.o()).setOnGround(false);
        }
    }

    @Override
    public void v() {
        if (!bG()) {
            this.cZ = 0.0;
            this.cX = false;
            this.cY = Bh.player.position();
            this.da = null;
            this.bO.a();
            this.cW.a();
            this.cG();
        }
    }

    public FlightHammer() {
        super((String) "FlightHammer", mx.addon.module.Category.Mace);
        this.doubleAttack = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleAttack", false)).D((String) "双重打击");
        this.doubleTime = this.bz(new mx.addon.setting.DoubleSetting((String) "DoubleTime", 500.0, 0.0, 1000.0, 10.0, () -> this.doubleAttack.u())).Z((String) "双击时间");
        this.ncp = this.bA(new mx.addon.setting.BooleanSetting((String) "NCP", true)).D((String) "NCP模式");
        this.noVelocityUpdate = this.bA(new mx.addon.setting.BooleanSetting((String) "NoVelocityUpdate", true)).D((String) "无缓冲");
        this.bO = new mx.addon.math.CooldownTimer();
        this.cW = new mx.addon.math.CooldownTimer();
        this.aU((String) "飞行锤");
        Hy = this;
    }

    @EventSubscribe
    private void cq(PacketSendPostEvent event) {
        if (!bG() && event.o() instanceof ServerboundInteractPacket var3 && var3.action == ServerboundInteractPacket.ATTACK_ACTION && Criticals.ox(var3) instanceof Player var4) {
            this.da = var4;
        }
    }

    static {
        NativeLoader.___(265, FlightHammer.class);
        NativeRegistration.___265_40(FlightHammer.class);
    }

    @EventSubscribe
    private void bX(PlayerMoveEvent event) {
        if (this.cX) {
            event.O(0.0);
        }
    }

    private native void yz();

    private native void cG();

    @Override
    public void am() {
        this.yz();
    }

    @EventSubscribe
    private void t(mx.addon.event.PacketReceiveEvent event) {
        if (this.noVelocityUpdate.u() && !bG() && event.o() instanceof ClientboundSetEntityMotionPacket var3 && var3.getId() == Bh.player.getId()) {
            ((ClientboundSetEntityMotionPacketAccessor) var3).setY((int) (Bh.player.getDeltaMovement().y() / 8000.0));
        }
    }

    @EventSubscribe
    private void cr(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.da != null && event.o() instanceof ClientboundEntityEventPacket var3 && var3.getEventId() == 4 && var3.getEntity(Bh.level) == this.da) {
            this.da = null;
            this.cG();
        }
    }

    @Override
    public String ak() {
        return String.valueOf((int) this.cZ);
    }

    @EventSubscribe
    private void cF(EntityVelocityEvent event) {
        if (event.h() == Bh.player && event.L() > 0.0) {
            this.cG();
        }
    }

    private static native Object yA(char var0);
}
