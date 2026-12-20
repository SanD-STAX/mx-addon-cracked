/*
 * [去混淆] 原类: a.a.a.b.a.a.a.p
 * [去混淆] 新类: mx.addon.module.MaceGodPlus
 * [去混淆] 真实模块名: MaceGodPlus
 * [去混淆] 角色: Mace 分类模块类（真实模块名: MaceGodPlus）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.module.AutoCrystal;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MaceGodPlus extends mx.addon.module.Module {

    private boolean Jm;

    private boolean Jl;

    private long Jn;

    private final mx.addon.setting.BooleanSetting twoStageDrop;

    private final mx.addon.setting.BooleanSetting mobs;

    private int Jj;

    private final mx.addon.setting.DoubleSetting cooldown;

    private boolean vZ;

    private final mx.addon.math.CooldownTimer cK;

    private final mx.addon.setting.BooleanSetting disableWeb;

    private boolean Jk;

    private volatile MaceSequenceTracker Jp;

    private final mx.addon.setting.DoubleSetting apt;

    public static MaceGodPlus Jb;

    private final mx.addon.setting.BooleanSetting debug;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting disableInteract;

    private final mx.addon.setting.DoubleSetting firstDrop;

    private UUID Jq;

    private boolean Jr;

    private boolean wa;

    private final mx.addon.setting.BooleanSetting disableCrystal;

    private final mx.addon.setting.DoubleSetting nextDrop;

    private final mx.addon.setting.DoubleSetting voidY;

    private final mx.addon.setting.DoubleSetting distance;

    private int Jo;

    private final mx.addon.setting.BooleanSetting autoMace;

    private final mx.addon.setting.EnumSetting mode;

    private final mx.addon.setting.DoubleSetting attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 6.0, 1.0, 20.0, 0.1)).Z((String) "攻击距离");

    public static boolean $skidonion$290263464;

    private native void yZ();

    private native void qv();

    public static native boolean mN();

    @EventSubscribe
    public void yY(mx.addon.event.PacketReceiveEvent event) {
        MaceSequenceTracker var2 = this.Jp;
        if (this.debug.u() && var2 != null && System.currentTimeMillis() - var2.d <= 1200L) {
            if (event.o() instanceof ClientboundDamageEventPacket var4) {
                if (var4.entityId() == var2.b && (var4.sourceCauseId() == var2.c || var4.sourceDirectId() == var2.c)) {
                    var2.f.incrementAndGet();
                    var2.h.compareAndSet(-1L, System.currentTimeMillis() - var2.d);
                }
            } else if (event.o() instanceof ClientboundPlayerPositionPacket) {
                var2.g.incrementAndGet();
                var2.i.compareAndSet(-1L, System.currentTimeMillis() - var2.d);
            }
        }
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (event.s()) {
            if (!this.debug.u()) {
                this.Jp = null;
            } else if (this.Jp != null && System.currentTimeMillis() - this.Jp.d >= 1000L) {
                this.zg();
            }
        } else {
            this.mZ();
        }
    }

    private native void ze(Entity target, double destinationY);

    public MaceGodPlus() {
        super((String) "MaceGodPlus", (String) "1-tick void teleport, attack, restore for massive Mace fall damage.", mx.addon.module.Category.Mace);
        this.mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", MaceGodPlusMode.mr)).ap((String) "下落模式");
        this.voidY = this.bz(new mx.addon.setting.DoubleSetting((String) "VoidY", -70.0, -500.0, 320.0, 1.0, () -> this.mode.aq(MaceGodPlusMode.mr))).Z((String) "虚空深度");
        this.distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 60.0, 1.0, 500.0, 1.0, () -> this.mode.aq(MaceGodPlusMode.ms)).X((String) "m")).Z((String) "相对落差");
        this.twoStageDrop = this.bA(new mx.addon.setting.BooleanSetting((String) "TwoStageDrop", true)).D((String) "两段下坠");
        this.firstDrop = this.bz(new mx.addon.setting.DoubleSetting((String) "FirstDrop", 13.0, 1.0, 500.0, 1.0, () -> this.twoStageDrop.u()).X((String) "m")).Z((String) "首次下坠");
        this.nextDrop = this.bz(new mx.addon.setting.DoubleSetting((String) "NextDrop", 95.0, 1.0, 500.0, 1.0, () -> this.twoStageDrop.u()).X((String) "m")).Z((String) "后续下坠");
        this.apt = this.bz(new mx.addon.setting.DoubleSetting((String) "APT", 1.0, 1.0, 20.0, 1.0)).Z((String) "攻击次数");
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 1.0, 0.1, 30.0, 0.1).X((String) "s")).Z((String) "攻击冷却");
        this.autoMace = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoMace", true)).D((String) "自动换重锤");
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", false)).D((String) "背包交换");
        this.mobs = this.bA(new mx.addon.setting.BooleanSetting((String) "Mobs", false)).D((String) "攻击怪物");
        this.disableInteract = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableInteract", true)).D((String) "关闭交互增强");
        this.disableCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableCrystal", false)).D((String) "关闭水晶光环");
        this.disableWeb = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableWeb", false)).D((String) "关闭自动蜘蛛网");
        this.debug = this.bA(new mx.addon.setting.BooleanSetting((String) "Debug", false)).D((String) "调试");
        this.Jj = -1;
        this.vZ = false;
        this.wa = false;
        this.Jk = false;
        this.Jl = false;
        this.cK = new mx.addon.math.CooldownTimer();
        this.Jm = false;
        this.aU((String) "虚空锤plus");
        Jb = this;
    }

    private native void mZ();

    private native void qp(Entity target);

    private native void zg();

    private native double zc();

    private native void za();

    private native Entity qx();

    private native void zf(Entity target, int maceSlot, String swapPath, double destinationY);

    @Override
    public void v() {
        this.vZ = false;
        this.Jj = -1;
        this.Jm = false;
        this.Jn = 0L;
        this.Jp = null;
        this.za();
        this.Jk = false;
        this.Jl = false;
        this.yZ();
        if (this.disableInteract.u() && mx.addon.module.InteractTweaks.kn != null && mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bl();
            this.wa = true;
        }
        if (this.inventorySwap.u()) {
            this.mZ();
        }
    }

    private static native String zh(long millis);

    static {
        NativeLoader.___(294, MaceGodPlus.class);
        NativeRegistration.___294_200(MaceGodPlus.class);
    }

    @Override
    public void z() {
        this.zg();
        this.za();
        if (this.wa && mx.addon.module.InteractTweaks.kn != null && !mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bk();
        }
        this.wa = false;
        boolean var1 = this.Jk;
        boolean var2 = this.Jl;
        this.Jk = false;
        this.Jl = false;
        this.qw();
        if (var1 && AutoCrystal.wb != null && !AutoCrystal.wb.bb()) {
            AutoCrystal.wb.bk();
        }
        if (var2 && mx.addon.module.AutoWeb.dZ != null && !mx.addon.module.AutoWeb.dZ.bb()) {
            mx.addon.module.AutoWeb.dZ.bk();
        }
    }

    private native void qu(double x, double y, double z);

    private native void qw();

    private native boolean zd(Entity target, double destinationY);

    private native int nf();

    private native void zb(Entity target);

    private static native Object zi(char var0);
}
