/*
 * [去混淆] 原类: a.a.a.b.a.a.g.m
 * [去混淆] 新类: mx.addon.module.LongJump
 * [去混淆] 真实模块名: LongJump
 * [去混淆] 角色: Movement 分类模块类（真实模块名: LongJump）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.ChatFormatting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class LongJump extends mx.addon.module.Module {

    private boolean hp;

    private boolean jB;

    private final mx.addon.setting.DoubleSetting velocity;

    private int jD;

    private double jC;

    private final mx.addon.setting.BooleanSetting onlyOnGround;

    private final mx.addon.setting.DoubleSetting speed;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.DoubleSetting distance;

    private final mx.addon.setting.BooleanSetting onJump;

    private final mx.addon.setting.DoubleSetting burstInitialSpeed;

    private double hj;

    private final mx.addon.setting.DoubleSetting glideMultiplier;

    private double jx;

    private final mx.addon.setting.BooleanSetting jump;

    private final mx.addon.setting.BooleanSetting disableOnRubberband;

    private final mx.addon.setting.BooleanSetting autoSwap;

    private final mx.addon.setting.BooleanSetting airStop;

    private final mx.addon.setting.DoubleSetting burstBoostFactor;

    private boolean jy;

    private final mx.addon.setting.DoubleSetting vanillaBoostFactor;

    public static LongJump jk;

    private int hn;

    private final mx.addon.setting.BooleanSetting client;

    public final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", LongJumpMode.ht)).ap((String) "跳跃模式");

    private final mx.addon.setting.BooleanSetting autoDisable;

    private int jz;

    private int jA;

    private boolean hi;

    public static boolean $skidonion$833906537;

    @Override
    public void z() {
        Strafe.ab = Vec3.ZERO;
        if (this.jD != -1) {
            mx.addon.nativebridge.NativeBridge03.zU(this.jD);
        }
    }

    @EventSubscribe
    private void bX(mx.addon.event.PlayerMoveEvent event) {
        switch((LongJumpMode) this.mode.al()) {
            case hu:
                if (mx.addon.nativebridge.NativeBridge01.V() && Bh.options.keyJump.isDown()) {
                    double var13 = this.kG();
                    double var15 = Math.cos(Math.toRadians(var13 + 90.0));
                    double var18 = Math.sin(Math.toRadians(var13 + 90.0));
                    if (!Bh.level.noCollision(Bh.player.getBoundingBox().move(0.0, Bh.player.getDeltaMovement().y, 0.0)) || Bh.player.verticalCollision) {
                        event.N(var15 * 0.29);
                        event.P(var18 * 0.29);
                    }
                    if (event.L() == 0.33319999363422365) {
                        event.N(var15 * this.vanillaBoostFactor.O());
                        event.P(var18 * this.vanillaBoostFactor.O());
                    }
                }
                break;
            case hv:
                if (this.hn != 0 && !Bh.player.onGround() && this.autoDisable.u()) {
                    this.jy = true;
                }
                if (this.jy && Bh.player.getY() - (int) Bh.player.getY() < 0.01) {
                    this.jy = false;
                    this.bl();
                }
                if (this.onlyOnGround.u() && !Bh.player.onGround() && this.hn == 0) {
                    return;
                }
                double var12 = Bh.player.getX() - Bh.player.xo;
                double var14 = Bh.player.getZ() - Bh.player.zo;
                double var17 = Math.sqrt(var12 * var12 + var14 * var14);
                if (mx.addon.nativebridge.NativeBridge01.V() && (!this.onJump.u() || Bh.options.keyJump.isDown()) && !Bh.player.isInLava() && !Bh.player.isInWater()) {
                    if (this.hn == 0) {
                        this.jx = this.kH() * this.burstInitialSpeed.O();
                    } else if (this.hn == 1) {
                        event.O(0.42);
                        this.jx = this.jx * this.burstBoostFactor.O();
                    } else if (this.hn == 2) {
                        double var19 = var17 - this.kH();
                        this.jx = var17 - var19;
                    } else {
                        this.jx = var17 - var17 / 159.0;
                    }
                    this.kI(event, this.jx = Math.max(this.kH(), this.jx));
                    if (!Bh.player.verticalCollision && !Bh.level.noCollision(Bh.player.getBoundingBox().move(0.0, Bh.player.getDeltaMovement().y, 0.0)) && !Bh.level.noCollision(Bh.player.getBoundingBox().move(0.0, -0.4, 0.0))) {
                        event.O(-0.001);
                    }
                    this.hn++;
                }
            case hr:
            default:
                break;
            case hs:
                double var2 = Bh.player.getX() - Bh.player.xo;
                double var4 = Bh.player.getZ() - Bh.player.zo;
                this.jC = Math.sqrt(var2 * var2 + var4 * var4);
                if (!mx.addon.nativebridge.NativeBridge01.V() && this.airStop.u()) {
                    mx.addon.nativebridge.NativeBridge01.ad(0.0);
                    mx.addon.nativebridge.NativeBridge01.ah(0.0);
                }
                if (!Bh.player.isHandsBusy() && !Bh.player.isSuppressingSlidingDownLadder() && !Bh.player.getAbilities().flying && !Bh.player.isFallFlying() && mx.addon.nativebridge.NativeBridge01.V()) {
                    if (this.hi) {
                        this.hi = false;
                    } else {
                        if (this.hn == 1) {
                            this.hj = 1.35 * mx.addon.nativebridge.NativeBridge01.aj(false, this.speed.O()) - 0.01;
                        } else if (this.hn != 2 || !Bh.player.onGround() || !Bh.options.keyJump.isDown() && !this.jump.u()) {
                            if (this.hn == 3) {
                                this.hj = this.jC - 0.66 * (this.jC - mx.addon.nativebridge.NativeBridge01.aj(false, this.speed.O()));
                                this.hp = !this.hp;
                            } else {
                                if ((Bh.level.collidesWithSuffocatingBlock(Bh.player, Bh.player.getBoundingBox().move(0.0, mx.addon.nativebridge.NativeBridge01.ae(), 0.0)) || Bh.player.minorHorizontalCollision) && this.hn > 0) {
                                    this.hn = 1;
                                }
                                this.hj = this.jC - this.jC / 159.0;
                            }
                        } else {
                            double var6 = 0.3999 + mx.addon.nativebridge.NativeBridge01.Z();
                            mx.addon.nativebridge.NativeBridge01.af(var6);
                            event.O(var6);
                            this.hj = this.hj * (this.hp ? 1.6835 : 1.395);
                        }
                        this.hj = Math.min(this.hj, 10.0);
                        this.hj = Math.max(this.hj, mx.addon.nativebridge.NativeBridge01.aj(false, this.speed.O()));
                        double var16 = Bh.player.input.forwardImpulse;
                        double var8 = Bh.player.input.leftImpulse;
                        double var10 = Bh.player.getYRot();
                        if (var16 == 0.0 && var8 == 0.0) {
                            event.N(0.0);
                            event.P(0.0);
                        } else if (var16 != 0.0 && var8 != 0.0) {
                            var16 *= Math.sin(Math.PI / 4);
                            var8 *= Math.cos(Math.PI / 4);
                        }
                        event.N((var16 * this.hj * -Math.sin(Math.toRadians(var10)) + var8 * this.hj * Math.cos(Math.toRadians(var10))) * 0.99);
                        event.P((var16 * this.hj * Math.cos(Math.toRadians(var10)) - var8 * this.hj * -Math.sin(Math.toRadians(var10))) * 0.99);
                        this.hn++;
                    }
                }
        }
    }

    @Override
    public void v() {
        this.hn = 0;
        this.jy = false;
        this.jz = 0;
        this.jA = -5;
        this.jD = -1;
        if (Bh.player != null) {
            this.hj = mx.addon.nativebridge.NativeBridge01.ai(false);
            this.jC = mx.addon.nativebridge.NativeBridge01.Y();
        }
        if (this.mode.aq(LongJumpMode.hu)) {
            this.hn = 4;
        }
    }

    @EventSubscribe
    private void kD(mx.addon.event.PacketReceiveEvent event) {
        if (this.mode.aq(LongJumpMode.hw) && Bh.player != null && event.o() instanceof ClientboundExplodePacket var3 && var3.getExplosionSound() == SoundEvents.WIND_CHARGE_BURST) {
            if (Bh.player.distanceToSqr(var3.getX(), var3.getY(), var3.getZ()) > 5.0) {
                return;
            }
            Vec3 var14 = Bh.cameraEntity.getViewVector(1.0F);
            ClipContext var4 = new ClipContext(Bh.player.getEyePosition(), Bh.player.getEyePosition().add(var14.scale(this.distance.O())), Block.OUTLINE, Fluid.NONE, Bh.player);
            BlockHitResult var5 = Bh.level.clip(var4);
            BlockPos var7;
            if (var5.getType() == Type.MISS) {
                Vec3 var6 = Bh.player.getEyePosition().add(var14.scale(this.distance.O()));
                if (!(var6.y() > Bh.player.getY())) {
                    return;
                }
                var7 = new mx.addon.world.WorldUtils02(var6);
            } else {
                var7 = var5.getBlockPos();
            }
            while (var7.getY() > -64 && Bh.level.isEmptyBlock((BlockPos) var7)) {
                var7 = var7.below();
            }
            double var8 = var7.getX() + 0.5;
            double var10 = var7.getY() + 1.0;
            double var12 = var7.getZ() + 0.5;
            mx.addon.compat.BaritoneGoalController.se(new Vec3(var8, var10, var12));
            Bh.player.setPos(var8, var10, var12);
            if (this.autoDisable.u()) {
                this.bl();
            }
        }
    }

    static {
        NativeLoader.___(86, LongJump.class);
        NativeRegistration.___86_100(LongJump.class);
    }

    private native double kG();

    public LongJump() {
        super((String) "LongJump", mx.addon.module.Category.Movement);
        this.vanillaBoostFactor = this.bz(new mx.addon.setting.DoubleSetting((String) "VanillaBoostFactor", 1.261, 0.0, 5.0, 0.01, () -> this.mode.aq(LongJumpMode.hr)).Z((String) "加速因子"));
        this.burstInitialSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "BurstInitialSpeed", 6.0, 0.0, 20.0, 0.1, () -> this.mode.aq(LongJumpMode.hs)).Z((String) "爆发初始速度"));
        this.burstBoostFactor = this.bz(new mx.addon.setting.DoubleSetting((String) "BurstBoostFactor", 2.149, 0.0, 20.0, 0.01, () -> this.mode.aq(LongJumpMode.hs)).Z((String) "爆发加速因子"));
        this.onlyOnGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyOnGround", false, () -> this.mode.aq(LongJumpMode.hs)).D((String) "仅在地面"));
        this.onJump = this.bA(new mx.addon.setting.BooleanSetting((String) "OnJump", false, () -> this.mode.aq(LongJumpMode.hs)).D((String) "仅在跳跃"));
        this.glideMultiplier = this.bz(new mx.addon.setting.DoubleSetting((String) "GlideMultiplier", 1.0, 0.0, 5.0, 0.01, () -> this.mode.aq(LongJumpMode.ht)).Z((String) "Glide乘数"));
        this.jump = this.bA(new mx.addon.setting.BooleanSetting((String) "Jump", true, () -> this.mode.aq(LongJumpMode.hu)).D((String) "跳跃"));
        this.speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 0.2873, 0.0, 1.0, 1.0E-4, () -> this.mode.aq(LongJumpMode.hu)).Z((String) "速度"));
        this.airStop = this.bA(new mx.addon.setting.BooleanSetting((String) "AirStop", true, () -> this.mode.aq(LongJumpMode.hu)).D((String) "空中停止"));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 50, 0, 1000, () -> this.mode.aq(LongJumpMode.hv))).Z((String) "延迟");
        this.client = this.bA(new mx.addon.setting.BooleanSetting((String) "Client", false, () -> this.mode.aq(LongJumpMode.hv))).D((String) "客户端");
        this.velocity = this.bz(new mx.addon.setting.DoubleSetting((String) "Velocity", 1.0, 0.0, 10.0, 0.01, () -> this.mode.aq(LongJumpMode.hv))).Z((String) "加速度");
        this.autoSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoSwap", true, () -> this.mode.aq(LongJumpMode.hv))).D((String) "自动交换");
        this.distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 15, 0, 100, () -> this.mode.aq(LongJumpMode.hw))).X((String) "m").Z((String) "距离");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true).D((String) "自动禁用"));
        this.disableOnRubberband = this.bA(new mx.addon.setting.BooleanSetting((String) "DisableOnRubberband", true).D((String) "回弹关闭"));
        this.jy = false;
        this.jB = false;
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "长跳");
        jk = this;
    }

    private native void kI(mx.addon.event.PlayerMoveEvent event, double speed);

    @Override
    public void am() {
        switch((LongJumpMode) this.mode.al()) {
            case hr:
                if (!mx.addon.nativebridge.NativeBridge01.V()) {
                    return;
                }
                float var23 = Bh.player.getYRot() + 90.0F;
                double var24 = Bh.player.zza != 0.0F ? (Bh.player.zza > 0.0F ? 1 : -1) : 0;
                float[] var26 = new float[] { 0.4206065F, 0.4179245F, 0.41525924F, 0.41261F, 0.409978F, 0.407361F, 0.404761F, 0.402178F, 0.399611F, 0.39706F, 0.394525F, 0.392F, 0.3894F, 0.38644F, 0.383655F, 0.381105F, 0.37867F, 0.37625F, 0.37384F, 0.37145F, 0.369F, 0.3666F, 0.3642F, 0.3618F, 0.35945F, 0.357F, 0.354F, 0.351F, 0.348F, 0.345F, 0.342F, 0.339F, 0.336F, 0.333F, 0.33F, 0.327F, 0.324F, 0.321F, 0.318F, 0.315F, 0.312F, 0.309F, 0.307F, 0.305F, 0.303F, 0.3F, 0.297F, 0.295F, 0.293F, 0.291F, 0.289F, 0.287F, 0.285F, 0.283F, 0.281F, 0.279F, 0.277F, 0.275F, 0.273F, 0.271F, 0.269F, 0.267F, 0.265F, 0.263F, 0.261F, 0.259F, 0.257F, 0.255F, 0.253F, 0.251F, 0.249F, 0.247F, 0.245F, 0.243F, 0.241F, 0.239F, 0.237F };
                float[] var28 = new float[] { 0.3425F, 0.5445F, 0.65425F, 0.685F, 0.675F, 0.2F, 0.895F, 0.719F, 0.76F };
                double var29 = Math.cos(Math.toRadians(var23));
                double var8 = Math.sin(Math.toRadians(var23));
                if (!Bh.player.verticalCollision && !Bh.player.onGround()) {
                    this.jB = true;
                    this.jz++;
                    this.jA = -5;
                    double var10 = Bh.player.getDeltaMovement().y;
                    if (this.jz - 6 >= 0 && this.jz - 6 < var28.length) {
                        this.kF(var10 * var28[this.jz - 6] * this.glideMultiplier.O());
                    }
                    if (var10 < -0.2 && var10 > -0.24) {
                        this.kF(var10 * 0.7 * this.glideMultiplier.O());
                    } else if (var10 < -0.25 && var10 > -0.32) {
                        this.kF(var10 * 0.8 * this.glideMultiplier.O());
                    } else if (var10 < -0.35 && var10 > -0.8) {
                        this.kF(var10 * 0.98 * this.glideMultiplier.O());
                    }
                    if (this.jz - 1 >= 0 && this.jz - 1 < var26.length) {
                        Bh.player.setDeltaMovement(var24 * var26[this.jz - 1] * 3.0 * var29 * this.glideMultiplier.O(), Bh.player.getDeltaMovement().y, var24 * var26[this.jz - 1] * 3.0 * var8 * this.glideMultiplier.O());
                    } else {
                        Bh.player.setDeltaMovement(0.0, Bh.player.getDeltaMovement().y, 0.0);
                    }
                } else {
                    if (this.autoDisable.u() && this.jB) {
                        this.jB = false;
                        this.bl();
                    }
                    this.jz = 0;
                    this.jA++;
                    if (this.jA <= 2) {
                        Bh.player.setDeltaMovement(var24 * 0.01F * var29 * this.glideMultiplier.O(), Bh.player.getDeltaMovement().y, var24 * 0.01F * var8 * this.glideMultiplier.O());
                    } else {
                        Bh.player.setDeltaMovement(var24 * 0.3F * var29 * this.glideMultiplier.O(), 0.424F, var24 * 0.3F * var8 * this.glideMultiplier.O());
                    }
                }
            case hs:
            default:
                break;
            case ht:
                if (this.autoDisable.u() && !mx.addon.nativebridge.NativeBridge01.V()) {
                    this.bl();
                    return;
                }
                this.jD = mx.addon.nativebridge.NativeBridge03.Af();
                int var22 = mx.addon.nativebridge.NativeBridge03.Ad(mx.addon.world.WorldUtils04::a);
                if (this.autoSwap.u()) {
                    if (var22 == -1) {
                        this.bl();
                        return;
                    }
                    mx.addon.nativebridge.NativeBridge03.zU(var22);
                }
                if (!this.autoSwap.u() && !mx.addon.world.WorldUtils04.a(Bh.player.getMainHandItem())) {
                    this.bl();
                    return;
                }
                if (this.O.e(this.delay.O())) {
                    mx.addon.module.ClientsideSpear.tx();
                    this.O.a();
                }
                if (this.client.u() && Bh.player.getFoodData().getFoodLevel() > 6 && Bh.player.getAttackStrengthScale(0.0F) >= 0.99) {
                    double var2 = this.kG();
                    double var12 = Math.cos(Math.toRadians(var2 + 90.0)) * this.velocity.O();
                    double var6 = Math.sin(Math.toRadians(var2 + 90.0)) * this.velocity.O();
                    if (Strafe.W.bb()) {
                        Strafe.ab = Strafe.ab.add(var12, 0.0, var6);
                    } else {
                        Bh.player.push(var12, 0.0, var6);
                    }
                }
                break;
            case hw:
                int var1 = mx.addon.nativebridge.NativeBridge03.xO(Items.WIND_CHARGE);
                if (var1 == -1) {
                    mx.addon.manager.CommandManager.bm(ChatFormatting.RED + "No wind chagres!");
                    this.bl();
                    return;
                }
                Vec3 var14 = null;
                for (Direction var16 : Direction.values()) {
                    BlockPos var17 = Bh.player.blockPosition().relative(var16);
                    if (!Bh.level.isEmptyBlock(var17) && Bh.level.getBlockState(var17).isCollisionShapeFullBlock(Bh.level, var17)) {
                        var14 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var17, var16);
                    }
                }
                if (var14 == null) {
                    for (Direction var32 : Direction.values()) {
                        for (Direction var20 : Direction.values()) {
                            BlockPos var21 = Bh.player.blockPosition().relative(var32).relative(var20);
                            if (!Bh.level.isEmptyBlock(var21) && Bh.level.getBlockState(var21).isCollisionShapeFullBlock(Bh.level, var21)) {
                                var14 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var21, var20);
                            }
                        }
                    }
                }
                if (var14 == null) {
                    return;
                }
                int var31 = mx.addon.nativebridge.NativeBridge03.Af();
                MxAddon.m.Co(var14);
                mx.addon.nativebridge.NativeBridge03.zS(var1, var31);
                bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                mx.addon.nativebridge.NativeBridge03.zS(var1, var31);
        }
    }

    private native void kF(double amount);

    @EventSubscribe(c = 100)
    private void kE(mx.addon.event.PacketReceiveEvent event) {
        if (this.mode.aq(LongJumpMode.hv) && !this.client.u() && Bh.player != null && event.o() instanceof ClientboundSetEntityMotionPacket var3 && var3.getId() == Bh.player.getId()) {
            event.p();
        }
    }

    private native double kH();

    @EventSubscribe
    private void t(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket && this.disableOnRubberband.u()) {
            this.bl();
        }
    }

    private static native Object kK(char var0);
}
