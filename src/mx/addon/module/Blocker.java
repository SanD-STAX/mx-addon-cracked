/*
 * [去混淆] 原类: a.a.a.b.a.a.h.E
 * [去混淆] 新类: mx.addon.module.Blocker
 * [去混淆] 真实模块名: Blocker
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Blocker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Blocker extends mx.addon.module.Module {

    private int xY;

    private final mx.addon.setting.BooleanSetting bevelCev;

    private final mx.addon.setting.BooleanSetting onlySurround;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting inAirPause;

    private final mx.addon.setting.BooleanSetting breakSetting;

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.setting.BooleanSetting eatingPause;

    private final mx.addon.setting.BooleanSetting burrow;

    final List xS;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", BlockerPage.iJ));

    private final mx.addon.setting.BooleanSetting faceUp;

    private final mx.addon.setting.BooleanSetting extend;

    private BlockPos xZ;

    private final mx.addon.setting.BooleanSetting face;

    final List xR;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting feet;

    private final mx.addon.setting.DoubleSetting blocksPer;

    final List xQ = new ArrayList();

    public static Blocker xP;

    public static boolean $skidonion$135925504;

    public native BlockPos rL(BlockPos pos);

    private native void iU(BlockPos pos);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.xS.clear();
        if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                if (this.O.e(this.placeDelay.O())) {
                    if (!this.eatingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                        if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                            this.xY = 0;
                            if (this.xZ != null && !this.xZ.equals(mx.addon.nativebridge.NativeBridge02.zs(true))) {
                                this.xQ.clear();
                                this.xR.clear();
                            }
                            this.xZ = mx.addon.nativebridge.NativeBridge02.zs(true);
                            double[] var2 = new double[] { mx.addon.module.AntiCheat.IO(), -mx.addon.module.AntiCheat.IO(), 0.0 };
                            if (this.bevelCev.u()) {
                                for (Direction var6 : Direction.values()) {
                                    BlockPos var7;
                                    if (var6 != Direction.DOWN && !this.gT(this.xZ.relative(var6).above()) && !this.rM(var7 = this.xZ.relative(var6).above(2)) && !this.xQ.contains(var7)) {
                                        this.xQ.add(var7);
                                    }
                                }
                            }
                            if (this.face.u() && (!this.onlySurround.u() || Surround.fj.bb() || SelfTrap.oo.bb())) {
                                for (double var8 : var2) {
                                    for (double var13 : var2) {
                                        for (Direction var18 : Direction.values()) {
                                            for (int var19 = 0; var19 < 3; var19++) {
                                                BlockPos var20 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var8, Bh.player.getY() + 0.5, Bh.player.getZ() + var13).relative(var18, 1).above();
                                                BlockPos var21 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var8, Bh.player.getY() + 0.5, Bh.player.getZ() + var13).relative(var18, var19).above();
                                                if (!this.rM(var21) && !this.xQ.contains(var21) && !MxAddon.f.he(var20)) {
                                                    this.xQ.add(var21);
                                                }
                                            }
                                        }
                                    }
                                }
                                if (this.faceUp.u()) {
                                    for (Direction var43 : Direction.values()) {
                                        BlockPos var45;
                                        if (var43 != Direction.DOWN && !this.gT(this.xZ.relative(var43).above()) && !this.rM(var45 = this.xZ.relative(var43).above(2)) && !this.xQ.contains(var45)) {
                                            this.xQ.add(var45);
                                        }
                                    }
                                }
                            }
                            if (this.rO() != -1) {
                                this.xQ.removeIf(pos -> !mx.addon.world.WorldUtils06.IS((net.minecraft.core.BlockPos) pos, true));
                                if (this.burrow.u()) {
                                    for (double var46 : var2) {
                                        for (double var58 : var2) {
                                            mx.addon.world.WorldUtils02 var61 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var46, Bh.player.getY(), Bh.player.getZ() + var58);
                                            if (!this.gT(var61) && MxAddon.n.kW(var61)) {
                                                Direction[] var64 = Direction.values();
                                                int var67 = var64.length;
                                                for (Direction var79 : var64) {
                                                    if (var79 != Direction.DOWN && var79 != Direction.UP) {
                                                        BlockPos var22 = var61.relative(var79);
                                                        if (!this.detectMining.u() || !MxAddon.n.kW(var22)) {
                                                            if (this.breakSetting.u()) {
                                                                mx.addon.support.CombatTargetUtils.DV(var22, this.rotate.u(), false);
                                                            }
                                                            if (mx.addon.world.WorldUtils06.IR(var22, 6.0, this.breakSetting.u())) {
                                                                this.xR.add(var22);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (this.feet.u() && (!this.onlySurround.u() || Surround.fj.bb() || SelfTrap.oo.bb())) {
                                    for (double var47 : var2) {
                                        for (double var59 : var2) {
                                            for (Direction var71 : Direction.values()) {
                                                BlockPos var74 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var47, Bh.player.getY() + 0.5, Bh.player.getZ() + var59).relative(var71);
                                                if (!this.gT(var74) && MxAddon.n.kW(var74)) {
                                                    for (Direction var23 : Direction.values()) {
                                                        BlockPos var24 = var74.relative(var23);
                                                        if (!this.detectMining.u() || !MxAddon.n.kW(var24)) {
                                                            if (this.breakSetting.u()) {
                                                                mx.addon.support.CombatTargetUtils.DV(var24, this.rotate.u(), false);
                                                            }
                                                            if (mx.addon.world.WorldUtils06.IR(var24, 6.0, this.breakSetting.u())) {
                                                                this.xR.add(var24);
                                                            } else if (mx.addon.world.WorldUtils06.JA(var24) && !mx.addon.world.WorldUtils06.IV(var24, true) && this.rL(var24) != null) {
                                                                this.xR.add(this.rL(var24));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (this.feet.u() && this.extend.u() && (!this.onlySurround.u() || Surround.fj.bb() || SelfTrap.oo.bb())) {
                                    for (double var48 : var2) {
                                        for (double var60 : var2) {
                                            for (Direction var72 : Direction.values()) {
                                                BlockPos var75;
                                                if (var72 != Direction.UP && var72 != Direction.DOWN && !this.gT(var75 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var48, Bh.player.getY() + 0.5, Bh.player.getZ() + var60).relative(var72))) {
                                                    for (Direction var84 : Direction.values()) {
                                                        BlockPos var85;
                                                        if (var84 != Direction.UP && var84 != Direction.DOWN && AutoCrystal.wb.iZ(var85 = var75.relative(var84), true, true) && (!this.detectMining.u() || !MxAddon.n.kW(var85))) {
                                                            if (this.breakSetting.u()) {
                                                                mx.addon.support.CombatTargetUtils.DV(var85, this.rotate.u(), false);
                                                            }
                                                            if (mx.addon.world.WorldUtils06.IR(var85, 6.0, this.breakSetting.u())) {
                                                                this.xR.add(var85);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                this.xR.removeIf(pos -> !mx.addon.world.WorldUtils06.IS((net.minecraft.core.BlockPos) pos, true));
                                if (!this.inAirPause.u() || Bh.player.onGround()) {
                                    if (!this.xR.isEmpty()) {
                                        int var30 = Bh.player.getInventory().selected;
                                        int var36 = this.rO();
                                        if (var36 != -1) {
                                            this.ci(var36);
                                            for (BlockPos var44 : (java.lang.Iterable<BlockPos>) (this.xR)) {
                                                if (mx.addon.world.WorldUtils06.IR(var44, 6.0, this.breakSetting.u())) {
                                                    this.iU(var44);
                                                }
                                            }
                                            if (this.inventorySwap.u()) {
                                                this.ci(var36);
                                                mx.addon.nativebridge.NativeBridge02.zw();
                                            } else {
                                                this.ci(var30);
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

    private native boolean gT(BlockPos pos);

    static {
        NativeLoader.___(179, Blocker.class);
        NativeRegistration.___179_100(Blocker.class);
    }

    public Blocker() {
        super((String) "Blocker", mx.addon.module.Category.Combat);
        this.xR = new ArrayList();
        this.xS = new ArrayList();
        this.O = new mx.addon.math.CooldownTimer();
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500, () -> this.page.al() == BlockerPage.iJ));
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8, () -> this.page.al() == BlockerPage.iJ));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == BlockerPage.iJ));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true, () -> this.page.al() == BlockerPage.iJ));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.al() == BlockerPage.iJ));
        this.bevelCev = this.bA(new mx.addon.setting.BooleanSetting((String) "BevelCev", true, () -> this.page.al() == BlockerPage.iK));
        this.burrow = this.bA(new mx.addon.setting.BooleanSetting((String) "Burrow", true, () -> this.page.al() == BlockerPage.iK));
        this.face = this.bA(new mx.addon.setting.BooleanSetting((String) "Face", true, () -> this.page.al() == BlockerPage.iK).B());
        this.faceUp = this.bA(new mx.addon.setting.BooleanSetting((String) "FaceUp", false, () -> this.page.al() == BlockerPage.iK && this.face.y()));
        this.feet = this.bA(new mx.addon.setting.BooleanSetting((String) "Feet", true, () -> this.page.al() == BlockerPage.iK).B());
        this.extend = this.bA(new mx.addon.setting.BooleanSetting((String) "Extend", false, () -> this.page.al() == BlockerPage.iK && this.feet.y()));
        this.onlySurround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlySurround", true, () -> this.page.al() == BlockerPage.iK && this.feet.y()));
        this.inAirPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InAirPause", false, () -> this.page.al() == BlockerPage.iL));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", true, () -> this.page.al() == BlockerPage.iL));
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, () -> this.page.al() == BlockerPage.iL));
        this.xY = 0;
        this.aU((String) "水晶阻挡");
        xP = this;
    }

    private native void rN(BlockPos pos);

    private native int rO();

    private native void ci(int slot);

    private native boolean rM(BlockPos pos);

    private static native Object rS(char var0);
}
