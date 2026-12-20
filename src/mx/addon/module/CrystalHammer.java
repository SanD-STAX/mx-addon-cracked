/*
 * [去混淆] 原类: a.a.a.b.a.a.a.i
 * [去混淆] 新类: mx.addon.module.CrystalHammer
 * [去混淆] 真实模块名: CrystalHammer
 * [去混淆] 角色: Mace 分类模块类（真实模块名: CrystalHammer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.EntityVelocityEvent;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CrystalHammer extends mx.addon.module.Module {

    private boolean wa;

    private final AtomicLong vQ;

    private final mx.addon.setting.DoubleSetting returnOffset;

    private final mx.addon.setting.DoubleSetting tpHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "TPHeight", 12.0, 2.0, 60.0, 1.0)).X((String) "m").Z((String) "TP高度");

    private final mx.addon.math.CooldownTimer oj;

    private final mx.addon.setting.BooleanSetting autoMace;

    private volatile int vR;

    private boolean vV;

    private final mx.addon.setting.DoubleSetting attackPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackPackets", 1.0, 1.0, 10.0, 1.0)).Z((String) "攻击次数");

    private final mx.addon.setting.DoubleSetting attackSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackSpeed", 350.0, 50.0, 2000.0, 10.0)).X((String) "ms").Z((String) "攻击间隔");

    private final mx.addon.setting.BooleanSetting mobs;

    private int vY;

    private boolean vZ;

    private final mx.addon.setting.DoubleSetting riseDelay;

    private boolean vU;

    private boolean vX;

    private final mx.addon.math.CooldownTimer cK;

    private final AtomicLong vP;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.setting.BooleanSetting requireMace;

    private final mx.addon.setting.BooleanSetting disableInteract;

    private final mx.addon.setting.DoubleSetting fallStep;

    private final mx.addon.setting.DoubleSetting attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 3.9, 1.0, 4.0, 0.1)).X((String) "m").Z((String) "攻击距离");

    private final mx.addon.setting.DoubleSetting explosionRange = this.bz(new mx.addon.setting.DoubleSetting((String) "ExplosionRange", 3.0, 1.0, 6.0, 0.1)).X((String) "m").Z((String) "爆炸距离");

    private final mx.addon.setting.DoubleSetting jumpBoost;

    private final AtomicReference vO;

    private final mx.addon.setting.DoubleSetting minFall;

    private final mx.addon.setting.BooleanSetting swing;

    public static CrystalHammer vE;

    private int vT;

    private boolean vW;

    private final mx.addon.setting.DoubleSetting hurtWindow = this.bz(new mx.addon.setting.DoubleSetting((String) "HurtWindow", 500.0, 50.0, 1500.0, 10.0)).X((String) "ms").Z((String) "击退窗口");

    private Entity vS;

    public static boolean $skidonion$1179386596;

    private native void qp(Entity target);

    private native void qr();

    private native int nf();

    private native void qu(double x, double y, double z);

    private native void qm();

    @Override
    public void z() {
        if (this.wa && mx.addon.module.InteractTweaks.kn != null && !mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bk();
        }
        this.wa = false;
        this.qt();
        this.qw();
        this.qr();
    }

    @Override
    public String ak() {
        return String.format((String) "%.0f", this.tpHeight.O());
    }

    @EventSubscribe(c = 250)
    public void ql(EntityVelocityEvent event) {
        if (this.bb() && event.R() && event.h() == Bh.player) {
            CrystalHammerPosition var2 = (CrystalHammerPosition) this.vO.get();
            if (var2 != null && !(var2.ak() > this.hurtWindow.O())) {
                double var3 = event.K() * event.K() + event.M() * event.M();
                if (!(var3 < 0.0025) || !(event.L() <= 0.0)) {
                    this.vQ.set(System.currentTimeMillis());
                    event.O(Math.max(event.L(), this.jumpBoost.O()));
                }
            }
        }
    }

    public static native boolean mN();

    private native void qq();

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!event.s() && this.bb() && !bG() && Bh.getConnection() != null) {
            this.vR = Bh.player.getId();
            if (!this.vU) {
                if (this.vS != null) {
                    this.qm();
                } else {
                    CrystalHammerPosition var2 = (CrystalHammerPosition) this.vO.get();
                    if (var2 != null) {
                        long var3 = System.currentTimeMillis();
                        if (var2.ak() > this.hurtWindow.O()) {
                            this.vO.compareAndSet(var2, null);
                            this.vP.set(0L);
                            this.vQ.set(0L);
                        } else if (Bh.player.distanceToSqr(var2.al()) > Math.pow(this.explosionRange.O(), 2.0)) {
                            this.vO.compareAndSet(var2, null);
                        } else {
                            long var5 = this.vP.get();
                            long var7 = this.vQ.get();
                            boolean var9 = var5 > 0L && var3 - var5 <= this.hurtWindow.O();
                            if (var9) {
                                long var10 = Math.max(var2.s(), Math.max(var5, var7));
                                if (!(var3 - var10 < this.riseDelay.O())) {
                                    if (!this.oj.e(this.cooldown.O())) {
                                        this.vO.compareAndSet(var2, null);
                                    } else {
                                        Entity var12 = this.qx();
                                        if (var12 != null) {
                                            if (this.autoMace.u()) {
                                                this.qv();
                                            }
                                            if (this.requireMace.u() && Bh.player.getMainHandItem().getItem() != Items.MACE) {
                                                this.qw();
                                            } else if (this.qy(var12) > this.attackRange.O()) {
                                                this.qw();
                                            } else {
                                                this.vO.compareAndSet(var2, null);
                                                this.vP.set(0L);
                                                this.vQ.set(0L);
                                                this.oj.a();
                                                this.vS = var12;
                                                this.vT = Math.max(1, this.attackPackets.Q());
                                                this.cK.a();
                                                this.qn(var12);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void v() {
        if (!bG()) {
            this.vR = Bh.player.getId();
        }
        this.qr();
        this.vY = -1;
        this.vZ = false;
        this.wa = false;
        this.oj.a();
        this.cK.a();
        if (this.disableInteract.u() && mx.addon.module.InteractTweaks.kn != null && mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bl();
            this.wa = true;
        }
    }

    private native void qs();

    private native void qv();

    private native void qo();

    @EventSubscribe(c = 250)
    public void qk(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundDamageEventPacket var3 && var3.entityId() == this.vR) {
            CrystalHammerPosition var4 = (CrystalHammerPosition) this.vO.get();
            if (var4 != null && !(var4.ak() > this.hurtWindow.O())) {
                this.vP.set(System.currentTimeMillis());
            }
        }
    }

    private native double qy(Entity target);

    static {
        NativeLoader.___(176, CrystalHammer.class);
        NativeRegistration.___176_170(CrystalHammer.class);
    }

    private native void qn(Entity target);

    private native Entity qx();

    private native void qt();

    private native void qw();

    @EventSubscribe(c = 250)
    public void qj(mx.addon.event.PacketReceiveEvent event) {
        if (this.bb() && event.o() instanceof ClientboundExplodePacket var3) {
            if (var3.getExplosionSound() == SoundEvents.GENERIC_EXPLODE) {
                this.vO.set(new CrystalHammerPosition(new Vec3(var3.getX(), var3.getY(), var3.getZ()), System.currentTimeMillis()));
            }
        }
    }

    public CrystalHammer() {
        super((String) "CrystalHammer", (String) "Uses crystal damage knockback to build fall distance before mace attacks.", mx.addon.module.Category.Mace);
        this.riseDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "RiseDelay", 50.0, 0.0, 500.0, 10.0)).X((String) "ms").Z((String) "上升延迟");
        this.jumpBoost = this.bz(new mx.addon.setting.DoubleSetting((String) "JumpBoost", 0.8, 0.0, 2.0, 0.05)).X((String) "m/t").Z((String) "高跳速度");
        this.minFall = this.bz(new mx.addon.setting.DoubleSetting((String) "MinFall", 2.0, 1.6, 30.0, 0.1)).X((String) "m").Z((String) "最小下落");
        this.fallStep = this.bz(new mx.addon.setting.DoubleSetting((String) "FallStep", 2.0, 0.5, 10.0, 0.5)).X((String) "m").Z((String) "下落步长");
        this.returnOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "ReturnOffset", 0.1, 0.0, 0.5, 0.01)).X((String) "m").Z((String) "悬浮偏移");
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 250.0, 0.0, 5000.0, 10.0)).X((String) "ms").Z((String) "冷却");
        this.autoMace = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoMace", true)).D((String) "自动换重锤");
        this.requireMace = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireMace", true)).D((String) "需要重锤");
        this.swing = this.bA(new mx.addon.setting.BooleanSetting((String) "Swing", true)).D((String) "挥动手臂");
        this.mobs = this.bA(new mx.addon.setting.BooleanSetting((String) "Mobs", false)).D((String) "攻击怪物");
        this.disableInteract = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableInteract", true)).D((String) "关闭交互增强");
        this.oj = new mx.addon.math.CooldownTimer();
        this.cK = new mx.addon.math.CooldownTimer();
        this.vO = new AtomicReference();
        this.vP = new AtomicLong();
        this.vQ = new AtomicLong();
        this.vR = -1;
        this.vY = -1;
        this.aU((String) "水晶重锤");
        vE = this;
    }

    private static native Object qz(char var0);
}
