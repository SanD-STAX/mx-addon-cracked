/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aq
 * [去混淆] 新类: mx.addon.module.WebCleaner
 * [去混淆] 真实模块名: WebCleaner
 * [去混淆] 角色: Combat 分类模块类（真实模块名: WebCleaner）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.awt.Color;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WebCleaner extends mx.addon.module.Module implements mx.addon.render.MinecraftHolder {

    private final mx.addon.setting.DoubleSetting wallRange;

    private final mx.addon.setting.DoubleSetting basePlaceDelay;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    double jg;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.setting.DoubleSetting maxSelfDmg;

    private final mx.addon.setting.DoubleSetting steps;

    private Vec3 xE;

    public final mx.addon.math.CooldownTimer eY;

    private final mx.addon.setting.BooleanSetting render;

    private final mx.addon.setting.DoubleSetting lineWidth;

    public Vec3 cO;

    private final mx.addon.setting.BooleanSetting onlyBurrow;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", WebCleanerPage.aM));

    private final mx.addon.math.CooldownTimer fc;

    private final mx.addon.setting.DoubleSetting placeRange;

    private Vec3 xF;

    private final mx.addon.setting.DoubleSetting yOffset;

    private final mx.addon.setting.DoubleSetting updateDelay;

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.BooleanSetting onBreak;

    List Oq;

    private final mx.addon.setting.BooleanSetting yawStep;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private final mx.addon.setting.BooleanSetting basePlace;

    private final mx.addon.setting.DoubleSetting startFade;

    private final mx.addon.setting.BooleanSetting shrink;

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.setting.BooleanSetting eatingPause;

    private final mx.addon.setting.BooleanSetting onlyGround;

    private final mx.addon.setting.EnumSetting autoSwap;

    public final mx.addon.math.CooldownTimer iV;

    private final mx.addon.setting.ColorSetting fill;

    private final mx.addon.setting.BooleanSetting rotate;

    private BlockPos Or;

    private final mx.addon.setting.EnumSetting swing;

    private final mx.addon.setting.BooleanSetting thread = this.bA(new mx.addon.setting.BooleanSetting((String) "Thread", true, () -> this.page.al() == WebCleanerPage.aM));

    private final mx.addon.setting.DoubleSetting fadeSpeed;

    public final mx.addon.math.CooldownTimer iW;

    private final mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting sliderSpeed;

    private final mx.addon.setting.ColorSetting box;

    public BlockPos ja;

    private final mx.addon.setting.DoubleSetting breakDelay;

    public static WebCleaner Om;

    public static boolean $skidonion$1244120572;

    public native List DJ(Player player);

    private native boolean ja(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    static {
        NativeLoader.___(348, WebCleaner.class);
        NativeRegistration.___348_90(WebCleaner.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!this.thread.u()) {
            this.am();
        }
        this.DP(matrixStack);
    }

    public native boolean DO(BlockPos explosionCenter, BlockPos targetBlock, float power);

    @Override
    public void am() {
        if (this.Or != null) {
            BlockPos var4 = this.Or;
            this.Or = null;
            if (this.iA(Bh.player)) {
                this.iT(var4);
            }
        } else if (!this.iA(Bh.player)) {
            this.cO = null;
            this.ja = null;
        } else if (!this.onlyBurrow.u() || mx.addon.nativebridge.NativeBridge02.zn()) {
            if (!this.onlyGround.u() || Bh.player.onGround()) {
                if (!this.eatingPause.u() || !Bh.player.isUsingItem()) {
                    if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                        if (this.bO.e((long) this.updateDelay.O())) {
                            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                this.bO.a();
                                this.Oq = this.DJ(Bh.player);
                                if (!this.Oq.isEmpty()) {
                                    for (BlockPos var2 : (java.lang.Iterable<BlockPos>) (mx.addon.world.WorldUtils06.Jw((float) this.placeRange.O() + 1.0F))) {
                                        if (!this.iA(Bh.player)) {
                                            this.Oq.clear();
                                            return;
                                        }
                                        if (!this.qP(var2) && !(Bh.player.getEyePosition().distanceTo(var2.getCenter().add(0.0, -0.5, 0.0)) > this.placeRange.O()) && this.jb(var2.below()) && this.iZ(var2, true, false) && this.DO(var2, (BlockPos) this.Oq.get(0), 6.0F)) {
                                            float var3 = mx.addon.math.ExplosionPredictor.lG(var2.getCenter(), Bh.player, Bh.player, 6.0F);
                                            if (!(var3 > this.maxSelfDmg.O())) {
                                                this.iI(var2);
                                            }
                                        }
                                    }
                                    this.Oq.clear();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    native boolean DK(BlockPos pos, Entity target);

    private native boolean fP(Vec3 directionVec);

    @Override
    public void z() {
        if (this.Oq != null) {
            this.Oq.clear();
        }
        this.Or = null;
        this.ja = null;
        this.cO = null;
    }

    private native void ci(int slot);

    private native void DN(int slot);

    private void DP(PoseStack matrixStack) {
        if (this.ja != null) {
            this.xE = this.ja.getCenter();
        }
        if (this.xE != null) {
            if (this.fadeSpeed.O() >= 1.0) {
                this.jg = this.iV.e((long) (this.startFade.O() * 1000.0)) ? 0.0 : 0.5;
            } else {
                this.jg = mx.addon.math.InterpolationUtils.uW(this.jg, this.iV.e((long) (this.startFade.O() * 1000.0)) ? 0.0 : 0.5, this.fadeSpeed.O() / 10.0);
            }
            if (this.jg == 0.0) {
                this.xF = null;
            } else {
                if (this.xF != null && !(this.sliderSpeed.O() >= 1.0)) {
                    this.xF = new Vec3(mx.addon.math.InterpolationUtils.uW(this.xF.x, this.xE.x, this.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(this.xF.y, this.xE.y, this.sliderSpeed.O() / 10.0), mx.addon.math.InterpolationUtils.uW(this.xF.z, this.xE.z, this.sliderSpeed.O() / 10.0));
                } else {
                    this.xF = this.xE;
                }
                if (this.render.u()) {
                    AABB var2 = new AABB(this.xF, this.xF);
                    if (this.shrink.u()) {
                        var2 = var2.inflate(this.jg);
                    } else {
                        var2 = var2.inflate(0.5);
                    }
                    if (this.fill.f) {
                        mx.addon.render.WorldRenderHelper.Dn(matrixStack, var2, mx.addon.render.ColorGradientUtils.d(this.fill.a(), (int) (this.fill.a().getAlpha() * this.jg * 2.0)));
                    }
                    if (this.box.f) {
                        mx.addon.render.WorldRenderHelper.Dp(matrixStack, var2, mx.addon.render.ColorGradientUtils.d(this.box.a(), (int) (this.box.a().getAlpha() * this.jg * 2.0)), this.lineWidth.P());
                    }
                }
            }
        }
    }

    @Override
    public String ak() {
        return this.ja != null ? (String) "Working" : null;
    }

    private native void iT(BlockPos pos);

    private native boolean qV();

    public WebCleaner() {
        super((String) "WebCleaner", mx.addon.module.Category.Combat);
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, () -> this.page.al() == WebCleanerPage.aM));
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", false, () -> this.page.al() == WebCleanerPage.aM));
        this.onlyBurrow = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBurrow", true, () -> this.page.al() == WebCleanerPage.aM));
        this.basePlace = this.bA(new mx.addon.setting.BooleanSetting((String) "BasePlace", false, () -> this.page.al() == WebCleanerPage.aM).B());
        this.basePlaceDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BasePlaceDelay", 300, 0, 1000, () -> this.page.al() == WebCleanerPage.aM && this.basePlace.y()).X((String) "ms"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.al() == WebCleanerPage.aM && this.basePlace.y()));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false, () -> this.page.al() == WebCleanerPage.aM && this.basePlace.y()));
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 1.0, 10.0, () -> this.page.al() == WebCleanerPage.aM).X((String) "m"));
        this.wallRange = this.bz(new mx.addon.setting.DoubleSetting((String) "WallRange", 5.0, 0.0, 6.0, () -> this.page.al() == WebCleanerPage.aM).X((String) "m"));
        this.maxSelfDmg = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxSelfDMG", 8.0, 0.0, 36.0, () -> this.page.al() == WebCleanerPage.aM));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 300, 0, 1000, () -> this.page.al() == WebCleanerPage.aM).X((String) "ms"));
        this.breakDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakDelay", 300, 0, 1000, () -> this.page.al() == WebCleanerPage.aM).X((String) "ms"));
        this.updateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateDelay", 10, 0, 1000, () -> this.page.al() == WebCleanerPage.aM).X((String) "ms"));
        this.autoSwap = this.bB(new mx.addon.setting.EnumSetting((String) "AutoSwap", AutoSwap.mE, () -> this.page.al() == WebCleanerPage.aM));
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", mx.addon.module.enums.EventSide.ax, () -> this.page.al() == WebCleanerPage.aM));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == WebCleanerPage.aN).B());
        this.onBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "OnBreak", false, () -> this.rotate.y() && this.page.al() == WebCleanerPage.aN));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.05, 0.0, 1.0, 0.01, () -> this.rotate.y() && this.onBreak.u() && this.page.al() == WebCleanerPage.aN));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.page.al() == WebCleanerPage.aN));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == WebCleanerPage.aN));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == WebCleanerPage.aN));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 30, 0, 50, () -> this.rotate.y() && this.yawStep.u() && this.onlyLooking.u() && this.page.al() == WebCleanerPage.aN));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.rotate.y() && this.yawStep.u() && this.page.al() == WebCleanerPage.aN));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true, () -> this.page.al() == WebCleanerPage.aO));
        this.shrink = this.bA(new mx.addon.setting.BooleanSetting((String) "Shrink", true, () -> this.page.al() == WebCleanerPage.aO && this.render.u()));
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 255), () -> this.page.al() == WebCleanerPage.aO && this.render.u()).f(true));
        this.lineWidth = this.bz(new mx.addon.setting.DoubleSetting((String) "LineWidth", 1.5, 0.01, 3.0, 0.01, () -> this.page.al() == WebCleanerPage.aO && this.render.u()));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100), () -> this.page.al() == WebCleanerPage.aO && this.render.u()).f(true));
        this.sliderSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SliderSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.page.al() == WebCleanerPage.aO && this.render.u()));
        this.startFade = this.bz(new mx.addon.setting.DoubleSetting((String) "StartFade", 0.3, 0.0, 2.0, 0.01, () -> this.page.al() == WebCleanerPage.aO && this.render.u()).X((String) "s"));
        this.fadeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeSpeed", 0.2, 0.01, 1.0, 0.01, () -> this.page.al() == WebCleanerPage.aO && this.render.u()));
        this.iW = new mx.addon.math.CooldownTimer();
        this.eY = new mx.addon.math.CooldownTimer();
        this.bO = new mx.addon.math.CooldownTimer();
        this.fc = new mx.addon.math.CooldownTimer();
        this.iV = new mx.addon.math.CooldownTimer();
        this.cO = null;
        this.jg = 0.0;
        this.Or = null;
        this.aU((String) "蜘蛛网清理");
        Om = this;
    }

    public native void iV(BlockPos pos);

    private native void iI(BlockPos pos);

    private native boolean jb(BlockPos pos);

    public native boolean qP(BlockPos pos);

    private native int DM();

    private native boolean DL(BlockPos pos);

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.rotate.u() && this.yawStep.u() && this.cO != null) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    private native void iU(BlockPos pos);

    private native int rb();

    public native boolean iZ(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem);

    private native boolean iA(Player player);

    @Override
    public void bq() {
        if (this.thread.u()) {
            this.am();
        }
    }

    private static native Object DQ(char var0);
}
