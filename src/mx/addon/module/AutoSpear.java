/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aj
 * [去混淆] 新类: mx.addon.module.AutoSpear
 * [去混淆] 真实模块名: AutoSpear
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoSpear）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoSpear extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting autoRightClick;

    private Vec3 LH;

    private Level Mf;

    private volatile boolean Ma;

    private static long LF;

    private volatile int Mc;

    public static AutoSpear Lp;

    private Vec3 LK;

    private AutoSpearPhase LG;

    private final mx.addon.math.CooldownTimer O;

    private static double LE;

    private static double LD;

    private volatile boolean Mb;

    private final mx.addon.setting.DoubleSetting rampPerSecond;

    private final AtomicInteger LZ;

    private Vec3 cO;

    private final mx.addon.setting.DoubleSetting cruiseSpeed;

    private long LP;

    private final mx.addon.setting.DoubleSetting retreatDist;

    private static double LB;

    private final mx.addon.setting.DoubleSetting rampStartSpeed;

    private int LU;

    private final mx.addon.setting.DoubleSetting holdTime;

    private final mx.addon.setting.BooleanSetting avoidObstacles;

    private static long Lq;

    private final mx.addon.setting.DoubleSetting spearHeightOffset;

    private final mx.addon.setting.BooleanSetting verticalSync;

    private final mx.addon.setting.DoubleSetting attackRange;

    private final Map Me;

    private int LL;

    private long LX;

    private AutoSpearDirection LN;

    private double LO;

    private final mx.addon.setting.DoubleSetting upwardSpeed;

    private int LV;

    private final mx.addon.setting.BooleanSetting rotation;

    private final mx.addon.setting.DoubleSetting targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 40, 1, 200, () -> true)).Z((String) "目标范围");

    private static double LC;

    private volatile long Md;

    private long LT;

    private Vec3 LJ;

    private long LW;

    private long LS;

    private double LR;

    private final mx.addon.setting.BooleanSetting requireElytra;

    private int LM;

    private static double LA;

    private Vec3 LY;

    private double LQ;

    private Player jc;

    private Vec3 LI;

    public static boolean $skidonion$998257424;

    @Override
    public void z() {
        this.BA();
        this.jc = null;
        this.cO = null;
        this.LH = Vec3.ZERO;
        this.LJ = Vec3.ZERO;
        this.LK = Vec3.ZERO;
        this.LL = 0;
        this.LM = 0;
        this.LN = null;
        this.LZ.set(0);
        this.LU = 0;
        this.LX = 0L;
        this.LY = null;
        this.Me.clear();
        this.Mf = null;
    }

    private native Vec3 By(Vec3 toward);

    private native double BC();

    public static native boolean Bp();

    private native void Bz(boolean shouldHold);

    @Override
    public void am() {
        if (Bh.level != null && Bh.player != null) {
            if (this.Mf != Bh.level) {
                this.Me.clear();
                this.LY = null;
                this.LX = 0L;
                this.LK = Vec3.ZERO;
                this.LL = 0;
                this.LM = 0;
                this.Mf = Bh.level;
            }
            long var1 = System.currentTimeMillis();
            int var3 = this.LZ.getAndSet(0);
            if (var3 > 0 && this.jc != null) {
                this.LS = var1;
                this.LT = var1;
                if (var1 - this.LW > 2000L) {
                    this.LW = var1;
                    this.LV = 0;
                }
                this.LV += var3;
                this.LU = 4;
                this.BA();
                if (this.LG == AutoSpearPhase.no) {
                    this.LR = Math.max(0.25, this.LR * Math.pow(0.7, var3));
                } else {
                    this.LQ = Math.max(0.35, Math.min(this.LQ, this.LO) * Math.pow(0.75, var3));
                    this.LG = AutoSpearPhase.np;
                }
                this.LO = 0.0;
                this.LP = 0L;
                this.LL = 0;
                this.LK = Vec3.ZERO;
                if (this.LV >= 5) {
                    this.LX = var1 + 3000L;
                    this.LY = Bh.player.position();
                    this.LU = 0;
                    this.LV = 0;
                    this.LW = var1;
                    this.LG = AutoSpearPhase.np;
                    this.cO = null;
                }
            } else if (this.LS != 0L && var1 - this.LS > 500L) {
                double var4 = Math.max(0.0, Math.min((var1 - this.LT) / 1000.0, 0.1));
                this.LT = var1;
                this.LQ = Math.min(this.cruiseSpeed.O(), this.LQ + var4 * this.rampPerSecond.O() * 3.0);
                this.LR = Math.min(1.8, this.LR + var4 * 0.06);
            }
            if (this.LY != null) {
                if (var1 < this.LX || Bh.player.position().distanceToSqr(this.LY) < 9.0) {
                    this.BA();
                    this.cO = null;
                    return;
                }
                this.LY = null;
                this.LX = 0L;
                this.jc = null;
                this.LH = Vec3.ZERO;
                this.LK = Vec3.ZERO;
                this.LL = 0;
                this.LO = 0.0;
                this.LP = 0L;
            }
            if (this.LU > 0) {
                this.LU--;
                if (this.LU > 0) {
                    this.BA();
                    this.cO = null;
                    return;
                }
            }
            if (var1 < this.LX) {
                this.BA();
                this.cO = null;
            } else {
                this.Me.entrySet().removeIf(entry -> {
                    Player var3x = Bh.level.getPlayerByUUID((UUID) ((java.util.Map.Entry) entry).getKey());
                    TrackedEntityBox var4x = (TrackedEntityBox) ((java.util.Map.Entry) entry).getValue();
                    return var3x == null || var3x.getId() != var4x.j() || var1 - var4x.l() > 350L;
                });
                this.BG();
                if (this.requireElytra.u() && !Bh.player.isFallFlying()) {
                    this.BA();
                    this.jc = null;
                    this.cO = null;
                    this.LH = Vec3.ZERO;
                    this.LN = null;
                    this.LG = AutoSpearPhase.np;
                    this.LO = 0.0;
                    this.LP = 0L;
                    this.LK = Vec3.ZERO;
                    this.LL = 0;
                } else {
                    Player var6 = this.jc;
                    if (this.jc == null || !mx.addon.support.CombatTargetUtils.Eb(this.jc) || this.jc.level() != Bh.level || this.LG != AutoSpearPhase.no && BD(Bh.player.position(), this.BE(this.jc).getCenter()) > this.targetRange.O() * 1.5) {
                        this.jc = this.iR();
                    }
                    if (this.jc != var6) {
                        this.BA();
                        this.LH = Vec3.ZERO;
                        this.LK = Vec3.ZERO;
                        this.LL = 0;
                        this.LN = null;
                        this.LG = AutoSpearPhase.np;
                    }
                    if (this.jc != null && this.jc.isAlive()) {
                        AABB var7 = this.BE(this.jc);
                        Vec3 var8 = var7.getCenter();
                        Vec3 var9 = Bh.player.position();
                        Vec3 var10 = BB(var8.subtract(var9));
                        Vec3 var11 = Bh.player.getEyePosition();
                        double var12 = var11.distanceTo(mx.addon.math.GeometryUtils.q(var11, var7));
                        double var14 = var7.getCenter().y + this.spearHeightOffset.O() - Bh.player.getEyeY();
                        double var16 = Math.max(this.retreatDist.O(), this.attackRange.O() + 5.0);
                        if (this.LH.lengthSqr() < 0.01) {
                            this.LH = this.By(var10);
                        }
                        if (this.verticalSync.u() && this.LG != AutoSpearPhase.no && this.LG != AutoSpearPhase.nq && Math.abs(var14) >= 1.5) {
                            this.LN = var14 > 0.0 ? AutoSpearDirection.hU : AutoSpearDirection.hV;
                            this.LJ = this.By(var10);
                            this.LG = AutoSpearPhase.no;
                            this.BA();
                        }
                        if (this.LG == AutoSpearPhase.no) {
                            boolean var18 = this.LN == AutoSpearDirection.hU ? var14 <= 0.3 : var14 >= -0.3;
                            if (!var18 && this.verticalSync.u()) {
                                if (this.LN == AutoSpearDirection.hU) {
                                    this.LJ = this.By(var10);
                                    Vec3 var23 = Bh.player.getEyePosition();
                                    this.cO = new Vec3(Math.max(var7.minX, Math.min(var23.x, var7.maxX)), var7.getCenter().y + this.spearHeightOffset.O(), Math.max(var7.minZ, Math.min(var23.z, var7.maxZ)));
                                } else {
                                    this.cO = var9.add(0.0, -50.0, 0.0);
                                }
                                this.Bz(false);
                                return;
                            }
                            this.LG = AutoSpearPhase.np;
                            this.LN = null;
                            this.LH = this.LJ.lengthSqr() > 0.01 ? this.LJ : this.LH;
                        }
                        this.Bx(var1);
                        boolean var22 = false;
                        switch(this.LG) {
                            case np:
                            default:
                                break;
                            case no:
                                if (this.LL > 0) {
                                    this.LH = this.LK;
                                } else if (var10.lengthSqr() > 0.01) {
                                    this.LH = var10.normalize();
                                }
                                if (this.LL == 0 && (var12 <= this.BC() || this.Bt(var7, var11, this.LH, this.LO))) {
                                    this.LI = this.LH;
                                    this.LG = AutoSpearPhase.nq;
                                    this.O.a();
                                }
                                break;
                            case nq:
                                this.LH = this.LI;
                                double var20 = BB(var9.subtract(var8)).dot(this.LI);
                                if (var20 >= var16 && this.O.e(this.holdTime.O())) {
                                    this.LH = this.LI.reverse();
                                    this.LG = AutoSpearPhase.np;
                                    this.O.a();
                                    this.BA();
                                    var22 = true;
                                }
                        }
                        boolean var19 = this.LL > 0 && this.LG == AutoSpearPhase.np;
                        if (var19) {
                            this.LH = this.LK;
                            this.LL--;
                        }
                        this.cO = var11.add(this.LH.scale(50.0));
                        this.Bz(this.autoRightClick.u() && mx.addon.world.WorldUtils04.a(Bh.player.getMainHandItem()) && this.LU == 0 && !var22 && !var19);
                    } else {
                        this.BA();
                        this.LG = AutoSpearPhase.np;
                        this.cO = null;
                    }
                }
            }
        } else {
            this.BA();
        }
    }

    private native void Bx(long now);

    private native boolean Bw(Vec3 motion, double ticksAhead);

    private native Player iR();

    private native AABB BE(Player player);

    public AutoSpear() {
        super((String) "AutoSpear", mx.addon.module.Category.Combat);
        this.attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 4.0, 1.0, 8.0, 0.1, () -> true)).Z((String) "戳击范围");
        this.holdTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HoldTime", 100, 0, 2000, () -> true)).Z((String) "穿越最短时间");
        this.retreatDist = this.bz(new mx.addon.setting.DoubleSetting((String) "RetreatDist", 12.0, 6.0, 30.0, 0.5, () -> true)).Z((String) "目标后折返距离");
        this.rampStartSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "RampStartSpeed", 1.4, 0.1, 6.0, 0.05)).Z((String) "渐进起速");
        this.rampPerSecond = this.bz(new mx.addon.setting.DoubleSetting((String) "RampPerSecond", 0.9, 0.1, 6.0, 0.05)).Z((String) "渐进加速力度");
        this.cruiseSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "CruiseSpeed", 2.5, 0.5, 6.0, 0.05)).Z((String) "巡航速度");
        this.requireElytra = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireElytra", true, () -> true)).D((String) "需要鞘翅");
        this.rotation = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotation", true, () -> true)).D((String) "旋转锁定");
        this.verticalSync = this.bA(new mx.addon.setting.BooleanSetting((String) "VerticalSync", true, () -> true)).D((String) "同步目标高度");
        this.upwardSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "UpwardSpeed", 0.45, 0.1, 1.8, 0.05, () -> this.verticalSync.u())).Z((String) "上升同步速度");
        this.spearHeightOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "SpearHeightOffset", 0.0, -0.5, 0.5, 0.1, () -> this.verticalSync.u())).Z((String) "长矛高度微调");
        this.autoRightClick = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoRightClick", true, () -> true)).D((String) "自动右键");
        this.avoidObstacles = this.bA(new mx.addon.setting.BooleanSetting((String) "AvoidObstacles", true, () -> true)).D((String) "自动避障");
        this.LG = AutoSpearPhase.np;
        this.O = new mx.addon.math.CooldownTimer();
        this.LH = Vec3.ZERO;
        this.LI = Vec3.ZERO;
        this.LJ = Vec3.ZERO;
        this.LK = Vec3.ZERO;
        this.LQ = 6.0;
        this.LR = 1.8;
        this.LZ = new AtomicInteger();
        this.Me = new HashMap();
        this.aU((String) "自动长矛");
        Lp = this;
    }

    public static native boolean Bo();

    private static native double BD(Vec3 first, Vec3 second);

    private static native Vec3 BB(Vec3 value);

    @EventSubscribe
    private void BF(mx.addon.event.EntityPositionEvent event) {
        if (Bh.getSingleplayerServer() == null && event.e() instanceof Player var3 && Bh.level != null && Bh.player != null && var3 != Bh.player && var3.level() == Bh.level) {
            if (this.Mf != Bh.level) {
                this.Me.clear();
                this.Mf = Bh.level;
            }
            Vec3 var5 = new Vec3(event.b(), event.c(), event.d());
            AABB var4 = var3.getBoundingBox().move(var5.subtract(var3.position()));
            this.Me.put(var3.getUUID(), new TrackedEntityBox(var3.getId(), var4, System.currentTimeMillis()));
        }
    }

    private native Vec3 Bv(Vec3 motion);

    @EventSubscribe
    private void bX(mx.addon.event.PlayerMoveEvent event) {
        if (Bh.player != null && this.LU <= 0 && this.LY == null && System.currentTimeMillis() >= this.LX && (!this.requireElytra.u() || Bh.player.isFallFlying())) {
            if (this.jc != null && this.cO != null && !(this.LH.lengthSqr() < 0.01)) {
                if (this.LG == AutoSpearPhase.no) {
                    AABB var14 = this.BE(this.jc);
                    double var3 = var14.getCenter().y + this.spearHeightOffset.O() - Bh.player.getEyeY();
                    Vec3 var13;
                    if (this.LN == AutoSpearDirection.hU) {
                        Vec3 var5 = BB(var14.getCenter().subtract(Bh.player.position()));
                        double var6 = var5.length();
                        double var8 = var6 < 1.0 ? 0.0 : Math.min(1.0, var6 / 3.0);
                        double var10 = Math.min(this.LR, this.upwardSpeed.O());
                        Vec3 var12 = var6 > 1.0E-4 ? var5.scale(var10 * var8 / var6) : Vec3.ZERO;
                        var13 = new Vec3(var12.x, Math.min(var3, Math.min(var10, 0.08 + var3 * 0.18)), var12.z);
                    } else {
                        var13 = new Vec3(0.0, -Math.min(this.LR, Math.max(0.0, -var3)), 0.0);
                    }
                    Vec3 var15 = this.Bv(var13);
                    if (var15 != null) {
                        this.Bu(event, var15);
                    }
                } else {
                    Vec3 var2 = this.Bv(new Vec3(this.LH.x * this.LO, this.verticalSync.u() ? 0.0 : event.L(), this.LH.z * this.LO));
                    if (var2 != null) {
                        this.Bu(event, var2);
                    }
                }
            }
        }
    }

    @EventSubscribe
    private void L(mx.addon.event.RotationApplyEvent event) {
        if (this.rotation.u() && this.cO != null) {
            float[] var2 = mx.addon.manager.RotationMathManager.CF(this.cO);
            event.c(var2[0]);
            if (this.jc != null && this.Ma && this.LG != AutoSpearPhase.no && BB(this.BE(this.jc).getCenter().subtract(Bh.player.position())).dot(this.LH) > 0.0) {
                event.e(mx.addon.manager.RotationMathManager.CF(this.BE(this.jc).getCenter())[1]);
            } else {
                event.e(var2[1]);
            }
        }
    }

    private native boolean Bt(AABB box, Vec3 eye, Vec3 travelDirection, double speed);

    @EventSubscribe(c = -10000)
    private void Bs(mx.addon.event.RotationApplyEvent event) {
        if (this.LG == AutoSpearPhase.no && this.LN == AutoSpearDirection.hU && this.cO != null) {
            float[] var2 = mx.addon.manager.RotationMathManager.CF(this.cO);
            event.c(var2[0]);
            event.e(var2[1]);
        }
    }

    @EventSubscribe
    private void Br(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.LZ.incrementAndGet();
        }
    }

    private native void BA();

    static {
        NativeLoader.___(324, AutoSpear.class);
        NativeRegistration.___324_360(AutoSpear.class);
    }

    public static native void Bq(Packet packet);

    private native void BG();

    @Override
    public void v() {
        this.LG = AutoSpearPhase.np;
        this.jc = null;
        this.cO = null;
        this.LH = Vec3.ZERO;
        this.LI = Vec3.ZERO;
        this.LJ = Vec3.ZERO;
        this.LK = Vec3.ZERO;
        this.LL = 0;
        this.LM = 0;
        this.LN = null;
        this.LO = 0.0;
        this.LP = 0L;
        this.LQ = 6.0;
        this.LR = 1.8;
        this.LS = 0L;
        this.LT = 0L;
        this.LU = 0;
        this.LV = 0;
        this.LW = 0L;
        this.LX = 0L;
        this.LY = null;
        this.LZ.set(0);
        this.O.a();
        this.Ma = false;
        this.Mb = false;
        this.Mc = 0;
        this.Md = 0L;
        this.Me.clear();
        this.Mf = Bh.level;
    }

    private native void Bu(mx.addon.event.PlayerMoveEvent event, Vec3 motion);

    private static native Object BL(char var0);
}
