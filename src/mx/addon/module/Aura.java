/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aP
 * [去混淆] 新类: mx.addon.module.Aura
 * [去混淆] 真实模块名: Aura
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Aura）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.EntityAccessor;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Aura extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting outlineColor;

    private final mx.addon.setting.EnumSetting timing;

    private final mx.addon.setting.DoubleSetting hurtTime;

    private final mx.addon.setting.EnumSetting filter;

    private final mx.addon.setting.DoubleSetting targetRange;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.BooleanSetting villagers;

    private final mx.addon.setting.ColorSetting hitColor;

    private final mx.addon.setting.BooleanSetting mobs;

    private final mx.addon.setting.BooleanSetting players;

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.BooleanSetting armorLow;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting weaponOnly;

    private final mx.addon.math.CooldownTimer Wp;

    private final mx.addon.setting.EnumSetting targetEsp;

    private final mx.addon.setting.ColorSetting color;

    private final mx.addon.setting.BooleanSetting whileUsing;

    public Vec3 cO;

    private final mx.addon.setting.BooleanSetting yawStep;

    private final mx.addon.setting.BooleanSetting reset;

    private final mx.addon.setting.DoubleSetting animationTime;

    private final mx.addon.setting.BooleanSetting slimes;

    private final mx.addon.setting.DoubleSetting attackPackets;

    public final mx.addon.setting.DoubleSetting ew;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.setting.EnumSetting cooldownMode;

    private final mx.addon.setting.BooleanSetting fallFlying;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AuraPage.nj));

    private final mx.addon.setting.DoubleSetting wallRange;

    public static Aura Wj;

    public static Entity Lm;

    private final mx.addon.setting.BooleanSetting animals;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.setting.EnumSetting ease;

    private final mx.addon.setting.EnumSetting swing;

    private final mx.addon.math.EasingAnimator mG;

    private final mx.addon.setting.ColorSetting hitOutlineColor;

    private final mx.addon.setting.DoubleSetting steps;

    public static boolean $skidonion$746467;

    public Aura() {
        super((String) "Aura", mx.addon.module.Category.Combat);
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 6.0, 0.1F, 7.0, () -> this.ec.al() == AuraPage.nj));
        this.targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 8.0, 0.1F, 14.0, () -> this.ec.al() == AuraPage.nj));
        this.cooldownMode = this.bB(new mx.addon.setting.EnumSetting((String) "CooldownMode", CooldownMode.F, () -> this.ec.al() == AuraPage.nj));
        this.reset = this.bA(new mx.addon.setting.BooleanSetting((String) "Reset", true, () -> this.ec.al() == AuraPage.nj && this.cooldownMode.aq(CooldownMode.F)));
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", mx.addon.module.enums.EventSide.ax, () -> this.ec.al() == AuraPage.nj));
        this.hurtTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HurtTime", 10.0, 0.0, 10.0, 1.0, () -> this.ec.al() == AuraPage.nj));
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 1.1F, 0.0, 1.2F, 0.01, () -> this.ec.al() == AuraPage.nj));
        this.attackPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackPackets", 1.0, 1.0, 20.0, 1.0, () -> this.ec.al() == AuraPage.nj).X((String) "个").Z((String) "攻击包数"));
        this.wallRange = this.bz(new mx.addon.setting.DoubleSetting((String) "WallRange", 6.0, 0.1F, 7.0, () -> this.ec.al() == AuraPage.nj));
        this.whileUsing = this.bA(new mx.addon.setting.BooleanSetting((String) "WhileUsing", true, () -> this.ec.al() == AuraPage.nj));
        this.weaponOnly = this.bA(new mx.addon.setting.BooleanSetting((String) "WeaponOnly", true, () -> this.ec.al() == AuraPage.nj));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.ec.al() == AuraPage.nj));
        this.players = this.bA(new mx.addon.setting.BooleanSetting((String) "Players", true, () -> this.ec.al() == AuraPage.nl).B());
        this.armorLow = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorLow", true, () -> this.ec.al() == AuraPage.nl && this.players.y()));
        this.mobs = this.bA(new mx.addon.setting.BooleanSetting((String) "Mobs", true, () -> this.ec.al() == AuraPage.nl));
        this.animals = this.bA(new mx.addon.setting.BooleanSetting((String) "Animals", true, () -> this.ec.al() == AuraPage.nl));
        this.villagers = this.bA(new mx.addon.setting.BooleanSetting((String) "Villagers", true, () -> this.ec.al() == AuraPage.nl));
        this.slimes = this.bA(new mx.addon.setting.BooleanSetting((String) "Slimes", true, () -> this.ec.al() == AuraPage.nl));
        this.filter = this.bB(new mx.addon.setting.EnumSetting((String) "Filter", AuraFilter.ng, () -> this.ec.al() == AuraPage.nl));
        this.targetEsp = this.bB(new mx.addon.setting.EnumSetting((String) "TargetESP", AuraTargetESP.hy, () -> this.ec.al() == AuraPage.nm));
        this.animationTime = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimationTime", 200.0, 0.0, 2000.0, 1.0, () -> this.ec.al() == AuraPage.nm));
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut, () -> this.ec.al() == AuraPage.nm));
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 50), () -> this.ec.al() == AuraPage.nm));
        this.outlineColor = this.by(new mx.addon.setting.ColorSetting((String) "OutlineColor", new Color(255, 255, 255, 50), () -> this.ec.al() == AuraPage.nm));
        this.hitColor = this.by(new mx.addon.setting.ColorSetting((String) "HitColor", new Color(255, 255, 255, 150), () -> this.ec.al() == AuraPage.nm));
        this.hitOutlineColor = this.by(new mx.addon.setting.ColorSetting((String) "HitOutlineColor", new Color(255, 255, 255, 150), () -> this.ec.al() == AuraPage.nm));
        this.mG = new mx.addon.math.EasingAnimator();
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.ec.al() == AuraPage.nk));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.ec.al() == AuraPage.nk).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AuraPage.nk));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, () -> this.ec.al() == AuraPage.nk && this.yawStep.y()));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.ec.al() == AuraPage.nk && this.yawStep.y()));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.onlyLooking.u() && this.ec.al() == AuraPage.nk && this.yawStep.y()));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.ec.al() == AuraPage.nk && this.yawStep.y()));
        this.Wp = new mx.addon.math.CooldownTimer();
        this.cO = null;
        this.aU((String) "杀戮光环");
        Wj = this;
    }

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (Lm != null && this.rotate.u() && this.fK()) {
            this.cO = this.mW(Lm);
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    private native Vec3 mW(Entity entity);

    static {
        NativeLoader.___(460, Aura.class);
        NativeRegistration.___460_100(Aura.class);
    }

    private native boolean DU(Entity entity);

    @Override
    public String ak() {
        return Lm == null ? null : Lm.getName().getString();
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (Lm != null) {
            this.JT(matrixStack, Bh.getTimer().getGameTimeDeltaPartialTick(true), Lm, (AuraTargetESP) this.targetEsp.al());
        }
    }

    public static native float JS();

    public native boolean fP(Vec3 directionVec);

    private native boolean JU();

    private native void JV();

    public native Entity JW(double range);

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (this.weaponOnly.u() && !mx.addon.nativebridge.NativeBridge02.zl(Bh.player)) {
                    Lm = null;
                } else if (this.whileUsing.u() && !this.weaponOnly.u() && mx.addon.module.MaceSpoof.qS.bb() && mx.addon.module.MaceSpoof.qS.qT.u() && Bh.player.getMainHandItem().get(DataComponents.FOOD) == null && !mx.addon.nativebridge.NativeBridge02.zl(Bh.player)) {
                    Lm = null;
                } else {
                    Lm = this.JW(this.ew.P());
                    if (Lm == null) {
                        Lm = this.JW(this.targetRange.P());
                    } else {
                        this.JV();
                    }
                }
            }
        }
    }

    @EventSubscribe
    public void la(mx.addon.event.PacketSendEvent event) {
        Packet var2;
        if (this.reset.u() && ((var2 = event.o()) instanceof ServerboundSwingPacket || var2 instanceof ServerboundInteractPacket && Criticals.BZ((ServerboundInteractPacket) var2) == ActionType.ATTACK)) {
            this.Wp.a();
        }
    }

    private native boolean fK();

    public static void JR(PoseStack stack, float partialTicks, Entity entity, Color color, Color outlineColor, AuraTargetESP mode) {
        switch(mode) {
            case hA:
                mx.addon.render.WorldRenderHelper.Dr(stack, ((EntityAccessor) entity).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(entity.xOld, entity.getX(), partialTicks), mx.addon.math.GeometryUtils.h(entity.yOld, entity.getY(), partialTicks), mx.addon.math.GeometryUtils.h(entity.zOld, entity.getZ(), partialTicks))).inflate(0.0, 0.1, 0.0), color, outlineColor, false, true);
                break;
            case hB:
                mx.addon.render.WorldRenderHelper.Dr(stack, ((EntityAccessor) entity).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(entity.xOld, entity.getX(), partialTicks), mx.addon.math.GeometryUtils.h(entity.yOld, entity.getY(), partialTicks), mx.addon.math.GeometryUtils.h(entity.zOld, entity.getZ(), partialTicks))).inflate(0.0, 0.1, 0.0), color, outlineColor, true, true);
                break;
            case hz:
                mx.addon.render.TargetRingRenderer.on(stack, entity, color);
                break;
            case hC:
                mx.addon.render.WorldRenderHelper.Dy(stack, Lm, color);
        }
    }

    public void JT(PoseStack stack, float partialTicks, Entity entity, AuraTargetESP mode) {
        switch(mode) {
            case hA:
                mx.addon.render.WorldRenderHelper.Dr(stack, ((EntityAccessor) entity).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(entity.xOld, entity.getX(), partialTicks), mx.addon.math.GeometryUtils.h(entity.yOld, entity.getY(), partialTicks), mx.addon.math.GeometryUtils.h(entity.zOld, entity.getZ(), partialTicks))).inflate(0.0, 0.1, 0.0), mx.addon.render.ColorGradientUtils.a(this.color.a(), this.hitColor.a(), this.mG.a(0.0, this.animationTime.Q(), (mx.addon.math.EasingFunction) this.ease.al())), mx.addon.render.ColorGradientUtils.a(this.outlineColor.a(), this.hitOutlineColor.a(), this.mG.a(0.0, this.animationTime.Q(), (mx.addon.math.EasingFunction) this.ease.al())), false, true);
                break;
            case hB:
                mx.addon.render.WorldRenderHelper.Dr(stack, ((EntityAccessor) entity).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(entity.xOld, entity.getX(), partialTicks), mx.addon.math.GeometryUtils.h(entity.yOld, entity.getY(), partialTicks), mx.addon.math.GeometryUtils.h(entity.zOld, entity.getZ(), partialTicks))).inflate(0.0, 0.1, 0.0), mx.addon.render.ColorGradientUtils.a(this.color.a(), this.hitColor.a(), this.mG.a(0.0, this.animationTime.Q(), (mx.addon.math.EasingFunction) this.ease.al())), mx.addon.render.ColorGradientUtils.a(this.outlineColor.a(), this.hitOutlineColor.a(), this.mG.a(0.0, this.animationTime.Q(), (mx.addon.math.EasingFunction) this.ease.al())), true, true);
                break;
            case hz:
                mx.addon.render.TargetRingRenderer.on(stack, entity, this.color.a());
                break;
            case hC:
                mx.addon.render.WorldRenderHelper.Dy(stack, Lm, this.color.a());
        }
    }

    private static native Object JX(char var0);
}
