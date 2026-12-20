/*
 * [去混淆] 原类: a.a.a.b.a.a.h.t
 * [去混淆] 新类: mx.addon.module.SelfTrap
 * [去混淆] 真实模块名: SelfTrap
 * [去混淆] 角色: Combat 分类模块类（真实模块名: SelfTrap）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SelfTrap extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting godMode;

    public final mx.addon.setting.BooleanSetting inventorySwap;

    public final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", SelfTrapPage.z));

    public final mx.addon.setting.BooleanSetting inAir;

    public final mx.addon.setting.KeybindSetting headKey;

    public final mx.addon.setting.BooleanSetting jumpDisable;

    public final mx.addon.setting.BooleanSetting fallFlying;

    public final mx.addon.setting.BooleanSetting breakSetting;

    int cg;

    public final mx.addon.setting.BooleanSetting extend;

    public final mx.addon.setting.BooleanSetting moveDisable;

    public static SelfTrap oo;

    public final mx.addon.setting.BooleanSetting noBlockDisable;

    public final mx.addon.setting.DoubleSetting steps;

    public final mx.addon.setting.BooleanSetting packetPlace;

    public final mx.addon.setting.BooleanSetting mineDownward;

    public final mx.addon.setting.DoubleSetting placeDelay;

    public final mx.addon.setting.DoubleSetting fov;

    public Vec3 cO;

    public final mx.addon.math.CooldownTimer O;

    public final mx.addon.setting.BooleanSetting failedSkip;

    public final mx.addon.setting.BooleanSetting head;

    public final mx.addon.setting.BooleanSetting yawStep;

    public final mx.addon.setting.DoubleSetting priority;

    public final mx.addon.setting.BooleanSetting usingPause;

    public final mx.addon.setting.BooleanSetting rotate;

    public final mx.addon.setting.BooleanSetting chest;

    public final mx.addon.setting.EnumSetting timing;

    double fw;

    public final mx.addon.setting.BooleanSetting feet;

    double fv;

    public final mx.addon.setting.BooleanSetting onlyLooking;

    public final mx.addon.setting.BooleanSetting eatingPause;

    public final mx.addon.setting.BooleanSetting detectMining;

    public final mx.addon.setting.DoubleSetting blocksPer;

    public final mx.addon.setting.DoubleSetting breakTime;

    public static List gf;

    double fu;

    public final mx.addon.setting.BooleanSetting enderChest;

    public final mx.addon.setting.BooleanSetting center;

    public boolean fx;

    public static boolean $skidonion$1937900115;

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.cO != null && this.rotate.u() && this.fK()) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    public native void gN(BlockPos pos);

    public SelfTrap() {
        super((String) "SelfTrap", mx.addon.module.Category.Combat);
        this.godMode = this.bA(new mx.addon.setting.BooleanSetting((String) "GodMode", true, () -> this.page.aq(SelfTrapPage.C)));
        this.breakTime = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakTime", 2.0, 0.0, 3.0, () -> this.page.aq(SelfTrapPage.C)));
        this.failedSkip = this.bA(new mx.addon.setting.BooleanSetting((String) "FailedSkip", true, () -> this.page.aq(SelfTrapPage.C)));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500, () -> this.page.aq(SelfTrapPage.z)));
        this.mineDownward = this.bA(new mx.addon.setting.BooleanSetting((String) "MineDownward", false, () -> this.page.aq(SelfTrapPage.z)));
        this.extend = this.bA(new mx.addon.setting.BooleanSetting((String) "Extend", true, () -> this.page.aq(SelfTrapPage.z)));
        this.O = new mx.addon.math.CooldownTimer();
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8, () -> this.page.aq(SelfTrapPage.z)));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.page.aq(SelfTrapPage.z)));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true, () -> this.page.aq(SelfTrapPage.z)));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true, () -> this.page.aq(SelfTrapPage.z)).B());
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, () -> this.page.aq(SelfTrapPage.z) && this.breakSetting.y()));
        this.center = this.bA(new mx.addon.setting.BooleanSetting((String) "Center", true, () -> this.page.aq(SelfTrapPage.z)));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.aq(SelfTrapPage.z)));
        this.enderChest = this.bA(new mx.addon.setting.BooleanSetting((String) "EnderChest", true, () -> this.page.aq(SelfTrapPage.z)));
        this.head = this.bA(new mx.addon.setting.BooleanSetting((String) "Head", true, () -> this.page.aq(SelfTrapPage.z)));
        this.feet = this.bA(new mx.addon.setting.BooleanSetting((String) "Feet", true, () -> this.page.aq(SelfTrapPage.z)));
        this.chest = this.bA(new mx.addon.setting.BooleanSetting((String) "Chest", true, () -> this.page.aq(SelfTrapPage.z)));
        this.headKey = this.bC(new mx.addon.setting.KeybindSetting((String) "HeadKey", -1, () -> this.page.aq(SelfTrapPage.z)));
        this.inAir = this.bA(new mx.addon.setting.BooleanSetting((String) "InAir", true, () -> this.page.aq(SelfTrapPage.B)));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false, () -> this.page.aq(SelfTrapPage.B)));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true, () -> this.page.aq(SelfTrapPage.B)));
        this.noBlockDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "NoBlockDisable", true, () -> this.page.aq(SelfTrapPage.B)));
        this.moveDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveDisable", true, () -> this.page.aq(SelfTrapPage.B)));
        this.jumpDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "JumpDisable", true, () -> this.page.aq(SelfTrapPage.B)));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == SelfTrapPage.A));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.page.al() == SelfTrapPage.A).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.page.al() == SelfTrapPage.A));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.page.al() == SelfTrapPage.A && this.yawStep.y()));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.page.al() == SelfTrapPage.A && this.yawStep.y()).B());
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.onlyLooking.y() && this.page.al() == SelfTrapPage.A && this.yawStep.y()));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.page.al() == SelfTrapPage.A && this.yawStep.y()));
        this.cO = null;
        this.fu = 0.0;
        this.fv = 0.0;
        this.fw = 0.0;
        this.cg = 0;
        this.fx = true;
        this.aU((String) "自我困住");
        oo = this;
        MxAddon.e.d(new SelfTrapTickHandler(this));
    }

    public static native Vec2 gJ(Vec3 posFrom, Vec3 posTo);

    public native void ci(int slot);

    public native boolean fK();

    public static native double gL(double angleIn);

    @EventSubscribe(c = -1)
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!bG() && this.center.u() && !Bh.player.isFallFlying()) {
            BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
            if (Bh.player.getX() - var2.getX() - 0.5 <= 0.2 && Bh.player.getX() - var2.getX() - 0.5 >= -0.2 && Bh.player.getZ() - var2.getZ() - 0.5 <= 0.2 && Bh.player.getZ() - 0.5 - var2.getZ() >= -0.2) {
                if (this.fx && (Bh.player.onGround() || mx.addon.nativebridge.NativeBridge01.V())) {
                    event.N(0.0);
                    event.P(0.0);
                    this.fx = false;
                }
            } else if (this.fx) {
                Vec3 var3 = mx.addon.nativebridge.NativeBridge02.zs(true).getCenter();
                float var4 = gJ(Bh.player.position(), var3).x;
                float var5 = var4 / 180.0F * (float) Math.PI;
                double var6 = Bh.player.position().distanceTo(new Vec3(var3.x, Bh.player.getY(), var3.z));
                double var8 = Math.min(0.2873, var6);
                double var10 = -((float) Math.sin(var5)) * var8;
                double var12 = (float) Math.cos(var5) * var8;
                event.N(var10);
                event.P(var12);
            }
        }
    }

    public native BlockPos gO(BlockPos pos);

    public native boolean fP(Vec3 directionVec);

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                    if (this.O.h((long) this.placeDelay.O())) {
                        this.cO = null;
                        this.cg = 0;
                        if (!mx.addon.nativebridge.NativeBridge01.V() && !Bh.options.keyJump.isDown()) {
                            this.fu = Bh.player.getX();
                            this.fv = Bh.player.getY();
                            this.fw = Bh.player.getZ();
                        }
                        BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
                        double var3 = Mth.sqrt((float) Bh.player.distanceToSqr(this.fu, this.fv, this.fw));
                        if (this.cl() == -1) {
                            if (this.noBlockDisable.u()) {
                                this.bl();
                            }
                        } else if ((!this.moveDisable.u() || !(var3 > 1.0)) && (!this.jumpDisable.u() || !Bh.player.input.jumping)) {
                            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                                    if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                                        if (this.inAir.u() || Bh.player.onGround()) {
                                            if (this.head.u()) {
                                                Block var5 = mx.addon.world.WorldUtils06.py(var2.above());
                                                BlockPos var6 = var2.above(2);
                                                if (var5 == Blocks.OBSIDIAN || var5 == Blocks.BEDROCK) {
                                                    this.mX(var6);
                                                } else if (mx.addon.world.WorldUtils06.Jk(var6) != null) {
                                                    this.gN(var6);
                                                } else if (mx.addon.world.WorldUtils06.py(var6) == Blocks.AIR) {
                                                    for (Direction var10 : Direction.values()) {
                                                        if (mx.addon.world.WorldUtils06.cj(var6.relative(var10))) {
                                                            this.gN(var6.relative(var10));
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            if (this.feet.u()) {
                                                this.gM(var2);
                                            }
                                            if (this.chest.u()) {
                                                this.gM(var2.above());
                                            }
                                            gf.clear();
                                        }
                                    }
                                }
                            }
                        } else {
                            this.bl();
                        }
                    }
                }
            }
        }
    }

    public native int cl();

    public static native boolean gH(BlockPos pos);

    public native void gM(BlockPos pos);

    static {
        NativeLoader.___(125, SelfTrap.class);
        NativeRegistration.___125_400(SelfTrap.class);
    }

    @Override
    public void v() {
        if (!bG()) {
            this.fu = Bh.player.getX();
            this.fv = Bh.player.getY();
            this.fw = Bh.player.getZ();
            this.fx = true;
        } else {
            if (this.moveDisable.u() || this.jumpDisable.u()) {
                this.bl();
            }
        }
    }

    public static native Vec2 gK(Vec3 vec);

    public native void mX(BlockPos pos);

    public static native Object mY(char var0);
}
