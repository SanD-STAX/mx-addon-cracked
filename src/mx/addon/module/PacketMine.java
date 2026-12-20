/*
 * [去混淆] 原类: a.a.a.b.a.a.c.m
 * [去混淆] 新类: mx.addon.module.PacketMine
 * [去混淆] 真实模块名: PacketMine
 * [去混淆] 角色: Player 分类模块类（真实模块名: PacketMine）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.RotationRequestEvent;
import mx.addon.math.AnimationTimer;
import mx.addon.module.AutoAnchor;
import mx.addon.MxAddon;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketMine extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting text;

    private final mx.addon.setting.BooleanSetting unbreakableCancel;

    private final mx.addon.setting.DoubleSetting sync;

    private final mx.addon.setting.BooleanSetting hotbarSwap;

    private final mx.addon.setting.DoubleSetting startDelay;

    private final mx.addon.math.CooldownTimer Ft;

    private final mx.addon.setting.BooleanSetting instant;

    private final mx.addon.setting.BooleanSetting swing;

    private final mx.addon.setting.BooleanSetting checkDouble;

    private final mx.addon.math.CooldownTimer Fs;

    private final mx.addon.setting.DoubleSetting maxBreak;

    private final mx.addon.setting.BooleanSetting wait;

    private final mx.addon.setting.BooleanSetting checkWeb;

    private final mx.addon.setting.KeybindSetting enderChest;

    private final mx.addon.setting.DoubleSetting bypassTime;

    private final mx.addon.setting.BooleanSetting spamPlace;

    private final mx.addon.setting.EnumSetting page;

    double FA;

    private final mx.addon.setting.KeybindSetting pause;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.setting.ColorSetting doubleFill;

    public final mx.addon.setting.BooleanSetting oC;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.EnumSetting ease;

    private final mx.addon.setting.BooleanSetting switchReset;

    private final mx.addon.setting.DoubleSetting timeOut;

    private final mx.addon.setting.BooleanSetting box;

    private final mx.addon.math.CooldownTimer zr;

    private final mx.addon.setting.BooleanSetting usingPause;

    double Fz;

    private final mx.addon.setting.BooleanSetting detectProgress;

    private final mx.addon.setting.ColorSetting doubleOutline;

    int Fy;

    private final mx.addon.setting.BooleanSetting setAir;

    private final mx.addon.setting.BooleanSetting onlyCev;

    private final mx.addon.setting.EnumSetting swingSide;

    private final DecimalFormat dT;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private final mx.addon.setting.BooleanSetting fallFlying;

    private final mx.addon.setting.DoubleSetting steps;

    public static boolean Fv;

    private final mx.addon.setting.DoubleSetting expandLine;

    boolean FC;

    private final mx.addon.setting.DoubleSetting priority;

    private final AnimationTimer zy = new AnimationTimer(1000L);

    private final mx.addon.setting.BooleanSetting startRotate;

    private final mx.addon.setting.BooleanSetting waitPlace;

    public final mx.addon.setting.BooleanSetting noCollide;

    public final mx.addon.setting.DoubleSetting ew;

    private final mx.addon.setting.ColorSetting startFill;

    private final mx.addon.setting.DoubleSetting damage;

    public static PacketMine Eu;

    public static double Ew;

    private final mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting stopDelay;

    private final mx.addon.setting.DoubleSetting progress;

    private final mx.addon.setting.BooleanSetting grimDisabler;

    private final mx.addon.setting.BooleanSetting bypassGround;

    private final mx.addon.setting.ColorSetting endOutline;

    private final mx.addon.setting.DoubleSetting start;

    private final mx.addon.setting.BooleanSetting outline;

    public static boolean Fu;

    private final mx.addon.setting.BooleanSetting yawStep;

    private final mx.addon.setting.ColorSetting startOutline;

    private final mx.addon.setting.BooleanSetting farCancel;

    private final mx.addon.setting.ColorSetting endFill;

    private final mx.addon.setting.BooleanSetting checkGround;

    int FD;

    private final AnimationTimer Ex = new AnimationTimer(1000L);

    private final mx.addon.setting.BooleanSetting endSwing;

    private final mx.addon.setting.BooleanSetting mineAir;

    Runnable Fw;

    private final mx.addon.setting.BooleanSetting endRotate;

    private final mx.addon.setting.BooleanSetting afterBreak;

    Vec3 cO;

    boolean FB;

    public final mx.addon.setting.BooleanSetting EC;

    private final mx.addon.setting.BooleanSetting doubleBreak;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    boolean kM;

    private final mx.addon.setting.BooleanSetting preferWeb;

    private final mx.addon.setting.EnumSetting animation;

    BlockPos fd;

    boolean Fx;

    private final mx.addon.setting.EnumSetting timing;

    private final mx.addon.setting.BooleanSetting smart;

    private final mx.addon.setting.BooleanSetting placeRotate;

    private final mx.addon.math.CooldownTimer CL;

    private final mx.addon.setting.BooleanSetting onlyGround;

    private final mx.addon.setting.EnumSetting fadeEase;

    public final mx.addon.setting.BooleanSetting tF;

    private final mx.addon.setting.BooleanSetting preferHead;

    public final mx.addon.setting.KeybindSetting obsidian;

    int kN;

    public static BlockPos Ev;

    private final mx.addon.setting.BooleanSetting allowOffhand;

    private final mx.addon.math.CooldownTimer eY;

    public static boolean $skidonion$519981608;

    native int xt();

    native void xj(Direction side);

    native Color xB(double quad);

    @Override
    public void bs() {
        this.Fx = false;
        Fu = false;
        Fv = false;
        this.fd = null;
        Ev = null;
    }

    public static native boolean xD(BlockPos blockPos);

    @EventSubscribe(c = -200)
    public void C(PacketSendEvent event) {
        if (!bG() && !Bh.player.isCreative()) {
            if (event.o() instanceof ServerboundMovePlayerPacket) {
                if (this.bypassGround.u() && !Bh.player.isFallFlying() && this.fd != null && !this.tU(this.fd) && this.bypassTime.O() > 0.0 && Mth.sqrt((float) this.fd.getCenter().distanceToSqr(Bh.player.getEyePosition())) <= this.ew.P() + 2.0F) {
                    double var2 = this.Fz - this.bypassTime.O();
                    if (var2 <= 0.0 || this.CL.h((long) var2)) {
                        this.FC = true;
                        ((ServerboundMovePlayerPacketAccessor) event.o()).setOnGround(true);
                    }
                } else {
                    this.FC = false;
                }
            } else if (event.o() instanceof ServerboundSetCarriedItemPacket var5) {
                if (var5.getSlot() != this.kN) {
                    this.kN = var5.getSlot();
                    if (this.switchReset.u()) {
                        this.Fx = false;
                        Fu = false;
                        Fv = false;
                        this.CL.a();
                        this.zy.a();
                    }
                }
            } else if (event.o() instanceof ServerboundPlayerActionPacket var6) {
                if (var6.getAction() == Action.START_DESTROY_BLOCK) {
                    if (this.fd == null || !var6.getPos().equals(this.fd)) {
                        return;
                    }
                    if (this.grimDisabler.u()) {
                        Bh.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var6.getPos(), var6.getDirection()));
                    }
                    this.Fx = true;
                } else if (var6.getAction() == Action.STOP_DESTROY_BLOCK) {
                    if (this.fd == null || !var6.getPos().equals(this.fd)) {
                        return;
                    }
                    if (!this.instant.u() || this.FB) {
                        this.Fx = false;
                        Fu = false;
                        Fv = false;
                    }
                }
            }
        }
    }

    public native void xm(BlockPos pos);

    @Override
    public void z() {
        this.Fx = false;
        Fu = false;
        Fv = false;
        this.fd = null;
    }

    native float xA(BlockState state, ItemStack itemStack);

    public PacketMine() {
        super((String) "PacketMine", mx.addon.module.Category.Player);
        this.dT = new DecimalFormat((String) "0.0");
        this.page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", PacketMinePage.jr));
        this.stopDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "StopDelay", 50.0, 0.0, 500.0, 1.0, () -> this.page.aq(PacketMinePage.jr)));
        this.startDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "StartDelay", 200.0, 0.0, 500.0, 1.0, () -> this.page.aq(PacketMinePage.jr)));
        this.damage = this.bz(new mx.addon.setting.DoubleSetting((String) "Damage", 0.7F, 0.0, 2.0, 0.01, () -> this.page.aq(PacketMinePage.jr)));
        this.maxBreak = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxBreak", 3.0, 0.0, 20.0, 1.0, () -> this.page.aq(PacketMinePage.jr)));
        this.EC = this.bA(new mx.addon.setting.BooleanSetting((String) "1.21", false, () -> this.page.aq(PacketMinePage.jr)));
        this.noCollide = this.bA(new mx.addon.setting.BooleanSetting((String) "NoCollide", true, () -> this.page.aq(PacketMinePage.jr)));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.page.al() == PacketMinePage.jr));
        this.grimDisabler = this.bA(new mx.addon.setting.BooleanSetting((String) "GrimDisabler", false, () -> this.page.aq(PacketMinePage.jr)));
        this.instant = this.bA(new mx.addon.setting.BooleanSetting((String) "Instant", false, () -> this.page.aq(PacketMinePage.jr)));
        this.wait = this.bA(new mx.addon.setting.BooleanSetting((String) "Wait", true, () -> !this.instant.u() && this.page.aq(PacketMinePage.jr)));
        this.mineAir = this.bA(new mx.addon.setting.BooleanSetting((String) "MineAir", true, () -> this.wait.u() && !this.instant.u() && this.page.aq(PacketMinePage.jr)));
        this.hotbarSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "HotbarSwap", false, () -> this.page.aq(PacketMinePage.jr)));
        this.doubleBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleBreak", true, () -> this.page.aq(PacketMinePage.jr))).B();
        this.oC = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoSwitch", true, () -> this.page.aq(PacketMinePage.jr) && this.doubleBreak.y()));
        this.start = this.bz(new mx.addon.setting.DoubleSetting((String) "Start", 0.9F, 0.0, 2.0, 0.01, () -> this.page.aq(PacketMinePage.jr) && this.doubleBreak.y()));
        this.timeOut = this.bz(new mx.addon.setting.DoubleSetting((String) "TimeOut", 1.2F, 0.0, 2.0, 0.01, () -> this.page.aq(PacketMinePage.jr) && this.doubleBreak.y()));
        this.setAir = this.bA(new mx.addon.setting.BooleanSetting((String) "SetAir", false, () -> this.page.aq(PacketMinePage.jr)));
        this.swing = this.bA(new mx.addon.setting.BooleanSetting((String) "Swing", true, () -> this.page.aq(PacketMinePage.jr)));
        this.endSwing = this.bA(new mx.addon.setting.BooleanSetting((String) "EndSwing", false, () -> this.page.aq(PacketMinePage.jr)));
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 6.0, 3.0, 10.0, 0.1, () -> this.page.aq(PacketMinePage.jr)));
        this.swingSide = this.bB(new mx.addon.setting.EnumSetting((String) "SwingSide", mx.addon.module.enums.EventSide.ax, () -> this.page.aq(PacketMinePage.jr)));
        this.unbreakableCancel = this.bA(new mx.addon.setting.BooleanSetting((String) "UnbreakableCancel", true, () -> this.page.aq(PacketMinePage.js)));
        this.switchReset = this.bA(new mx.addon.setting.BooleanSetting((String) "SwitchReset", false, () -> this.page.aq(PacketMinePage.js)));
        this.preferWeb = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferWeb", true, () -> this.page.aq(PacketMinePage.js)));
        this.preferHead = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferHead", true, () -> this.page.aq(PacketMinePage.js)));
        this.farCancel = this.bA(new mx.addon.setting.BooleanSetting((String) "FarCancel", false, () -> this.page.aq(PacketMinePage.js)));
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true, () -> this.page.aq(PacketMinePage.js)));
        this.checkWeb = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckWeb", true, () -> this.page.aq(PacketMinePage.js)));
        this.checkGround = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckGround", true, () -> this.page.aq(PacketMinePage.js)));
        this.smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", true, () -> this.page.aq(PacketMinePage.js) && this.checkGround.u()));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", false, () -> this.page.aq(PacketMinePage.js)).B());
        this.allowOffhand = this.bA(new mx.addon.setting.BooleanSetting((String) "AllowOffhand", true, () -> this.page.aq(PacketMinePage.js) && this.usingPause.y()));
        this.bypassGround = this.bA(new mx.addon.setting.BooleanSetting((String) "BypassGround", true, () -> this.page.aq(PacketMinePage.js)));
        this.bypassTime = this.bz(new mx.addon.setting.DoubleSetting((String) "BypassTime", 400, 0, 2000, () -> this.bypassGround.u() && this.page.aq(PacketMinePage.js)));
        this.pause = this.bC(new mx.addon.setting.KeybindSetting((String) "Pause", -1, () -> this.page.aq(PacketMinePage.js)));
        this.startRotate = this.bA(new mx.addon.setting.BooleanSetting((String) "StartRotate", true, () -> this.page.aq(PacketMinePage.ju)));
        this.endRotate = this.bA(new mx.addon.setting.BooleanSetting((String) "EndRotate", false, () -> this.page.aq(PacketMinePage.ju)));
        this.sync = this.bz(new mx.addon.setting.DoubleSetting((String) "Sync", 300, 0, 1000, () -> this.page.aq(PacketMinePage.ju)));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.page.aq(PacketMinePage.ju)).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.page.aq(PacketMinePage.ju) && this.yawStep.y()));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.page.aq(PacketMinePage.ju) && this.yawStep.y()));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.page.aq(PacketMinePage.ju) && this.yawStep.y()));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.page.aq(PacketMinePage.ju) && this.yawStep.y()));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.page.aq(PacketMinePage.ju) && this.yawStep.y()));
        this.tF = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", false, () -> this.page.aq(PacketMinePage.jt)).B());
        this.onlyCev = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyCev", true, () -> this.page.aq(PacketMinePage.jt) && this.tF.y()));
        this.waitPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "WaitPlace", true, () -> this.page.aq(PacketMinePage.jt) && this.tF.y()));
        this.spamPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "SpamPlace", false, () -> this.page.aq(PacketMinePage.jt) && this.tF.y()));
        this.afterBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "AfterBreak", true, () -> this.page.aq(PacketMinePage.jt) && this.tF.y()));
        this.detectProgress = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectProgress", true, () -> this.page.aq(PacketMinePage.jt) && this.tF.y()));
        this.progress = this.bz(new mx.addon.setting.DoubleSetting((String) "Progress", 0.9F, 0.0, 1.0, 0.01, () -> this.page.aq(PacketMinePage.jt) && this.tF.y() && this.detectProgress.u()));
        this.obsidian = this.bC(new mx.addon.setting.KeybindSetting((String) "Obsidian", -1, () -> this.page.aq(PacketMinePage.jt)));
        this.enderChest = this.bC(new mx.addon.setting.KeybindSetting((String) "EnderChest", -1, () -> this.page.aq(PacketMinePage.jt)));
        this.placeRotate = this.bA(new mx.addon.setting.BooleanSetting((String) "PlaceRotate", true, () -> this.page.aq(PacketMinePage.jt)));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.page.aq(PacketMinePage.jt)));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 100, 0, 1000, () -> this.page.aq(PacketMinePage.jt)));
        this.checkDouble = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckDouble", false, () -> this.page.aq(PacketMinePage.jv)));
        this.animation = this.bB(new mx.addon.setting.EnumSetting((String) "Animation", PacketMineAnimation.J, () -> this.page.aq(PacketMinePage.jv)));
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut, () -> this.page.aq(PacketMinePage.jv)));
        this.fadeEase = this.bB(new mx.addon.setting.EnumSetting((String) "FadeEase", mx.addon.math.EasingFunction.CubicInOut, () -> this.page.aq(PacketMinePage.jv)));
        this.expandLine = this.bz(new mx.addon.setting.DoubleSetting((String) "ExpandLine", 0.0, 0.0, 1.0, () -> this.page.aq(PacketMinePage.jv)));
        this.startFill = this.by(new mx.addon.setting.ColorSetting((String) "StartFill", new Color(255, 255, 255, 100), () -> this.page.aq(PacketMinePage.jv)));
        this.startOutline = this.by(new mx.addon.setting.ColorSetting((String) "StartOutline", new Color(255, 255, 255, 100), () -> this.page.aq(PacketMinePage.jv)));
        this.endFill = this.by(new mx.addon.setting.ColorSetting((String) "EndFill", new Color(255, 255, 255, 100), () -> this.page.aq(PacketMinePage.jv)));
        this.endOutline = this.by(new mx.addon.setting.ColorSetting((String) "EndOutline", new Color(255, 255, 255, 100), () -> this.page.aq(PacketMinePage.jv)));
        this.doubleFill = this.by(new mx.addon.setting.ColorSetting((String) "DoubleFill", new Color(88, 94, 255, 100), () -> this.doubleBreak.u() && this.page.aq(PacketMinePage.jv)));
        this.doubleOutline = this.by(new mx.addon.setting.ColorSetting((String) "DoubleOutline", new Color(88, 94, 255, 100), () -> this.doubleBreak.u() && this.page.aq(PacketMinePage.jv)));
        this.text = this.bA(new mx.addon.setting.BooleanSetting((String) "Text", true, () -> this.page.aq(PacketMinePage.jv)));
        this.box = this.bA(new mx.addon.setting.BooleanSetting((String) "Box", true, () -> this.page.aq(PacketMinePage.jv)));
        this.outline = this.bA(new mx.addon.setting.BooleanSetting((String) "Outline", true, () -> this.page.aq(PacketMinePage.jv)));
        this.CL = new mx.addon.math.CooldownTimer();
        this.zr = new mx.addon.math.CooldownTimer();
        this.Fs = new mx.addon.math.CooldownTimer();
        this.bO = new mx.addon.math.CooldownTimer();
        this.eY = new mx.addon.math.CooldownTimer();
        this.Ft = new mx.addon.math.CooldownTimer();
        this.kN = -1;
        this.cO = null;
        this.Fx = false;
        this.Fy = 0;
        this.FC = false;
        this.kM = false;
        this.FD = 0;
        this.aU((String) "发包挖掘");
        Eu = this;
    }

    native Color lV(double quad);

    private native AABB xo(BlockPos pos, double ease);

    @EventSubscribe
    public void xl(mx.addon.event.BlockDestroyEvent event) {
        if (!bG()) {
            if (!Bh.player.isCreative()) {
                event.p();
                BlockPos var2 = event.E();
                if (!var2.equals(this.fd)) {
                    if (!xD(var2)) {
                        if (this.fd == null || !this.preferWeb.u() || mx.addon.world.WorldUtils06.py(this.fd) != Blocks.COBWEB) {
                            if (this.fd == null || !this.preferHead.u() || !Bh.player.isVisuallyCrawling() || !mx.addon.nativebridge.NativeBridge02.zs(true).above().equals(this.fd)) {
                                if (mx.addon.world.WorldUtils06.Jn(var2) != null) {
                                    if (!(Mth.sqrt((float) Bh.player.getEyePosition().distanceToSqr(var2.getCenter())) > this.ew.O())) {
                                        this.fd = var2;
                                        this.Fy = 0;
                                        this.Fx = false;
                                        this.FB = false;
                                        Fu = false;
                                        Fv = false;
                                        this.CL.a();
                                        this.zy.a();
                                        if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                            Direction var3 = mx.addon.world.WorldUtils06.gz(this.fd);
                                            if (this.startRotate.u()) {
                                                Vec3i var4 = var3.getNormal();
                                                if (this.fP(this.fd.getCenter().add(new Vec3(var4.getX() * 0.5, var4.getY() * 0.5, var4.getZ() * 0.5)))) {
                                                    return;
                                                }
                                            }
                                            if (this.Ft.h(this.startDelay.Q())) {
                                                if (this.swing.u()) {
                                                    mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.swingSide.al());
                                                }
                                                if (this.doubleBreak.u()) {
                                                    if (Ev == null || this.tU(Ev)) {
                                                        int var6 = this.xC(this.fd);
                                                        if (var6 == -1) {
                                                            var6 = Bh.player.getInventory().selected;
                                                        }
                                                        this.FA = this.xx(this.fd, var6, 1.0);
                                                        this.Ex.a();
                                                        this.Ex.d((long) this.FA);
                                                        this.Fs.a();
                                                        Ev = this.fd;
                                                    }
                                                    this.xj(var3);
                                                }
                                                int var5;
                                                if ((var5 = this.xC(this.fd)) == -1) {
                                                    var5 = Bh.player.getInventory().selected;
                                                }
                                                this.Fz = this.xw(this.fd, var5);
                                                bI(id -> new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, this.fd, var3, id));
                                                if (this.startRotate.u() && !this.fK()) {
                                                    MxAddon.m.Ck();
                                                }
                                                this.Ft.a();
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

    public static native double xv(BlockPos pos);

    private native void xi(BlockPos breakPos);

    private native AABB xp(BlockPos pos, double ease);

    private native boolean fK();

    @Override
    public void M(PoseStack matrixStack) {
        if (this.fd != null && Bh.level.isEmptyBlock(this.fd)) {
            Fv = true;
        }
        if (!Bh.player.isCreative()) {
            if (Ev != null) {
                if (this.tU(Ev)) {
                    Ev = null;
                    return;
                }
                if (!this.checkDouble.u() || !Ev.equals(this.fd)) {
                    this.Ex.d((long) this.FA);
                    double var2 = this.Ex.g((mx.addon.math.EasingFunction) this.ease.al());
                    if (this.box.u()) {
                        mx.addon.render.WorldRenderHelper.Dn(matrixStack, this.xo(Ev, var2), this.doubleFill.a());
                    }
                    if (this.outline.u()) {
                        mx.addon.render.WorldRenderHelper.Do(matrixStack, this.xp(Ev, var2), this.doubleOutline.a());
                    }
                }
            }
            if (this.fd != null) {
                Ew = this.CL.b() / this.Fz;
                this.zy.d((long) this.Fz);
                double var4 = this.zy.g((mx.addon.math.EasingFunction) this.ease.al());
                if (xD(this.fd)) {
                    if (this.box.u()) {
                        mx.addon.render.WorldRenderHelper.Dn(matrixStack, new AABB(this.fd), this.startFill.a());
                    }
                    if (this.outline.u()) {
                        mx.addon.render.WorldRenderHelper.Do(matrixStack, new AABB(this.fd), this.startOutline.a());
                    }
                    return;
                }
                if (this.box.u()) {
                    mx.addon.render.WorldRenderHelper.Dn(matrixStack, this.xo(this.fd, var4), this.lV(this.zy.g((mx.addon.math.EasingFunction) this.fadeEase.al())));
                }
                if (this.outline.u()) {
                    mx.addon.render.WorldRenderHelper.Do(matrixStack, this.xp(this.fd, var4), this.xB(this.zy.g((mx.addon.math.EasingFunction) this.fadeEase.al())));
                }
                if (this.text.u()) {
                    if (this.tU(this.fd)) {
                        mx.addon.render.WorldRenderHelper.Dj((String) "Waiting", this.fd.getCenter(), -1);
                    } else if ((int) this.CL.b() < this.Fz) {
                        mx.addon.render.WorldRenderHelper.Dj(this.dT.format(Ew * 100.0) + "%", this.fd.getCenter(), -1);
                    } else {
                        mx.addon.render.WorldRenderHelper.Dj((String) "100.0%", this.fd.getCenter(), -1);
                    }
                }
            } else {
                Ew = 0.0;
            }
        } else {
            Ew = 0.0;
        }
    }

    native boolean xr(BlockPos pos);

    native double xw(BlockPos pos, int slot);

    native boolean tU(BlockPos breakPos);

    native boolean xq(BlockPos pos);

    public native void xn(BlockPos pos);

    native boolean xu();

    @Override
    public String ak() {
        return Ew >= 1.0 ? (String) "Done" : this.dT.format(Ew * 100.0) + "%";
    }

    native boolean fP(Vec3 directionVec);

    static {
        NativeLoader.___(246, PacketMine.class);
        NativeRegistration.___246_770(PacketMine.class);
    }

    native float xz(BlockPos pos, BlockState state, ItemStack itemStack);

    native int pw(Block block);

    @EventSubscribe
    public void al(RotationRequestEvent event) {
        if (this.startRotate.u() && this.fK() && this.cO != null && !this.zr.e(this.sync.O())) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    native double xx(BlockPos pos, int slot, double damage);

    private native void xh();

    native void xs(int slot, int inv);

    public static native BlockPos xg();

    native float xy(BlockPos position, ItemStack itemStack);

    native int xC(BlockPos pos);

    native boolean xk();

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (this.fd != null && Bh.level.isEmptyBlock(this.fd)) {
                Fv = true;
            }
            if (Ev != null) {
                int var2 = this.xC(Ev);
                if (var2 == -1) {
                    var2 = Bh.player.getInventory().selected;
                }
                this.FA = this.xx(Ev, var2, 1.0);
                if (!this.tU(Ev) && !xD(Ev)) {
                    double var3 = this.xx(Ev, Bh.player.getInventory().selected, 1.0);
                    if (this.Fs.e(var3 * this.timeOut.O())) {
                        Ev = null;
                    }
                } else {
                    Ev = null;
                }
            }
            if (this.Fw != null && event.t()) {
                this.Fw.run();
                this.Fw = null;
            }
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (Bh.player.isDeadOrDying()) {
                    Ev = null;
                }
                this.xh();
                if (Bh.player.isCreative()) {
                    this.Fx = false;
                    Fu = false;
                    Fv = false;
                    this.Fy = 0;
                    this.fd = null;
                    Ew = 0.0;
                } else if (this.fd == null) {
                    this.Fy = 0;
                    this.Fx = false;
                    Fu = false;
                    Fv = false;
                    Ew = 0.0;
                } else {
                    int var11 = this.xC(this.fd);
                    if (var11 == -1) {
                        var11 = Bh.player.getInventory().selected;
                    }
                    this.Fz = this.xw(this.fd, var11);
                    Ew = this.CL.b() / this.Fz;
                    if (this.tU(this.fd)) {
                        this.Fy = 0;
                    }
                    if ((!(this.Fy > this.maxBreak.O() - 1.0) || !(this.maxBreak.O() > 0.0) || Fv) && (this.wait.u() || !this.tU(this.fd) || this.instant.u()) && (!this.FB || this.Fy <= 0 && !Fv)) {
                        if (xD(this.fd)) {
                            if (this.unbreakableCancel.u()) {
                                this.fd = null;
                                this.Fx = false;
                                Fu = false;
                                Fv = false;
                            }
                            this.Fy = 0;
                        } else if (Mth.sqrt((float) Bh.player.getEyePosition().distanceToSqr(this.fd.getCenter())) > this.ew.O()) {
                            if (this.farCancel.u()) {
                                this.Fx = false;
                                Fu = false;
                                Fv = false;
                                this.Fy = 0;
                                this.fd = null;
                            }
                        } else if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH() || this.allowOffhand.u() && Bh.player.getUsedItemHand() != InteractionHand.MAIN_HAND) {
                            if (!this.pause.p()) {
                                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                                    if (!this.fd.equals(AutoAnchor.Bj.BI) || !(mx.addon.world.WorldUtils06.py(xg()) instanceof RespawnAnchorBlock)) {
                                        if (this.hotbarSwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                                            if (this.tU(this.fd)) {
                                                if (this.xu()) {
                                                    for (Direction var8 : Direction.values()) {
                                                        mx.addon.support.CombatTargetUtils.DV(this.fd.relative(var8), this.placeRotate.u(), true);
                                                    }
                                                }
                                                if (this.eY.e(this.placeDelay.O()) && mx.addon.world.WorldUtils06.cj(this.fd) && Bh.screen == null) {
                                                    if (this.enderChest.p()) {
                                                        int var17 = this.pw(Blocks.ENDER_CHEST);
                                                        if (var17 != -1) {
                                                            int var23 = Bh.player.getInventory().selected;
                                                            this.xs(var17, var17);
                                                            mx.addon.world.WorldUtils06.Jb(this.fd, this.placeRotate.u(), true);
                                                            this.xs(var23, var17);
                                                            this.eY.a();
                                                        }
                                                    } else {
                                                        int var12;
                                                        if (this.obsidian.p() && (var12 = this.pw(Blocks.OBSIDIAN)) != -1) {
                                                            boolean var16 = false;
                                                            if (this.xu()) {
                                                                for (Entity var26 : (java.lang.Iterable<Entity>) (mx.addon.world.WorldUtils06.IT(new AABB(this.fd.above())))) {
                                                                    if (var26 instanceof EndCrystal) {
                                                                        var16 = true;
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            if (!var16 || this.spamPlace.u()) {
                                                                int var22 = Bh.player.getInventory().selected;
                                                                this.xs(var12, var12);
                                                                mx.addon.world.WorldUtils06.Jb(this.fd, this.placeRotate.u(), true);
                                                                this.xs(var22, var12);
                                                                this.eY.a();
                                                            }
                                                        }
                                                    }
                                                }
                                                this.Fy = 0;
                                            } else if (this.xq(this.fd.above()) && this.xu() && (this.eY.e(this.placeDelay.O()) ? (this.detectProgress.u() ? this.CL.b() / this.Fz >= this.progress.O() && this.xk() : this.xk()) : this.Fx)) {
                                                return;
                                            }
                                            if (this.waitPlace.u()) {
                                                for (Direction var27 : Direction.values()) {
                                                    if (this.fd.relative(var27).equals(mx.addon.module.AutoCrystal.ja)) {
                                                        if (mx.addon.module.AutoCrystal.wb.iZ(this.fd, false, false)) {
                                                            return;
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                            if (this.bO.h((long) this.stopDelay.O())) {
                                                if (this.Fx) {
                                                    if (this.tU(this.fd)) {
                                                        return;
                                                    }
                                                    if (this.onlyGround.u() && !Bh.player.onGround()) {
                                                        return;
                                                    }
                                                    if (this.CL.h((long) this.Fz)) {
                                                        if (this.endRotate.u() && this.fK() && this.fP(this.fd.getCenter().relative(mx.addon.world.WorldUtils06.gz(this.fd), 0.5))) {
                                                            return;
                                                        }
                                                        int var19 = Bh.player.getInventory().selected;
                                                        boolean var14;
                                                        if (this.hotbarSwap.u()) {
                                                            var14 = var11 != var19;
                                                        } else {
                                                            if (var11 < 9) {
                                                                var11 += 36;
                                                            }
                                                            var14 = var19 + 36 != var11;
                                                        }
                                                        if (var14) {
                                                            if (this.hotbarSwap.u()) {
                                                                mx.addon.nativebridge.NativeBridge03.zU(var11);
                                                            } else {
                                                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var11, var19, ClickType.SWAP, Bh.player);
                                                            }
                                                        }
                                                        int var25 = var11;
                                                        this.Fw = () -> {
                                                            if (this.endRotate.u() && this.fd != null && this.fP(this.fd.getCenter().relative(mx.addon.world.WorldUtils06.gz(this.fd), 0.5))) {
                                                                if (var14) {
                                                                    if (this.hotbarSwap.u()) {
                                                                        mx.addon.nativebridge.NativeBridge03.zU(var19);
                                                                    } else {
                                                                        Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var25, var19, ClickType.SWAP, Bh.player);
                                                                        mx.addon.nativebridge.NativeBridge02.zw();
                                                                    }
                                                                }
                                                            } else {
                                                                if (this.fd != null) {
                                                                    bI(id -> new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, this.fd, mx.addon.world.WorldUtils06.gz(this.fd), id));
                                                                }
                                                                if (this.endSwing.u()) {
                                                                    mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.swingSide.al());
                                                                }
                                                                if (var14) {
                                                                    if (this.hotbarSwap.u()) {
                                                                        mx.addon.nativebridge.NativeBridge03.zU(var19);
                                                                    } else {
                                                                        Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var25, var19, ClickType.SWAP, Bh.player);
                                                                        mx.addon.nativebridge.NativeBridge02.zw();
                                                                    }
                                                                }
                                                                this.Fy++;
                                                                this.bO.a();
                                                                this.Ft.a();
                                                                if (this.afterBreak.u() && this.fd != null && this.xu()) {
                                                                    for (Direction var7 : Direction.values()) {
                                                                        mx.addon.support.CombatTargetUtils.DV(this.fd.relative(var7), this.placeRotate.u(), true);
                                                                    }
                                                                }
                                                                if (this.setAir.u() && this.fd != null) {
                                                                    Bh.level.setBlockAndUpdate(this.fd, Blocks.AIR.defaultBlockState());
                                                                }
                                                                if (this.endRotate.u() && !this.fK()) {
                                                                    MxAddon.m.Ck();
                                                                }
                                                                Fu = true;
                                                            }
                                                        };
                                                        if (!this.EC.u()) {
                                                            this.Fw.run();
                                                            this.Fw = null;
                                                        }
                                                    }
                                                } else {
                                                    if (!this.Ft.h(this.startDelay.Q())) {
                                                        return;
                                                    }
                                                    if (!this.mineAir.u() && this.tU(this.fd)) {
                                                        return;
                                                    }
                                                    Direction var15 = mx.addon.world.WorldUtils06.gz(this.fd);
                                                    if (this.startRotate.u()) {
                                                        Vec3i var20 = var15.getNormal();
                                                        if (this.fP(this.fd.getCenter().add(new Vec3(var20.getX() * 0.5, var20.getY() * 0.5, var20.getZ() * 0.5)))) {
                                                            return;
                                                        }
                                                    }
                                                    this.CL.a();
                                                    this.zy.a();
                                                    if (this.swing.u()) {
                                                        mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.swingSide.al());
                                                    }
                                                    if (this.doubleBreak.u()) {
                                                        if (Ev == null || this.tU(Ev)) {
                                                            double var9 = this.xx(this.fd, var11, 1.0);
                                                            this.Ex.a();
                                                            this.Ex.d((long) var9);
                                                            this.Fs.a();
                                                            Ev = this.fd;
                                                        }
                                                        this.xj(var15);
                                                    }
                                                    bI(id -> new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, this.fd, var15, id));
                                                    if (this.startRotate.u() && !this.fK()) {
                                                        MxAddon.m.Ck();
                                                    }
                                                    this.Ft.a();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (this.fd.equals(Ev)) {
                            Ev = null;
                        }
                        this.Fx = false;
                        Fu = false;
                        Fv = false;
                        this.Fy = 0;
                        this.fd = null;
                    }
                }
            }
        }
    }

    private static native Object xK(char var0);
}
