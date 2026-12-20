/*
 * [去混淆] 原类: a.a.a.b.a.a.c.y
 * [去混淆] 新类: mx.addon.module.LowHealthTP
 * [去混淆] 真实模块名: LowHealthTP
 * [去混淆] 角色: Player 分类模块类（真实模块名: LowHealthTP）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import java.util.Random;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.sounds.SoundEvents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class LowHealthTP extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting safeHole;

    private final mx.addon.math.CooldownTimer Gq;

    private boolean Gr;

    private final mx.addon.setting.DoubleSetting holeRange;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private boolean UY;

    private final Random lp;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting threshold = this.bz(new mx.addon.setting.DoubleSetting((String) "Threshold", 6.0, 1.0, 20.0, 0.5).Z((String) "触发血量"));

    private final mx.addon.setting.DoubleSetting tpDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "TPDistance", 15.0, 1.0, 64.0, 0.5).X((String) "m").Z((String) "TP距离"));

    public static LowHealthTP UV;

    public static boolean $skidonion$203003327;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (!bG() && Bh.getConnection() != null) {
            float var2 = mx.addon.nativebridge.NativeBridge02.zq(Bh.player);
            boolean var3 = var2 <= this.threshold.P();
            if (!var3) {
                this.UY = false;
            } else if (!this.UY) {
                if (this.Gr) {
                    if (!this.O.e(1500.0)) {
                        return;
                    }
                    this.Gr = false;
                }
                if (!Bh.player.getCooldowns().isOnCooldown(Items.WIND_CHARGE)) {
                    if (this.Gq.h(this.cooldown.Q())) {
                        int var4 = this.pv(Items.WIND_CHARGE);
                        if (var4 != -1) {
                            Vec3 var5 = this.np();
                            if (var5 != null) {
                                int var6 = mx.addon.nativebridge.NativeBridge03.Af();
                                MxAddon.m.Co(var5);
                                this.ig(var4, var6);
                                bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                this.ig(var4, var6);
                                this.Gr = true;
                                this.UY = true;
                                this.O.a();
                                this.Gq.a();
                            }
                        }
                    }
                }
            }
        }
    }

    private native int pv(Item item);

    @EventSubscribe
    public void kD(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.Gr) {
            if (event.o() instanceof ClientboundExplodePacket var3) {
                if (var3.getExplosionSound() == SoundEvents.WIND_CHARGE_BURST) {
                    if (!(Bh.player.distanceToSqr(var3.getX(), var3.getY(), var3.getZ()) > 5.0)) {
                        this.Gr = false;
                        this.O.a();
                        this.IF();
                    }
                }
            }
        }
    }

    private native Vec3 IG();

    static {
        NativeLoader.___(444, LowHealthTP.class);
        NativeRegistration.___444_50(LowHealthTP.class);
    }

    private native void ig(int slot, int select);

    private native void IF();

    private native Vec3 np();

    @Override
    public void v() {
        this.UY = false;
        this.Gr = false;
        this.O.a();
    }

    @Override
    public void z() {
        this.Gr = false;
    }

    public LowHealthTP() {
        super((String) "LowHealthTP", (String) "Auto wind-charge teleport to safety when low on health.", mx.addon.module.Category.Player);
        this.safeHole = this.bA(new mx.addon.setting.BooleanSetting((String) "SafeHole", true).D((String) "基岩坑"));
        this.holeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "HoleRange", 16.0, 1.0, 64.0, 0.5).X((String) "m").Z((String) "坑搜索范围"));
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 0.0, 0.0, 1000.0, 50.0).X((String) "ms").Z((String) "额外冷却"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true).D((String) "背包交换"));
        this.O = new mx.addon.math.CooldownTimer();
        this.Gq = new mx.addon.math.CooldownTimer();
        this.lp = new Random();
        this.Gr = false;
        this.UY = false;
        this.aU((String) "残血TP");
        UV = this;
    }

    private static native Object IH(char var0);
}
