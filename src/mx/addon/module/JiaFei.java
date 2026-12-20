/*
 * [去混淆] 原类: a.a.a.b.a.a.g.P
 * [去混淆] 新类: mx.addon.module.JiaFei
 * [去混淆] 真实模块名: JiaFei
 * [去混淆] 角色: Movement 分类模块类（真实模块名: JiaFei）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.accessor.FireworkRocketEntityAccessor;
import mx.addon.accessor.LivingEntityAccessor;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class JiaFei extends mx.addon.module.Module {

    public int Ep;

    public final mx.addon.setting.DoubleSetting DA;

    public final mx.addon.setting.BooleanSetting autoStop;

    public final mx.addon.setting.DoubleSetting DG;

    public double DW;

    public final mx.addon.setting.BooleanSetting Ds;

    public final mx.addon.setting.BooleanSetting autoStart;

    public static int El;

    public float Eg;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", JiaFeiMode.kY)).ap((String) "模式");

    public final mx.addon.setting.BooleanSetting Dm = this.bA(new mx.addon.setting.BooleanSetting((String) "InfiniteDura", false)).D((String) "无限耐久");

    public final mx.addon.setting.BooleanSetting DB;

    public final mx.addon.setting.BooleanSetting DF;

    public final mx.addon.setting.KeybindSetting Dr;

    public final mx.addon.setting.DoubleSetting DE;

    public final mx.addon.setting.BooleanSetting usingPause;

    public final mx.addon.setting.BooleanSetting motionStop;

    public final mx.addon.setting.DoubleSetting DD;

    boolean cP;

    public final mx.addon.setting.BooleanSetting DJ;

    public final mx.addon.setting.DoubleSetting ad;

    public final mx.addon.setting.BooleanSetting firework;

    public boolean Es;

    public final mx.addon.setting.BooleanSetting Du;

    public final mx.addon.setting.BooleanSetting DH;

    public final mx.addon.setting.DoubleSetting Dy;

    public final mx.addon.setting.DoubleSetting DN;

    boolean Ec;

    public final mx.addon.setting.DoubleSetting infiniteMaxHeight;

    public boolean Er;

    public boolean Ea;

    int Ed;

    public final mx.addon.setting.DoubleSetting Dz;

    public final mx.addon.setting.DoubleSetting timeout;

    public final mx.addon.setting.DoubleSetting DC;

    public int Eq;

    public final mx.addon.setting.DoubleSetting boost;

    public final mx.addon.setting.DoubleSetting downSpeed;

    public final mx.addon.setting.DoubleSetting DI;

    public static int Ek;

    public final mx.addon.setting.DoubleSetting packetDelay;

    public boolean En;

    public static JiaFei JB;

    public double Ei;

    public final mx.addon.math.CooldownTimer DY;

    public final mx.addon.setting.BooleanSetting bK;

    public final mx.addon.math.CooldownTimer cJ;

    public int Eo;

    float DZ;

    public final mx.addon.setting.BooleanSetting Dv;

    public final mx.addon.setting.BooleanSetting Dn = this.bA(new mx.addon.setting.BooleanSetting((String) "Packet", false).B()).D((String) "数据包起飞");

    public boolean Ee;

    public int Et;

    public double Eh;

    public final mx.addon.setting.BooleanSetting checkSpeed;

    public final mx.addon.math.CooldownTimer DV;

    public final mx.addon.setting.DoubleSetting Dx;

    public boolean DX;

    public final mx.addon.setting.BooleanSetting setFlag;

    float Eb;

    public final mx.addon.setting.BooleanSetting sprint;

    public final mx.addon.setting.DoubleSetting pitch;

    public final mx.addon.setting.BooleanSetting DU;

    public boolean Ej;

    float gu;

    public final mx.addon.setting.DoubleSetting delay;

    public float Ef;

    public final mx.addon.setting.DoubleSetting infiniteMinSpeed;

    public final mx.addon.setting.BooleanSetting freeze;

    public static double Em;

    public final mx.addon.setting.DoubleSetting infiniteMaxSpeed;

    public final mx.addon.setting.DoubleSetting Dw;

    public final mx.addon.setting.BooleanSetting Dt;

    public static boolean $skidonion$1733856377;

    public native void wU(double motionX, double motionZ);

    public static native boolean wp(LocalPlayer player);

    static {
        NativeLoader.___(297, JiaFei.class);
        NativeRegistration.___297_30(JiaFei.class);
    }

    public static native boolean wv(LocalPlayer player);

    public native void wD();

    public native double tb(double start, double end, double delta);

    public native void wZ();

    protected final native Vec3 wH(float pitch, float yaw);

    public native boolean wA();

    public native boolean wy();

    public native double wM();

    public native boolean wE();

    public native void wC();

    public native double wO();

    public native void wG();

    public native void wN(double f);

    public native boolean wB();

    public native double wY();

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            this.wV();
            this.wD();
            this.wG();
            if (this.wB()) {
                Bh.player.setXRot(-45.0F);
            }
            this.xb();
            this.Ec = false;
            if (this.Dn.u()) {
                this.Ea = mx.addon.nativebridge.NativeBridge03.xO(Items.ELYTRA) != -1;
            } else {
                this.Ea = false;
                for (ItemStack var3 : Bh.player.getArmorSlots()) {
                    if (var3.getItem() instanceof ElytraItem) {
                        this.Ea = true;
                        break;
                    }
                }
                if (this.Dm.u() && !Bh.player.onGround() && this.Ea) {
                    this.Ec = true;
                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, 0, ClickType.PICKUP, Bh.player);
                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, 0, ClickType.PICKUP, Bh.player);
                    Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                    if (this.setFlag.u()) {
                        Bh.player.startFallFlying();
                    }
                }
                if (this.j.aq(JiaFeiMode.la)) {
                    ((LivingEntityAccessor) Bh.player).setLastJumpCooldown(0);
                    return;
                }
            }
            double var4 = Bh.player.getX() - Bh.player.xo;
            double var6 = Bh.player.getY() - Bh.player.yo;
            double var8 = Bh.player.getZ() - Bh.player.zo;
            double var10 = Math.sqrt(var4 * var4 + var8 * var8 + var6 * var6) / 1000.0;
            double var12 = 1.388888888888889E-5;
            float var14 = MxAddon.s.d();
            double var15 = var10 / var12 * var14;
            if (this.j.al() == JiaFeiMode.kZ) {
                this.wx();
            }
            if (this.Dn.u()) {
                if (!Bh.player.onGround()) {
                    this.Ed++;
                    if (!(this.Ed <= this.packetDelay.O())) {
                        int var17 = mx.addon.nativebridge.NativeBridge03.pv(Items.ELYTRA);
                        if (var17 != -1) {
                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, var17, ClickType.SWAP, Bh.player);
                            Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                            Bh.player.startFallFlying();
                            if (this.wz()) {
                                this.wo();
                                this.cJ.a();
                            }
                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, var17, ClickType.SWAP, Bh.player);
                            this.Ed = 0;
                        } else {
                            var17 = mx.addon.nativebridge.NativeBridge03.xO(Items.ELYTRA);
                            if (var17 != -1) {
                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var17, 0, ClickType.PICKUP, Bh.player);
                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, 0, ClickType.PICKUP, Bh.player);
                                Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                                Bh.player.startFallFlying();
                                if (this.wz()) {
                                    this.wo();
                                    this.cJ.a();
                                }
                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, 0, ClickType.PICKUP, Bh.player);
                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var17, 0, ClickType.PICKUP, Bh.player);
                                this.Ed = 0;
                            }
                        }
                    }
                }
            } else {
                if (this.wz()) {
                    this.wo();
                    this.cJ.a();
                }
                if (!this.xc() && this.Ea) {
                    this.cJ.g(99999999L);
                    if (!Bh.player.onGround() && this.autoStart.u() && Bh.player.getDeltaMovement().y() < 0.0 && !this.Dm.u()) {
                        if (!this.DV.h((long) (1000.0 * this.timeout.O()))) {
                            return;
                        }
                        this.DV.a();
                        Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                        if (this.setFlag.u()) {
                            Bh.player.startFallFlying();
                        }
                    }
                }
            }
        }
    }

    public native void wx();

    public static native boolean ww(LocalPlayer player);

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (this.j.aq(JiaFeiMode.la) && this.Ea) {
                if (this.Dv.u()) {
                    Bh.options.keyJump.setDown(true);
                }
                if (event.s()) {
                    if (!this.xc()) {
                        Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                    }
                    if (wv(Bh.player) && !this.sprint.u()) {
                        if (this.xc()) {
                            Bh.player.setSprinting(Bh.player.onGround());
                        } else {
                            Bh.player.setSprinting(true);
                        }
                    }
                } else if (wv(Bh.player) && this.sprint.u()) {
                    Bh.player.setSprinting(true);
                }
            }
        }
    }

    public native void wP(double f);

    @Override
    public String ak() {
        return ((JiaFeiMode) this.j.al()).name();
    }

    public native void wR(double f);

    public native boolean wS();

    public native boolean wz();

    @Override
    public void z() {
        this.wZ();
        this.wW();
        this.wC();
        if (!bG()) {
            if (this.DU.u()) {
                Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.RELEASE_SHIFT_KEY));
            }
        }
    }

    public native double wX();

    @EventSubscribe
    public void fE(mx.addon.event.EntityRemoveEvent event) {
        if (this.Eq != -1 && event.b().getId() == this.Eq) {
            this.wC();
        }
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (!bG()) {
            if (this.j.aq(JiaFeiMode.la) && this.Ea && event.o() instanceof ClientboundPlayerPositionPacket) {
                Bh.player.stopFallFlying();
            }
            if (this.j.al() == JiaFeiMode.kY && this.DB.u() && event.o() instanceof ClientboundPlayerPositionPacket) {
                this.Es = true;
                this.Et = 3;
            }
        }
    }

    public native boolean xc();

    @EventSubscribe
    public void oK(mx.addon.event.EntityTickEvent event) {
        if (!bG() && this.wE()) {
            if (event.h() instanceof FireworkRocketEntity var3) {
                if (((FireworkRocketEntityAccessor) var3).getShooter() == Bh.player) {
                    if (var3.getDeltaMovement().y > 0.05) {
                        this.Eq = var3.getId();
                        this.Er = true;
                    }
                }
            }
        }
    }

    public native void xb();

    public native Vec3 wI(float tickDelta);

    @EventSubscribe(c = -9999)
    public void wF(mx.addon.event.RotationApplyEvent event) {
        if (!bG()) {
            if (this.wB()) {
                event.e(-45.0F);
            } else {
                if (this.j.aq(JiaFeiMode.ld)) {
                    if (this.xc()) {
                        if (mx.addon.nativebridge.NativeBridge01.V()) {
                            if (Bh.options.keyJump.isDown()) {
                                this.Eb = -45.0F;
                            } else if (Bh.options.keyShift.isDown()) {
                                this.Eb = 45.0F;
                            } else {
                                this.Eb = -1.9F;
                                if (this.motionStop.u()) {
                                    this.wP(0.0);
                                }
                            }
                        } else if (Bh.options.keyJump.isDown()) {
                            this.Eb = -89.0F;
                        } else if (Bh.options.keyShift.isDown()) {
                            this.Eb = 89.0F;
                        } else if (this.motionStop.u()) {
                            this.wP(0.0);
                        }
                        if (Bh.options.keyUp.isDown() || Bh.options.keyDown.isDown() || Bh.options.keyLeft.isDown() || Bh.options.keyRight.isDown()) {
                            this.gu = Sprint.Ku(Bh.player.getYRot());
                        } else if (this.motionStop.u()) {
                            this.wN(0.0);
                            this.wR(0.0);
                        }
                        event.c(this.gu);
                        event.e(this.Eb);
                    }
                } else if (this.j.aq(JiaFeiMode.le)) {
                    if (this.xc()) {
                        event.e(this.Eg);
                    }
                } else if (this.j.aq(JiaFeiMode.la) && this.xc()) {
                    event.e(this.pitch.P());
                }
            }
        }
    }

    public native void xa();

    public native void wW();

    @EventSubscribe
    public void C(mx.addon.event.PacketSendEvent event) {
        if (!bG()) {
            if (this.j.aq(JiaFeiMode.la) && this.Ea && event.o() instanceof ServerboundPlayerCommandPacket && ((ServerboundPlayerCommandPacket) event.o()).getAction().equals(Action.START_FALL_FLYING) && !this.sprint.u()) {
                Bh.player.setSprinting(true);
            }
        }
    }

    @EventSubscribe
    public void wL(mx.addon.event.PlayerTravelEvent event) {
        if (!bG() && this.Ea && this.xc() && !event.s()) {
            if (this.Dn.u() && this.wA()) {
                boolean var2 = Bh.options.keyUp.isDown() || Bh.options.keyDown.isDown() || Bh.options.keyLeft.isDown() || Bh.options.keyRight.isDown() || Bh.options.keyJump.isDown() || Bh.options.keyShift.isDown();
                if (!var2) {
                    Bh.player.setDeltaMovement(0.0, Bh.player.getDeltaMovement().y, 0.0);
                    event.p();
                    return;
                }
            }
            if ((this.j.aq(JiaFeiMode.lb) || this.j.aq(JiaFeiMode.ld) && this.freeze.u()) && !mx.addon.nativebridge.NativeBridge01.V() && !Bh.options.keyJump.isDown() && !Bh.options.keyShift.isDown()) {
                event.p();
            } else {
                if (this.j.al() == JiaFeiMode.kY) {
                    if (this.DB.u() && this.wS()) {
                        event.p();
                        Bh.player.move(MoverType.SELF, Bh.player.getDeltaMovement());
                        return;
                    }
                    double var3 = this.wX();
                    if (this.firework.u()) {
                        if (Bh.options.keyShift.isDown() && Bh.player.input.jumping) {
                            this.wP(0.0);
                        } else if (Bh.options.keyShift.isDown()) {
                            this.wP(-this.downSpeed.O());
                        } else if (Bh.player.input.jumping) {
                            this.wP(this.Dy.O());
                        } else {
                            this.wP(-3.0E-11 * this.Dz.O());
                        }
                        double[] var5 = mx.addon.nativebridge.NativeBridge01.aa(var3);
                        this.wN(var5[0]);
                        this.wR(var5[1]);
                    } else {
                        Vec3 var14 = this.wI(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                        double var6 = Math.sqrt(var14.x * var14.x + var14.z * var14.z);
                        double var8 = Math.sqrt(this.wM() * this.wM() + this.wQ() * this.wQ());
                        if (Bh.player.input.shiftKeyDown) {
                            this.wP(-this.downSpeed.O());
                        } else if (!Bh.player.input.jumping) {
                            this.wP(-3.0E-11 * this.Dz.O());
                        }
                        if (Bh.player.input.jumping) {
                            if (var8 > this.Dx.O() / this.Dx.T()) {
                                double var10 = var8 * 0.01325;
                                this.wP(this.wO() + var10 * this.Dy.O());
                                this.wN(this.wM() - var14.x * var10 / var6);
                                this.wR(this.wQ() - var14.z * var10 / var6);
                            } else {
                                double[] var12 = mx.addon.nativebridge.NativeBridge01.aa(var3);
                                this.wN(var12[0]);
                                this.wR(var12[1]);
                            }
                        }
                        if (var6 > 0.0) {
                            this.wN(this.wM() + (var14.x / var6 * var8 - this.wM()) * 0.1);
                            this.wR(this.wQ() + (var14.z / var6 * var8 - this.wQ()) * 0.1);
                        }
                        if (!Bh.player.input.jumping) {
                            double[] var16 = mx.addon.nativebridge.NativeBridge01.aa(var3);
                            this.wN(var16[0]);
                            this.wR(var16[1]);
                        }
                        if (mx.addon.module.Follower.Hq.bb() && mx.addon.module.Follower.Hq.yu()) {
                            Vec2 var17 = mx.addon.module.Follower.Hq.yv();
                            this.wN(var17.x * var3);
                            this.wR(var17.y * var3);
                            float var13 = mx.addon.module.Follower.Hq.yw();
                            if (var13 > 0.0F) {
                                this.wP(var13 * this.Dy.O());
                            } else if (var13 < 0.0F) {
                                this.wP(var13 * this.Dz.O());
                            }
                        }
                        if (!this.DJ.u()) {
                            if (this.DH.u()) {
                                this.xa();
                            } else {
                                this.wP(this.wO() * 0.99F);
                                this.wN(this.wM() * 0.98F);
                                this.wR(this.wQ() * 0.99F);
                            }
                        }
                        double var15 = Math.sqrt(this.wM() * this.wM() + this.wQ() * this.wQ());
                        if (this.DF.u() && var15 > this.DG.O()) {
                            this.wN(this.wM() * this.DG.O() / var15);
                            this.wR(this.wQ() * this.DG.O() / var15);
                        }
                        event.p();
                        Bh.player.move(MoverType.SELF, Bh.player.getDeltaMovement());
                    }
                }
            }
        }
    }

    @EventSubscribe
    public native void wK(mx.addon.event.PlayerTravelEvent event);

    public native double wQ();

    public JiaFei() {
        super((String) "JiaFei", mx.addon.module.Category.Movement);
        this.packetDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PacketDelay", 0.0, 0.0, 20.0, 1.0, this.Dn::y)).Z((String) "数据包延迟");
        this.setFlag = this.bA(new mx.addon.setting.BooleanSetting((String) "SetFlag", false, () -> !this.j.aq(JiaFeiMode.la))).D((String) "设置飞行状态");
        this.firework = this.bA(new mx.addon.setting.BooleanSetting((String) "Firework", false).B()).D((String) "烟花火箭");
        this.Dr = this.bC(new mx.addon.setting.KeybindSetting((String) "FireWorkBind", -1, this.firework::y)).o((String) "烟花按键");
        this.Ds = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketInteract", true, this.firework::y)).D((String) "数据包交互");
        this.bK = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, this.firework::y)).D((String) "背包切换");
        this.Dt = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyOne", true, this.firework::y)).D((String) "仅保留一个烟花");
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true, this.firework::y)).D((String) "使用物品时暂停");
        this.Du = this.bA(new mx.addon.setting.BooleanSetting((String) "TurtleFireworkUpLock", true)).D((String) "神龟烟花锁45°");
        this.Dv = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoJump", true, () -> this.j.aq(JiaFeiMode.la))).D((String) "自动跳跃");
        this.Dw = this.bz(new mx.addon.setting.DoubleSetting((String) "UpPitch", 0.0, 0.0, 90.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "上升俯仰角");
        this.Dx = this.bz(new mx.addon.setting.DoubleSetting((String) "UpFactor", 1.0, 0.0, 10.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "上升系数");
        this.Dy = this.bz(new mx.addon.setting.DoubleSetting((String) "UpSpeed", 3.2, 0.1, 10.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "上升速度");
        this.Dz = this.bz(new mx.addon.setting.DoubleSetting((String) "FallSpeed", 1.0, 0.0, 10.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "下落速度");
        this.ad = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 1.0, 0.1F, 10.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "飞行速度");
        this.DA = this.bz(new mx.addon.setting.DoubleSetting((String) "SlownessMultiplier", 0.0, 0.0, 1.0, 1.0E-4, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "缓慢乘数");
        this.DB = this.bA(new mx.addon.setting.BooleanSetting((String) "SpeedLimitBypass", false, () -> this.j.al() == JiaFeiMode.kY).B()).D((String) "限速绕过");
        this.DC = this.bz(new mx.addon.setting.DoubleSetting((String) "RampStartSpeed", 1.8, 0.0, 10.0, 0.01, () -> this.j.al() == JiaFeiMode.kY && this.DB.u())).Z((String) "起始速度");
        this.DD = this.bz(new mx.addon.setting.DoubleSetting((String) "RampPerSecond", 0.5, 0.0, 10.0, 0.01, () -> this.j.al() == JiaFeiMode.kY && this.DB.u())).Z((String) "每秒加速度");
        this.DE = this.bz(new mx.addon.setting.DoubleSetting((String) "RampTargetSpeed", 2.5, 0.0, 10.0, 0.01, () -> this.j.al() == JiaFeiMode.kY && this.DB.u())).Z((String) "目标速度");
        this.DF = this.bA(new mx.addon.setting.BooleanSetting((String) "SpeedLimit", true, () -> this.j.al() == JiaFeiMode.kY)).D((String) "速度限制");
        this.DG = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxSpeed", 2.5, 0.1F, 10.0, 1.0E-4, () -> this.DF.u() && this.j.al() == JiaFeiMode.kY)).Z((String) "最大速度");
        this.DH = this.bA(new mx.addon.setting.BooleanSetting((String) "ResistanceAdapt", false, () -> this.j.al() == JiaFeiMode.kY)).D((String) "抗性自适应");
        this.DI = this.bz(new mx.addon.setting.DoubleSetting((String) "ResistanceStrength", 0.7, 0.0, 1.0, 0.01, () -> this.j.al() == JiaFeiMode.kY && this.DH.u())).Z((String) "抗性强度");
        this.DJ = this.bA(new mx.addon.setting.BooleanSetting((String) "NoDrag", false, () -> this.j.al() == JiaFeiMode.kY)).D((String) "无阻力");
        this.cJ = new mx.addon.math.CooldownTimer();
        this.autoStop = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoStop", true)).D((String) "自动停止");
        this.sprint = this.bA(new mx.addon.setting.BooleanSetting((String) "Sprint", true, () -> this.j.aq(JiaFeiMode.la))).D((String) "自动疾跑");
        this.pitch = this.bz(new mx.addon.setting.DoubleSetting((String) "Pitch", 88.0, -90.0, 90.0, 0.1, () -> this.j.aq(JiaFeiMode.la))).Z((String) "俯仰角");
        this.autoStart = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoStart", true, () -> !this.j.aq(JiaFeiMode.la))).D((String) "自动起飞");
        this.checkSpeed = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckSpeed", false, () -> !this.j.aq(JiaFeiMode.la))).D((String) "检查速度");
        this.DN = this.bz(new mx.addon.setting.DoubleSetting((String) "MinSpeed", 70.0, 0.1, 200.0, () -> !this.j.aq(JiaFeiMode.la))).Z((String) "最低速度");
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 1000.0, 0.0, 20000.0, 50.0, () -> !this.j.aq(JiaFeiMode.la))).Z((String) "延迟");
        this.timeout = this.bz(new mx.addon.setting.DoubleSetting((String) "Timeout", 0.0, 0.1, 1.0, 0.1, () -> !this.j.aq(JiaFeiMode.la))).Z((String) "超时时间");
        this.downSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "DownSpeed", 1.0, 0.1, 10.0, () -> this.j.al() == JiaFeiMode.kY)).Z((String) "下降速度");
        this.boost = this.bz(new mx.addon.setting.DoubleSetting((String) "Boost", 1.0, 0.1, 4.0, () -> this.j.al() == JiaFeiMode.kZ)).Z((String) "推进强度");
        this.freeze = this.bA(new mx.addon.setting.BooleanSetting((String) "Freeze", false, () -> this.j.aq(JiaFeiMode.ld))).D((String) "冻结移动");
        this.motionStop = this.bA(new mx.addon.setting.BooleanSetting((String) "MotionStop", false, () -> this.j.aq(JiaFeiMode.ld))).D((String) "停止惯性");
        this.infiniteMaxSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "InfiniteMaxSpeed", 150.0, 50.0, 170.0, () -> this.j.al() == JiaFeiMode.le)).Z((String) "无限飞行最大速度");
        this.infiniteMinSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "InfiniteMinSpeed", 25.0, 10.0, 70.0, () -> this.j.al() == JiaFeiMode.le)).Z((String) "无限飞行最低速度");
        this.infiniteMaxHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "InfiniteMaxHeight", 200, -50, 360, () -> this.j.al() == JiaFeiMode.le)).Z((String) "无限飞行最大高度");
        this.DU = this.bA(new mx.addon.setting.BooleanSetting((String) "ReleaseSneak", false)).D((String) "自动松开潜行");
        this.DV = new mx.addon.math.CooldownTimer();
        this.DY = new mx.addon.math.CooldownTimer();
        this.Ea = false;
        this.gu = 0.0F;
        this.Eb = 0.0F;
        this.Ec = false;
        this.Ed = 0;
        this.Eq = -1;
        this.aU((String) "甲飞");
        JB = this;
        MxAddon.e.d(new JiaFeiTickHandler(this));
    }

    public native void wV();

    @Override
    public void v() {
        if (!bG()) {
            this.Ea = false;
            this.gu = Bh.player.getYRot();
            this.Eb = Bh.player.getXRot();
            this.wZ();
            this.wW();
        }
    }

    public native boolean wT(double motionX, double motionZ, double currentSpeed);

    public native void wo();

    @EventSubscribe
    public void wJ(mx.addon.event.PlayerMoveEvent event) {
        if (this.autoStop.u() && this.xc()) {
            int var2 = (int) (Bh.player.getX() / 16.0);
            int var3 = (int) (Bh.player.getZ() / 16.0);
            if (!Bh.level.getChunkSource().hasChunk(var2, var3)) {
                event.p();
            }
        }
    }

    public static native Object a(char var0);
}
