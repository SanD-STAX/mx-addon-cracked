/*
 * [去混淆] 原类: a.a.a.b.a.a.h.D
 * [去混淆] 新类: mx.addon.module.AutoCrystal
 * [去混淆] 真实模块名: AutoCrystal
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoCrystal）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.accessor.EntityAccessor;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoCrystal extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting slowBreakDelay;

    public final mx.addon.setting.ColorSetting fill;

    public final mx.addon.math.CooldownTimer eY;

    public static AutoCrystal wb;

    public final mx.addon.setting.EnumSetting hand;

    double jg;

    public final mx.addon.setting.DoubleSetting timeoutDelay;

    public final mx.addon.setting.BooleanSetting preferPlayers;

    public final mx.addon.setting.BooleanSetting onBreak;

    public final mx.addon.setting.DoubleSetting minSpread;

    public final mx.addon.setting.BooleanSetting armorBreaker;

    public final mx.addon.setting.DoubleSetting progress;

    public final mx.addon.setting.DoubleSetting baseDelay;

    public final mx.addon.setting.EnumSetting autoSwap;

    public final mx.addon.setting.DoubleSetting maxDurable;

    public final mx.addon.math.CooldownTimer wd;

    public final mx.addon.setting.BooleanSetting preferAnchor;

    public final mx.addon.setting.DoubleSetting balance;

    public AutoCrystalTargetInfo xH;

    public float xK;

    public final mx.addon.math.CooldownTimer xN;

    public final Random xI;

    public final mx.addon.setting.BooleanSetting onlyProtection;

    public final mx.addon.setting.BooleanSetting idOnPlace;

    public final mx.addon.setting.BooleanSetting sync;

    public final mx.addon.setting.ColorSetting targetColor;

    public final mx.addon.setting.DoubleSetting pistonMin;

    public final mx.addon.setting.BooleanSetting terrainIgnore;

    public final mx.addon.setting.DoubleSetting timeoutMin;

    public final mx.addon.setting.DoubleSetting breakDelay;

    public final mx.addon.setting.BooleanSetting strong;

    public final mx.addon.setting.BooleanSetting eatingPause;

    public final mx.addon.setting.DoubleSetting waitTimeOut;

    public final mx.addon.setting.BooleanSetting basePlace;

    public Vec3 xF;

    public final mx.addon.setting.BooleanSetting render;

    public final mx.addon.setting.BooleanSetting wither;

    public final mx.addon.setting.BooleanSetting afterBreak;

    public final mx.addon.setting.DoubleSetting fov;

    public final mx.addon.setting.DoubleSetting maxPredictCount;

    public final mx.addon.setting.DoubleSetting noSuicide;

    public final mx.addon.setting.BooleanSetting idOnBreak;

    public float jd;

    public final mx.addon.setting.KeybindSetting pause;

    public final mx.addon.setting.BooleanSetting timeout;

    public final mx.addon.setting.BooleanSetting inventorySwap;

    public final mx.addon.setting.DoubleSetting mobRange;

    public final mx.addon.setting.DoubleSetting attackRange;

    public final mx.addon.setting.HoldKeybindSetting holdOff;

    public final mx.addon.setting.EnumSetting page;

    public final mx.addon.setting.DoubleSetting placeDelay;

    public final mx.addon.setting.DoubleSetting steps;

    public final mx.addon.setting.BooleanSetting forceApple;

    public final mx.addon.math.CooldownTimer xL;

    public final mx.addon.setting.DoubleSetting maxIdOffset;

    public final mx.addon.setting.DoubleSetting self;

    public final mx.addon.setting.DoubleSetting ew;

    public final mx.addon.setting.DoubleSetting predict;

    public final mx.addon.setting.DoubleSetting mineProgress;

    public final mx.addon.setting.DoubleSetting sequenceCount;

    public final mx.addon.setting.EnumSetting info;

    public final mx.addon.setting.DoubleSetting slowDamage;

    public final mx.addon.setting.DoubleSetting delayOffset;

    public final mx.addon.setting.DoubleSetting updateDelay;

    public final mx.addon.setting.DoubleSetting forceMin;

    public final mx.addon.setting.BooleanSetting onlyHold;

    public final mx.addon.setting.ColorSetting box;

    public final mx.addon.setting.BooleanSetting containerPause;

    public final mx.addon.setting.BooleanSetting remove;

    public final mx.addon.setting.BooleanSetting renderThread;

    public final mx.addon.setting.DoubleSetting waitHurt;

    public final mx.addon.math.CooldownTimer we;

    public final mx.addon.math.CooldownTimer iV;

    public final mx.addon.setting.DoubleSetting targetRange;

    public final mx.addon.setting.BooleanSetting forcePlace;

    public final mx.addon.setting.DoubleSetting slowPlaceDelay;

    public float xJ;

    public final mx.addon.setting.BooleanSetting ignoreMine;

    public final mx.addon.setting.DoubleSetting breakerMin;

    public final mx.addon.setting.BooleanSetting mobTargets;

    public final mx.addon.setting.BooleanSetting pushPause;

    public final mx.addon.setting.BooleanSetting antiSurround;

    public final mx.addon.math.EasingAnimator mG;

    public BlockPos xO;

    public final mx.addon.setting.BooleanSetting onlyLooking;

    public boolean xG;

    public final mx.addon.setting.BooleanSetting place;

    public final mx.addon.setting.BooleanSetting breakSetting;

    public final mx.addon.setting.BooleanSetting idPredict;

    public final mx.addon.setting.BooleanSetting predictSelf;

    public final mx.addon.setting.BooleanSetting onAdd;

    public final mx.addon.setting.BooleanSetting slowPlace;

    public volatile BlockPos iZ;

    public final mx.addon.setting.DoubleSetting lowerThan;

    public final mx.addon.setting.DoubleSetting baseBalance;

    public final mx.addon.setting.BooleanSetting yawStep;

    public LivingEntity xD;

    public final mx.addon.setting.EnumSetting targetEsp;

    public final mx.addon.math.CooldownTimer xM;

    public final mx.addon.setting.DoubleSetting switchPause;

    public final mx.addon.math.CooldownTimer wc = new mx.addon.math.CooldownTimer();

    public final mx.addon.setting.DoubleSetting chunks;

    public final mx.addon.setting.DoubleSetting lineWidth;

    public final mx.addon.setting.BooleanSetting thread;

    public Vec3 cO;

    public final mx.addon.setting.DoubleSetting wN;

    DecimalFormat dT;

    public final mx.addon.setting.DoubleSetting startFade;

    public final mx.addon.setting.BooleanSetting hQ;

    public final mx.addon.setting.BooleanSetting onlyBelow;

    public final mx.addon.setting.DoubleSetting priority;

    public final mx.addon.setting.DoubleSetting rate;

    public final mx.addon.setting.BooleanSetting otherMobs;

    public final mx.addon.setting.DoubleSetting baseMin;

    public final mx.addon.setting.DoubleSetting minAge;

    public final mx.addon.setting.BooleanSetting forceWeb;

    public final mx.addon.setting.DoubleSetting hL;

    public final mx.addon.setting.BooleanSetting lessCpu;

    public volatile Player xC;

    public static volatile BlockPos ja;

    public final mx.addon.setting.DoubleSetting idDelay;

    public final mx.addon.setting.BooleanSetting shrink;

    public final mx.addon.setting.EnumSetting swing;

    public final mx.addon.setting.DoubleSetting fadeSpeed;

    public final mx.addon.setting.BooleanSetting rotate;

    public final mx.addon.setting.DoubleSetting mobMin;

    public final mx.addon.setting.ColorSetting text;

    public final mx.addon.setting.BooleanSetting updateReset;

    public final mx.addon.setting.EnumSetting wO;

    public final mx.addon.setting.BooleanSetting warden;

    public final mx.addon.setting.BooleanSetting smart;

    public final mx.addon.setting.DoubleSetting min;

    public final mx.addon.setting.DoubleSetting hurtTime;

    public final mx.addon.setting.BooleanSetting hP;

    public final mx.addon.setting.DoubleSetting sliderSpeed;

    public final mx.addon.setting.DoubleSetting whenLower;

    public Vec3 xE;

    public final mx.addon.setting.BooleanSetting async;

    public final mx.addon.setting.ColorSetting hitColor;

    public static boolean $skidonion$1508402829;

    public native float qQ(BlockPos pos, LivingEntity player, LivingEntity predict);

    @Override
    public void M(PoseStack matrixStack) {
        if (this.renderThread.u()) {
            this.qC();
        }
        if (this.xD != null && !this.iV.e(500.0)) {
            this.qB(matrixStack, Bh.getTimer().getGameTimeDeltaPartialTick(true), this.xD, (AutoCrystalTargetESP) this.targetEsp.al());
        }
    }

    public native void re(int slot);

    @Override
    public String ak() {
        switch((AutoCrystalInfo) this.info.al()) {
            case ds:
                if (this.xD != null) {
                    return String.format((String) "%.1f, %d %s", Math.max(0.0F, this.jd), MxAddon.g.iz(), this.xD.getName().getString());
                }
                break;
            case dt:
                if (this.xD != null && this.jd > 0.0F) {
                    return this.dT.format(this.jd);
                }
                break;
            case dr:
                if (this.xD != null && this.xK >= 0.0F) {
                    return this.dT.format(this.xK);
                }
                break;
            case du:
                return String.valueOf(MxAddon.g.iz());
            case dq:
                if (this.xD != null) {
                    return this.xD.getName().getString();
                }
        }
        return null;
    }

    public native Player qL();

    static {
        NativeLoader.___(177, AutoCrystal.class);
        NativeRegistration.___177_70(AutoCrystal.class);
    }

    public native boolean qF(LivingEntity entity);

    @EventSubscribe(c = -199)
    public void C(mx.addon.event.PacketSendEvent event) {
        if (!event.q()) {
            if (event.o() instanceof ServerboundSetCarriedItemPacket) {
                this.wd.a();
            }
        }
    }

    public native float qS(Vec3 pos, LivingEntity player, LivingEntity predict);

    public native long qZ(long originalDelay, long slowDelay, BlockPos pos);

    public native boolean qP(BlockPos pos);

    @Override
    public void z() {
        ja = null;
    }

    public native boolean ra(Player player);

    public native void iV(BlockPos pos);

    public native boolean qE();

    public native int rb();

    public native boolean qW();

    public native boolean fP(Vec3 directionVec);

    public native boolean qH();

    public native Player qA();

    public native boolean jb(BlockPos pos);

    @Override
    public void bq() {
        if (this.thread.u()) {
            this.iG();
        }
    }

    @EventSubscribe
    public void iO(mx.addon.event.EntityAddedEvent event) {
        if (this.onAdd.u() && event.b() instanceof EndCrystal var3 && var3.blockPosition().equals(this.iZ) && this.qW()) {
            this.qX(var3);
        }
    }

    public native void rd(BlockPos pos);

    public native void qY();

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.rotate.u() && this.yawStep.u() && this.cO != null && this.xD != null && !this.iV.h(1000L)) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    @Override
    public void am() {
        this.xC = (Player) (this.predictSelf.u() ? (new AutoCrystalTarget(this, Bh.player)).b : Bh.player);
        if (!this.thread.u()) {
            this.iG();
        }
        if (!this.renderThread.u()) {
            this.qC();
        }
        if (this.xD != null && this.xD.isDeadOrDying()) {
            this.xD = null;
        }
    }

    public native boolean qK(AutoCrystalTargetInfo candidate, float candidateDamage, AutoCrystalTargetInfo current, float currentDamage);

    @Override
    public void v() {
        if (MxAddon.z != null) {
            MxAddon.z.D();
        }
        this.xC = null;
        ja = null;
        this.xD = null;
        this.xO = null;
        this.xM.a();
        this.wc.a();
        this.xN.a();
        this.eY.a();
        this.wd.a();
        this.we.a();
    }

    public native void qC();

    public native boolean qO(Vec3 from, Vec3 to);

    public native void iU(BlockPos pos);

    public native int rf();

    public native boolean qN(AABB boudingBox, double range);

    public native boolean qD();

    public native void ci(int slot);

    public native boolean ja(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    public native boolean qM(BlockPos pos, double range);

    public native boolean qI();

    public native boolean qX(EndCrystal entity);

    public native boolean qV();

    native void rc(int id);

    public native ArrayList qG();

    public native float qR(BlockPos pos, LivingEntity player, LivingEntity predict);

    @EventSubscribe
    public void fI(mx.addon.event.PlayerKillEvent event) {
        if (this.xH != null && this.xH.a == event.b()) {
            this.xK = this.xJ - mx.addon.nativebridge.NativeBridge02.zq(event.b());
        }
    }

    public native double qT(AutoCrystalTargetInfo target);

    public native AutoCrystalPlacement qJ(List chunk, List list, AutoCrystalTarget self);

    public void qB(PoseStack matrixStack, float partialTicks, Entity entity, AutoCrystalTargetESP mode) {
        switch(mode) {
            case kf:
                Color var5 = mx.addon.render.ColorGradientUtils.a(this.targetColor.a(), this.hitColor.a(), this.mG.a(0.0, this.wN.Q(), (mx.addon.math.EasingFunction) this.wO.al()));
                mx.addon.render.WorldRenderHelper.Dr(matrixStack, ((EntityAccessor) entity).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(entity.xOld, entity.getX(), partialTicks), mx.addon.math.GeometryUtils.h(entity.yOld, entity.getY(), partialTicks), mx.addon.math.GeometryUtils.h(entity.zOld, entity.getZ(), partialTicks))).inflate(0.0, 0.1, 0.0), var5, var5, false, true);
                break;
            case ke:
                mx.addon.render.TargetRingRenderer.on(matrixStack, entity, this.targetColor.a());
        }
    }

    public native void iG();

    public static native boolean qz(Vec3 from, Vec3 to);

    public AutoCrystal() {
        super((String) "AutoCrystal", mx.addon.module.Category.Combat);
        this.eY = new mx.addon.math.CooldownTimer();
        this.iV = new mx.addon.math.CooldownTimer();
        this.wd = new mx.addon.math.CooldownTimer();
        this.we = new mx.addon.math.CooldownTimer();
        this.page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AutoCrystalPage.fU));
        this.pause = this.bC(new mx.addon.setting.KeybindSetting((String) "Pause", -1, () -> this.page.al() == AutoCrystalPage.fU).o((String) "暂停"));
        this.holdOff = this.bD(new mx.addon.setting.HoldKeybindSetting((String) "HoldOff", -1, () -> this.page.al() == AutoCrystalPage.fU).K((String) "长按关闭"));
        this.preferAnchor = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferAnchor", true, () -> this.page.al() == AutoCrystalPage.fU).D((String) "优先锚"));
        this.onlyHold = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyHold", true, () -> this.page.al() == AutoCrystalPage.fU).D((String) "仅手持"));
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", mx.addon.module.enums.EventSide.ax, () -> this.page.al() == AutoCrystalPage.fU).ap((String) "挥手"));
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, () -> this.page.al() == AutoCrystalPage.fU).D((String) "进食暂停"));
        this.containerPause = this.bA(new mx.addon.setting.BooleanSetting((String) "ContainerPause", true, () -> this.page.al() == AutoCrystalPage.fU).D((String) "容器暂停"));
        this.pushPause = this.bA(new mx.addon.setting.BooleanSetting((String) "PushPause", true, () -> this.page.al() == AutoCrystalPage.fU).D((String) "推人暂停"));
        this.forceApple = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceApple", false, () -> this.page.al() == AutoCrystalPage.fU).B().D((String) "强制金苹果"));
        this.switchPause = this.bz(new mx.addon.setting.DoubleSetting((String) "SwitchPause", 100, 0, 1000, () -> this.page.al() == AutoCrystalPage.fU).X((String) "ms").Z((String) "切换暂停"));
        this.targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 12.0, 0.0, 20.0, () -> this.page.al() == AutoCrystalPage.fU).X((String) "m").Z((String) "目标范围"));
        this.mobTargets = this.bA(new mx.addon.setting.BooleanSetting((String) "MobTargets", false, () -> this.page.al() == AutoCrystalPage.fU).B().D((String) "生物目标"));
        this.wither = this.bA(new mx.addon.setting.BooleanSetting((String) "Wither", true, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).D((String) "锁定凋零"));
        this.warden = this.bA(new mx.addon.setting.BooleanSetting((String) "Warden", true, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).D((String) "锁定坚守者"));
        this.otherMobs = this.bA(new mx.addon.setting.BooleanSetting((String) "OtherMobs", false, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).D((String) "其他生物"));
        this.preferPlayers = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferPlayers", true, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).D((String) "优先玩家"));
        this.mobMin = this.bz(new mx.addon.setting.DoubleSetting((String) "MobMin", 5.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).X((String) "dmg").Z((String) "生物最小伤害"));
        this.mobRange = this.bz(new mx.addon.setting.DoubleSetting((String) "MobRange", 12.0, 0.0, 20.0, () -> this.page.al() == AutoCrystalPage.fU && this.mobTargets.y()).X((String) "m").Z((String) "生物范围"));
        this.updateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateDelay", 50, 0, 1000, () -> this.page.al() == AutoCrystalPage.fU).X((String) "ms").Z((String) "更新延迟"));
        this.updateReset = this.bA(new mx.addon.setting.BooleanSetting((String) "UpdateReset", false, () -> this.page.al() == AutoCrystalPage.fU).D((String) "更新重置"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == AutoCrystalPage.fY).B().D((String) "旋转"));
        this.onBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "OnBreak", false, () -> this.rotate.y() && this.page.al() == AutoCrystalPage.fY).D((String) "破坏时旋转"));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.page.al() == AutoCrystalPage.fY).D((String) "偏航步进"));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == AutoCrystalPage.fY).Z((String) "步进"));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == AutoCrystalPage.fY).D((String) "仅看向"));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 30, 0, 50, () -> this.rotate.y() && this.yawStep.u() && this.onlyLooking.u() && this.page.al() == AutoCrystalPage.fY).Z((String) "视野"));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == AutoCrystalPage.fY).Z((String) "优先级"));
        this.pistonMin = this.bz(new mx.addon.setting.DoubleSetting((String) "PistonMin", 5.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "dmg").Z((String) "活塞最小"));
        this.min = this.bz(new mx.addon.setting.DoubleSetting((String) "Min", 5.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "dmg").Z((String) "最小伤害"));
        this.self = this.bz(new mx.addon.setting.DoubleSetting((String) "Self", 12.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "dmg").Z((String) "最大自身"));
        this.balance = this.bz(new mx.addon.setting.DoubleSetting((String) "Balance", 0.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "dmg").Z((String) "平衡伤害"));
        this.rate = this.bz(new mx.addon.setting.DoubleSetting((String) "Rate", 1.2, 0.0, 10.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "x").Z((String) "伤害比率"));
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "m").Z((String) "范围"));
        this.attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "m").Z((String) "攻击范围"));
        this.hL = this.bz(new mx.addon.setting.DoubleSetting((String) "WallRange", 3.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "m").Z((String) "穿墙范围"));
        this.noSuicide = this.bz(new mx.addon.setting.DoubleSetting((String) "NoSuicide", 3.0, 0.0, 10.0, () -> this.page.al() == AutoCrystalPage.fV).X((String) "hp").Z((String) "防自杀"));
        this.smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", true, () -> this.page.al() == AutoCrystalPage.fV).D((String) "智能"));
        this.place = this.bA(new mx.addon.setting.BooleanSetting((String) "Place", true, () -> this.page.al() == AutoCrystalPage.fV).B().D((String) "放置"));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 300, 0, 1000, () -> this.page.al() == AutoCrystalPage.fV && this.place.y()).X((String) "ms").Z((String) "放置延迟"));
        this.strong = this.bA(new mx.addon.setting.BooleanSetting((String) "Strong", false, () -> this.page.al() == AutoCrystalPage.fV && this.place.y()).D((String) "忽略"));
        this.autoSwap = this.bB(new mx.addon.setting.EnumSetting((String) "AutoSwap", AutoCrystalAutoSwap.jG, () -> this.page.al() == AutoCrystalPage.fV && this.place.y()).ap((String) "自动切换"));
        this.afterBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "AfterBreak", true, () -> this.page.al() == AutoCrystalPage.fV && this.place.y()).D((String) "破坏后放置"));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true, () -> this.page.al() == AutoCrystalPage.fV).B().D((String) "破坏"));
        this.breakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakDelay", 300, 0, 1000, () -> this.page.al() == AutoCrystalPage.fV && this.breakSetting.y()).X((String) "ms").Z((String) "破坏延迟"));
        this.minAge = this.bz(new mx.addon.setting.DoubleSetting((String) "MinAge", 0, 0, 20, () -> this.page.al() == AutoCrystalPage.fV && this.breakSetting.y()).X((String) "tick").Z((String) "最小年龄"));
        this.remove = this.bA(new mx.addon.setting.BooleanSetting((String) "Remove", false, () -> this.page.al() == AutoCrystalPage.fV && this.breakSetting.y()).D((String) "移除"));
        this.onAdd = this.bA(new mx.addon.setting.BooleanSetting((String) "OnAdd", false, () -> this.page.al() == AutoCrystalPage.fV && this.breakSetting.y()).D((String) "生成时攻击"));
        this.renderThread = this.bA(new mx.addon.setting.BooleanSetting((String) "RenderThread", true, () -> this.page.al() == AutoCrystalPage.fV).D((String) "渲染线程"));
        this.info = this.bB(new mx.addon.setting.EnumSetting((String) "Info", AutoCrystalInfo.dr, () -> this.page.al() == AutoCrystalPage.ga).ap((String) "信息"));
        this.text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(-1), () -> this.page.al() == AutoCrystalPage.ga).f(true).h((String) "文字"));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true, () -> this.page.al() == AutoCrystalPage.ga).D((String) "渲染"));
        this.sync = this.bA(new mx.addon.setting.BooleanSetting((String) "Sync", true, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).D((String) "同步"));
        this.shrink = this.bA(new mx.addon.setting.BooleanSetting((String) "Shrink", true, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).D((String) "收缩"));
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 255), () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).f(true).h((String) "框体"));
        this.lineWidth = this.bz(new mx.addon.setting.DoubleSetting((String) "LineWidth", 1.5, 0.01, 3.0, 0.01, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).Z((String) "线宽"));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100), () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).f(true).h((String) "填充"));
        this.sliderSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SliderSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).Z((String) "滑动速度"));
        this.startFade = this.bz(new mx.addon.setting.DoubleSetting((String) "StartFade", 0.3, 0.0, 2.0, 0.01, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).X((String) "s").Z((String) "开始淡出"));
        this.fadeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.page.al() == AutoCrystalPage.ga && this.render.u()).Z((String) "淡出速度"));
        this.targetEsp = this.bB(new mx.addon.setting.EnumSetting((String) "TargetESP", AutoCrystalTargetESP.kf, () -> this.page.al() == AutoCrystalPage.ga).ap((String) "目标ESP"));
        this.targetColor = this.by(new mx.addon.setting.ColorSetting((String) "TargetColor", new Color(255, 255, 255, 50), () -> this.page.al() == AutoCrystalPage.ga).h((String) "目标颜色"));
        this.hitColor = this.by(new mx.addon.setting.ColorSetting((String) "HitColor", new Color(255, 255, 255, 150), () -> this.page.al() == AutoCrystalPage.ga).h((String) "击中颜色"));
        this.hand = this.bB(new mx.addon.setting.EnumSetting((String) "Hand", InteractionHand.MAIN_HAND, () -> this.page.al() == AutoCrystalPage.ga)).ap((String) "使用手");
        this.wN = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimationTime", 200.0, 0.0, 2000.0, 1.0, () -> this.page.al() == AutoCrystalPage.ga && this.targetEsp.aq(AutoCrystalTargetESP.ke)).Z((String) "动画时间"));
        this.wO = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut, () -> this.page.al() == AutoCrystalPage.ga && this.targetEsp.aq(AutoCrystalTargetESP.ke)).ap((String) "缓动"));
        this.thread = this.bA(new mx.addon.setting.BooleanSetting((String) "Thread", true, () -> this.page.al() == AutoCrystalPage.fZ).D((String) "多线程"));
        this.async = this.bA(new mx.addon.setting.BooleanSetting((String) "Async", false, () -> this.page.al() == AutoCrystalPage.fZ)).D((String) "异步").B();
        this.chunks = this.bz(new mx.addon.setting.DoubleSetting((String) "Chunks", 4.0, 1.0, 16.0, 1.0, () -> this.page.al() == AutoCrystalPage.fZ && this.async.y())).Z((String) "分块");
        this.lessCpu = this.bA(new mx.addon.setting.BooleanSetting((String) "LessCPU", false, () -> this.page.al() == AutoCrystalPage.fZ).D((String) "低CPU"));
        this.predict = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 4, 0, 10, () -> this.page.al() == AutoCrystalPage.fZ).X((String) "ticks").Z((String) "预测刻"));
        this.predictSelf = this.bA(new mx.addon.setting.BooleanSetting((String) "PredictSelf", false, () -> this.page.al() == AutoCrystalPage.fZ)).D((String) "预测自身");
        this.terrainIgnore = this.bA(new mx.addon.setting.BooleanSetting((String) "TerrainIgnore", true, () -> this.page.al() == AutoCrystalPage.fZ).D((String) "忽略地形"));
        this.ignoreMine = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreMine", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "忽略挖掘"));
        this.progress = this.bz(new mx.addon.setting.DoubleSetting((String) "Progress", 90.0, 0.0, 100.0, () -> this.page.al() == AutoCrystalPage.fW && this.ignoreMine.y()).X((String) "%").Z((String) "进度"));
        this.antiSurround = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiSurround", false, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "反包围"));
        this.whenLower = this.bz(new mx.addon.setting.DoubleSetting((String) "WhenLower", 5.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fW && this.antiSurround.y()).X((String) "dmg").Z((String) "低于时"));
        this.mineProgress = this.bz(new mx.addon.setting.DoubleSetting((String) "MineProgress", 80.0, 0.0, 100.0, 1.0, () -> this.page.al() == AutoCrystalPage.fW && this.antiSurround.y()).X((String) "%").Z((String) "挖掘进度"));
        this.timeout = this.bA(new mx.addon.setting.BooleanSetting((String) "Timeout", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "超时"));
        this.timeoutDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "TimeoutDelay", 600, 0, 2000, () -> this.page.al() == AutoCrystalPage.fW && this.timeout.y()).X((String) "ms").Z((String) "超时延迟"));
        this.timeoutMin = this.bz(new mx.addon.setting.DoubleSetting((String) "TimeoutMin", 1.5, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fW && this.timeout.y()).X((String) "dmg").Z((String) "超时最小"));
        this.slowPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "SlowPlace", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "慢速放置"));
        this.slowPlaceDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "SlowPlaceDelay", 50, 0, 2000, () -> this.page.al() == AutoCrystalPage.fW && this.slowPlace.y()).Z((String) "慢放延迟"));
        this.slowBreakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "SlowBreakDelay", 400, 0, 2000, () -> this.page.al() == AutoCrystalPage.fW && this.slowPlace.y()).Z((String) "慢破延迟"));
        this.slowDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "SlowDamage", 1.5, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fW && this.slowPlace.y()).Z((String) "慢速伤害"));
        this.onlyProtection = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyProtection", true, () -> this.page.al() == AutoCrystalPage.fW && this.slowPlace.y()).D((String) "仅保护"));
        this.delayOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "DelayOffset", 0.0, 0.0, 1000.0, 1.0, () -> this.page.al() == AutoCrystalPage.fW).Z((String) "延迟偏移"));
        this.forcePlace = this.bA(new mx.addon.setting.BooleanSetting((String) "ForcePlace", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "强制放置"));
        this.lowerThan = this.bz(new mx.addon.setting.DoubleSetting((String) "LowerThan", 7, 0, 36, () -> this.page.al() == AutoCrystalPage.fW && this.forcePlace.y()).X((String) "health").Z((String) "低于"));
        this.forceMin = this.bz(new mx.addon.setting.DoubleSetting((String) "ForceMin", 1.5, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fW && this.forcePlace.y()).X((String) "dmg").Z((String) "强制最小"));
        this.armorBreaker = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorBreaker", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "破甲"));
        this.maxDurable = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxDurable", 8, 0, 100, () -> this.page.al() == AutoCrystalPage.fW && this.armorBreaker.y()).X((String) "%").Z((String) "最大耐久"));
        this.breakerMin = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakerMin", 3.0, 0.0, 36.0, () -> this.page.al() == AutoCrystalPage.fW && this.armorBreaker.y()).X((String) "dmg").Z((String) "破甲最小"));
        this.hurtTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HurtTime", 10.0, 0.0, 10.0, 1.0, () -> this.page.al() == AutoCrystalPage.fW).Z((String) "受伤时间"));
        this.waitHurt = this.bz(new mx.addon.setting.DoubleSetting((String) "WaitHurt", 10.0, 0.0, 10.0, 1.0, () -> this.page.al() == AutoCrystalPage.fW).Z((String) "等待受伤"));
        this.waitTimeOut = this.bz(new mx.addon.setting.DoubleSetting((String) "WaitTimeOut", 500.0, 0.0, 2000.0, 10.0, () -> this.page.al() == AutoCrystalPage.fW).Z((String) "等待超时"));
        this.forceWeb = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceWeb", true, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "强制蜘蛛网"));
        this.hQ = this.bA(new mx.addon.setting.BooleanSetting((String) "AirPlace", false, () -> this.page.al() == AutoCrystalPage.fW && this.forceWeb.y()).D((String) "空中放置"));
        this.hP = this.bA(new mx.addon.setting.BooleanSetting((String) "Replace", false, () -> this.page.al() == AutoCrystalPage.fW && this.forceWeb.y()).D((String) "替换"));
        this.idPredict = this.bA(new mx.addon.setting.BooleanSetting((String) "IdPredict", false, () -> this.page.al() == AutoCrystalPage.fX).D((String) "ID预测"));
        this.sequenceCount = this.bz(new mx.addon.setting.DoubleSetting((String) "SequenceCount", 1.0, 0.0, 10.0, 1.0, () -> this.page.al() == AutoCrystalPage.fX).Z((String) "序列数量"));
        this.maxPredictCount = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxPredictCount", 1.0, 0.0, 50.0, 1.0, () -> this.page.al() == AutoCrystalPage.fX).Z((String) "最大数量"));
        this.maxIdOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxIdOffset", 1.0, 0.0, 200.0, 1.0, () -> this.page.al() == AutoCrystalPage.fX).Z((String) "最大偏移"));
        this.minSpread = this.bz(new mx.addon.setting.DoubleSetting((String) "MinSpread", 1.0, 0.0, 10.0, 1.0, () -> this.page.al() == AutoCrystalPage.fX).Z((String) "最低扩散"));
        this.idDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "IdDelay", 100, 0, 1000, () -> this.page.al() == AutoCrystalPage.fX)).Z((String) "ID延迟");
        this.idOnPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "IdOnPlace", false, () -> this.page.al() == AutoCrystalPage.fX)).D((String) "放置时");
        this.idOnBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "IdOnBreak", true, () -> this.page.al() == AutoCrystalPage.fX)).D((String) "破坏时");
        this.basePlace = this.bA(new mx.addon.setting.BooleanSetting((String) "BasePlace", false, () -> this.page.al() == AutoCrystalPage.fW).B().D((String) "基座放置"));
        this.baseMin = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseMin", 6.0, 0.0, 36.0, 0.1, () -> this.page.al() == AutoCrystalPage.fW && this.basePlace.y()).X((String) "dmg").Z((String) "基座最小"));
        this.baseBalance = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseBalance", 3.0, 0.0, 36.0, 0.1, () -> this.page.al() == AutoCrystalPage.fW && this.basePlace.y()).X((String) "dmg").Z((String) "基座平衡"));
        this.onlyBelow = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBelow", true, () -> this.page.al() == AutoCrystalPage.fW && this.basePlace.y()).D((String) "仅下方"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.al() == AutoCrystalPage.fW && this.basePlace.y()).D((String) "背包交换"));
        this.baseDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseDelay", 3000, 0, 10000, () -> this.page.al() == AutoCrystalPage.fW && this.basePlace.y()).X((String) "ms").Z((String) "基座延迟"));
        this.mG = new mx.addon.math.EasingAnimator();
        this.cO = null;
        this.jg = 0.0;
        this.xG = false;
        this.xI = new Random();
        this.xJ = 0.0F;
        this.xK = 0.0F;
        this.xL = new mx.addon.math.CooldownTimer();
        this.xM = new mx.addon.math.CooldownTimer();
        this.xN = new mx.addon.math.CooldownTimer();
        this.dT = new DecimalFormat((String) "0.0");
        this.aU((String) "自动水晶");
        wb = this;
        MxAddon.e.d(new WorldRenderListener(this));
    }

    public native void iT(BlockPos pos);

    public native double qU(Player target);

    public native boolean iZ(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    public static native Object rL(char var0);
}
