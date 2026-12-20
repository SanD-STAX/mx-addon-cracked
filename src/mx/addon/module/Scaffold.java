/*
 * [去混淆] 原类: a.a.a.b.a.a.g.p
 * [去混淆] 新类: mx.addon.module.Scaffold
 * [去混淆] 真实模块名: Scaffold
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Scaffold）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.item.BlockItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import org.lwjgl.opengl.GL11;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Scaffold extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting priority;

    public final mx.addon.setting.ColorSetting H;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting esp;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.BooleanSetting tower;

    private final mx.addon.setting.BooleanSetting packetPlace;

    private final mx.addon.setting.BooleanSetting yawStep;

    private static Vec3 nF;

    private final mx.addon.setting.BooleanSetting render;

    private final mx.addon.setting.BooleanSetting fallFlying;

    public final mx.addon.setting.DoubleSetting nG = this.bz(new mx.addon.setting.DoubleSetting((String) "KeepRotate", 1000.0, 0.0, 3000.0, 10.0));

    public final mx.addon.setting.ColorSetting nJ;

    private final mx.addon.setting.BooleanSetting fill;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.BooleanSetting rotate;

    private Vec3 nP;

    private BlockPos nQ;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.math.CooldownTimer nO;

    public final mx.addon.setting.DoubleSetting nK;

    private final mx.addon.setting.BooleanSetting box;

    private final mx.addon.setting.BooleanSetting safeWalk;

    public static Scaffold nE;

    public static boolean $skidonion$2011260565;

    static {
        NativeLoader.___(116, Scaffold.class);
        NativeRegistration.___116_30(Scaffold.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.render.u()) {
            if (this.esp.u()) {
                GL11.glEnable(3042);
                double var2 = 0.01;
                for (double var4 = 0.0; var4 < 0.8; var4 += var2) {
                    HoleSnap.oI(matrixStack, mx.addon.render.ColorGradientUtils.d(this.H.a(), (int) Math.min(this.H.a().getAlpha() * 2 / (0.8 / var2), 255.0)), var4, new Vec3(mx.addon.math.GeometryUtils.h(Bh.player.xOld, Bh.player.getX(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(Bh.player.yOld, Bh.player.getY(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(Bh.player.zOld, Bh.player.getZ(), Bh.getTimer().getGameTimeDeltaPartialTick(true))), 5);
                }
                GL11.glDisable(3042);
            }
            if (this.nQ != null) {
                Vec3 var6 = this.nQ.getCenter();
                nF = nF == null ? var6 : new Vec3(mx.addon.math.InterpolationUtils.uW(nF.x(), var6.x, this.nK.O()), mx.addon.math.InterpolationUtils.uW(nF.y(), var6.y, this.nK.O()), mx.addon.math.InterpolationUtils.uW(nF.z(), var6.z, this.nK.O()));
                mx.addon.render.WorldRenderHelper.Dr(matrixStack, new AABB(nF.add(0.5, 0.5, 0.5), nF.add(-0.5, -0.5, -0.5)), mx.addon.render.ColorGradientUtils.d(this.H.a(), this.H.a().getAlpha()), mx.addon.render.ColorGradientUtils.d(this.nJ.a(), this.nJ.a().getAlpha()), this.box.u(), this.fill.u());
            }
        }
    }

    private native boolean fK();

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        int var2 = Bh.player.getMainHandItem().getItem() instanceof BlockItem ? mx.addon.nativebridge.NativeBridge03.Af() : mx.addon.nativebridge.NativeBridge03.Ak();
        if (var2 != -1) {
            BlockPos var3 = Bh.player.blockPosition().below();
            if (mx.addon.world.WorldUtils06.IS(var3, false)) {
                int var4 = Bh.player.getInventory().selected;
                if (mx.addon.world.WorldUtils06.Jk(var3) == null) {
                    double var5 = 1000.0;
                    BlockPos var7 = null;
                    for (Direction var11 : Direction.values()) {
                        if (var11 != Direction.UP && mx.addon.world.WorldUtils06.cj(var3.relative(var11)) && (var7 == null || Bh.player.distanceToSqr(var3.relative(var11).getCenter()) < var5)) {
                            var7 = var3.relative(var11);
                            var5 = Bh.player.distanceToSqr(var3.relative(var11).getCenter());
                        }
                    }
                    if (var7 == null) {
                        return;
                    }
                    var3 = var7;
                }
                if (this.rotate.u()) {
                    Direction var12 = mx.addon.world.WorldUtils06.Jk(var3);
                    this.nP = var3.relative(var12).getCenter().add(var12.getOpposite().getNormal().getX() * 0.5, var12.getOpposite().getNormal().getY() * 0.5, var12.getOpposite().getNormal().getZ() * 0.5);
                    this.O.a();
                    if (!this.fP(this.nP)) {
                        return;
                    }
                }
                mx.addon.nativebridge.NativeBridge03.zU(var2);
                mx.addon.world.WorldUtils06.Jb(var3, false, this.packetPlace.u());
                mx.addon.nativebridge.NativeBridge03.zU(var4);
                if (this.rotate.u()) {
                    MxAddon.m.Ck();
                }
                this.nQ = var3;
                if (this.tower.u() && Bh.options.keyJump.isDown() && !mx.addon.nativebridge.NativeBridge01.V()) {
                    mx.addon.nativebridge.NativeBridge01.af(0.42);
                    mx.addon.nativebridge.NativeBridge01.ad(0.0);
                    mx.addon.nativebridge.NativeBridge01.ah(0.0);
                    if (this.nO.h(1500L)) {
                        mx.addon.nativebridge.NativeBridge01.af(-0.28);
                        this.nO.a();
                    }
                } else {
                    this.nO.a();
                }
            }
        }
    }

    public Scaffold() {
        super((String) "Scaffold", mx.addon.module.Category.Movement);
        this.tower = this.bA(new mx.addon.setting.BooleanSetting((String) "Tower", true));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", false));
        this.safeWalk = this.bA(new mx.addon.setting.BooleanSetting((String) "SafeWalk", false));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true).B());
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.rotate.y()).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.rotate.y()));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.y()));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.rotate.y() && this.yawStep.y()).B());
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.onlyLooking.y() && this.rotate.y() && this.yawStep.y()));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.rotate.y() && this.yawStep.y()));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true).B());
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 100), this.render::y));
        this.nJ = this.by(new mx.addon.setting.ColorSetting((String) "OutlineColor", new Color(255, 255, 255, 100), this.render::y));
        this.nK = this.bz(new mx.addon.setting.DoubleSetting((String) "SliderSpeed", 0.2, 0.01, 1.0, 0.01, this.render::y));
        this.esp = this.bA(new mx.addon.setting.BooleanSetting((String) "ESP", true, this.render::y));
        this.fill = this.bA(new mx.addon.setting.BooleanSetting((String) "Fill", true, this.render::y));
        this.box = this.bA(new mx.addon.setting.BooleanSetting((String) "Box", true, this.render::y));
        this.O = new mx.addon.math.CooldownTimer();
        this.nO = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动搭路");
        nE = this;
    }

    @EventSubscribe(c = -100)
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (this.safeWalk.u()) {
            SafeWalk.Ay.bX(event);
        }
    }

    private native boolean fP(Vec3 directionVec);

    @Override
    public void v() {
        nF = null;
        this.nQ = null;
    }

    @EventSubscribe
    public void mI(mx.addon.event.RotationRequestEvent event) {
        if (this.rotate.u() && !this.O.h(this.nG.Q()) && this.nP != null) {
            event.g(this.nP, this.steps.P(), this.priority.P());
        }
    }

    private static native Object mJ(char var0);
}
