/*
 * [去混淆] 原类: a.a.a.b.a.a.a.s
 * [去混淆] 新类: mx.addon.module.MaceGodLala
 * [去混淆] 真实模块名: MaceGodLala
 * [去混淆] 角色: Mace 分类模块类（真实模块名: MaceGodLala）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MaceGodLala extends mx.addon.module.Module {

    private boolean Lo;

    private final mx.addon.math.CooldownTimer bO;

    public static MaceGodLala Lf;

    private final mx.addon.setting.BooleanSetting switchBypass;

    private final mx.addon.setting.EnumSetting mode;

    private final mx.addon.setting.DoubleSetting minDown;

    private final mx.addon.setting.DoubleSetting perActionDelay;

    private int Ln;

    private final mx.addon.setting.BooleanSetting ghostHand;

    private final mx.addon.math.CooldownTimer CK;

    private final mx.addon.setting.DoubleSetting apt;

    private final mx.addon.setting.DoubleSetting maxDown;

    private Entity Lm;

    private final mx.addon.setting.DoubleSetting height;

    private final mx.addon.setting.BooleanSetting movePause;

    private final mx.addon.setting.BooleanSetting swing;

    private final mx.addon.setting.BooleanSetting eatPause;

    private final mx.addon.setting.BooleanSetting withers;

    private final mx.addon.setting.DoubleSetting attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 6.0, 1.0, 30.0, 0.1)).Z((String) "攻击距离");

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.BooleanSetting bypass;

    public static boolean $skidonion$290133432;

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG() && !event.s()) {
            if (!this.eatPause.u() || !Bh.player.isUsingItem()) {
                if (!this.movePause.u() || !this.V()) {
                    if (this.bO.e(this.perActionDelay.Q())) {
                        Entity var2 = this.qx();
                        if (var2 != null) {
                            this.Lm = var2;
                            boolean var3 = Bh.player.getMainHandItem().getItem() == Items.MACE;
                            boolean var4 = this.ghostHand.u();
                            if (var4) {
                                if (!var3) {
                                    this.Lo = this.Bj();
                                    if (!this.Lo) {
                                        return;
                                    }
                                }
                            } else if (!var3 && !this.Bm()) {
                                return;
                            }
                            try {
                                this.Bl(var2);
                            } finally {
                                if (this.Lo) {
                                    this.Bk();
                                    this.Lo = false;
                                }
                            }
                            this.bO.a();
                        }
                    }
                }
            }
        }
    }

    private native boolean Bm();

    private native boolean Bj();

    private native void Bl(Entity target);

    static {
        NativeLoader.___(322, MaceGodLala.class);
        NativeRegistration.___322_50(MaceGodLala.class);
    }

    private native boolean V();

    private native void Bk();

    private native Entity qx();

    @Override
    public void v() {
        this.Lm = null;
        this.CK.a();
        this.bO.a();
        this.Ln = -1;
        this.Lo = false;
    }

    @Override
    public void z() {
        this.Lm = null;
        if (this.Lo) {
            this.Bk();
            this.Lo = false;
        }
    }

    public MaceGodLala() {
        super((String) "MaceGodLala", (String) "High-frequency packet-based Mace instant smash module with Wither support.", mx.addon.module.Category.Mace);
        this.apt = this.bz(new mx.addon.setting.DoubleSetting((String) "APT", 1.0, 1.0, 20.0, 1.0)).Z((String) "攻击次数");
        this.perActionDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PerActionDelay", 50.0, 0.0, 4000.0, 10.0)).X((String) "ms").Z((String) "每次延迟");
        this.minDown = this.bz(new mx.addon.setting.DoubleSetting((String) "MinDown", 2.0, 0.0, 500.0, 0.1)).Z((String) "最小下落");
        this.maxDown = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxDown", 2.0, 0.0, 500.0, 0.1)).Z((String) "最大下落");
        this.swing = this.bA(new mx.addon.setting.BooleanSetting((String) "Swing", true)).D((String) "挥手");
        this.withers = this.bA(new mx.addon.setting.BooleanSetting((String) "Withers", false)).D((String) "攻击凋零");
        this.eatPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatPause", true)).D((String) "进食暂停");
        this.movePause = this.bA(new mx.addon.setting.BooleanSetting((String) "MovePause", false)).D((String) "移动暂停");
        this.switchBypass = this.bA(new mx.addon.setting.BooleanSetting((String) "SwitchBypass", true)).D((String) "换槽绕过");
        this.ghostHand = this.bA(new mx.addon.setting.BooleanSetting((String) "GhostHand", true)).D((String) "鬼手");
        this.bypass = this.bA(new mx.addon.setting.BooleanSetting((String) "Bypass", true)).D((String) "绕过");
        this.mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", MaceGodLalaMode.gJ, this.bypass::y)).ap((String) "模式");
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 200.0, 0.0, 1000.0, 10.0, this.bypass::y)).Z((String) "搜索范围");
        this.height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 25.0, 0.1, 256.0, 0.5, this.bypass::y)).Z((String) "高度");
        this.CK = new mx.addon.math.CooldownTimer();
        this.bO = new mx.addon.math.CooldownTimer();
        this.Lm = null;
        this.Ln = -1;
        this.Lo = false;
        this.aU((String) "神锤狂暴");
        Lf = this;
    }

    private static native Object Bo(char var0);
}
