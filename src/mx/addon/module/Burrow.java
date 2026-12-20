/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aB
 * [去混淆] 新类: mx.addon.module.Burrow
 * [去混淆] 真实模块名: Burrow
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Burrow）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Burrow extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting moveLagMode;

    private int Ro;

    private final mx.addon.setting.BooleanSetting headFill;

    private final mx.addon.setting.BooleanSetting sound;

    private final mx.addon.setting.EnumSetting lagMode;

    private final List xQ;

    private final mx.addon.setting.BooleanSetting antiLag;

    private final mx.addon.setting.EnumSetting rotateMode = this.bB(new mx.addon.setting.EnumSetting((String) "RotateMode", RotateMode.ip));

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting correct;

    private final mx.addon.setting.DoubleSetting preCorrect;

    private final mx.addon.setting.DoubleSetting tryDelay;

    public static Burrow QR;

    private final mx.addon.setting.DoubleSetting moveDis2;

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.BooleanSetting singleBlock;

    private final mx.addon.setting.DoubleSetting smartUp;

    private final mx.addon.setting.DoubleSetting smartDistance;

    private final mx.addon.setting.BooleanSetting jumpDisable;

    private final mx.addon.setting.BooleanSetting tryCount;

    private final mx.addon.setting.DoubleSetting moveDis;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.BooleanSetting fakeMove;

    private final mx.addon.setting.BooleanSetting wait;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting enderChest;

    private final mx.addon.setting.BooleanSetting breakSetting;

    private int Rn;

    private final mx.addon.setting.BooleanSetting packetPlace;

    private final mx.addon.setting.BooleanSetting allowCenter;

    private final mx.addon.setting.DoubleSetting smartXz;

    private final mx.addon.setting.DoubleSetting yOffset;

    private final mx.addon.setting.DoubleSetting blocksPer;

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.math.CooldownTimer QN;

    private Vec3 Rm;

    private final mx.addon.setting.DoubleSetting smartDown;

    private BlockPos Rp;

    private final mx.addon.setting.BooleanSetting noSelfPos;

    private int cg;

    private final mx.addon.setting.DoubleSetting webTime;

    private final mx.addon.setting.BooleanSetting disable;

    private final mx.addon.setting.BooleanSetting down;

    private final mx.addon.setting.DoubleSetting maxTries;

    public static boolean $skidonion$688705739;

    private native boolean FM(BlockPos pos);

    private native int cl();

    private native boolean cj(BlockPos pos);

    private native boolean FH();

    private native void FI(BlockPos pos, boolean rotate);

    private native void mC(BlockPos offPos);

    @Override
    public void v() {
        this.Rn = 0;
        this.Ro = 0;
        this.Rp = null;
    }

    private native boolean FN(BlockPos pos);

    private native boolean FK(BlockPos pos);

    @EventSubscribe
    public void nE(mx.addon.event.MinecraftTickEvent event) {
        if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
            if (event.s()) {
                if (!this.disable.u() && this.jumpDisable.u() && Bh.player.input.jumping) {
                    this.bl();
                    return;
                }
                if (MxAddon.g.iA(Bh.player)) {
                    this.QN.a();
                    return;
                }
                if (this.usingPause.u() && mx.addon.nativebridge.NativeBridge02.bH()) {
                    return;
                }
                if (mx.addon.module.InteractTweaks.kn.bb() && mx.addon.module.InteractTweaks.kn.kZ()) {
                    return;
                }
                if (!this.QN.e(this.webTime.O())) {
                    return;
                }
                if (!this.disable.u() && !this.O.e(this.delay.O())) {
                    return;
                }
                if (!Bh.player.onGround()) {
                    return;
                }
                if (this.antiLag.u() && !mx.addon.world.WorldUtils06.JF(Bh.player, new AABB(mx.addon.nativebridge.NativeBridge02.zs(true).below()))) {
                    return;
                }
                if (this.singleBlock.u() && mx.addon.nativebridge.NativeBridge02.zn()) {
                    if (this.disable.u()) {
                        this.bl();
                    }
                    return;
                }
                if (mx.addon.module.Blink.FS.bb() && mx.addon.module.Blink.FS.FV.u()) {
                    return;
                }
                if (this.tryCount.u()) {
                    if (this.Rp != null && this.FL(this.Rp)) {
                        this.bl();
                        return;
                    }
                    if (this.Ro > 0) {
                        this.Ro--;
                        return;
                    }
                    this.Ro = this.tryDelay.Q();
                    BlockPos var2 = this.FO(this.cl(), false, false);
                    if (var2 != null) {
                        this.Rp = var2;
                    }
                    this.Rn++;
                    if (this.Rn >= this.maxTries.Q()) {
                        this.bl();
                    }
                    return;
                }
                this.FO(this.cl(), true, false);
            }
        }
    }

    public native BlockPos FO(int block, boolean disableAfter, boolean forceUp);

    private native boolean FL(BlockPos pos);

    private native void ci(int slot);

    static {
        NativeLoader.___(387, Burrow.class);
        NativeRegistration.___387_170(Burrow.class);
    }

    private native boolean ck(BlockPos pos);

    public native void FJ(BlockPos pos, Direction side, boolean rotate, InteractionHand hand, boolean packet);

    public Burrow() {
        super((String) "Burrow", mx.addon.module.Category.Combat);
        this.lagMode = this.bB(new mx.addon.setting.EnumSetting((String) "LagMode", BurrowLagMode.mw));
        this.moveLagMode = this.bB(new mx.addon.setting.EnumSetting((String) "MoveLagMode", BurrowLagMode.mu));
        this.xQ = new ArrayList();
        this.O = new mx.addon.math.CooldownTimer();
        this.QN = new mx.addon.math.CooldownTimer();
        this.disable = this.bA(new mx.addon.setting.BooleanSetting((String) "Disable", true));
        this.jumpDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "JumpDisable", true, () -> !this.disable.u()));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 500, 0, 1000, () -> !this.disable.u()));
        this.webTime = this.bz(new mx.addon.setting.DoubleSetting((String) "WebTime", 0, 0, 500));
        this.enderChest = this.bA(new mx.addon.setting.BooleanSetting((String) "EnderChest", true));
        this.antiLag = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiLag", false));
        this.singleBlock = this.bA(new mx.addon.setting.BooleanSetting((String) "SingleBlock", false));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false));
        this.headFill = this.bA(new mx.addon.setting.BooleanSetting((String) "HeadFill", false));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", false));
        this.down = this.bA(new mx.addon.setting.BooleanSetting((String) "Down", true));
        this.noSelfPos = this.bA(new mx.addon.setting.BooleanSetting((String) "NoSelfPos", false));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true));
        this.sound = this.bA(new mx.addon.setting.BooleanSetting((String) "Sound", true));
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 4.0, 1.0, 4.0, 1.0));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true));
        this.tryCount = this.bA(new mx.addon.setting.BooleanSetting((String) "TryCount", false).D((String) "尝试次数"));
        this.maxTries = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxTries", 1.0, 1.0, 4.0, 1.0, this.tryCount::u).Z((String) "最大尝试"));
        this.tryDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "TryDelay", 4.0, 0.0, 40.0, 1.0, this.tryCount::u).X((String) "t").Z((String) "尝试间隔"));
        this.wait = this.bA(new mx.addon.setting.BooleanSetting((String) "Wait", true, this.disable::u));
        this.fakeMove = this.bA(new mx.addon.setting.BooleanSetting((String) "FakeMove", true).B());
        this.allowCenter = this.bA(new mx.addon.setting.BooleanSetting((String) "AllowCenter", true, this.fakeMove::y));
        this.preCorrect = this.bz(new mx.addon.setting.DoubleSetting((String) "PreCorrect", 0.25, 0.0, 1.0, 0.001, this.fakeMove::y));
        this.moveDis = this.bz(new mx.addon.setting.DoubleSetting((String) "MoveDis", 0.25, 0.0, 1.0, 0.001, this.fakeMove::y));
        this.moveDis2 = this.bz(new mx.addon.setting.DoubleSetting((String) "MoveDis2", 0.25, 0.0, 1.0, 0.001, this.fakeMove::y));
        this.correct = this.bz(new mx.addon.setting.DoubleSetting((String) "Correct", 0.25, 0.0, 1.0, 0.001, this.fakeMove::y));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.01, 0.0, 1.0, 0.001, this.fakeMove::y));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.smartXz = this.bz(new mx.addon.setting.DoubleSetting((String) "SmartXZ", 3.0, 0.0, 10.0, 0.1, () -> this.lagMode.al() == BurrowLagMode.mu || this.moveLagMode.al() == BurrowLagMode.mu));
        this.smartUp = this.bz(new mx.addon.setting.DoubleSetting((String) "SmartUp", 3.0, 0.0, 10.0, 0.1, () -> this.lagMode.al() == BurrowLagMode.mu || this.moveLagMode.al() == BurrowLagMode.mu));
        this.smartDown = this.bz(new mx.addon.setting.DoubleSetting((String) "SmartDown", 3.0, 0.0, 10.0, 0.1, () -> this.lagMode.al() == BurrowLagMode.mu || this.moveLagMode.al() == BurrowLagMode.mu));
        this.smartDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "SmartDistance", 2.0, 0.0, 10.0, 0.1, () -> this.lagMode.al() == BurrowLagMode.mu || this.moveLagMode.al() == BurrowLagMode.mu));
        this.cg = 0;
        this.Rn = 0;
        this.Ro = 0;
        this.Rp = null;
        this.aU((String) "卡黑曜石");
        QR = this;
    }

    private static native Object FQ(char var0);
}
