/*
 * [去混淆] 原类: a.a.a.b.a.a.d.h
 * [去混淆] 新类: mx.addon.module.PacketControl
 * [去混淆] 真实模块名: PacketControl
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: PacketControl）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PlayerRotationEvent;
import mx.addon.event.PacketSendEvent;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketControl extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer gq;

    private final mx.addon.setting.DoubleSetting fullPackets;

    public static PacketControl gi;

    public final mx.addon.setting.DoubleSetting gn;

    private float gv;

    public final mx.addon.setting.BooleanSetting gm;

    private int gs;

    private int gt;

    private final mx.addon.setting.DoubleSetting positionPackets;

    public boolean gr;

    private final mx.addon.math.CooldownTimer go;

    private final mx.addon.setting.BooleanSetting timerBypass = this.bA(new mx.addon.setting.BooleanSetting((String) "TimerBypass", true).B());

    private final mx.addon.math.CooldownTimer gp;

    private float gu;

    public static boolean $skidonion$1297663056;

    @EventSubscribe(c = -999)
    public void gY(PlayerRotationEvent event) {
        if (mx.addon.nativebridge.NativeBridge01.V() && this.timerBypass.u()) {
            if (this.gr) {
                this.gu = Mth.wrapDegrees(event.b() + mx.addon.math.GeometryUtils.e(-2.0F, 2.0F));
                this.gv = mx.addon.math.GeometryUtils.a(event.d() + mx.addon.math.GeometryUtils.e(-2.0F, 2.0F), -90.0F, 90.0F);
            }
            event.c(this.gu);
            event.e(this.gv);
        }
    }

    public PacketControl() {
        super((String) "PacketControl", mx.addon.module.Category.Exploit);
        this.fullPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "FullPackets", 15, 1, 50, this.timerBypass::y));
        this.positionPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "PositionPackets", 15, 1, 50, this.timerBypass::y));
        this.gm = this.bA(new mx.addon.setting.BooleanSetting((String) "PositionSync", true).B());
        this.gn = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 20, 0, 40, this.gm::y).X((String) "ticks"));
        this.go = new mx.addon.math.CooldownTimer();
        this.gp = new mx.addon.math.CooldownTimer();
        this.gq = new mx.addon.math.CooldownTimer();
        this.gr = true;
        this.aU((String) "发包控制");
        gi = this;
    }

    static {
        NativeLoader.___(64, PacketControl.class);
        NativeRegistration.___64_20(PacketControl.class);
    }

    @EventSubscribe
    public void C(PacketSendEvent event) {
        if (event.o() instanceof ServerboundMovePlayerPacket var3) {
            if (var3.hasPosition()) {
                this.gq.a();
            }
            if (var3.hasRotation()) {
                this.gp.a();
            }
            this.go.a();
            if (var3 instanceof Pos && !this.gr) {
                this.gt++;
                if (this.gt >= this.positionPackets.O()) {
                    this.gt = 0;
                    this.gr = true;
                }
            } else if (var3 instanceof PosRot && this.gr) {
                this.gs++;
                if (this.gs >= this.fullPackets.O()) {
                    this.gs = 0;
                    this.gr = false;
                }
            }
        }
    }

    private static native Object gZ(char var0);
}
