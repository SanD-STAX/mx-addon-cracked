/*
 * [去混淆] 原类: a.a.a.b.a.a.h.T
 * [去混淆] 新类: mx.addon.module.TpChase
 * [去混淆] 真实模块名: TpChase
 * [去混淆] 角色: Combat 分类模块类（真实模块名: TpChase）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.sounds.SoundEvents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TpChase extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer Gq;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting maxYDiff;

    private boolean Gr;

    public static TpChase Gl;

    private Player jc;

    private final mx.addon.setting.DoubleSetting tpDistance;

    private final mx.addon.setting.EnumSetting priority = this.bB(new mx.addon.setting.EnumSetting((String) "Priority", TpChasePriority.ad)).ap((String) "优先级");

    private final mx.addon.setting.BooleanSetting tpToCenter;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 20.0, 0.0, 64.0, 0.5).X((String) "m")).Z((String) "追击范围");

    private final mx.addon.setting.BooleanSetting inventorySwap;

    public static boolean $skidonion$1266706984;

    private native void ig(int slot, int select);

    private native Vec3 np();

    static {
        NativeLoader.___(255, TpChase.class);
        NativeRegistration.___255_30(TpChase.class);
    }

    @EventSubscribe
    public void kD(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.Gr) {
            if (event.o() instanceof ClientboundExplodePacket var3) {
                if (var3.getExplosionSound() == SoundEvents.WIND_CHARGE_BURST) {
                    if (!(Bh.player.distanceToSqr(var3.getX(), var3.getY(), var3.getZ()) > 5.0)) {
                        this.Gr = false;
                        if (this.jc != null && this.jc.isAlive()) {
                            this.xY(this.jc);
                            this.O.a();
                            if (this.autoDisable.u()) {
                                this.bl();
                            }
                        }
                    }
                }
            }
        }
    }

    private native void xY(Player target);

    private native Player xX();

    private native Vec3 ya(Player target);

    public TpChase() {
        super((String) "TpChase", (String) "追人", mx.addon.module.Category.Combat);
        this.tpDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "TPDistance", 15.0, 0.0, 100.0, 0.5).X((String) "m")).Z((String) "TP距离");
        this.maxYDiff = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxYDiff", 5.0, 1.0, 20.0, 0.5).X((String) "m")).Z((String) "最大Y差");
        this.tpToCenter = this.bA(new mx.addon.setting.BooleanSetting((String) "TpToCenter", false)).D((String) "追到方块中心");
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 0, 0, 1000).X((String) "ms")).Z((String) "额外冷却");
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true)).D((String) "背包交换");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", false)).D((String) "自动禁用");
        this.O = new mx.addon.math.CooldownTimer();
        this.Gq = new mx.addon.math.CooldownTimer();
        this.Gr = false;
        this.aU((String) "TP追人");
        Gl = this;
    }

    private native int pv(Item item);

    @Override
    public void v() {
        this.jc = null;
        this.Gr = false;
    }

    private native void xZ(Vec3 targetPos, boolean snapToCenter);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            if (this.Gr) {
                if (!this.O.e(1500.0)) {
                    return;
                }
                this.Gr = false;
            }
            if (!Bh.player.getCooldowns().isOnCooldown(Items.WIND_CHARGE)) {
                if (this.Gq.h(this.cooldown.Q())) {
                    this.jc = this.xX();
                    if (this.jc != null) {
                        int var2 = this.pv(Items.WIND_CHARGE);
                        if (var2 != -1) {
                            Vec3 var3 = this.np();
                            if (var3 != null) {
                                int var4 = mx.addon.nativebridge.NativeBridge03.Af();
                                MxAddon.m.Co(var3);
                                this.ig(var2, var4);
                                bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                this.ig(var2, var4);
                                this.Gr = true;
                                this.O.a();
                                this.Gq.a();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void z() {
        this.jc = null;
        this.Gr = false;
    }

    private native double yb(double x, double y, double z, double fallbackY);

    private static native Object yc(char var0);
}
