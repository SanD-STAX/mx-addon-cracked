/*
 * [去混淆] 原类: a.a.a.b.a.a.a.t
 * [去混淆] 新类: mx.addon.module.VoidHammer
 * [去混淆] 真实模块名: VoidHammer
 * [去混淆] 角色: Mace 分类模块类（真实模块名: VoidHammer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.Entity;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class VoidHammer extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer oj;

    private boolean wa;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", VoidHammerMode.a)).ap((String) "模式");

    private int Jj;

    private final mx.addon.setting.BooleanSetting disableInteract;

    private final mx.addon.setting.DoubleSetting windDelay;

    private final mx.addon.setting.DoubleSetting apt;

    private final mx.addon.setting.DoubleSetting attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 6.0, 1.0, 20.0, 0.1));

    private final mx.addon.setting.BooleanSetting autoMace;

    private double Oz;

    private boolean vZ;

    private VoidHammerPhase Oy;

    private final mx.addon.setting.DoubleSetting riseHeight;

    private final mx.addon.setting.DoubleSetting voidY = this.bz(new mx.addon.setting.DoubleSetting((String) "VoidY", -70.0, -500.0, 320.0, 1.0)).Z((String) "虚空深度");

    private final mx.addon.setting.BooleanSetting mobs;

    private final mx.addon.setting.DoubleSetting minFallDistance;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    public static VoidHammer Ou;

    public static boolean $skidonion$948528434;

    private native void qu(double x, double y, double z);

    private native void qw();

    private native void Ej(double x, double targetY, double z);

    @Override
    public void z() {
        if (this.wa && mx.addon.module.InteractTweaks.kn != null && !mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bk();
        }
        this.wa = false;
        this.qw();
        this.Oy = VoidHammerPhase.jm;
    }

    @Override
    public String ak() {
        return this.mode.aq(VoidHammerMode.b) ? this.Oy.name() : null;
    }

    private native void Eh(Entity target);

    public static native boolean mN();

    private native void qv();

    private native void Ei(Entity target);

    @Override
    public void v() {
        this.vZ = false;
        this.Jj = -1;
        this.Oy = VoidHammerPhase.jm;
        if (this.disableInteract.u() && mx.addon.module.InteractTweaks.kn != null && mx.addon.module.InteractTweaks.kn.bb()) {
            mx.addon.module.InteractTweaks.kn.bl();
            this.wa = true;
        }
    }

    private native int nf();

    private native void qp(Entity target);

    private native void Eg(Entity target);

    static {
        NativeLoader.___(356, VoidHammer.class);
        NativeRegistration.___356_170(VoidHammer.class);
    }

    private native boolean Ek();

    private native Entity qx();

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!event.s()) {
            if (!bG() && Bh.getConnection() != null) {
                Entity var2 = this.qx();
                if (var2 == null) {
                    this.qw();
                } else {
                    if (this.autoMace.u()) {
                        this.qv();
                    }
                    if (this.mode.aq(VoidHammerMode.b)) {
                        this.Eh(var2);
                    } else {
                        this.Eg(var2);
                    }
                }
            }
        }
    }

    public VoidHammer() {
        super((String) "VoidHammer", (String) "1-tick void teleport / wind charge high-jump mace attack.", mx.addon.module.Category.Mace);
        this.apt = this.bz(new mx.addon.setting.DoubleSetting((String) "APT", 1.0, 1.0, 20.0, 1.0)).Z((String) "攻击包数");
        this.riseHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "RiseHeight", 10, 1, 100, () -> this.mode.aq(VoidHammerMode.b))).Z((String) "上升高度");
        this.minFallDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "MinFallDistance", 3.0, 1.0, 50.0, 0.1, () -> this.mode.aq(VoidHammerMode.b))).Z((String) "最小坠落距离");
        this.windDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "WindDelay", 300.0, 0.0, 2000.0, 10.0, () -> this.mode.aq(VoidHammerMode.b))).X((String) "ms").Z((String) "打击间隔");
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", false, () -> this.mode.aq(VoidHammerMode.b))).D((String) "背包交换");
        this.autoMace = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoMace", true));
        this.mobs = this.bA(new mx.addon.setting.BooleanSetting((String) "Mobs", false));
        this.disableInteract = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableInteract", true));
        this.Jj = -1;
        this.vZ = false;
        this.wa = false;
        this.Oy = VoidHammerPhase.jm;
        this.oj = new mx.addon.math.CooldownTimer();
        this.aU((String) "虚空重锤");
        Ou = this;
    }

    private static native Object En(char var0);
}
