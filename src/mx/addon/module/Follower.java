/*
 * [去混淆] 原类: a.a.a.b.a.a.h.Y
 * [去混淆] 新类: mx.addon.module.Follower
 * [去混淆] 真实模块名: Follower
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Follower）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Follower extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.BooleanSetting firework;

    public static Follower Hq;

    private final mx.addon.setting.DoubleSetting vertical;

    private Vec3 Hx;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private boolean Hu;

    private String Hv;

    private final mx.addon.setting.DoubleSetting fireworkDelay;

    private final mx.addon.math.CooldownTimer cJ;

    private final mx.addon.setting.DoubleSetting horizontal;

    private final mx.addon.setting.BooleanSetting stopWhenMove = this.bA(new mx.addon.setting.BooleanSetting((String) "StopWhenMove", true)).D((String) "移动停止");

    private final mx.addon.setting.DoubleSetting predict;

    private Vec3 Hw;

    public static boolean $skidonion$1047654872;

    public native Vec2 yv();

    private native boolean yx(Player player);

    public native float yw();

    @Override
    public void am() {
        Vec3 var1 = this.Hw;
        Vec3 var2 = null;
        for (Player var4 : (java.lang.Iterable<Player>) (MxAddon.x.tm())) {
            if (var4.getGameProfile().getName().equals(this.Hv)) {
                if (var4.isDeadOrDying()) {
                    this.bl();
                    return;
                }
                this.Hw = var4.position();
                var2 = this.Hw;
                break;
            }
        }
        if (this.predict.O() > 0.0 && var1 != null && var2 != null) {
            double var15 = this.Hw.x() - var1.x();
            double var16 = this.Hw.z() - var1.z();
            this.Hx = new Vec3(this.Hw.x() + var15 * this.predict.O(), this.Hw.y(), this.Hw.z() + var16 * this.predict.O());
        } else {
            double var5 = this.Hw.x() - Bh.player.getX();
            double var7 = this.Hw.z() - Bh.player.getZ();
            double var9 = Math.sqrt(var5 * var5 + var7 * var7) + (Double.MIN_NORMAL);
            this.Hw = this.Hw.add(var5 * 10.0 / var9, 0.0, var7 * 10.0 / var9);
            this.Hx = this.Hw;
        }
        if (this.Hx.y() - Bh.player.getY() > this.vertical.O() && (mx.addon.module.ElytraFly.Dl.xc() || mx.addon.module.JiaFei.JB.xc())) {
            if (this.cJ.d(this.fireworkDelay.O())) {
                if (this.inventorySwap.u()) {
                    int var11 = mx.addon.nativebridge.NativeBridge03.xO(Items.FIREWORK_ROCKET);
                    if (var11 == -1) {
                        return;
                    }
                    int var13 = mx.addon.nativebridge.NativeBridge03.Af();
                    mx.addon.nativebridge.NativeBridge03.zS(var11, var13);
                    bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, Bh.player.getYRot(), -90.0F));
                    mx.addon.nativebridge.NativeBridge03.zS(var11, var13);
                } else {
                    int var12 = mx.addon.nativebridge.NativeBridge03.pv(Items.FIREWORK_ROCKET);
                    if (var12 == -1) {
                        return;
                    }
                    int var14 = mx.addon.nativebridge.NativeBridge03.Af();
                    mx.addon.nativebridge.NativeBridge03.zU(var12);
                    bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, Bh.player.getYRot(), -90.0F));
                    mx.addon.nativebridge.NativeBridge03.zU(var14);
                }
                this.cJ.a();
                this.Hu = true;
            }
        } else {
            this.Hu = false;
        }
    }

    static {
        NativeLoader.___(264, Follower.class);
        NativeRegistration.___264_50(Follower.class);
    }

    @Override
    public void z() {
        if (Bh.player != null) {
            Bh.player.input.forwardImpulse = 0.0F;
        }
        this.Hv = null;
        this.Hx = null;
    }

    @Override
    public String ak() {
        return this.Hv == null ? null : this.Hv;
    }

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else if (mx.addon.module.ElytraFly.Dl.bc() && mx.addon.module.JiaFei.JB.bc()) {
            mx.addon.manager.CommandManager.bm((String) "§cFollower requires ElytraFly or JiaFei to be enabled");
            this.bl();
        } else {
            Player var1 = null;
            for (Player var3 : (java.lang.Iterable<Player>) (mx.addon.support.CombatTargetUtils.DT(256.0))) {
                if (this.yx(var3) && (var1 == null || var3.distanceToSqr(Bh.player) < var1.distanceToSqr(Bh.player))) {
                    var1 = var3;
                }
            }
            if (var1 == null) {
                mx.addon.manager.CommandManager.bm((String) "§cNo target found");
                this.bl();
            }
            this.Hv = var1.getGameProfile().getName();
            this.cJ.a();
            this.Hu = false;
        }
    }

    public native boolean yu();

    public Follower() {
        super((String) "Follower", mx.addon.module.Category.Combat);
        this.firework = this.bA(new mx.addon.setting.BooleanSetting((String) "Firework", true)).D((String) "烟花").B();
        this.fireworkDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "FireworkDelay", 1.5, 0.0, 15.0, 0.1, this.firework::y)).Z((String) "烟花延迟").X((String) "s");
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, this.firework::y)).D((String) "背包交换");
        this.vertical = this.bz(new mx.addon.setting.DoubleSetting((String) "Vertical", 3.0, 1.0, 10.0, 0.1)).Z((String) "竖直距离");
        this.horizontal = this.bz(new mx.addon.setting.DoubleSetting((String) "Horizontal", 3.0, 1.0, 10.0, 0.1)).Z((String) "水平距离");
        this.predict = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 0, 0, 20)).Z((String) "预测时间");
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 30, 15, 180)).Z((String) "视角");
        this.cJ = new mx.addon.math.CooldownTimer();
        this.aU((String) "追人");
        Hq = this;
    }

    private static native Object yz(char var0);
}
