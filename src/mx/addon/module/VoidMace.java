/*
 * [去混淆] 原类: a.a.a.b.a.a.a.e
 * [去混淆] 新类: mx.addon.module.VoidMace
 * [去混淆] 真实模块名: VoidMace
 * [去混淆] 角色: Mace 分类模块类（真实模块名: VoidMace）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class VoidMace extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting loopInterval;

    private final mx.addon.setting.BooleanSetting requireAura;

    private final mx.addon.setting.DoubleSetting attackPackets;

    private final mx.addon.setting.DoubleSetting cycleTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "CycleTicks", 10.0, 1.0, 100.0, 1.0).X((String) "t").Z((String) "循环周期"));

    private final mx.addon.math.CooldownTimer ol;

    public static VoidMace nX;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.setting.BooleanSetting requireMace;

    private final mx.addon.setting.BooleanSetting swing;

    private final mx.addon.setting.DoubleSetting loopMultiplier;

    private final mx.addon.setting.DoubleSetting voidY;

    private final mx.addon.math.CooldownTimer oj;

    private int oi;

    private final mx.addon.setting.DoubleSetting attackRange;

    private final mx.addon.math.CooldownTimer ok;

    private VoidMaceState oh;

    public static boolean $skidonion$564263522;

    static {
        NativeLoader.___(122, VoidMace.class);
        NativeRegistration.___122_00(VoidMace.class);
    }

    private native boolean mU(Entity entity);

    public static native boolean mN();

    private native boolean mT();

    private native void mS(double x, double y, double z);

    private native void mO();

    @Override
    public String ak() {
        if (this.oh == VoidMaceState.ox) {
            return this.oi + "/" + (int) (this.cycleTicks.O() * 50.0 / this.loopInterval.O());
        } else {
            return this.oh == VoidMaceState.ow ? null : this.oh.name();
        }
    }

    @Override
    public void v() {
        this.oh = VoidMaceState.ow;
        this.oi = 0;
        this.oj.a();
        this.ok.a();
        this.ol.a();
    }

    private native void mQ();

    private native Vec3 mW(Entity target);

    private native Entity lC();

    private native double mV(Entity target);

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.bb()) {
            if (event.o() instanceof ClientboundPlayerPositionPacket) {
                this.oh = VoidMaceState.ow;
                this.oi = 0;
                this.oj.a();
            }
        }
    }

    @Override
    public void z() {
        this.oh = VoidMaceState.ow;
        this.oi = 0;
    }

    private native void mR();

    @Override
    public void bq() {
        if (!bG() && this.bb()) {
            switch(this.oh) {
                case ox:
                    this.mO();
                    break;
                case ow:
                    this.mP();
                    break;
                case oy:
                    this.mQ();
            }
        }
    }

    private native void mP();

    public VoidMace() {
        super((String) "VoidMace", mx.addon.module.Category.Mace);
        this.loopInterval = this.bz(new mx.addon.setting.DoubleSetting((String) "LoopInterval", 50.0, 1.0, 1000.0, 1.0).X((String) "ms").Z((String) "循环间隔"));
        this.voidY = this.bz(new mx.addon.setting.DoubleSetting((String) "VoidY", -70.0, -128.0, 0.0, 1.0).X((String) "m").Z((String) "虚空高度"));
        this.loopMultiplier = this.bz(new mx.addon.setting.DoubleSetting((String) "LoopMultiplier", 10.0, 0.0, 100.0, 1.0).X((String) "m").Z((String) "循环增量"));
        this.attackPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackPackets", 3.0, 1.0, 10.0, 1.0).Z((String) "攻击包数"));
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 0.0, 0.0, 5000.0, 10.0).X((String) "ms").Z((String) "冷却"));
        this.attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 6.0, 1.0, 10.0, 0.1).X((String) "m").Z((String) "攻击距离"));
        this.requireMace = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireMace", true).D((String) "需要重锤"));
        this.requireAura = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireAura", true).D((String) "需要杀戮"));
        this.swing = this.bA(new mx.addon.setting.BooleanSetting((String) "Swing", true).D((String) "挥动手臂"));
        this.oh = VoidMaceState.ow;
        this.oj = new mx.addon.math.CooldownTimer();
        this.ok = new mx.addon.math.CooldownTimer();
        this.ol = new mx.addon.math.CooldownTimer();
        this.aU((String) "虚空轻锤");
        nX = this;
    }

    private static native Object mX(char var0);
}
