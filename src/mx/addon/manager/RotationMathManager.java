/*
 * [去混淆] 原类: a.a.a.c.a.x
 * [去混淆] 新类: mx.addon.manager.RotationMathManager
 * [去混淆] 角色: RotationMathManager - Vec3d/角度/射线与朝向计算
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.HandSwingEvent;
import mx.addon.event.RotationApplyEvent;
import mx.addon.event.RotationRequestEvent;
import mx.addon.event.PacketSendPostEvent;
import mx.addon.module.AntiCheat;
import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import mx.addon.accessor.LocalPlayerAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RotationMathManager implements mx.addon.render.MinecraftHolder {

    private float cQ;

    public static float MZ;

    public static mx.addon.math.CooldownTimer MK = new mx.addon.math.CooldownTimer();

    public float MT;

    public float MV;

    private static float MN;

    private static float MM;

    private float cR;

    public float MU;

    private int MY;

    public static boolean ML;

    private static float MO;

    public static float Na;

    public Vec3 MX;

    public float MS;

    private static float MP;

    private static float MR;

    private static float MQ;

    public static Vec3 cO;

    public float MW;

    public float Eb;

    public static float[] CE(Vec3 eyesPos, Vec3 vec) {
        double var2 = vec.x - eyesPos.x;
        double var4 = vec.y - eyesPos.y;
        double var6 = vec.z - eyesPos.z;
        double var8 = Math.sqrt(var2 * var2 + var6 * var6);
        float var10 = (float) Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
        float var11 = (float) (-Math.toDegrees(Math.atan2(var4, var8)));
        return new float[] { Mth.wrapDegrees(var10), Mth.wrapDegrees(var11) };
    }

    @EventSubscribe(c = 999)
    public void Cu(mx.addon.event.PlayerTickMovementEvent event) {
        if (Bh.player != null) {
            if (AntiCheat.Vv.IN() && !mx.addon.compat.BaritoneBridge.mF()) {
                RotationApplyEvent var2 = RotationApplyEvent.a(Bh.player.getYRot(), Bh.player.getXRot());
                MxAddon.e.b(var2);
                this.MS = var2.b();
                this.MT = var2.d();
                MZ = this.MS;
                Na = this.MT;
            }
        }
    }

    public void Co(Vec3 directionVec) {
        float[] var2 = CF(directionVec);
        this.Cn(var2[0], var2[1]);
    }

    public float[] Cz(float[] angle, float steps) {
        float var3 = AntiCheat.Vv.serverSide.u() ? this.CM() : this.MU;
        float var4 = AntiCheat.Vv.serverSide.u() ? this.CO() : this.Eb;
        float var5 = Mth.wrapDegrees(angle[0] - var3);
        float var6 = angle[1] - var4;
        if (AntiCheat.Vv.random.u()) {
            float var7 = (float) Math.toRadians(27 * (Bh.player.tickCount % 30));
            var5 = (float) (var5 + Math.sin(var7) * 3.0) + mx.addon.math.GeometryUtils.e(-1.0F, 1.0F);
            var6 += mx.addon.math.GeometryUtils.e(-0.6F, 0.6F);
        }
        if (var5 > 180.0F) {
            var5 -= 180.0F;
        }
        float var13 = 180.0F * steps;
        float var8 = 90.0F * steps;
        float var9 = Mth.clamp(Mth.abs(var5), -var13, var13);
        float var10 = Mth.clamp(var6, -var8, var8);
        float var11 = var3 + (var5 > 0.0F ? var9 : -var9);
        float var12 = Mth.clamp(var4 + var10, -90.0F, 90.0F);
        return new float[] { var11, var12 };
    }

    public void Ck() {
        if (AntiCheat.Vv.snapBack.aq(mx.addon.module.enums.TickMode.ot)) {
            Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), this.MU, this.Eb, Bh.player.onGround()));
        } else if (AntiCheat.Vv.snapBack.aq(mx.addon.module.enums.TickMode.os)) {
            ML = true;
        }
    }

    public void CN(float lastYaw) {
        this.MV = lastYaw;
        if (AntiCheat.Vv.forceSync.u() && MxAddon.w.UM.d(0.15)) {
            ((LocalPlayerAccessor) Bh.player).setLastYaw(lastYaw);
        }
    }

    @EventSubscribe(c = -999)
    public void oJ(mx.addon.event.KeyboardInputEvent e) {
        if (AntiCheat.Vv.IN()) {
            if (!mx.addon.compat.BaritoneBridge.mF()) {
                if (!mx.addon.module.HoleSnap.rm.bb()) {
                    if (!Bh.player.isHandsBusy() && !mx.addon.module.Freecam.ac.bb()) {
                        float var2 = Bh.player.input.forwardImpulse;
                        float var3 = Bh.player.input.leftImpulse;
                        float var4 = (Bh.player.getYRot() - MZ) * (float) (Math.PI / 180.0);
                        float var5 = Mth.cos(var4);
                        float var6 = Mth.sin(var4);
                        Bh.player.input.leftImpulse = Math.round(var3 * var5 - var2 * var6);
                        Bh.player.input.forwardImpulse = Math.round(var2 * var5 + var3 * var6);
                    }
                }
            }
        }
    }

    public static float[] CF(Vec3 vec) {
        Vec3 var1 = Bh.player.getEyePosition();
        return CE(var1, vec);
    }

    @EventSubscribe
    public void Cw(mx.addon.event.PlayerJumpEvent e) {
        if (AntiCheat.Vv.IN()) {
            if (!mx.addon.compat.BaritoneBridge.mF()) {
                if (!Bh.player.isHandsBusy()) {
                    if (e.t()) {
                        this.cR = Bh.player.getYRot();
                        this.cQ = Bh.player.getXRot();
                        Bh.player.setYRot(MZ);
                        Bh.player.setXRot(Na);
                    } else {
                        Bh.player.setYRot(this.cR);
                        Bh.player.setXRot(this.cQ);
                    }
                }
            }
        }
    }

    @EventSubscribe(c = -200)
    public void Cv(RotationApplyEvent event) {
        RotationRequestEvent var2 = RotationRequestEvent.a();
        MxAddon.e.b(var2);
        if (var2.d()) {
            float[] var3 = this.Cz(new float[] { var2.e(), var2.f() }, var2.c());
            event.c(var3[0]);
            event.e(var3[1]);
        } else if (var2.b() != null) {
            float[] var4 = this.Cy(var2.b(), var2.c());
            event.c(var4[0]);
            event.e(var4[1]);
        } else if (!event.f() && AntiCheat.Vv.look.u() && cO != null && !MK.h((long) (AntiCheat.Vv.nG.O() * 1000.0))) {
            float[] var5 = this.Cy(cO, AntiCheat.Vv.er.P());
            event.c(var5[0]);
            event.e(var5[1]);
        }
    }

    public float CO() {
        return this.MW;
    }

    @EventSubscribe
    public void wK(mx.addon.event.PlayerTravelEvent e) {
        if (AntiCheat.Vv.IN()) {
            if (!mx.addon.compat.BaritoneBridge.mF()) {
                if (!Bh.player.isHandsBusy()) {
                    if (e.t()) {
                        this.cR = Bh.player.getYRot();
                        this.cQ = Bh.player.getXRot();
                        Bh.player.setYRot(MZ);
                        Bh.player.setXRot(Na);
                    } else {
                        Bh.player.setYRot(this.cR);
                        Bh.player.setXRot(this.cQ);
                    }
                }
            }
        }
    }

    public static float CI() {
        return MN;
    }

    @EventSubscribe
    public void Ct(mx.addon.event.PlayerRotationEvent event) {
        if (AntiCheat.Vv.IN() && !mx.addon.compat.BaritoneBridge.mF()) {
            event.c(this.MS);
            event.e(this.MT);
        } else {
            RotationApplyEvent var2 = RotationApplyEvent.a(event.b(), event.d());
            MxAddon.e.b(var2);
            event.c(var2.b());
            event.e(var2.d());
        }
    }

    public void CP(float lastPitch) {
        this.MW = lastPitch;
        if (AntiCheat.Vv.forceSync.u() && MxAddon.w.UM.d(0.15)) {
            ((LocalPlayerAccessor) Bh.player).setLastPitch(lastPitch);
        }
    }

    @EventSubscribe(c = -999)
    public void CA(PacketSendPostEvent event) {
        if (Bh.player != null) {
            Packet var2 = event.o();
            ServerboundMovePlayerPacket var3;
            if (var2 instanceof ServerboundMovePlayerPacket && (var3 = (ServerboundMovePlayerPacket) var2).hasRotation()) {
                this.CN(var3.getYRot(this.CM()));
                this.CP(var3.getXRot(this.CO()));
                this.CC(this.CM(), this.CO(), ClientSetting.Xp.wH.u());
            }
        }
    }

    private float CD(float yaw, float offsetIn) {
        float var3 = offsetIn;
        double var4 = Bh.player.getX() - Bh.player.xo;
        double var6;
        if (var4 * var4 + (var6 = Bh.player.getZ() - Bh.player.zo) * var6 > 0.0025000002F) {
            float var8 = (float) Mth.atan2(var6, var4) * (180.0F / (float) Math.PI) - 90.0F;
            float var9 = Mth.abs(Mth.wrapDegrees(yaw) - var8);
            var3 = 95.0F < var9 && var9 < 265.0F ? var8 - 180.0F : var8;
        }
        if (Bh.player.attackAnim > 0.0F) {
            var3 = yaw;
        }
        float var11;
        if ((var11 = Mth.wrapDegrees(yaw - (offsetIn + Mth.wrapDegrees(var3 - offsetIn) * 0.3F))) < -75.0F) {
            var11 = -75.0F;
        } else if (var11 >= 75.0F) {
            var11 = 75.0F;
        }
        var3 = yaw - var11;
        if (var11 * var11 > 2500.0F) {
            var3 += var11 * 0.2F;
        }
        return var3;
    }

    @EventSubscribe
    public void Cs(mx.addon.event.PlayerTickMovementEvent event) {
        if (Bh.player != null) {
            this.MX = new Vec3(Bh.player.getX(), Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose()), Bh.player.getZ());
        }
    }

    static {
        NativeLoader.___(335, RotationMathManager.class);
        NativeRegistration.___335_180(RotationMathManager.class);
    }

    public static float CJ() {
        return MO;
    }

    public void Cm(BlockPos pos, Direction side) {
        Vec3 var3 = pos.getCenter().add(new Vec3(side.getNormal().getX() * 0.5, side.getNormal().getY() * 0.5, side.getNormal().getZ() * 0.5));
        this.Cl(var3);
    }

    @EventSubscribe
    public void CB(mx.addon.event.PlayerTickEvent event) {
        if (event.s()) {
            this.CC(this.CM(), this.CO(), false);
        }
    }

    public float[] Cy(Vec3 vec, float steps) {
        float var3 = AntiCheat.Vv.serverSide.u() ? this.CM() : this.MU;
        float var4 = AntiCheat.Vv.serverSide.u() ? this.CO() : this.Eb;
        float var5 = Mth.wrapDegrees((float) Mth.wrapDegrees(Math.toDegrees(Math.atan2(vec.z - Bh.player.getZ(), vec.x - Bh.player.getX())) - 90.0) - var3);
        float var6 = (float) (-Math.toDegrees(Math.atan2(vec.y - (Bh.player.position().y + Bh.player.getEyeHeight(Bh.player.getPose())), Math.sqrt(Math.pow(vec.x - Bh.player.getX(), 2.0) + Math.pow(vec.z - Bh.player.getZ(), 2.0))))) - var4;
        if (AntiCheat.Vv.random.u()) {
            float var7 = (float) Math.toRadians(27 * (Bh.player.tickCount % 30));
            var5 = (float) (var5 + Math.sin(var7) * 3.0) + mx.addon.math.GeometryUtils.e(-1.0F, 1.0F);
            var6 += mx.addon.math.GeometryUtils.e(-0.6F, 0.6F);
        }
        if (var5 > 180.0F) {
            var5 -= 180.0F;
        }
        float var12 = 180.0F * steps;
        float var8 = Mth.clamp(Mth.abs(var5), -var12, var12);
        float var9 = Mth.clamp(var6, -45.0F, 45.0F);
        float var10 = var3 + (var5 > 0.0F ? var8 : -var8);
        float var11 = Mth.clamp(var4 + var9, -90.0F, 90.0F);
        return new float[] { var10, var11 };
    }

    public boolean Cq(Vec3 directionVec, float fov) {
        float[] var3 = CE(this.MX != null ? this.MX : new Vec3(Bh.player.getX(), Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose()), Bh.player.getZ()), directionVec);
        return this.Cr(var3[0], var3[1], fov);
    }

    @EventSubscribe
    public void Cj(mx.addon.event.AttackEvent event) {
        if (AntiCheat.Vv.interactRotation.u() && Bh.player != null) {
            if (event.t()) {
                this.Cn(Bh.player.getYRot(), Bh.player.getXRot());
            } else {
                this.Ck();
            }
        }
    }

    public float CM() {
        return this.MV;
    }

    public void Cl(Vec3 directionVec) {
        this.Cp(directionVec);
        this.Co(directionVec);
    }

    public static float CK() {
        return MQ;
    }

    @EventSubscribe
    public void Ci(HandSwingEvent event) {
        if (AntiCheat.Vv.interactRotation.u() && Bh.player != null) {
            if (event.t()) {
                this.Cn(Bh.player.getYRot(), Bh.player.getXRot());
            } else {
                this.Ck();
            }
        }
    }

    public boolean Cr(float yaw, float pitch, float fov) {
        float var4 = Mth.degreesDifferenceAbs(yaw, this.MU);
        float var5;
        return var4 * var4 + (var5 = Math.abs(pitch - this.Eb)) * var5 <= fov * fov;
    }

    public RotationMathManager() {
        MxAddon.e.d(this);
    }

    @EventSubscribe
    public void Ch(mx.addon.event.ItemUseEvent event) {
        if (AntiCheat.Vv.interactRotation.u() && Bh.player != null) {
            if (event.t()) {
                this.Cn(Bh.player.getYRot(), Bh.player.getXRot());
            } else {
                this.Ck();
            }
        }
    }

    @EventSubscribe
    public void Cx(mx.addon.event.FireworkRotationEvent event) {
        if (AntiCheat.Vv.IN()) {
            if (!mx.addon.compat.BaritoneBridge.mF()) {
                if (event.Q == Bh.player) {
                    event.S = MZ;
                    event.R = Na;
                    event.p();
                }
            }
        }
    }

    public void Cp(Vec3 vec3d) {
        MK.a();
        cO = vec3d;
    }

    public void CC(float yaw, float pitch, boolean force) {
        if (Bh.player != null) {
            if (Bh.player.tickCount != this.MY || force) {
                this.MY = Bh.player.tickCount;
                MO = MM;
                MP = MN;
                MN = this.CD(yaw, MP);
                MQ = MR;
                MR = yaw;
                MM = pitch;
            }
        }
    }

    public void Cn(float yaw, float pitch) {
        this.CC(yaw, pitch, true);
        if (AntiCheat.Vv.grimRotation.u()) {
            Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), yaw, pitch, Bh.player.onGround()));
        } else {
            Bh.getConnection().send(new Rot(yaw, pitch, Bh.player.onGround()));
        }
    }

    public static float CH() {
        return MR;
    }

    public static float CG() {
        return MM;
    }

    public static float CL() {
        return MP;
    }
}
