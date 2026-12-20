/*
 * [去混淆] 原类: a.a.a.b.a.a.i.Q
 * [去混淆] 新类: mx.addon.module.AntiCheat
 * [去混淆] 真实模块名: AntiCheat
 * [去混淆] 角色: Client 分类模块类（真实模块名: AntiCheat）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiCheat extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting cA;

    public final mx.addon.setting.BooleanSetting priorEat;

    public final mx.addon.setting.DoubleSetting hitBoxSize;

    public final mx.addon.setting.BooleanSetting packetPlace;

    public final mx.addon.setting.BooleanSetting step;

    public final mx.addon.setting.BooleanSetting x;

    public final mx.addon.setting.BooleanSetting priorHotbar;

    public final mx.addon.setting.DoubleSetting nG;

    public static AntiCheat Vv;

    public final mx.addon.setting.DoubleSetting simulation;

    public final mx.addon.setting.BooleanSetting fullPackets;

    public final mx.addon.setting.BooleanSetting look;

    public final mx.addon.setting.BooleanSetting grimRotation;

    public final mx.addon.setting.DoubleSetting doubleTimeout;

    public final mx.addon.setting.BooleanSetting random;

    public final mx.addon.setting.BooleanSetting attackRotation;

    public final mx.addon.setting.BooleanSetting resistanceReduction;

    public final mx.addon.setting.DoubleSetting er;

    public final mx.addon.setting.EnumSetting attackSwing;

    public final mx.addon.setting.BooleanSetting inBlockPause;

    public final mx.addon.setting.EnumSetting Pn;

    public final mx.addon.setting.BooleanSetting interactRotation;

    public final mx.addon.setting.EnumSetting placement;

    public final mx.addon.setting.DoubleSetting maxMotionY;

    public final mx.addon.setting.DoubleSetting VC;

    public final mx.addon.setting.BooleanSetting forceSync;

    public final mx.addon.setting.BooleanSetting multiPlace;

    public final mx.addon.setting.BooleanSetting upDirectionLimit;

    public final mx.addon.setting.DoubleSetting minTimeout;

    public final mx.addon.setting.DoubleSetting breakFailed;

    public final mx.addon.setting.BooleanSetting jump;

    public final mx.addon.setting.BooleanSetting pickSwap;

    public final mx.addon.setting.BooleanSetting serverSide;

    public final mx.addon.setting.BooleanSetting doubleStep;

    public final mx.addon.setting.DoubleSetting bJ;

    public final mx.addon.setting.BooleanSetting VE;

    public final mx.addon.setting.BooleanSetting ignoreArmorStand;

    public final mx.addon.setting.BooleanSetting detectDouble;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AntiCheatPage.eW));

    public final mx.addon.setting.EnumSetting motion;

    public final mx.addon.setting.EnumSetting snapBack;

    public final mx.addon.setting.BooleanSetting Vw = this.bA(new mx.addon.setting.BooleanSetting((String) "TrueAttackCD", false, () -> this.ec.aq(AntiCheatPage.eW)));

    public final mx.addon.setting.BooleanSetting alwaysSend;

    public static boolean $skidonion$2092595246;

    @Override
    public boolean bb() {
        return true;
    }

    @Override
    public void bl() {
        this.bu = true;
    }

    public AntiCheat() {
        super((String) "AntiCheat", mx.addon.module.Category.Client);
        this.multiPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "MultiPlace", true, () -> this.ec.aq(AntiCheatPage.eW)));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true, () -> this.ec.aq(AntiCheatPage.eW)));
        this.attackRotation = this.bA(new mx.addon.setting.BooleanSetting((String) "AttackRotation", false, () -> this.ec.aq(AntiCheatPage.eW)));
        this.pickSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "PickSwap", false, () -> this.ec.aq(AntiCheatPage.eW)));
        this.priorHotbar = this.bA(new mx.addon.setting.BooleanSetting((String) "PriorHotbar", false, () -> this.ec.aq(AntiCheatPage.eW)));
        this.priorEat = this.bA(new mx.addon.setting.BooleanSetting((String) "PriorEat", false, () -> this.ec.aq(AntiCheatPage.eW))).D((String) "优先进食");
        this.VC = this.bz(new mx.addon.setting.DoubleSetting((String) "InteractEntityRange", 3.0, 0.0, 8.0, 0.1, () -> this.ec.aq(AntiCheatPage.eW)));
        this.hitBoxSize = this.bz(new mx.addon.setting.DoubleSetting((String) "HitBoxSize", 0.6, 0.0, 1.0, 0.01, () -> this.ec.aq(AntiCheatPage.eW)));
        this.cA = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakDelay", 200.0, 0.0, 2000.0, 1.0, () -> this.ec.aq(AntiCheatPage.eW)).X((String) "ms"));
        this.VE = this.bA(new mx.addon.setting.BooleanSetting((String) "NoBadSlot", false, () -> this.ec.aq(AntiCheatPage.eW)));
        this.placement = this.bB(new mx.addon.setting.EnumSetting((String) "Placement", mx.addon.module.enums.AntiCheatMode.dD, () -> this.ec.aq(AntiCheatPage.eW)));
        this.upDirectionLimit = this.bA(new mx.addon.setting.BooleanSetting((String) "UPDirectionLimit", true, () -> this.ec.aq(AntiCheatPage.eW) && this.placement.aq(mx.addon.module.enums.AntiCheatMode.dE)));
        this.Pn = this.bB(new mx.addon.setting.EnumSetting((String) "InteractSwing", mx.addon.module.enums.EventSide.ax, () -> this.ec.aq(AntiCheatPage.eW)));
        this.attackSwing = this.bB(new mx.addon.setting.EnumSetting((String) "AttackSwing", mx.addon.module.enums.EventSide.ax, () -> this.ec.aq(AntiCheatPage.eW)));
        this.resistanceReduction = this.bA(new mx.addon.setting.BooleanSetting((String) "ResistanceReduction", false, () -> this.ec.aq(AntiCheatPage.eW))).D((String) "抗性减伤");
        this.grimRotation = this.bA(new mx.addon.setting.BooleanSetting((String) "GrimRotation", false, () -> this.ec.aq(AntiCheatPage.eX)));
        this.snapBack = this.bB(new mx.addon.setting.EnumSetting((String) "SnapBack", mx.addon.module.enums.TickMode.ou, () -> this.ec.aq(AntiCheatPage.eX)));
        this.look = this.bA(new mx.addon.setting.BooleanSetting((String) "Look", true, () -> this.ec.aq(AntiCheatPage.eX)));
        this.nG = this.bz(new mx.addon.setting.DoubleSetting((String) "LookTime", 0.5, 0.0, 1.0, 0.01, () -> this.ec.aq(AntiCheatPage.eX)));
        this.random = this.bA(new mx.addon.setting.BooleanSetting((String) "Random", true, () -> this.ec.aq(AntiCheatPage.eX)));
        this.er = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.6, 0.0, 1.0, 0.01, () -> this.ec.aq(AntiCheatPage.eX)));
        this.serverSide = this.bA(new mx.addon.setting.BooleanSetting((String) "ServerSide", false, () -> this.ec.aq(AntiCheatPage.eX)));
        this.fullPackets = this.bA(new mx.addon.setting.BooleanSetting((String) "FullPackets", false, () -> this.ec.aq(AntiCheatPage.eX)).B());
        this.alwaysSend = this.bA(new mx.addon.setting.BooleanSetting((String) "AlwaysSend", false, () -> this.ec.aq(AntiCheatPage.eX) && this.fullPackets.y()));
        this.forceSync = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceSync", true, () -> this.ec.aq(AntiCheatPage.eX)));
        this.interactRotation = this.bA(new mx.addon.setting.BooleanSetting((String) "InteractRotation", false, () -> this.ec.aq(AntiCheatPage.eX)));
        this.detectDouble = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectDouble", true, () -> this.ec.aq(AntiCheatPage.eY)));
        this.doubleTimeout = this.bz(new mx.addon.setting.DoubleSetting((String) "DoubleTimeout", 2.0, 0.0, 3.0, 0.1, () -> this.ec.aq(AntiCheatPage.eY)).X((String) "*"));
        this.minTimeout = this.bz(new mx.addon.setting.DoubleSetting((String) "MinTimeout", 2.0, 0.0, 10.0, 0.1, () -> this.ec.aq(AntiCheatPage.eY)).X((String) "s"));
        this.breakFailed = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakFailed", 1.5, 0.0, 3.0, 0.1, () -> this.ec.aq(AntiCheatPage.eY)).X((String) "*"));
        this.ignoreArmorStand = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreArmorStand", false, () -> this.ec.aq(AntiCheatPage.eY)));
        this.x = this.bA(new mx.addon.setting.BooleanSetting((String) "CloseScreen", false, () -> this.ec.aq(AntiCheatPage.eY)));
        this.motion = this.bB(new mx.addon.setting.EnumSetting((String) "Motion", AntiCheatMotion.di, () -> this.ec.al() == AntiCheatPage.eZ));
        this.bJ = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 4, 0, 10, () -> this.ec.al() == AntiCheatPage.eZ).X((String) "ticks"));
        this.simulation = this.bz(new mx.addon.setting.DoubleSetting((String) "Simulation", 5.0, 0.0, 20.0, 1.0, () -> this.ec.al() == AntiCheatPage.eZ));
        this.maxMotionY = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxMotionY", 0.34, 0.0, 2.0, 0.01, () -> this.ec.al() == AntiCheatPage.eZ));
        this.step = this.bA(new mx.addon.setting.BooleanSetting((String) "Step", false, () -> this.ec.al() == AntiCheatPage.eZ));
        this.doubleStep = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleStep", false, () -> this.ec.al() == AntiCheatPage.eZ));
        this.jump = this.bA(new mx.addon.setting.BooleanSetting((String) "Jump", false, () -> this.ec.al() == AntiCheatPage.eZ));
        this.inBlockPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InBlockPause", true, () -> this.ec.al() == AntiCheatPage.eZ));
        this.aU((String) "反作弊选项");
        Vv = this;
    }

    @Override
    public void bk() {
        this.bu = true;
    }

    public boolean IN() {
        return mx.addon.module.MovementSync.hC.bb();
    }

    static {
        NativeLoader.___(453, AntiCheat.class);
        NativeRegistration.___453_340(AntiCheat.class);
    }

    public static double IO() {
        return Vv != null ? Vv.hitBoxSize.O() / 2.0 : 0.3;
    }

    private static native Object IP(char var0);
}
