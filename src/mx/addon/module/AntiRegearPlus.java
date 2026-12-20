/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ai
 * [去混淆] 新类: mx.addon.module.AntiRegearPlus
 * [去混淆] 真实模块名: AntiRegearPlus
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AntiRegearPlus）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiRegearPlus extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting startDelay;

    private final Set KV;

    private AntiRegearPlusStage KP;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AntiRegearPlusMode.ix)).ap((String) "模式");

    private final mx.addon.setting.DoubleSetting safeRadius;

    private final mx.addon.math.CooldownTimer KW;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.StringSetting skipNames;

    public static AntiRegearPlus KD;

    private int KU;

    private final mx.addon.setting.DoubleSetting batchSize;

    private final mx.addon.setting.BooleanSetting dropFullOnly;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.DoubleSetting takeMaxTicks;

    private final mx.addon.setting.DoubleSetting endDelay;

    private int KS;

    private final mx.addon.setting.BooleanSetting ignoreEmptied;

    private int KT;

    private final mx.addon.setting.EnumSetting action = this.bB(new mx.addon.setting.EnumSetting((String) "Action", AntiRegearPlusAction.ep)).ap((String) "动作");

    private final mx.addon.setting.BooleanSetting debug;

    private long KX;

    private final mx.addon.setting.DoubleSetting pauseDuration = this.bz(new mx.addon.setting.DoubleSetting((String) "PauseDuration", 2.0, 0.0, 10.0, 0.1)).X((String) "s").Z((String) "暂停时长");

    private final mx.addon.setting.KeybindSetting pause;

    private BlockPos KQ;

    private final mx.addon.setting.DoubleSetting takeEndDelay;

    private int KR;

    private final mx.addon.setting.DoubleSetting closeDelay;

    public static boolean $skidonion$530879032;

    private native void AJ();

    private native void AI(long ms);

    private native void AM();

    @Override
    public void z() {
        this.aE();
    }

    private native boolean AR();

    public AntiRegearPlus() {
        super((String) "AntiRegearPlus", mx.addon.module.Category.Combat);
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 1.0, 8.0, 0.1)).Z((String) "范围");
        this.safeRadius = this.bz(new mx.addon.setting.DoubleSetting((String) "SafeRadius", 2.0, 0.0, 6.0, 0.1)).Z((String) "安全半径");
        this.batchSize = this.bz(new mx.addon.setting.DoubleSetting((String) "BatchSize", 9.0, 1.0, 27.0, 1.0)).Z((String) "单次组数");
        this.startDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "StartDelay", 50.0, 0.0, 2000.0, 1.0)).X((String) "ms").Z((String) "打开延迟");
        this.endDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EndDelay", 100.0, 0.0, 2000.0, 1.0)).X((String) "ms").Z((String) "结束延迟");
        this.closeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "CloseDelay", 200.0, 0.0, 2000.0, 1.0)).X((String) "ms").Z((String) "循环延迟");
        this.takeMaxTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "TakeMaxTicks", 40.0, 0.0, 200.0, 1.0)).X((String) "t").Z((String) "拿取超时");
        this.takeEndDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "TakeEndDelay", 100.0, 0.0, 2000.0, 1.0)).X((String) "ms").Z((String) "拿取结束延迟");
        this.skipNames = this.bx(new mx.addon.setting.StringSetting((String) "SkipNames", (String) "")).ah((String) "跳过名字");
        this.dropFullOnly = this.bA(new mx.addon.setting.BooleanSetting((String) "DropFullOnly", false)).D((String) "只丢满组");
        this.ignoreEmptied = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreEmptied", true)).D((String) "忽略已空盒");
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true)).D((String) "旋转");
        this.debug = this.bA(new mx.addon.setting.BooleanSetting((String) "Debug", false)).D((String) "调试");
        this.pause = this.bC(new mx.addon.setting.KeybindSetting((String) "Pause", -1)).o((String) "暂停按键");
        this.KP = AntiRegearPlusStage.fk;
        this.KU = 0;
        this.KV = new HashSet();
        this.KW = new mx.addon.math.CooldownTimer();
        this.KX = 0L;
        this.aU((String) "反补给+");
        KD = this;
    }

    private native void AP();

    static {
        NativeLoader.___(317, AntiRegearPlus.class);
        NativeRegistration.___317_70(AntiRegearPlus.class);
    }

    private native void AQ();

    private native boolean AK(BlockPos pos);

    private native void AL();

    private native void AS();

    private native void aE();

    private native boolean AN(AbstractContainerMenu handler);

    @Override
    public void v() {
        this.aE();
        this.KS = 0;
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            if (this.pause.p()) {
                this.AS();
            } else if (this.KS > 0) {
                this.KS--;
            } else if (this.AR()) {
                this.aE();
            } else if (Bh.player.containerMenu == Bh.player.inventoryMenu || Bh.player.containerMenu instanceof ShulkerBoxMenu) {
                if (this.KX <= 0L || this.KW.e(this.KX)) {
                    switch(this.KP) {
                        case fn:
                            this.AJ();
                            break;
                        case fo:
                            this.AL();
                            break;
                        case fk:
                            this.AM();
                            break;
                        case fl:
                            this.AO();
                            break;
                        case fm:
                            this.AP();
                            break;
                        case fp:
                            this.AQ();
                    }
                }
            }
        }
    }

    private native void AO();

    private static native Object AT(char var0);
}
