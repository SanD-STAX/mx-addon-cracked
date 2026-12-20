/*
 * [去混淆] 原类: a.a.a.b.a.a.h.N
 * [去混淆] 新类: mx.addon.module.AutoAnchor
 * [去混淆] 真实模块名: AutoAnchor
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoAnchor）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoAnchor extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting fadeSpeed;

    public final mx.addon.setting.DoubleSetting ew;

    public final mx.addon.setting.BooleanSetting whenSpamming;

    public final mx.addon.setting.DoubleSetting prefer;

    public final mx.addon.setting.DoubleSetting startFade;

    public final mx.addon.setting.DoubleSetting maxSelf;

    public final mx.addon.setting.BooleanSetting preferCrystal;

    public final mx.addon.setting.DoubleSetting hM;

    public final mx.addon.math.CooldownTimer BF;

    public final mx.addon.setting.BooleanSetting breakCrystal;

    double BL;

    public final mx.addon.setting.BooleanSetting terrainIgnore;

    public final mx.addon.setting.DoubleSetting fov;

    public final mx.addon.setting.EnumSetting timing;

    public final mx.addon.setting.DoubleSetting updateDelay;

    public final mx.addon.setting.BooleanSetting onlyLooking;

    public final mx.addon.setting.DoubleSetting placeDelay;

    public final mx.addon.setting.BooleanSetting detectMining;

    static Vec3 xE;

    public final mx.addon.setting.DoubleSetting assistDelay;

    public final mx.addon.setting.BooleanSetting yawStep;

    public Vec3 cO;

    public final mx.addon.setting.DoubleSetting fillDelay;

    public final mx.addon.setting.EnumSetting targetEsp;

    public Player BH;

    public static AutoAnchor Bj;

    public final mx.addon.setting.DoubleSetting steps;

    public final mx.addon.setting.DoubleSetting maxMotionY;

    public final mx.addon.setting.BooleanSetting jump;

    public final mx.addon.math.CooldownTimer bO;

    public final mx.addon.setting.DoubleSetting selfPredict;

    public final mx.addon.setting.DoubleSetting assistDamage;

    public double BK;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AutoAnchorPage.ku));

    BlockPos BM;

    public final mx.addon.setting.HoldKeybindSetting holdOff;

    public final mx.addon.setting.DoubleSetting priority;

    public BlockPos BI;

    public final mx.addon.setting.DoubleSetting assistRange;

    public final mx.addon.setting.BooleanSetting thread;

    public final mx.addon.setting.BooleanSetting rotate;

    public final mx.addon.setting.BooleanSetting fast;

    public final mx.addon.setting.BooleanSetting spam;

    final ArrayList Br;

    public final mx.addon.setting.BooleanSetting assist;

    static Vec3 xF;

    public final mx.addon.setting.DoubleSetting forceHead;

    public final mx.addon.setting.DoubleSetting spamDelay;

    public final mx.addon.setting.BooleanSetting lessCpu;

    public final mx.addon.setting.ColorSetting targetOutlineColor;

    public final mx.addon.setting.DoubleSetting cD;

    public final mx.addon.math.CooldownTimer BG;

    public final mx.addon.setting.BooleanSetting obsidian;

    public final mx.addon.setting.BooleanSetting noSuicide;

    public final mx.addon.setting.BooleanSetting usingPause;

    public final mx.addon.setting.BooleanSetting smart;

    public final mx.addon.setting.BooleanSetting inventorySwap;

    public final mx.addon.setting.DoubleSetting breakDelay;

    public final mx.addon.setting.BooleanSetting inBlockPause;

    public final mx.addon.setting.EnumSetting swing;

    public final mx.addon.setting.ColorSetting box;

    public final mx.addon.setting.DoubleSetting predict;

    public final mx.addon.setting.ColorSetting fill;

    public final mx.addon.setting.BooleanSetting step;

    public final mx.addon.math.CooldownTimer iV;

    public final mx.addon.setting.DoubleSetting simulation;

    public final mx.addon.setting.BooleanSetting doubleStep;

    public final mx.addon.setting.BooleanSetting render;

    public final mx.addon.setting.BooleanSetting onlyMining;

    public final mx.addon.setting.BooleanSetting shrink;

    public BlockPos BJ;

    public final mx.addon.setting.BooleanSetting fallFlying;

    public final mx.addon.setting.DoubleSetting explosionMin;

    public final mx.addon.setting.DoubleSetting sliderSpeed;

    public final mx.addon.setting.ColorSetting targetColor;

    public static boolean $skidonion$1398433666;

    public native boolean fP(Vec3 directionVec);

    public static native boolean qz(Vec3 from, Vec3 to);

    public native void uF(BlockPos pos, boolean rotate, int slot);

    public native boolean fK();

    @Override
    public void M(PoseStack matrixStack) {
        if (this.BH != null && this.BI != null) {
            Aura.JR(matrixStack, Bh.getTimer().getGameTimeDeltaPartialTick(true), this.BH, this.targetColor.a(), this.targetOutlineColor.a(), (AuraTargetESP) this.targetEsp.al());
        }
    }

    @Override
    public void bq() {
        if (this.thread.u() && !bG()) {
            if (mx.addon.module.Blink.FS.bb() && mx.addon.module.Blink.FS.FV.u()) {
                this.BI = null;
                return;
            }
            if (AutoCrystal.wb.bb() && AutoCrystal.ja != null && this.preferCrystal.u()) {
                this.BI = null;
                return;
            }
            int var1 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.RESPAWN_ANCHOR) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.RESPAWN_ANCHOR);
            int var2 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.GLOWSTONE) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.GLOWSTONE);
            int var3 = this.inventorySwap.u() ? var1 : mx.addon.nativebridge.NativeBridge03.Aj();
            if (var1 == -1) {
                this.BI = null;
                return;
            }
            if (var2 == -1) {
                this.BI = null;
                return;
            }
            if (var3 == -1) {
                this.BI = null;
                return;
            }
            if (Bh.player.isShiftKeyDown()) {
                this.BI = null;
                return;
            }
            if (this.usingPause.u() && mx.addon.nativebridge.NativeBridge02.bH()) {
                this.BI = null;
                return;
            }
            this.uB();
        }
    }

    public native void uB();

    public native void ci(int slot);

    public void uG() {
        this.BM = null;
        int var1 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.RESPAWN_ANCHOR) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.RESPAWN_ANCHOR);
        int var2 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.GLOWSTONE) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.GLOWSTONE);
        int var3 = Bh.player.getInventory().selected;
        if (var1 != -1) {
            if (this.obsidian.u()) {
                var1 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.OBSIDIAN) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.OBSIDIAN);
                if (var1 == -1) {
                    return;
                }
            }
            if (var2 != -1) {
                if (!Bh.player.isShiftKeyDown()) {
                    if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                        if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                if (this.BG.h((long) (this.assistDelay.P() * 1000.0F))) {
                                    this.BG.a();
                                    ArrayList var4 = new ArrayList();
                                    for (Player var6 : (java.lang.Iterable<Player>) (mx.addon.support.CombatTargetUtils.DT(this.assistRange.O()))) {
                                        var4.add(new mx.addon.world.PlayerUtils02(var6, this.maxMotionY.O(), this.predict.Q(), this.simulation.Q(), this.step.u(), this.doubleStep.u(), this.jump.u(), this.inBlockPause.u()));
                                    }
                                    double var7 = this.assistDamage.O();
                                    for (mx.addon.world.PlayerUtils02 var10 : (java.lang.Iterable<mx.addon.world.PlayerUtils02>) (var4)) {
                                        BlockPos var11 = mx.addon.nativebridge.NativeBridge02.zt(var10.a, true).above(2);
                                        if (Bh.level.getBlockState(var11).getBlock() == Blocks.RESPAWN_ANCHOR) {
                                            return;
                                        }
                                        double var12;
                                        if (mx.addon.world.WorldUtils06.IS(var11, false) && (var12 = this.uC(var11, var10.a, var10.b)) >= var7) {
                                            var7 = var12;
                                            this.BM = var11;
                                        }
                                        for (Direction var17 : Direction.values()) {
                                            double var18;
                                            if (var17 != Direction.UP && var17 != Direction.DOWN && mx.addon.world.WorldUtils06.IS(var11.relative(var17), false) && (var18 = this.uC(var11.relative(var17), var10.a, var10.b)) >= var7) {
                                                var7 = var18;
                                                this.BM = var11.relative(var17);
                                            }
                                        }
                                    }
                                    BlockPos var20;
                                    if (this.BM != null && mx.addon.world.WorldUtils06.Jm(this.BM, this.ew.O()) == null && (var20 = this.rL(this.BM)) != null) {
                                        this.ci(var1);
                                        mx.addon.world.WorldUtils06.FI(var20, this.rotate.u());
                                        if (this.inventorySwap.u()) {
                                            this.ci(var1);
                                        } else {
                                            this.ci(var3);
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

    public AutoAnchor() {
        super((String) "AutoAnchor", mx.addon.module.Category.Combat);
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 0.0, 6.0, 0.1, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "m"));
        this.cD = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 8.0, 0.1, 12.0, 0.1, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "m"));
        this.hM = this.bz(new mx.addon.setting.DoubleSetting((String) "Min", 4.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.kv).X((String) "dmg"));
        this.explosionMin = this.bz(new mx.addon.setting.DoubleSetting((String) "ExplosionMin", 4.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.kv).X((String) "dmg"));
        this.forceHead = this.bz(new mx.addon.setting.DoubleSetting((String) "ForceHead", 7.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.kv).X((String) "dmg"));
        this.selfPredict = this.bz(new mx.addon.setting.DoubleSetting((String) "SelfPredict", 4, 0, 10, () -> this.ec.al() == AutoAnchorPage.kw).X((String) "ticks"));
        this.predict = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 4, 0, 10, () -> this.ec.al() == AutoAnchorPage.kw).X((String) "ticks"));
        this.simulation = this.bz(new mx.addon.setting.DoubleSetting((String) "Simulation", 5.0, 0.0, 20.0, 1.0, () -> this.ec.al() == AutoAnchorPage.kw));
        this.maxMotionY = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxMotionY", 0.34, 0.0, 2.0, 0.01, () -> this.ec.al() == AutoAnchorPage.kw));
        this.step = this.bA(new mx.addon.setting.BooleanSetting((String) "Step", false, () -> this.ec.al() == AutoAnchorPage.kw));
        this.doubleStep = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleStep", false, () -> this.ec.al() == AutoAnchorPage.kw));
        this.jump = this.bA(new mx.addon.setting.BooleanSetting((String) "Jump", false, () -> this.ec.al() == AutoAnchorPage.kw));
        this.inBlockPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InBlockPause", true, () -> this.ec.al() == AutoAnchorPage.kw));
        this.Br = new ArrayList();
        this.assist = this.bA(new mx.addon.setting.BooleanSetting((String) "Assist", true, () -> this.ec.al() == AutoAnchorPage.ky));
        this.obsidian = this.bA(new mx.addon.setting.BooleanSetting((String) "Obsidian", true, () -> this.ec.al() == AutoAnchorPage.ky));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false, () -> this.ec.al() == AutoAnchorPage.ky));
        this.assistRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AssistRange", 5.0, 0.0, 6.0, 0.1, () -> this.ec.al() == AutoAnchorPage.ky).X((String) "m"));
        this.assistDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "AssistDamage", 6.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.ky).X((String) "h"));
        this.assistDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "AssistDelay", 0.1, 0.0, 1.0, 0.01, () -> this.ec.al() == AutoAnchorPage.ky).X((String) "s"));
        this.preferCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferCrystal", false, () -> this.ec.al() == AutoAnchorPage.ku));
        this.thread = this.bA(new mx.addon.setting.BooleanSetting((String) "Thread", false, () -> this.ec.al() == AutoAnchorPage.ku));
        this.lessCpu = this.bA(new mx.addon.setting.BooleanSetting((String) "LessCPU", true, () -> this.ec.al() == AutoAnchorPage.ku));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.ec.al() == AutoAnchorPage.ku));
        this.breakCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "BreakCrystal", true, () -> this.ec.al() == AutoAnchorPage.ku).B());
        this.spam = this.bA(new mx.addon.setting.BooleanSetting((String) "Spam", true, () -> this.ec.al() == AutoAnchorPage.ku).B());
        this.onlyMining = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyMining", true, () -> this.ec.al() == AutoAnchorPage.ku && this.spam.y()));
        this.fast = this.bA(new mx.addon.setting.BooleanSetting((String) "Fast", true, () -> this.ec.al() == AutoAnchorPage.ku).B());
        this.whenSpamming = this.bA(new mx.addon.setting.BooleanSetting((String) "WhenSpamming", true, () -> this.ec.al() == AutoAnchorPage.ku && this.fast.y()));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true, () -> this.ec.al() == AutoAnchorPage.ku));
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", mx.addon.module.enums.EventSide.ax, () -> this.ec.al() == AutoAnchorPage.ku));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.ec.al() == AutoAnchorPage.ku));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 100.0, 0.0, 500.0, 1.0, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "ms"));
        this.fillDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "FillDelay", 100.0, 0.0, 500.0, 1.0, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "ms"));
        this.breakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakDelay", 100.0, 0.0, 500.0, 1.0, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "ms"));
        this.spamDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "SpamDelay", 200.0, 0.0, 1000.0, 1.0, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "ms"));
        this.updateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateDelay", 200.0, 0.0, 1000.0, 1.0, () -> this.ec.al() == AutoAnchorPage.ku).X((String) "ms"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.ec.al() == AutoAnchorPage.kx).B());
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", true, () -> this.rotate.y() && this.ec.al() == AutoAnchorPage.kx).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoAnchorPage.kx));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoAnchorPage.kx));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoAnchorPage.kx));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.rotate.y() && this.yawStep.y() && this.onlyLooking.u() && this.ec.al() == AutoAnchorPage.kx));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoAnchorPage.kx));
        this.noSuicide = this.bA(new mx.addon.setting.BooleanSetting((String) "NoSuicide", true, () -> this.ec.al() == AutoAnchorPage.kv));
        this.smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", true, () -> this.ec.al() == AutoAnchorPage.kv));
        this.terrainIgnore = this.bA(new mx.addon.setting.BooleanSetting((String) "TerrainIgnore", true, () -> this.ec.al() == AutoAnchorPage.kv));
        this.prefer = this.bz(new mx.addon.setting.DoubleSetting((String) "Prefer", 7.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.kv).X((String) "dmg"));
        this.maxSelf = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxSelf", 8.0, 0.0, 36.0, 0.1, () -> this.ec.al() == AutoAnchorPage.kv).X((String) "dmg"));
        this.targetEsp = this.bB(new mx.addon.setting.EnumSetting((String) "TargetESP", AuraTargetESP.hA, () -> this.ec.al() == AutoAnchorPage.kz));
        this.targetColor = this.by(new mx.addon.setting.ColorSetting((String) "TargetColor", new Color(255, 255, 255, 250), () -> this.ec.al() == AutoAnchorPage.kz));
        this.targetOutlineColor = this.by(new mx.addon.setting.ColorSetting((String) "TargetOutlineColor", new Color(255, 255, 255, 250), () -> this.ec.al() == AutoAnchorPage.kz));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true, () -> this.ec.al() == AutoAnchorPage.kz));
        this.shrink = this.bA(new mx.addon.setting.BooleanSetting((String) "Shrink", true, () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()));
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 255), () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()).f(true));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100), () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()).f(true));
        this.sliderSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SliderSpeed", 0.2, 0.0, 1.0, 0.01, () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()));
        this.startFade = this.bz(new mx.addon.setting.DoubleSetting((String) "StartFade", 0.3, 0.0, 2.0, 0.01, () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()).X((String) "s"));
        this.fadeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.ec.al() == AutoAnchorPage.kz && this.render.u()));
        this.holdOff = this.bD(new mx.addon.setting.HoldKeybindSetting((String) "HoldOff", -1, () -> this.ec.al() == AutoAnchorPage.ku).K((String) "长按关闭"));
        this.bO = new mx.addon.math.CooldownTimer();
        this.BF = new mx.addon.math.CooldownTimer();
        this.iV = new mx.addon.math.CooldownTimer();
        this.BG = new mx.addon.math.CooldownTimer();
        this.cO = null;
        this.BL = 0.0;
        this.aU((String) "重生锚光环");
        Bj = this;
        MxAddon.e.d(new AutoAnchorRenderListener(this));
    }

    public native double uC(BlockPos anchorPos, Player target, Player predict);

    public native void uD(BlockPos pos, boolean rotate, int slot);

    @Override
    public void z() {
        this.BJ = null;
        this.BI = null;
    }

    @Override
    public String ak() {
        return this.BH != null && this.BI != null ? this.BH.getName().getString() : null;
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                int var2 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.RESPAWN_ANCHOR) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.RESPAWN_ANCHOR);
                int var3 = this.inventorySwap.u() ? mx.addon.nativebridge.NativeBridge03.Al(Blocks.GLOWSTONE) : mx.addon.nativebridge.NativeBridge03.pw(Blocks.GLOWSTONE);
                int var4 = this.inventorySwap.u() ? var2 : mx.addon.nativebridge.NativeBridge03.Aj();
                int var5 = Bh.player.getInventory().selected;
                if (mx.addon.module.Blink.FS.bb() && mx.addon.module.Blink.FS.FV.u()) {
                    this.BI = null;
                } else if (AutoCrystal.wb.bb() && AutoCrystal.ja != null) {
                    this.BI = null;
                } else if (var2 == -1) {
                    this.BI = null;
                } else if (var3 == -1) {
                    this.BI = null;
                } else if (var4 == -1) {
                    this.BI = null;
                } else if (Bh.player.isShiftKeyDown()) {
                    this.BI = null;
                } else if (this.usingPause.u() && mx.addon.nativebridge.NativeBridge02.bH()) {
                    this.BI = null;
                } else if (mx.addon.module.InteractTweaks.kn.bb() && mx.addon.module.InteractTweaks.kn.kZ()) {
                    this.BI = null;
                } else if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                    if (this.assist.u()) {
                        this.uG();
                    }
                    if (!this.thread.u()) {
                        this.uB();
                    }
                    BlockPos var6 = this.BI;
                    if (this.BI != null) {
                        if (this.breakCrystal.u()) {
                            mx.addon.support.CombatTargetUtils.DV(new BlockPos(var6), this.rotate.u(), false);
                        }
                        boolean var7 = this.spam.u() && (!this.onlyMining.u() || MxAddon.n.kW(var6));
                        if (var7) {
                            if (!this.bO.h((long) this.spamDelay.P())) {
                                return;
                            }
                            this.bO.a();
                            if (mx.addon.world.WorldUtils06.IR(var6, this.ew.O(), this.breakCrystal.u())) {
                                this.uD(var6, this.rotate.u(), var2);
                            }
                            if (!this.Br.contains(var6)) {
                                this.bO.a();
                                this.uE(var6, mx.addon.world.WorldUtils06.gz(var6), this.rotate.u(), var3);
                                this.Br.add(var6);
                            }
                            this.Br.remove(var6);
                            this.uE(var6, mx.addon.world.WorldUtils06.gz(var6), this.rotate.u(), var4);
                            if (this.fast.u() && this.whenSpamming.u()) {
                                if (this.fK() && this.onlyLooking.u()) {
                                    Direction var11 = mx.addon.world.WorldUtils06.gz(var6);
                                    Vec3 var12 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var6, var11);
                                    if (MxAddon.m.Cq(var12, this.fov.P())) {
                                        mx.addon.support.CombatTargetUtils.DQ(var6, Blocks.AIR.defaultBlockState());
                                        this.uD(var6, this.rotate.u(), var2);
                                        mx.addon.support.CombatTargetUtils.DR();
                                    }
                                } else {
                                    mx.addon.support.CombatTargetUtils.DQ(var6, Blocks.AIR.defaultBlockState());
                                    this.uD(var6, this.rotate.u(), var2);
                                    mx.addon.support.CombatTargetUtils.DR();
                                }
                            }
                        } else if (mx.addon.world.WorldUtils06.IR(var6, this.ew.O(), this.breakCrystal.u())) {
                            if (!this.bO.h((long) this.placeDelay.P())) {
                                return;
                            }
                            this.bO.a();
                            this.uD(var6, this.rotate.u(), var2);
                        } else if (mx.addon.world.WorldUtils06.py(var6) == Blocks.RESPAWN_ANCHOR) {
                            if (!this.Br.contains(var6)) {
                                if (!this.bO.h((long) this.fillDelay.P())) {
                                    return;
                                }
                                this.bO.a();
                                this.uE(var6, mx.addon.world.WorldUtils06.gz(var6), this.rotate.u(), var3);
                                this.Br.add(var6);
                            } else {
                                if (!this.bO.h((long) this.breakDelay.P())) {
                                    return;
                                }
                                this.bO.a();
                                this.Br.remove(var6);
                                this.uE(var6, mx.addon.world.WorldUtils06.gz(var6), this.rotate.u(), var4);
                                if (this.fast.u()) {
                                    if (this.fK() && this.onlyLooking.u()) {
                                        Direction var9 = mx.addon.world.WorldUtils06.gz(var6);
                                        Vec3 var10 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var6, var9);
                                        if (MxAddon.m.Cq(var10, this.fov.P())) {
                                            mx.addon.support.CombatTargetUtils.DQ(var6, Blocks.AIR.defaultBlockState());
                                            this.uD(var6, this.rotate.u(), var2);
                                            mx.addon.support.CombatTargetUtils.DR();
                                        }
                                    } else {
                                        mx.addon.support.CombatTargetUtils.DQ(var6, Blocks.AIR.defaultBlockState());
                                        this.uD(var6, this.rotate.u(), var2);
                                        mx.addon.support.CombatTargetUtils.DR();
                                    }
                                }
                            }
                        }
                        if (!this.inventorySwap.u()) {
                            this.ci(var5);
                        }
                    }
                }
            }
        }
    }

    public native BlockPos rL(BlockPos pos);

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.BI != null && this.rotate.u() && this.fK() && this.cO != null) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    static {
        NativeLoader.___(228, AutoAnchor.class);
        NativeRegistration.___228_690(AutoAnchor.class);
    }

    public native void uE(BlockPos pos, Direction side, boolean rotate, int slot);

    public static native Object uJ(char var0);
}
