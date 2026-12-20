/*
 * [去混淆] 原类: a.a.a.b.a.a.a.c
 * [去混淆] 新类: mx.addon.module.AutoMace
 * [去混淆] 真实模块名: AutoMace
 * [去混淆] 角色: Mace 分类模块类（真实模块名: AutoMace）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.EntityVelocityEvent;
import mx.addon.event.PlayerMoveEvent;
import mx.addon.event.RotationApplyEvent;
import mx.addon.event.PacketSendPostEvent;
import mx.addon.module.Criticals;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoMace extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting attackDelay;

    private final mx.addon.setting.BooleanSetting doubleAttack;

    private boolean cX;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.DoubleSetting accelPerSec;

    float cQ;

    private ArrayList cS;

    private final mx.addon.setting.DoubleSetting minHeight;

    private final mx.addon.setting.DoubleSetting flySpeed;

    boolean cP;

    private AutoMaceAction cV;

    private final mx.addon.setting.DoubleSetting lagBackRange;

    private final mx.addon.setting.DoubleSetting delay;

    public static AutoMace ch;

    private double dg;

    private Vec3 cO;

    private double di;

    private final mx.addon.setting.DoubleSetting startSpeed;

    private final mx.addon.setting.DoubleSetting targetRange;

    private final mx.addon.setting.DoubleSetting trackHeight;

    private final mx.addon.setting.BooleanSetting cameraLock;

    private final mx.addon.math.CooldownTimer de;

    private Vec3 cY;

    private double cZ;

    private final mx.addon.setting.BooleanSetting progressive;

    private final mx.addon.math.CooldownTimer cK;

    float cR;

    private final mx.addon.math.CooldownTimer cJ;

    private final mx.addon.setting.DoubleSetting lockRange;

    private int cT;

    private boolean db;

    private final mx.addon.setting.DoubleSetting lockSpeed;

    private final mx.addon.setting.DoubleSetting resetDistance;

    private boolean cU;

    private final mx.addon.setting.DoubleSetting trackRange;

    private Player da;

    private BlockPos cM;

    private double dd;

    private final mx.addon.setting.DoubleSetting attackRange;

    private double dh;

    private final mx.addon.setting.DoubleSetting elytraSpeed;

    private final mx.addon.math.CooldownTimer cW;

    private final mx.addon.setting.BooleanSetting requireMace;

    private AutoMaceTargetMode df;

    private final mx.addon.setting.DoubleSetting predictTicks;

    private final mx.addon.setting.DoubleSetting segments;

    private final mx.addon.setting.DoubleSetting timerDelay;

    private final mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting targetSpeed;

    private AutoMaceState cI;

    private final mx.addon.setting.DoubleSetting doubleTime;

    private final mx.addon.setting.DoubleSetting fireworkDelay;

    private LivingEntity cN;

    private double dj;

    private final mx.addon.math.CooldownTimer cL;

    private boolean dc;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AutoMaceMode.pa)).ap((String) "模式");

    private final mx.addon.setting.DoubleSetting takeOffDelay;

    private final mx.addon.setting.DoubleSetting fallHeight;

    public static boolean $skidonion$319880963;

    private native void cB();

    @EventSubscribe
    private void cp(mx.addon.event.MinecraftTickEvent event) {
        if (this.mode.aq(AutoMaceMode.ph) && !bG() && event.t()) {
            if (!this.requireMace.u() || Bh.player.getMainHandItem().getItem() == Items.MACE) {
                if (Bh.player.getY() <= this.dg + this.resetDistance.O()) {
                    this.ct();
                    Bh.player.setDeltaMovement(Bh.player.getDeltaMovement().x, 0.0, Bh.player.getDeltaMovement().z);
                }
            }
        }
    }

    private native double cu();

    private native void cS();

    private native double cE();

    @Override
    public void z() {
        this.cI();
        this.db = false;
    }

    private native void cD();

    public native double cw();

    @EventSubscribe
    private void L(RotationApplyEvent event) {
        if (this.cO != null) {
            float[] var2 = mx.addon.manager.RotationMathManager.CF(this.cO);
            event.c(var2[0]);
            event.e(var2[1]);
        }
    }

    private native ArrayList cW();

    @Override
    public void M(PoseStack matrixStack) {
        if (this.cS != null && !this.cS.isEmpty()) {
            Iterator var2 = this.cS.iterator();
            mx.addon.compat.PathVec3 var3 = (mx.addon.compat.PathVec3) var2.next();
            while (var2.hasNext()) {
                mx.addon.compat.PathVec3 var4 = (mx.addon.compat.PathVec3) var2.next();
                mx.addon.render.WorldRenderHelper.Du(var3.y(), var4.y(), Color.RED);
                var3 = var4;
            }
        }
    }

    public native boolean cT();

    private native void cQ();

    public native boolean cz(Entity target);

    private native void cO();

    private native void cI();

    public native void cL(Direction direction);

    private native void cV();

    private native void cJ();

    private native void cs();

    @Override
    public void v() {
        if (!bG()) {
            this.cV = AutoMaceAction.hE;
            this.cI = AutoMaceState.jP;
            this.df = AutoMaceTargetMode.mT;
            this.dg = this.cu();
            this.dh = Bh.player.getX();
            this.di = Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose());
            this.dj = Bh.player.getZ();
            this.cZ = 0.0;
            this.cX = false;
            this.cY = Bh.player.position();
            this.cO = null;
            this.cN = null;
            this.cS.clear();
            this.cT = 0;
            this.cU = false;
            this.db = false;
            this.dc = false;
            this.dd = 1.0;
            if (this.mode.aq(AutoMaceMode.pc)) {
                this.cG();
            }
        }
    }

    @EventSubscribe
    private void cq(PacketSendPostEvent event) {
        if (!bG() && event.o() instanceof ServerboundInteractPacket var3 && var3.action == ServerboundInteractPacket.ATTACK_ACTION && Criticals.ox(var3) instanceof Player var4) {
            this.da = var4;
        }
    }

    private native void cM();

    @Override
    public String ak() {
        return switch((AutoMaceMode) this.mode.al()) {
            case pd ->
                this.cV.name();
            case pc ->
                this.cI.name();
            case pg ->
                String.valueOf((int) this.cZ);
            case pf ->
                this.cN != null ? this.cN.getName().getString() : String.valueOf((int) this.cZ);
            default ->
                null;
            case pb ->
                this.df.name();
            case pa ->
                this.fallHeight.Q() + "x" + this.segments.Q();
        };
    }

    @EventSubscribe
    private void cn(PlayerMoveEvent event) {
        if (this.mode.aq(AutoMaceMode.pg)) {
            this.cN = mx.addon.support.CombatTargetUtils.Ec(128.0);
            if (this.cN == null) {
                this.df = AutoMaceTargetMode.mT;
            } else {
                Vec3 var2 = mx.addon.math.MovementPredictor.lm((Player) this.cN, this.predictTicks.Q());
                double var3 = Math.abs(this.cN.getX() - Bh.player.getX());
                double var5 = Math.abs(this.cN.getZ() - Bh.player.getZ());
                Vec3 var7 = null;
                switch(this.df) {
                    case mS:
                        var7 = var2.add(0.0, this.trackHeight.O(), 0.0);
                        if (var3 < this.trackRange.O() && var5 < this.trackRange.O() && Bh.player.getY() - this.cN.getY() >= this.trackHeight.O()) {
                            this.df = AutoMaceTargetMode.mS;
                        }
                        break;
                    case mR:
                        var7 = var2.add(0.0, -3.0, 0.0);
                        if (var3 > this.trackRange.O() || var5 > this.trackRange.O()) {
                            this.df = AutoMaceTargetMode.mT;
                        }
                        if (Bh.player.getY() - var2.y() < 1.5) {
                            this.df = AutoMaceTargetMode.mT;
                        }
                        break;
                    case mT:
                        if (MxAddon.g.hy || mx.addon.module.WindChargeSelf.Gk.bc()) {
                            this.df = AutoMaceTargetMode.mR;
                            return;
                        }
                        BlockPos var8 = Bh.player.blockPosition();
                        while (mx.addon.world.WorldUtils06.py(var8) != Blocks.AIR && var8.getY() > -64) {
                            var8 = var8.below();
                        }
                        var7 = new Vec3(Bh.player.getX(), var8.getY() + 0.5, Bh.player.getZ());
                }
                Vec3 var9 = var7.subtract(Bh.player.position()).normalize().scale(this.flySpeed.O());
                event.N(var9.x());
                event.O(var9.y());
                event.P(var9.z());
            }
        }
    }

    private native void cH();

    public native void cK();

    private native void cU();

    public AutoMace() {
        super((String) "AutoMace", mx.addon.module.Category.Mace);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 1000, 0, 10000)).Z((String) "延迟");
        this.fallHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "FallHeight", 4.0, 0.5, 5.0, 0.1, () -> this.mode.aq(AutoMaceMode.ph))).Z((String) "下落高度");
        this.segments = this.bz(new mx.addon.setting.DoubleSetting((String) "Segments", 3, 2, 10, () -> this.mode.aq(AutoMaceMode.ph))).Z((String) "分段数");
        this.resetDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "ResetDistance", 0.1, 0.05, 0.5, 0.05, () -> this.mode.aq(AutoMaceMode.ph))).Z((String) "重置距离");
        this.requireMace = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireMace", false, () -> this.mode.aq(AutoMaceMode.ph))).D((String) "需要手持重锤");
        this.cameraLock = this.bA(new mx.addon.setting.BooleanSetting((String) "CameraLock", true, () -> this.mode.aq(AutoMaceMode.ph))).D((String) "锁定视角");
        this.lagBackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "LagBackRange", 5.0, 0.0, 10.0, 0.1, () -> this.mode.aq(AutoMaceMode.pc) || this.mode.aq(AutoMaceMode.pd))).Z((String) "回弹距离");
        this.doubleAttack = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleAttack", false, () -> this.mode.aq(AutoMaceMode.pc))).D((String) "双重打击");
        this.doubleTime = this.bz(new mx.addon.setting.DoubleSetting((String) "DoubleTime", 500, 0, 1000, () -> this.mode.aq(AutoMaceMode.pc))).Z((String) "双击时间");
        this.lockSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "LockSpeed", 10.0, 0.0, 20.0, 0.1, () -> this.mode.aq(AutoMaceMode.pd))).Z((String) "锁定速度");
        this.lockRange = this.bz(new mx.addon.setting.DoubleSetting((String) "LockRange", 100, 1, 200, () -> this.mode.aq(AutoMaceMode.pd))).Z((String) "锁定范围");
        this.timerDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "TimerDelay", 600.0, 0.0, 3000.0, 10.0, () -> this.mode.aq(AutoMaceMode.pd))).X((String) "ms").Z((String) "加速延迟");
        this.progressive = this.bA(new mx.addon.setting.BooleanSetting((String) "Progressive", true, () -> this.mode.aq(AutoMaceMode.pd))).D((String) "渐进加速");
        this.startSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "StartSpeed", 1.0, 0.1, 10.0, 0.1, () -> this.mode.aq(AutoMaceMode.pd) && this.progressive.y())).Z((String) "起始速度");
        this.accelPerSec = this.bz(new mx.addon.setting.DoubleSetting((String) "AccelPerSec", 1.0, 0.1, 5.0, 0.1, () -> this.mode.aq(AutoMaceMode.pd) && this.progressive.y())).Z((String) "每秒加速");
        this.targetSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetSpeed", 7.0, 1.0, 20.0, 0.1, () -> this.mode.aq(AutoMaceMode.pd))).Z((String) "目标速度");
        this.minHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "MinHeight", 50, 10, 200, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "最低高度");
        this.attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 3, 1, 6, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "攻击范围");
        this.fireworkDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "FireworkDelay", 20, 5, 100, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "烟花间隔");
        this.attackDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackDelay", 200, 0, 1000, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "攻击延迟");
        this.takeOffDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "TakeOffDelay", 200, 0, 1000, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "起飞延迟");
        this.elytraSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "ElytraSpeed", 0.1, 0.01, 10.0, -1.0, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "鞘翅速度");
        this.targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 100, 10, 200, () -> this.mode.aq(AutoMaceMode.pb))).Z((String) "目标范围");
        this.flySpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FlySpeed", 10.0, 0.0, 10.0, 0.1, () -> this.mode.aq(AutoMaceMode.pg))).Z((String) "飞行速度");
        this.trackHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "TrackHeight", 20, 0, 100, () -> this.mode.aq(AutoMaceMode.pg) || this.mode.aq(AutoMaceMode.pe))).Z((String) "追踪高度");
        this.trackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TrackRange", 5, 0, 10, () -> this.mode.aq(AutoMaceMode.pg) || this.mode.aq(AutoMaceMode.pe))).Z((String) "追踪距离");
        this.predictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 0, 0, 10, () -> this.mode.aq(AutoMaceMode.pg))).Z((String) "预测时间");
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", false)).D((String) "背包交换");
        this.bO = new mx.addon.math.CooldownTimer();
        this.cI = AutoMaceState.jP;
        this.cJ = new mx.addon.math.CooldownTimer();
        this.cK = new mx.addon.math.CooldownTimer();
        this.cL = new mx.addon.math.CooldownTimer();
        this.cM = null;
        this.cN = null;
        this.cO = null;
        this.cS = new ArrayList();
        this.cT = 0;
        this.cU = false;
        this.cV = AutoMaceAction.hE;
        this.cW = new mx.addon.math.CooldownTimer();
        this.de = new mx.addon.math.CooldownTimer();
        this.df = AutoMaceTargetMode.mR;
        this.aU((String) "自动重锤");
        ch = this;
    }

    public native void cA();

    private native void ct();

    private native void cN();

    private native void cR();

    @EventSubscribe
    private void cF(EntityVelocityEvent event) {
        if (this.mode.aq(AutoMaceMode.pc) && event.h() == Bh.player && event.L() > 0.0) {
            this.cG();
        }
    }

    @EventSubscribe
    private void cr(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.da != null && event.o() instanceof ClientboundEntityEventPacket var3 && var3.getEventId() == 4 && var3.getEntity(Bh.level) == this.da) {
            this.da = null;
            if (this.mode.aq(AutoMaceMode.pc)) {
                this.cG();
            }
        }
    }

    public native double cy();

    private native void cC();

    public native boolean cv();

    static {
        NativeLoader.___(42, AutoMace.class);
        NativeRegistration.___42_590(AutoMace.class);
    }

    private native void cG();

    @EventSubscribe
    private void bX(PlayerMoveEvent event) {
        if (this.cX) {
            event.O(0.0);
        }
        if (this.mode.aq(AutoMaceMode.pd) && this.cN != null && this.cN.isAlive()) {
            Vec3 var2 = this.cN.position().subtract(Bh.player.position());
            double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
            if (var3 > 0.5) {
                double var5 = this.lockSpeed.O() * 0.05;
                event.N(var2.x / var3 * var5);
                event.P(var2.z / var3 * var5);
            }
        }
    }

    @Override
    public void am() {
        if (!this.mode.aq(AutoMaceMode.pd)) {
            this.cI();
        }
        switch((AutoMaceMode) this.mode.al()) {
            case pd:
                this.cJ();
                break;
            case pc:
                this.cM();
                break;
            case pg:
                this.cC();
                break;
            case pf:
                this.cD();
                break;
            case pe:
                this.cB();
                break;
            case ph:
                this.cs();
        }
    }

    public native double cx();

    @EventSubscribe
    private void co(PacketSendPostEvent event) {
        if (this.cN != null && event.o() instanceof ServerboundInteractPacket var3 && var3.action == ServerboundInteractPacket.ATTACK_ACTION && var3.entityId == this.cN.getId()) {
        }
    }

    @EventSubscribe
    private void cm(mx.addon.event.PlayerTravelEvent event) {
        if (this.cO != null) {
            float[] var2 = mx.addon.manager.RotationMathManager.CF(this.cO);
            if (event.t()) {
                this.cP = true;
                this.cQ = Bh.player.getXRot();
                this.cR = Bh.player.getYRot();
                Bh.player.setYRot(var2[0]);
                Bh.player.setXRot(-var2[1]);
            } else if (this.cP) {
                this.cP = false;
                Bh.player.setYRot(this.cR);
                Bh.player.setXRot(this.cQ);
            }
        }
    }

    private native void cP();

    private static native Object dy(char var0);
}
