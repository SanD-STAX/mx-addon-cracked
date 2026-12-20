/*
 * [去混淆] 原类: a.a.a.b.a.a.d.m
 * [去混淆] 新类: mx.addon.module.Clip
 * [去混淆] 真实模块名: Clip
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: Clip）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Clip extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting rotationDelay;

    private final mx.addon.math.CooldownTimer O;

    private int yp;

    private final mx.addon.setting.BooleanSetting obsidian;

    private final mx.addon.setting.BooleanSetting moveIn;

    private static double yz;

    private boolean yy;

    private final mx.addon.setting.BooleanSetting move;

    private final mx.addon.setting.BooleanSetting invalidPacket;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", ClipMode.P));

    private final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 5, 1, 10, () -> this.mode.aq(ClipMode.P)));

    public static Clip ys;

    public static boolean $skidonion$827655947;

    @Override
    public String ak() {
        return this.mode.aq(ClipMode.Q) ? String.valueOf(this.O.b()) : String.valueOf(this.yp);
    }

    private native Vec3 sj(Vec3 keyCodec, Direction facing);

    @Override
    public void z() {
        this.yp = 0;
    }

    static {
        NativeLoader.___(187, Clip.class);
        NativeRegistration.___187_40(Clip.class);
    }

    public Clip() {
        super((String) "Clip", mx.addon.module.Category.Exploit);
        this.rotationDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "RotationDelay", 100, 0, 500, () -> this.mode.aq(ClipMode.Q)));
        this.obsidian = this.bA(new mx.addon.setting.BooleanSetting((String) "Obsidian", false, () -> this.mode.aq(ClipMode.Q)));
        this.move = this.bA(new mx.addon.setting.BooleanSetting((String) "Move", true, () -> this.mode.aq(ClipMode.Q)));
        this.moveIn = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveIn", true, () -> this.mode.aq(ClipMode.Q) && this.move.y()));
        this.invalidPacket = this.bA(new mx.addon.setting.BooleanSetting((String) "InvalidPacket", true, () -> this.mode.aq(ClipMode.Q)));
        this.O = new mx.addon.math.CooldownTimer();
        this.yy = true;
        this.aU((String) "卡墙");
        ys = this;
    }

    @EventSubscribe
    public void la(PacketSendEvent event) {
        if (!bG() && this.mode.aq(ClipMode.Q)) {
            Packet var2;
            if (this.yy && (var2 = event.o()) instanceof ServerboundMovePlayerPacket) {
                ServerboundMovePlayerPacket var3 = (ServerboundMovePlayerPacket) var2;
                if (this.sk()) {
                    if (this.move.u()) {
                        this.bl();
                    }
                    return;
                }
                if (var3.hasRotation() && this.O.e(this.rotationDelay.O())) {
                    float var4 = var3.getYRot(0.0F);
                    float var5 = var3.getXRot(0.0F);
                    this.yy = false;
                    if (this.invalidPacket.u()) {
                        Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY() + 1337.0, Bh.player.getZ(), var4, var5, false));
                        Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY() - 1337.0, Bh.player.getZ(), var4, var5, false));
                    } else {
                        Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY() + 2.0, Bh.player.getZ(), var4, var5, false));
                        Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY() - 2.0, Bh.player.getZ(), var4, var5, false));
                    }
                    this.yy = true;
                    this.O.a();
                }
                event.p();
            }
        }
    }

    private native double sl(double num, double low, double high);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.mode.aq(ClipMode.Q)) {
            if (this.sk() && this.move.u()) {
                this.bl();
            }
        } else if (this.mode.aq(ClipMode.P)) {
            if (mx.addon.nativebridge.NativeBridge01.V()) {
                this.yp = 0;
                return;
            }
            if (Bh.player.tickCount % this.delay.O() == 0.0) {
                Bh.player.setPos(Bh.player.getX() + Mth.clamp(this.sl(Bh.player.getX(), Math.floor(Bh.player.getX()) + 0.241, Math.floor(Bh.player.getX()) + 0.759) - Bh.player.getX(), -0.03, 0.03), Bh.player.getY(), Bh.player.getZ() + Mth.clamp(this.sl(Bh.player.getZ(), Math.floor(Bh.player.getZ()) + 0.241, Math.floor(Bh.player.getZ()) + 0.759) - Bh.player.getZ(), -0.03, 0.03));
                Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), true));
                Bh.getConnection().send(new Pos(this.sl(Bh.player.getX(), Math.floor(Bh.player.getX()) + 0.23, Math.floor(Bh.player.getX()) + 0.77), Bh.player.getY(), this.sl(Bh.player.getZ(), Math.floor(Bh.player.getZ()) + 0.23, Math.floor(Bh.player.getZ()) + 0.77), true));
                this.yp++;
            }
        } else if (this.mode.aq(ClipMode.O)) {
            Direction var2 = Bh.player.getDirection();
            AABB var3 = Bh.player.getBoundingBox();
            Vec3 var4 = var3.getCenter();
            Vec3 var5 = new Vec3(var2.step());
            Vec3 var6 = this.sj(new mx.addon.world.WorldUtils02(var4).getCenter().add(0.0, -0.5, 0.0).add(var5.scale(0.20000996883537)), var2);
            Bh.player.setPos(var6.x == 0.0 ? Bh.player.getX() : var6.x, Bh.player.getY(), var6.z == 0.0 ? Bh.player.getZ() : var6.z);
            this.bl();
        }
    }

    @Override
    public void v() {
        if (!bG()) {
            if (this.mode.aq(ClipMode.Q) && this.move.u()) {
                this.yy = false;
                if (this.moveIn.u()) {
                    Direction var1 = Bh.player.getDirection();
                    Bh.player.setPos(Bh.player.getX() + var1.getStepX() * 0.5, Bh.player.getY(), Bh.player.getZ() + var1.getStepZ() * 0.5);
                    Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), true));
                } else {
                    Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), true));
                    Bh.player.setPos(this.sl(Bh.player.getX(), Math.floor(Bh.player.getX()) + 0.23, Math.floor(Bh.player.getX()) + 0.77), Bh.player.getY(), this.sl(Bh.player.getZ(), Math.floor(Bh.player.getZ()) + 0.23, Math.floor(Bh.player.getZ()) + 0.77));
                    Bh.getConnection().send(new Pos(this.sl(Bh.player.getX(), Math.floor(Bh.player.getX()) + 0.23, Math.floor(Bh.player.getX()) + 0.77), Bh.player.getY(), this.sl(Bh.player.getZ(), Math.floor(Bh.player.getZ()) + 0.23, Math.floor(Bh.player.getZ()) + 0.77), true));
                }
                this.yy = true;
            }
        }
    }

    public native boolean sk();

    private static native Object sm(char var0);
}
