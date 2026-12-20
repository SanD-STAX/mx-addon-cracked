/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aQ
 * [去混淆] 新类: mx.addon.module.AutoTrap
 * [去混淆] 真实模块名: AutoTrap
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoTrap）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.ArrayList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoTrap extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting legAnchor;

    private final mx.addon.setting.DoubleSetting blocksPer;

    public final mx.addon.setting.DoubleSetting bJ;

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.BooleanSetting onlyBreak;

    private final mx.addon.setting.BooleanSetting extend;

    private final mx.addon.setting.DoubleSetting placeRange;

    private final mx.addon.setting.BooleanSetting head;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting breakSetting;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.EnumSetting targetMode;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting helper;

    private final mx.addon.setting.BooleanSetting detectMining;

    public static AutoTrap WE;

    final ArrayList WI;

    public Player jc;

    private final mx.addon.setting.BooleanSetting onlyGround;

    private final mx.addon.setting.BooleanSetting antiStep;

    private final mx.addon.setting.BooleanSetting ignoreCrawling;

    private final mx.addon.setting.BooleanSetting checkElytra;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.BooleanSetting selfGround;

    private final mx.addon.setting.BooleanSetting onlyHole;

    int cg;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting onlyBreaking;

    private final mx.addon.setting.HoldKeybindSetting holdOff;

    private final mx.addon.setting.BooleanSetting legs;

    private final mx.addon.setting.BooleanSetting onlyCrawling;

    final ArrayList WH;

    private final mx.addon.setting.EnumSetting blockForHead;

    private final mx.addon.setting.BooleanSetting chest;

    private final mx.addon.setting.BooleanSetting down;

    public final mx.addon.setting.DoubleSetting bA = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100, 0, 500).X((String) "ms"));

    private final mx.addon.setting.BooleanSetting chestUp;

    private final mx.addon.setting.BooleanSetting headExtend;

    public static boolean $skidonion$2110380234;

    private native void Ka(Player target);

    private native void rN(BlockPos pos);

    public native BlockPos rL(BlockPos pos);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.WH.clear();
        this.WI.clear();
        this.cg = 0;
        this.jc = null;
        if (!this.selfGround.u() || Bh.player.onGround()) {
            if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                        if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                            if (this.O.h((long) this.bA.O())) {
                                if (this.targetMode.al() == TargetMode.pj) {
                                    this.jc = mx.addon.support.CombatTargetUtils.Ec(this.range.O());
                                    if (this.jc == null) {
                                        if (this.autoDisable.u()) {
                                            this.bl();
                                        }
                                        return;
                                    }
                                    this.Ka(this.jc);
                                } else if (this.targetMode.al() == TargetMode.pk) {
                                    boolean var2 = false;
                                    for (Player var4 : (java.lang.Iterable<Player>) (mx.addon.support.CombatTargetUtils.DT(this.range.O()))) {
                                        var2 = true;
                                        this.jc = var4;
                                        this.Ka(this.jc);
                                    }
                                    if (!var2) {
                                        if (this.autoDisable.u()) {
                                            this.bl();
                                        }
                                        this.jc = null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(465, AutoTrap.class);
        NativeRegistration.___465_40(AutoTrap.class);
    }

    public AutoTrap() {
        super((String) "AutoTrap", mx.addon.module.Category.Combat);
        this.targetMode = this.bB(new mx.addon.setting.EnumSetting((String) "TargetMode", TargetMode.pj));
        this.blockForHead = this.bB(new mx.addon.setting.EnumSetting((String) "BlockForHead", BlockForHead.Z));
        this.WH = new ArrayList();
        this.WI = new ArrayList();
        this.O = new mx.addon.math.CooldownTimer();
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 4.0, 1.0, 6.0).X((String) "m"));
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8));
        this.bJ = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 2.0, 0.0, 50.0, 1.0));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true));
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 1.0, 8.0).X((String) "m"));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false));
        this.helper = this.bA(new mx.addon.setting.BooleanSetting((String) "Helper", true));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.onlyCrawling = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyCrawling", false));
        this.checkElytra = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckElytra", false));
        this.extend = this.bA(new mx.addon.setting.BooleanSetting((String) "Extend", true));
        this.antiStep = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiStep", false));
        this.onlyBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBreak", false, this.antiStep::u));
        this.head = this.bA(new mx.addon.setting.BooleanSetting((String) "Head", true));
        this.headExtend = this.bA(new mx.addon.setting.BooleanSetting((String) "HeadExtend", true));
        this.chestUp = this.bA(new mx.addon.setting.BooleanSetting((String) "ChestUp", true));
        this.onlyBreaking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBreaking", false, this.chestUp::u));
        this.chest = this.bA(new mx.addon.setting.BooleanSetting((String) "Chest", true));
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", false, this.chest::u));
        this.ignoreCrawling = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreCrawling", false, this.chest::u));
        this.legs = this.bA(new mx.addon.setting.BooleanSetting((String) "Legs", false));
        this.legAnchor = this.bA(new mx.addon.setting.BooleanSetting((String) "LegAnchor", true));
        this.down = this.bA(new mx.addon.setting.BooleanSetting((String) "Down", false));
        this.onlyHole = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyHole", false));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));
        this.selfGround = this.bA(new mx.addon.setting.BooleanSetting((String) "SelfGround", true));
        this.holdOff = this.bD(new mx.addon.setting.HoldKeybindSetting((String) "HoldOff", -1).K((String) "长按关闭"));
        this.cg = 0;
        this.aU((String) "自动困住");
        WE = this;
    }

    public native BlockPos Kc(BlockPos pos, Direction ignore);

    private native void Ke(BlockPos pos, boolean anchor, boolean sand, boolean web);

    private native void ci(int slot);

    @Override
    public String ak() {
        return this.jc != null ? this.jc.getName().getString() : null;
    }

    private native void Kb(Player player, BlockPos pos);

    private native int Kg();

    private native int Kf();

    private native boolean Kd(BlockPos pos);

    private native int Kh();

    private native int cl();

    private static native Object Ki(char var0);
}
