/*
 * [去混淆] 原类: a.a.a.b.a.a.h.j
 * [去混淆] 新类: mx.addon.module.Surround
 * [去混淆] 真实模块名: Surround
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Surround）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.Objects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.client.player.AbstractClientPlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Surround extends mx.addon.module.Module {

    private boolean fx;

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.BooleanSetting breakSetting;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", mx.addon.module.SurroundPage.iY));

    private final mx.addon.setting.BooleanSetting fallFlying;

    private final mx.addon.setting.BooleanSetting center;

    private final mx.addon.setting.BooleanSetting detectMining;

    public Vec3 cO;

    public final mx.addon.setting.DoubleSetting ed = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));

    private final mx.addon.setting.BooleanSetting mineDownward = this.bA(new mx.addon.setting.BooleanSetting((String) "MineDownward", false, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));

    private final mx.addon.setting.BooleanSetting rotate;

    double fw;

    int cg;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting jumpDisable;

    double fv;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.BooleanSetting eatingPause;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting yawStep;

    private final mx.addon.setting.EnumSetting timing;

    public final mx.addon.setting.BooleanSetting fl = this.bA(new mx.addon.setting.BooleanSetting((String) "Extend", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY))).B();

    public final mx.addon.setting.BooleanSetting fm = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlySelf", false, () -> this.ec.aq(mx.addon.module.SurroundPage.iY) && this.fl.y()));

    private final mx.addon.setting.DoubleSetting blocksPer;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.setting.BooleanSetting packetPlace;

    private final mx.addon.setting.BooleanSetting enderChest;

    public static Surround fj;

    private final mx.addon.setting.BooleanSetting moveDisable;

    double fu;

    public final mx.addon.setting.BooleanSetting fn = this.bA(new mx.addon.setting.BooleanSetting((String) "InAir", true, () -> this.ec.aq(mx.addon.module.SurroundPage.ja)));

    private final mx.addon.setting.BooleanSetting usingPause;

    public static boolean $skidonion$858245384;

    public static boolean gI(BlockPos pos) {
        for (AbstractClientPlayer var2 : (java.lang.Iterable<AbstractClientPlayer>) (MxAddon.x.tm())) {
            if (var2.getBoundingBox().intersects(new AABB(pos))) {
                return true;
            }
        }
        return false;
    }

    public BlockPos gO(BlockPos pos) {
        for (Direction var5 : Direction.values()) {
            if ((!this.detectMining.u() || !MxAddon.n.kW(pos.relative(var5))) && mx.addon.world.WorldUtils06.Jp(pos.relative(var5), var5.getOpposite()) && mx.addon.world.WorldUtils06.cj(pos.relative(var5))) {
                return pos.relative(var5);
            }
        }
        return null;
    }

    private static Vec2 gK(Vec3 vec) {
        double var1 = vec.x;
        double var3 = vec.z;
        double var5 = Math.hypot(var1, var3);
        var3 = vec.z;
        double var7 = vec.x;
        double var9 = gL(Math.toDegrees(Math.atan2(var3, var7)) - 90.0);
        double var11 = gL(Math.toDegrees(-Math.atan2(vec.y, var5)));
        return new Vec2((float) var9, (float) var11);
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                    if (this.O.h((long) this.ed.O())) {
                        this.cO = null;
                        this.cg = 0;
                        if (!mx.addon.nativebridge.NativeBridge01.V() && !Bh.options.keyJump.isDown()) {
                            this.fu = Bh.player.getX();
                            this.fv = Bh.player.getY();
                            this.fw = Bh.player.getZ();
                        }
                        double var2 = Mth.sqrt((float) Bh.player.distanceToSqr(this.fu, this.fv, this.fw));
                        if (this.cl() == -1) {
                            mx.addon.manager.CommandManager.HP((String) "§4No block found", this.hashCode() - 1);
                            this.bl();
                        } else if ((!this.moveDisable.u() || !(var2 > 1.0)) && (!this.jumpDisable.u() || !Bh.player.input.jumping)) {
                            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                                    if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                                        if (this.fn.u() || Bh.player.onGround()) {
                                            this.gM(new mx.addon.world.WorldUtils02(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ()));
                                            this.gM(new mx.addon.world.WorldUtils02(Bh.player.getX(), Bh.player.getY() + 0.8, Bh.player.getZ()));
                                        }
                                    }
                                }
                            }
                        } else {
                            this.bl();
                        }
                    }
                }
            }
        }
    }

    private int cl() {
        if (this.inventorySwap.u()) {
            return mx.addon.nativebridge.NativeBridge03.Al(Blocks.OBSIDIAN) == -1 && this.enderChest.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.ENDER_CHEST) : mx.addon.nativebridge.NativeBridge03.Al(Blocks.OBSIDIAN);
        } else {
            return mx.addon.nativebridge.NativeBridge03.pw(Blocks.OBSIDIAN) == -1 && this.enderChest.u() ? mx.addon.nativebridge.NativeBridge03.pw(Blocks.ENDER_CHEST) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.OBSIDIAN);
        }
    }

    private void ci(int slot) {
        if (this.inventorySwap.u()) {
            mx.addon.nativebridge.NativeBridge03.zS(slot, Bh.player.getInventory().selected);
        } else {
            mx.addon.nativebridge.NativeBridge03.zU(slot);
        }
    }

    public Surround() {
        super((String) "Surround", (String) "Surrounds you with Obsidian", mx.addon.module.Category.Combat);
        this.O = new mx.addon.math.CooldownTimer();
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)).B());
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY) && this.breakSetting.y()));
        this.center = this.bA(new mx.addon.setting.BooleanSetting((String) "Center", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.enderChest = this.bA(new mx.addon.setting.BooleanSetting((String) "EnderChest", true, () -> this.ec.aq(mx.addon.module.SurroundPage.iY)));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.ec.al() == mx.addon.module.SurroundPage.iZ));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.ec.al() == mx.addon.module.SurroundPage.iZ).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == mx.addon.module.SurroundPage.iZ));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.ec.al() == mx.addon.module.SurroundPage.iZ && this.yawStep.y()));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.ec.al() == mx.addon.module.SurroundPage.iZ && this.yawStep.y()).B());
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.onlyLooking.y() && this.ec.al() == mx.addon.module.SurroundPage.iZ && this.yawStep.y()));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.ec.al() == mx.addon.module.SurroundPage.iZ && this.yawStep.y()));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false, () -> this.ec.aq(mx.addon.module.SurroundPage.ja)));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true, () -> this.ec.aq(mx.addon.module.SurroundPage.ja)));
        this.moveDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveDisable", true, () -> this.ec.aq(mx.addon.module.SurroundPage.ja)));
        this.jumpDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "JumpDisable", true, () -> this.ec.aq(mx.addon.module.SurroundPage.ja)));
        this.cO = null;
        this.fu = 0.0;
        this.fv = 0.0;
        this.fw = 0.0;
        this.cg = 0;
        this.fx = true;
        this.aU((String) "围脚");
        fj = this;
    }

    public static Vec2 gJ(Vec3 posFrom, Vec3 posTo) {
        Vec3 var2 = posTo.subtract(posFrom);
        return gK(var2);
    }

    private boolean fP(Vec3 directionVec) {
        if (!this.fK()) {
            MxAddon.m.Cl(directionVec);
            return true;
        } else {
            this.cO = directionVec;
            return MxAddon.m.Cq(directionVec, this.fov.P()) ? true : !this.onlyLooking.u();
        }
    }

    public void gM(BlockPos pos) {
        for (Direction var5 : Direction.values()) {
            if (var5 != Direction.UP) {
                BlockPos var6 = pos.relative(var5);
                if (mx.addon.world.WorldUtils06.Jk(var6) != null) {
                    this.gN(var6);
                } else if (mx.addon.world.WorldUtils06.JA(var6)) {
                    this.gN(this.gO(var6));
                }
                if ((gH(var6) || !this.fm.u() && gI(var6)) && this.fl.u()) {
                    for (Direction var10 : Direction.values()) {
                        if (var10 != Direction.UP) {
                            BlockPos var11 = var6.relative(var10);
                            if (gH(var11) || !this.fm.u() && gI(var11)) {
                                for (Direction var15 : Direction.values()) {
                                    if (var15 != Direction.UP) {
                                        this.gN(var11);
                                        BlockPos var16 = var11.relative(var15);
                                        this.gN(mx.addon.world.WorldUtils06.Jk(var16) == null && mx.addon.world.WorldUtils06.JA(var16) ? this.gO(var16) : var16);
                                    }
                                }
                            }
                            this.gN(mx.addon.world.WorldUtils06.Jk(var11) == null && mx.addon.world.WorldUtils06.JA(var11) ? this.gO(var11) : var11);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void v() {
        if (!bG()) {
            this.fu = Bh.player.getX();
            this.fv = Bh.player.getY();
            this.fw = Bh.player.getZ();
            this.fx = true;
        } else {
            if (this.moveDisable.u() || this.jumpDisable.u()) {
                this.bl();
            }
        }
    }

    @EventSubscribe(c = -1)
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!bG() && this.center.u() && !Bh.player.isFallFlying()) {
            BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
            if (Bh.player.getX() - var2.getX() - 0.5 <= 0.2 && Bh.player.getX() - var2.getX() - 0.5 >= -0.2 && Bh.player.getZ() - var2.getZ() - 0.5 <= 0.2 && Bh.player.getZ() - 0.5 - var2.getZ() >= -0.2) {
                if (this.fx && (Bh.player.onGround() || mx.addon.nativebridge.NativeBridge01.V())) {
                    event.N(0.0);
                    event.P(0.0);
                    this.fx = false;
                }
            } else if (this.fx) {
                Vec3 var3 = mx.addon.nativebridge.NativeBridge02.zs(true).getCenter();
                float var4 = gJ(Bh.player.position(), var3).x;
                float var5 = var4 / 180.0F * (float) Math.PI;
                double var6 = Bh.player.position().distanceTo(new Vec3(var3.x, Bh.player.getY(), var3.z));
                double var8 = Math.min(0.2873, var6);
                double var10 = -((float) Math.sin(var5)) * var8;
                double var12 = (float) Math.cos(var5) * var8;
                event.N(var10);
                event.P(var12);
            }
        }
    }

    private boolean fK() {
        return this.fallFlying.u() || !Bh.player.isFallFlying() && !mx.addon.module.ElytraFly.wr() ? this.yawStep.u() && !mx.addon.module.Velocity.jE.kK() : false;
    }

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.cO != null && this.rotate.u() && this.fK()) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    static {
        NativeLoader.___(56, Surround.class);
        NativeRegistration.___56_360(Surround.class);
    }

    private static double gL(double angleIn) {
        double var2 = angleIn % 360.0;
        if (var2 >= 180.0) {
            var2 -= 360.0;
        }
        if (var2 < -180.0) {
            var2 += 360.0;
        }
        return var2;
    }

    public static boolean gH(BlockPos pos) {
        return Bh.player.getBoundingBox().intersects(new AABB(pos));
    }

    private void gN(BlockPos pos) {
        if (pos != null) {
            if (!this.detectMining.u() || !MxAddon.n.kW(pos)) {
                if (this.cg < this.blocksPer.O()) {
                    BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
                    if (!this.mineDownward.u() || !Objects.equals(mx.addon.module.PacketMine.xg(), var2.below()) || !Objects.equals(mx.addon.module.PacketMine.xg(), pos)) {
                        int var3 = this.cl();
                        if (var3 != -1) {
                            Direction var4 = mx.addon.world.WorldUtils06.Jk(pos);
                            if (var4 != null) {
                                Vec3 var5 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), pos, var4);
                                if (mx.addon.world.WorldUtils06.IR(pos, 6.0, true)) {
                                    if (!this.rotate.u() || this.fP(var5)) {
                                        if (this.breakSetting.u()) {
                                            mx.addon.support.CombatTargetUtils.DV(pos, this.rotate.u(), this.eatingPause.u());
                                        } else if (mx.addon.world.WorldUtils06.IV(pos, false)) {
                                            return;
                                        }
                                        int var6 = Bh.player.getInventory().selected;
                                        this.ci(var3);
                                        mx.addon.world.WorldUtils06.VY.add(pos);
                                        if (mx.addon.world.WorldUtils06.JG()) {
                                            mx.addon.world.WorldUtils06.Jh(pos, false, InteractionHand.MAIN_HAND, this.packetPlace.u());
                                        } else {
                                            mx.addon.world.WorldUtils06.FJ(pos.relative(var4), var4.getOpposite(), false, InteractionHand.MAIN_HAND, this.packetPlace.u());
                                        }
                                        this.O.a();
                                        if (this.inventorySwap.u()) {
                                            this.ci(var3);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                        } else {
                                            this.ci(var6);
                                        }
                                        if (this.rotate.u() && !this.fK()) {
                                            MxAddon.m.Ck();
                                        }
                                        this.cg++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static native Object gP(char var0);
}
