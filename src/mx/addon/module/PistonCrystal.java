/*
 * [去混淆] 原类: a.a.a.b.a.a.h.z
 * [去混淆] 新类: mx.addon.module.PistonCrystal
 * [去混淆] 真实模块名: PistonCrystal
 * [去混淆] 角色: Combat 分类模块类（真实模块名: PistonCrystal）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PistonCrystal extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting crystalStage;

    private final mx.addon.setting.DoubleSetting placeRange;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private final mx.addon.setting.DoubleSetting powerMaxStage;

    private final mx.addon.setting.DoubleSetting posUpdateDelay;

    public static PistonCrystal sI;

    private final mx.addon.math.CooldownTimer hz;

    public BlockPos tb;

    public int hn;

    private final mx.addon.setting.HoldKeybindSetting holdOff;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting noEating;

    public Direction tc;

    private final mx.addon.setting.DoubleSetting stage;

    private final mx.addon.setting.BooleanSetting debug;

    private final mx.addon.setting.DoubleSetting powerStage;

    private final mx.addon.setting.BooleanSetting eatingBreak;

    private final mx.addon.setting.DoubleSetting pistonMaxStage;

    private final mx.addon.setting.DoubleSetting pistonStage;

    private final mx.addon.setting.BooleanSetting movingPause;

    private Player jc;

    private final mx.addon.setting.BooleanSetting fire;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.BooleanSetting selfGround;

    private final mx.addon.setting.DoubleSetting fireMaxStage;

    private final mx.addon.setting.BooleanSetting rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", false));

    private final mx.addon.setting.DoubleSetting fireStage;

    public boolean td;

    public double hk;

    public BlockPos ta;

    private final mx.addon.setting.BooleanSetting pistonPacket = this.bA(new mx.addon.setting.BooleanSetting((String) "PistonPacket", false));

    private boolean te;

    private final mx.addon.setting.BooleanSetting switchSetting;

    private final mx.addon.setting.DoubleSetting crystalMaxStage;

    public static boolean $skidonion$26538499;

    private native Block py(BlockPos pos);

    private native void pp(BlockPos pos, Direction facing, BlockPos oPos);

    private native void ci(int slot);

    private native void pm(BlockPos pos);

    public native int pv(Item itemIn);

    private native void pn(BlockPos pos, Direction i);

    public native int pw(Block blockIn);

    public native int px(Class clazz);

    private native void pq(BlockPos pos, Direction facing);

    public native boolean pj(boolean onlyStatic, boolean onGround, boolean onlyGround);

    private native void po(BlockPos pos, Direction facing, BlockPos oPos);

    private native boolean pl(BlockPos pos);

    private static native boolean ph(BlockPos pos);

    private native void ps(BlockPos pos, Direction facing);

    private native void pu(BlockPos pos, Direction facing, BlockPos crystalPos);

    static {
        NativeLoader.___(157, PistonCrystal.class);
        NativeRegistration.___157_150(PistonCrystal.class);
    }

    private native boolean pr(BlockPos pos, Direction facing);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.pi();
        this.jc = mx.addon.support.CombatTargetUtils.Ec(this.range.O());
        if (this.jc != null) {
            if (!this.noEating.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                    if (!this.pj(this.movingPause.u(), !Bh.player.onGround(), this.selfGround.u())) {
                        BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zt(this.jc, true);
                        if (!mx.addon.nativebridge.NativeBridge02.bH() || this.eatingBreak.u()) {
                            if (this.pk(var2.above(0))) {
                                mx.addon.support.CombatTargetUtils.DV(var2.above(0), this.rotate.u(), true);
                            }
                            if (this.pk(var2.above(1))) {
                                mx.addon.support.CombatTargetUtils.DV(var2.above(1), this.rotate.u(), true);
                            }
                            if (this.pk(var2.above(2))) {
                                mx.addon.support.CombatTargetUtils.DV(var2.above(2), this.rotate.u(), true);
                            }
                        }
                        if (this.ta != null && Bh.level.getBlockState(this.ta).getBlock() instanceof PistonBaseBlock) {
                            this.te = true;
                        } else if (this.te) {
                            this.te = false;
                            this.hz.a();
                            this.ta = null;
                        }
                        if (this.hz.e(this.posUpdateDelay.Q())) {
                            this.hn = 0;
                            this.hk = 100.0;
                            this.td = false;
                            this.pm(var2.above(2));
                            this.pm(var2.above());
                        }
                        if (this.O.e(this.placeDelay.Q())) {
                            if (this.td && this.ta != null) {
                                this.O.a();
                                if (this.debug.u()) {
                                    this.bm("[Debug] PistonPos:" + this.ta + " Facing:" + this.tc + " CrystalPos:" + this.tb.relative(this.tc));
                                }
                                this.pp(this.ta, this.tc, this.tb);
                            }
                        }
                    }
                }
            }
        }
    }

    private native boolean pk(BlockPos pos);

    public native void pt(BlockPos pos);

    @Override
    public String ak() {
        return this.jc != null ? this.jc.getName().getString() : null;
    }

    public void pi() {
        if (this.pistonStage.O() > this.stage.O()) {
            this.pistonStage.R(this.stage.O());
        }
        if (this.fireStage.O() > this.stage.O()) {
            this.fireStage.R(this.stage.O());
        }
        if (this.powerStage.O() > this.stage.O()) {
            this.powerStage.R(this.stage.O());
        }
        if (this.crystalStage.O() > this.stage.O()) {
            this.crystalStage.R(this.stage.O());
        }
        if (this.pistonMaxStage.O() > this.stage.O()) {
            this.pistonMaxStage.R(this.stage.O());
        }
        if (this.fireMaxStage.O() > this.stage.O()) {
            this.fireMaxStage.R(this.stage.O());
        }
        if (this.powerMaxStage.O() > this.stage.O()) {
            this.powerMaxStage.R(this.stage.O());
        }
        if (this.crystalMaxStage.O() > this.stage.O()) {
            this.crystalMaxStage.R(this.stage.O());
        }
        if (this.crystalMaxStage.O() < this.crystalStage.O()) {
            this.crystalStage.R(this.crystalMaxStage.O());
        }
        if (this.powerMaxStage.O() < this.powerStage.O()) {
            this.powerStage.R(this.powerMaxStage.O());
        }
        if (this.pistonMaxStage.O() < this.pistonStage.O()) {
            this.pistonStage.R(this.pistonMaxStage.O());
        }
        if (this.fireMaxStage.O() < this.fireStage.O()) {
            this.fireStage.R(this.fireMaxStage.O());
        }
    }

    public PistonCrystal() {
        super((String) "PistonCrystal", mx.addon.module.Category.Combat);
        this.noEating = this.bA(new mx.addon.setting.BooleanSetting((String) "NoEating", true));
        this.eatingBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingBreak", false));
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 1.0, 8.0));
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 4.0, 1.0, 8.0));
        this.fire = this.bA(new mx.addon.setting.BooleanSetting((String) "Fire", true));
        this.switchSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Switch", false));
        this.selfGround = this.bA(new mx.addon.setting.BooleanSetting((String) "SelfGround", true));
        this.movingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "MovingPause", true));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 100, 0, 500));
        this.posUpdateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PosUpdateDelay", 500, 0, 1000));
        this.stage = this.bz(new mx.addon.setting.DoubleSetting((String) "Stage", 4, 1, 10));
        this.pistonStage = this.bz(new mx.addon.setting.DoubleSetting((String) "PistonStage", 1, 1, 10));
        this.pistonMaxStage = this.bz(new mx.addon.setting.DoubleSetting((String) "PistonMaxStage", 1, 1, 10));
        this.powerStage = this.bz(new mx.addon.setting.DoubleSetting((String) "PowerStage", 3, 1, 10));
        this.powerMaxStage = this.bz(new mx.addon.setting.DoubleSetting((String) "PowerMaxStage", 3, 1, 10));
        this.crystalStage = this.bz(new mx.addon.setting.DoubleSetting((String) "CrystalStage", 4, 1, 10));
        this.crystalMaxStage = this.bz(new mx.addon.setting.DoubleSetting((String) "CrystalMaxStage", 4, 1, 10));
        this.fireStage = this.bz(new mx.addon.setting.DoubleSetting((String) "FireStage", 2, 1, 10));
        this.fireMaxStage = this.bz(new mx.addon.setting.DoubleSetting((String) "FireMaxStage", 2, 1, 10));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.debug = this.bA(new mx.addon.setting.BooleanSetting((String) "Debug", false));
        this.holdOff = this.bD(new mx.addon.setting.HoldKeybindSetting((String) "HoldOff", -1).K((String) "长按关闭"));
        this.O = new mx.addon.math.CooldownTimer();
        this.hz = new mx.addon.math.CooldownTimer();
        this.ta = null;
        this.tb = null;
        this.tc = null;
        this.hk = 100.0;
        this.td = false;
        this.hn = 1;
        this.jc = null;
        this.te = false;
        this.aU((String) "活塞水晶");
        sI = this;
    }

    private static native Object pz(char var0);
}
