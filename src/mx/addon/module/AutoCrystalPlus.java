/*
 * [去混淆] 原类: a.a.a.b.a.a.h.p
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlus
 * [去混淆] 真实模块名: AutoCrystal+
 * [去混淆] 命名说明: sanitized from "AutoCrystal+"
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoCrystal+）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.accessor.ServerboundSetCarriedItemPacketAccessor;
import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.Entity.RemovalReason;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoCrystalPlus extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting damageRatio;

    private final mx.addon.setting.BooleanSetting enemyBurrow;

    private final mx.addon.setting.BooleanSetting placeRender;

    private Vec3 je;

    private final mx.addon.setting.DoubleSetting placeMinDamage;

    private final mx.addon.setting.BooleanSetting draw;

    private final mx.addon.setting.EnumSetting placeStyle;

    private final mx.addon.setting.DoubleSetting enemyBurrowBreakDelay;

    private final mx.addon.setting.DoubleSetting baseMin;

    private final mx.addon.setting.DoubleSetting lineWidth;

    private volatile BlockPos jb;

    private final mx.addon.setting.DoubleSetting armorThreshold;

    private volatile BlockPos iY;

    private final mx.addon.setting.EnumSetting renderMode;

    public volatile BlockPos ja;

    private final mx.addon.setting.ColorSetting fill;

    private double jg;

    private final mx.addon.setting.DoubleSetting slideSpeed;

    private final mx.addon.setting.BooleanSetting silentCrystal;

    private final mx.addon.setting.BooleanSetting enemyPop;

    private final mx.addon.setting.DoubleSetting breakDelay;

    private final mx.addon.setting.EnumSetting swing;

    private final mx.addon.setting.ColorSetting outline;

    private final mx.addon.setting.BooleanSetting checkLook;

    private boolean ji;

    private Vec3 jf;

    private final mx.addon.setting.EnumSetting predictMode;

    public final mx.addon.setting.BooleanSetting hQ;

    private final mx.addon.setting.ColorSetting placeColor;

    private int jh;

    private final mx.addon.setting.BooleanSetting baseBalance;

    private final mx.addon.setting.BooleanSetting place;

    private volatile Vec3 cO;

    private final mx.addon.setting.BooleanSetting fade;

    private final mx.addon.setting.DoubleSetting placeRange;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.DoubleSetting placeMaxSelfDamage;

    private final mx.addon.setting.DoubleSetting baseDelay;

    private final mx.addon.setting.DoubleSetting enemyBurrowPlaceDelay;

    private final mx.addon.setting.DoubleSetting placeSpeed;

    private final mx.addon.setting.DoubleSetting placeRadius;

    private final mx.addon.setting.DoubleSetting followFactor;

    private final mx.addon.setting.DoubleSetting predictTicks;

    private final mx.addon.setting.BooleanSetting suspendOnRegear;

    private final mx.addon.setting.DoubleSetting baseMax;

    private final mx.addon.setting.DoubleSetting steps;

    private volatile BlockPos iZ;

    private final mx.addon.setting.DoubleSetting fpHealth;

    private final mx.addon.setting.BooleanSetting swapBack;

    private final mx.addon.setting.BooleanSetting inhibit;

    private final mx.addon.setting.BooleanSetting yawStep;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting balance;

    private final mx.addon.setting.DoubleSetting pauseHealth;

    private final mx.addon.math.CooldownTimer iV;

    private final mx.addon.setting.BooleanSetting basePlace;

    private final mx.addon.setting.DoubleSetting breakWallRange;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.DoubleSetting breakRange;

    private volatile Player jc;

    private final mx.addon.math.CooldownTimer iX;

    private final mx.addon.setting.DoubleSetting breakMaxSelfDamage;

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.setting.BooleanSetting onlyHold;

    private final mx.addon.setting.BooleanSetting eating;

    private final mx.addon.setting.DoubleSetting enemyPopPlaceDelay;

    private final mx.addon.setting.BooleanSetting antiFriendKill;

    public final mx.addon.setting.BooleanSetting hP;

    private final mx.addon.setting.DoubleSetting surfaceHeight;

    private final mx.addon.setting.ColorSetting textColor;

    public volatile float jd;

    private final mx.addon.setting.DoubleSetting placeScale;

    private final mx.addon.setting.EnumSetting autoSwap;

    private final mx.addon.setting.EnumSetting extrapolateTicks;

    private final mx.addon.setting.DoubleSetting breakMinDamage;

    private final mx.addon.setting.DoubleSetting enemyPopBreakDelay;

    private final mx.addon.setting.BooleanSetting ignoreNakeds;

    private final mx.addon.setting.DoubleSetting priority;

    public final mx.addon.math.CooldownTimer fc;

    private final mx.addon.setting.DoubleSetting crystalRange;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private final mx.addon.setting.DoubleSetting targetRange;

    public static AutoCrystalPlus hD;

    private final mx.addon.setting.BooleanSetting render;

    private final mx.addon.math.CooldownTimer eY;

    private final mx.addon.setting.BooleanSetting antiSuicide;

    private final DecimalFormat dT;

    private final mx.addon.setting.EnumSetting instant;

    private final mx.addon.setting.EnumSetting tickMode;

    private final mx.addon.setting.BooleanSetting breakSetting;

    private final mx.addon.math.CooldownTimer iW;

    private final mx.addon.setting.BooleanSetting placeDot;

    private final mx.addon.setting.BooleanSetting onlyBelow;

    private final mx.addon.setting.BooleanSetting rotatePlace;

    private final mx.addon.setting.DoubleSetting enemyPopTime;

    private final mx.addon.setting.DoubleSetting selfPredictTicks;

    private final mx.addon.setting.BooleanSetting showDamage;

    private final mx.addon.setting.DoubleSetting maxOverride;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AutoCrystalPlusPage.fA).ap((String) "页面"));

    private final mx.addon.setting.BooleanSetting extrapolation;

    private final mx.addon.setting.DoubleSetting placeWallRange;

    private final mx.addon.setting.BooleanSetting rotateBreak;

    private final mx.addon.setting.DoubleSetting fadeSpeed;

    public static boolean $skidonion$886154809;

    @Override
    public void bq() {
    }

    public AutoCrystalPlus() {
        super((String) "AutoCrystal+", mx.addon.module.Category.Combat);
        this.targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 16.0, 0.0, 20.0, () -> this.page.al() == AutoCrystalPlusPage.fA).X((String) "m").Z((String) "目标范围"));
        this.crystalRange = this.bz(new mx.addon.setting.DoubleSetting((String) "CrystalRange", 8.0, 0.0, 12.0, () -> this.page.al() == AutoCrystalPlusPage.fA).X((String) "m").Z((String) "水晶范围"));
        this.antiFriendKill = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiFriendKill", true, () -> this.page.al() == AutoCrystalPlusPage.fA).D((String) "反队友击杀"));
        this.ignoreNakeds = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreNakeds", false, () -> this.page.al() == AutoCrystalPlusPage.fA).D((String) "忽略裸装"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == AutoCrystalPlusPage.fB).B().D((String) "旋转"));
        this.rotatePlace = this.bA(new mx.addon.setting.BooleanSetting((String) "RotatePlace", true, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y()).D((String) "放置旋转"));
        this.rotateBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "RotateBreak", true, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y()).D((String) "破坏旋转"));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y()).B().D((String) "Yaw步进"));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.3, 0.0, 1.0, 0.01, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y() && this.yawStep.y()).Z((String) "步进"));
        this.checkLook = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckLook", true, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y() && this.yawStep.y()).D((String) "视角检测"));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 30.0, 0.0, 90.0, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y() && this.yawStep.y() && this.checkLook.u()).Z((String) "视野范围"));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.page.al() == AutoCrystalPlusPage.fB && this.rotate.y() && this.yawStep.y()).Z((String) "优先级"));
        this.place = this.bA(new mx.addon.setting.BooleanSetting((String) "Place", true, () -> this.page.al() == AutoCrystalPlusPage.fC).B().D((String) "放置"));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 60.0, 0.0, 500.0, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "ms").Z((String) "放置延迟"));
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "m").Z((String) "放置范围"));
        this.placeWallRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceWallRange", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "m").Z((String) "放置穿墙范围"));
        this.placeMinDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceMinDamage", 4.5, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "hp").Z((String) "放置最小伤害"));
        this.placeMaxSelfDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceMaxSelfDamage", 12.0, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "hp").Z((String) "放置最大自伤"));
        this.damageRatio = this.bz(new mx.addon.setting.DoubleSetting((String) "DamageRatio", 1.8, 0.0, 5.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).X((String) "x").Z((String) "伤害比例"));
        this.hP = this.bA(new mx.addon.setting.BooleanSetting((String) "Replace", false, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).D((String) "替换水晶"));
        this.hQ = this.bA(new mx.addon.setting.BooleanSetting((String) "AirPlace", false, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).D((String) "空中放置"));
        this.suspendOnRegear = this.bA(new mx.addon.setting.BooleanSetting((String) "SuspendOnRegear", false, () -> this.page.al() == AutoCrystalPlusPage.fC && this.place.y()).D((String) "补给优先放置"));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true, () -> this.page.al() == AutoCrystalPlusPage.fD).B().D((String) "破坏"));
        this.breakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakDelay", 60.0, 0.0, 500.0, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).X((String) "ms").Z((String) "破坏延迟"));
        this.breakRange = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakRange", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).X((String) "m").Z((String) "破坏范围"));
        this.breakWallRange = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakWallRange", 5.0, 0.0, 6.0, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).X((String) "m").Z((String) "破坏穿墙范围"));
        this.breakMinDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakMinDamage", 3.0, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).X((String) "hp").Z((String) "破坏最小伤害"));
        this.breakMaxSelfDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakMaxSelfDamage", 12.0, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).X((String) "hp").Z((String) "破坏最大自伤"));
        this.antiSuicide = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiSuicide", true, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).D((String) "防止自杀"));
        this.onlyHold = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyHold", true, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).D((String) "仅手持"));
        this.balance = this.bA(new mx.addon.setting.BooleanSetting((String) "Balance", false, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).D((String) "平衡"));
        this.inhibit = this.bA(new mx.addon.setting.BooleanSetting((String) "Inhibit", false, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).D((String) "抑制"));
        this.instant = this.bB(new mx.addon.setting.EnumSetting((String) "Instant", AutoCrystalPlusInstant.eD, () -> this.page.al() == AutoCrystalPlusPage.fD && this.breakSetting.y()).ap((String) "立即破坏"));
        this.extrapolation = this.bA(new mx.addon.setting.BooleanSetting((String) "Extrapolation", true, () -> this.page.al() == AutoCrystalPlusPage.fE).D((String) "外推预测"));
        this.extrapolateTicks = this.bB(new mx.addon.setting.EnumSetting((String) "ExtrapolateTicks", ExtrapolateTicks.pn, () -> this.page.al() == AutoCrystalPlusPage.fE && this.extrapolation.u()).ap((String) "外推刻数"));
        this.draw = this.bA(new mx.addon.setting.BooleanSetting((String) "Draw", false, () -> this.page.al() == AutoCrystalPlusPage.fE).D((String) "显示"));
        this.fpHealth = this.bz(new mx.addon.setting.DoubleSetting((String) "FPHealth", 36.0, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fE).X((String) "hp").Z((String) "正面放置血量"));
        this.armorThreshold = this.bz(new mx.addon.setting.DoubleSetting((String) "ArmorThreshold", 100.0, 0.0, 100.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fE).X((String) "%").Z((String) "护甲阈值"));
        this.basePlace = this.bA(new mx.addon.setting.BooleanSetting((String) "BasePlace", true, () -> this.page.al() == AutoCrystalPlusPage.fF).D((String) "基座放置"));
        this.baseMin = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseMin", 6.0, 0.0, 36.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fF).X((String) "hp").Z((String) "基座最小"));
        this.baseMax = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseMax", 12.0, 0.0, 36.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fF).X((String) "hp").Z((String) "基座最大"));
        this.maxOverride = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxOverride", 8.0, 0.0, 36.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fF).X((String) "hp").Z((String) "最大覆盖"));
        this.baseBalance = this.bA(new mx.addon.setting.BooleanSetting((String) "BaseBalance", true, () -> this.page.al() == AutoCrystalPlusPage.fF).D((String) "基座平衡"));
        this.onlyBelow = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBelow", true, () -> this.page.al() == AutoCrystalPlusPage.fF).D((String) "仅下方"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.al() == AutoCrystalPlusPage.fF).D((String) "背包切换"));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", true, () -> this.page.al() == AutoCrystalPlusPage.fF).D((String) "检测挖掘"));
        this.baseDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseDelay", 3000, 0, 10000, () -> this.page.al() == AutoCrystalPlusPage.fF).X((String) "ms").Z((String) "基座延迟"));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true, () -> this.page.al() == AutoCrystalPlusPage.fH).B().D((String) "渲染"));
        this.renderMode = this.bB(new mx.addon.setting.EnumSetting((String) "RenderMode", RenderMode.kM, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).ap((String) "渲染模式"));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 0, 0, 80), () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).h((String) "填充"));
        this.outline = this.by(new mx.addon.setting.ColorSetting((String) "Outline", new Color(255, 0, 255, 255), () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).h((String) "描边"));
        this.lineWidth = this.bz(new mx.addon.setting.DoubleSetting((String) "LineWidth", 1.5, 0.0, 5.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).Z((String) "线宽"));
        this.surfaceHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "SurfaceHeight", 0.02, 0.01, 0.2, 0.01, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y() && this.renderMode.al() == RenderMode.kM).Z((String) "表面高度"));
        this.fade = this.bA(new mx.addon.setting.BooleanSetting((String) "Fade", true, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).D((String) "淡出"));
        this.fadeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeSpeed", 0.15, 0.01, 1.0, 0.01, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y() && this.fade.u()).Z((String) "淡出速度"));
        this.slideSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SlideSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).Z((String) "滑动速度"));
        this.showDamage = this.bA(new mx.addon.setting.BooleanSetting((String) "ShowDamage", true, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).D((String) "显示伤害"));
        this.textColor = this.by(new mx.addon.setting.ColorSetting((String) "TextColor", new Color(255, 255, 255, 255), () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y() && this.showDamage.u()).h((String) "文本颜色"));
        this.placeRender = this.bA(new mx.addon.setting.BooleanSetting((String) "PlaceRender", true, () -> this.page.al() == AutoCrystalPlusPage.fH).D((String) "放置渲染").B());
        this.placeStyle = this.bB(new mx.addon.setting.EnumSetting((String) "PlaceStyle", mx.addon.render.PlaceStyle.n, () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).ap((String) "放置样式"));
        this.placeColor = this.by(new mx.addon.setting.ColorSetting((String) "PlaceColor", new Color(255, 180, 50, 200), () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).h((String) "放置颜色"));
        this.placeRadius = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRadius", 0.8, 0.2, 2.5, 0.05, () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).X((String) "m").Z((String) "放置半径"));
        this.placeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceSpeed", 1.0, 0.1, 3.0, 0.05, () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).X((String) "x").Z((String) "放置速度"));
        this.placeScale = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceScale", 1.0, 0.3, 2.5, 0.05, () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).X((String) "x").Z((String) "放置缩放"));
        this.placeDot = this.bA(new mx.addon.setting.BooleanSetting((String) "PlaceDot", true, () -> this.page.al() == AutoCrystalPlusPage.fH && this.placeRender.y()).D((String) "中心点"));
        this.eating = this.bA(new mx.addon.setting.BooleanSetting((String) "Eating", true, () -> this.page.al() == AutoCrystalPlusPage.fI).D((String) "进食暂停"));
        this.pauseHealth = this.bz(new mx.addon.setting.DoubleSetting((String) "PauseHealth", 0.0, 0.0, 36.0, 0.5, () -> this.page.al() == AutoCrystalPlusPage.fI).X((String) "hp").Z((String) "血量暂停"));
        this.predictMode = this.bB(new mx.addon.setting.EnumSetting((String) "PredictMode", PredictMode.ey, () -> this.page.al() == AutoCrystalPlusPage.fG).ap((String) "预测模式"));
        this.tickMode = this.bB(new mx.addon.setting.EnumSetting((String) "TickMode", AutoCrystalPlusTickMode.gA, () -> this.page.al() == AutoCrystalPlusPage.fG && this.predictMode.al() != PredictMode.ey).ap((String) "刻数模式"));
        this.predictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 3, 1, 20, () -> this.page.al() == AutoCrystalPlusPage.fG && this.predictMode.al() != PredictMode.ey && this.tickMode.al() == AutoCrystalPlusTickMode.gB).Z((String) "预测刻数"));
        this.selfPredictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "SelfPredictTicks", 0, 0, 10, () -> this.page.al() == AutoCrystalPlusPage.fG && this.predictMode.al() != PredictMode.ey && this.tickMode.al() == AutoCrystalPlusTickMode.gB).Z((String) "自身预测刻数"));
        this.autoSwap = this.bB(new mx.addon.setting.EnumSetting((String) "AutoSwap", AutoCrystalPlusAutoSwap.kG, () -> this.page.al() == AutoCrystalPlusPage.fJ).ap((String) "自动切换"));
        this.swapBack = this.bA(new mx.addon.setting.BooleanSetting((String) "SwapBack", false, () -> this.page.al() == AutoCrystalPlusPage.fJ).D((String) "切回"));
        this.silentCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "SilentCrystal", false, () -> this.page.al() == AutoCrystalPlusPage.fJ).D((String) "静默水晶"));
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", AutoCrystalPlusSwing.hQ, () -> this.page.al() == AutoCrystalPlusPage.fJ).ap((String) "挥手模式"));
        this.enemyPop = this.bA(new mx.addon.setting.BooleanSetting((String) "EnemyPop", false, () -> this.page.al() == AutoCrystalPlusPage.fK).D((String) "敌人爆图腾加速"));
        this.enemyPopTime = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyPopTime", 30.0, 1.0, 60.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fK && this.enemyPop.u()).X((String) "s").Z((String) "加速时间"));
        this.enemyPopPlaceDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyPopPlaceDelay", 0.0, 0.0, 500.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fK && this.enemyPop.u()).X((String) "ms").Z((String) "爆图腾放置延迟"));
        this.enemyPopBreakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyPopBreakDelay", 0.0, 0.0, 500.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fK && this.enemyPop.u()).X((String) "ms").Z((String) "爆图腾破坏延迟"));
        this.enemyBurrow = this.bA(new mx.addon.setting.BooleanSetting((String) "EnemyBurrow", false, () -> this.page.al() == AutoCrystalPlusPage.fK).D((String) "敌人藏身放慢"));
        this.enemyBurrowPlaceDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyBurrowPlaceDelay", 200.0, 0.0, 1000.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fK && this.enemyBurrow.u()).X((String) "ms").Z((String) "藏身放置延迟"));
        this.enemyBurrowBreakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyBurrowBreakDelay", 200.0, 0.0, 1000.0, 1.0, () -> this.page.al() == AutoCrystalPlusPage.fK && this.enemyBurrow.u()).X((String) "ms").Z((String) "藏身破坏延迟"));
        this.eY = new mx.addon.math.CooldownTimer();
        this.fc = new mx.addon.math.CooldownTimer();
        this.iV = new mx.addon.math.CooldownTimer();
        this.iW = new mx.addon.math.CooldownTimer();
        this.iX = new mx.addon.math.CooldownTimer();
        this.dT = new DecimalFormat((String) "0.0");
        this.jd = 0.0F;
        this.cO = null;
        this.je = null;
        this.jf = null;
        this.jg = 0.0;
        this.jh = -1;
        this.ji = false;
        this.followFactor = this.bz(new mx.addon.setting.DoubleSetting((String) "FollowFactor", 4.0, 1.0, 10.0, 0.1, () -> this.page.al() == AutoCrystalPlusPage.fH && this.render.y()).Z((String) "FollowFactor"));
        this.aU((String) "自动水晶+");
        hD = this;
    }

    private native void iV(BlockPos pos);

    private native boolean jb(BlockPos pos);

    private native boolean jr();

    private native void iG();

    private native int iL();

    private native int jj(Player target);

    private native Vec3 jg(Player player);

    private native long ju();

    private native boolean jq();

    @EventSubscribe
    public void iO(mx.addon.event.EntityAddedEvent event) {
        if (!bG()) {
            if (Bh.level != null && Bh.player != null && Bh.getConnection() != null) {
                if (this.instant.al() != AutoCrystalPlusInstant.eB) {
                    if (this.breakSetting.u()) {
                        if (event.b() instanceof EndCrystal var3) {
                            if (var3.isAlive()) {
                                BlockPos var9 = this.iZ;
                                if (var9 != null && var3.blockPosition().equals(var9)) {
                                    double var4 = Bh.player.getEyePosition().distanceTo(var3.position());
                                    if (var4 > this.breakRange.O()) {
                                        return;
                                    }
                                    Bh.getConnection().send(ServerboundInteractPacket.createAttackPacket(var3, Bh.player.isShiftKeyDown()));
                                    Bh.player.resetAttackStrengthTicker();
                                    if (this.swing.al() != AutoCrystalPlusSwing.hP) {
                                        Bh.player.swing(InteractionHand.MAIN_HAND);
                                    }
                                    if (this.inhibit.u()) {
                                        Bh.level.removeEntity(var3.getId(), RemovalReason.KILLED);
                                    }
                                    this.fc.a();
                                    synchronized (this) {
                                        this.iZ = null;
                                    }
                                    BlockPos var6 = this.ja;
                                    if (var6 != null && this.instant.al() == AutoCrystalPlusInstant.eD) {
                                        this.iU(var6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native void iT(BlockPos pos);

    private native boolean js(BlockPos pos);

    @Override
    public String ak() {
        if (this.jc != null) {
            String var1 = this.jc.getName().getString();
            double var2 = Bh.player.distanceTo(this.jc);
            return String.format((String) "%.1fm, %s, %.1f", var2, var1, this.jd);
        } else {
            return null;
        }
    }

    private native void jo();

    private native boolean iJ(BlockPos pos);

    private native boolean iX();

    private native float jm(Vec3 explosionPos, Player player, Vec3 predictedPos);

    private native boolean iK(BlockPos pos);

    private native void iI(BlockPos pos);

    @EventSubscribe
    public void iw(mx.addon.event.PlayerKillEvent event) {
        if (this.enemyPop.u()) {
            if (!bG()) {
                Player var2 = event.b();
                if (var2 != null && var2 != Bh.player) {
                    if (!MxAddon.p.au(var2)) {
                        this.iX.a();
                    }
                }
            }
        }
    }

    private native float jd(Player player);

    private native boolean iP();

    private native int ji(Player target);

    private native AutoCrystalPlusPlacement jl(Player target);

    private native boolean iY(BlockPos pos);

    private native int iM();

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.rotate.u() && this.yawStep.u()) {
            if (!this.iP()) {
                Vec3 var2 = this.cO;
                Player var3 = this.jc;
                if (var2 != null && var3 != null && !this.iV.e(1000.0)) {
                    if (MxAddon.m != null && this.checkLook.u() && MxAddon.m.Cq(var2, this.fov.P())) {
                        return;
                    }
                    event.g(var2, this.steps.P(), this.priority.P());
                }
            }
        }
    }

    private native boolean iH(Player target, BlockPos pos);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            if (Bh.level != null && Bh.player != null) {
                if (this.iP()) {
                    this.jo();
                } else {
                    Player var2 = this.iR();
                    if (var2 != null && var2.isAlive()) {
                        this.jc = var2;
                        this.iG();
                        if (this.silentCrystal.u()) {
                            this.jn();
                        }
                        BlockPos var3 = this.ja;
                        if (var3 != null) {
                            this.iI(var3);
                        }
                    } else {
                        synchronized (this) {
                            this.iY = null;
                            this.ja = null;
                            this.jb = null;
                            this.cO = null;
                            this.jc = null;
                        }
                        this.jo();
                    }
                }
            }
        }
    }

    private native Player iR();

    private native boolean iS(Player player);

    @Override
    public void M(PoseStack matrixStack) {
        if (this.render.u() || this.placeRender.u()) {
            if (this.iY != null) {
                this.jf = this.iY.below().getCenter().add(0.0, -0.5, 0.0);
                this.iV.a();
            }
            if (this.fade.u()) {
                double var2 = this.iV.e(500.0) ? 0.0 : 1.0;
                this.jg = mx.addon.math.InterpolationUtils.uW(this.jg, var2, this.fadeSpeed.O() / 10.0);
            } else {
                this.jg = this.iV.e(500.0) ? 0.0 : 1.0;
            }
            if (this.jg <= 0.01) {
                this.je = null;
            } else if (this.jf != null) {
                if (this.je != null && this.slideSpeed.O() < 1.0) {
                    this.je = new Vec3(mx.addon.math.InterpolationUtils.uW(this.je.x, this.jf.x, this.slideSpeed.O() / this.followFactor.O()), mx.addon.math.InterpolationUtils.uW(this.je.y, this.jf.y, this.slideSpeed.O() / this.followFactor.O()), mx.addon.math.InterpolationUtils.uW(this.je.z, this.jf.z, this.slideSpeed.O() / this.followFactor.O()));
                } else {
                    this.je = this.jf;
                }
                if (this.render.u()) {
                    int var4 = (int) (this.fill.a().getAlpha() * this.jg);
                    int var5 = (int) (this.outline.a().getAlpha() * this.jg);
                    Color var6 = mx.addon.render.ColorGradientUtils.d(this.fill.a(), var4);
                    Color var7 = mx.addon.render.ColorGradientUtils.d(this.outline.a(), var5);
                    switch((RenderMode) this.renderMode.al()) {
                        case kM:
                            AABB var8 = new AABB(this.je.x - 0.5, this.je.y, this.je.z - 0.5, this.je.x + 0.5, this.je.y + 1.0, this.je.z + 0.5);
                            mx.addon.render.WorldRenderHelper.Ds(matrixStack, var8, var6, var7, true, true, this.lineWidth.P());
                            break;
                        case kL:
                            double var9 = this.surfaceHeight.O();
                            AABB var11 = new AABB(this.je.x - 0.5, this.je.y, this.je.z - 0.5, this.je.x + 0.5, this.je.y + var9, this.je.z + 0.5);
                            mx.addon.render.WorldRenderHelper.Ds(matrixStack, var11, var6, var7, true, true, this.lineWidth.P());
                    }
                }
                if (this.placeRender.u() && this.jg > 0.0) {
                    Vec3 var12 = this.je.add(0.0, 1.0, 0.0);
                    mx.addon.render.PlaceStyleRenderer.a((mx.addon.render.PlaceStyle) this.placeStyle.al(), matrixStack, var12, mx.addon.render.ColorGradientUtils.d(this.placeColor.a(), (int) (this.placeColor.a().getAlpha() * this.jg * 2.0)), this.placeRadius.P(), this.placeSpeed.P(), this.placeScale.P(), System.currentTimeMillis(), this.placeDot.u());
                }
                if (this.render.u() && this.showDamage.u() && this.jd > 0.0F && !this.iV.e(500.0)) {
                    int var13 = (int) (this.textColor.a().getAlpha() * this.jg);
                    Color var14 = mx.addon.render.ColorGradientUtils.d(this.textColor.a(), var13);
                    mx.addon.render.WorldRenderHelper.Di(this.dT.format(this.jd), this.je.add(0.0, 0.3, 0.0), var14);
                }
            }
        }
    }

    private native int je();

    @EventSubscribe
    public void C(mx.addon.event.PacketSendEvent event) {
        if (this.silentCrystal.u()) {
            if (Bh.player != null && Bh.getConnection() != null) {
                if (event.o() instanceof ServerboundSetCarriedItemPacket) {
                    ServerboundSetCarriedItemPacketAccessor var2 = (ServerboundSetCarriedItemPacketAccessor) event.o();
                    if (this.ji && var2.getSelectedSlot() == this.jh) {
                        return;
                    }
                    if (this.ji && var2.getSelectedSlot() == this.jh) {
                        this.ji = false;
                        this.jh = -1;
                    }
                }
            }
        }
    }

    private native long jt();

    private native boolean jc(Vec3 pos);

    private native boolean iQ();

    @Override
    public void z() {
        synchronized (this) {
            this.iY = null;
            this.iZ = null;
            this.ja = null;
            this.jc = null;
            this.jd = 0.0F;
            this.je = null;
            this.jf = null;
            this.jg = 0.0;
            this.cO = null;
            this.jb = null;
        }
        this.iX.a();
        this.jo();
    }

    static {
        NativeLoader.___(85, AutoCrystalPlus.class);
        NativeRegistration.___85_1060(AutoCrystalPlus.class);
    }

    public native float jf(Vec3 pos, Player player, Player predict);

    private native int jk();

    private native boolean fP(Vec3 targetVec);

    private native boolean jv();

    private native void jn();

    @Override
    public void v() {
        synchronized (this) {
            this.iY = null;
            this.iZ = null;
            this.ja = null;
            this.jc = null;
            this.jd = 0.0F;
            this.je = null;
            this.jf = null;
            this.jg = 0.0;
            this.cO = null;
            this.jb = null;
            this.jh = -1;
            this.ji = false;
        }
        this.iV.a();
    }

    private native boolean iN();

    private native boolean ja(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    private native boolean iW(BlockPos pos);

    public native boolean iZ(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    private native void iU(BlockPos pos);

    private native boolean jp();

    private native Vec3 jh();

    private static native Object kD(char var0);
}
