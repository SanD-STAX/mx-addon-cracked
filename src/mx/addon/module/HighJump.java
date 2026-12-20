/*
 * [去混淆] 原类: a.a.a.b.a.a.g.R
 * [去混淆] 新类: mx.addon.module.HighJump
 * [去混淆] 真实模块名: HighJump
 * [去混淆] 角色: Movement 分类模块类（真实模块名: HighJump）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.Vec3Accessor;
import net.minecraft.world.item.Item;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HighJump extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting updateVelocity;

    private boolean Ke;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.BooleanSetting always;

    private final mx.addon.math.CooldownTimer Kd;

    private final mx.addon.setting.DoubleSetting hurtTime;

    private final mx.addon.setting.BooleanSetting inventory;

    public static HighJump JZ;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", HighJumpMode.fe)).ap((String) "模式");

    private final mx.addon.setting.DoubleSetting velocity;

    private final mx.addon.setting.BooleanSetting autoPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoPlace", false, () -> this.mode.aq(HighJumpMode.fe) || this.mode.aq(HighJumpMode.ff))).D((String) "自动放置");

    public static boolean $skidonion$1223064463;

    @Override
    public void am() {
        if (this.mode.aq(HighJumpMode.fh)) {
            if (Bh.options.keyJump.isDown() && Bh.player.onGround()) {
                this.zC();
            }
        } else {
            if (this.Ke && this.Kd.e(this.hurtTime.O())) {
                this.zB();
                this.Ke = false;
            }
            if (this.mode.aq(HighJumpMode.fe) && this.autoPlace.u()) {
                for (Direction var4 : Direction.BY_2D_DATA) {
                    BlockPos var5 = Bh.player.blockPosition().relative(var4);
                    if (mx.addon.world.WorldUtils06.IX(var5)) {
                        mx.addon.support.CombatTargetUtils.DV(var5, true, true);
                        return;
                    }
                }
                if (!Bh.player.isUsingItem()) {
                    int var8 = this.xt();
                    if (var8 != -1) {
                        int var9 = Bh.player.getInventory().selected;
                        for (Direction var6 : Direction.BY_2D_DATA) {
                            BlockPos var7 = Bh.player.blockPosition().relative(var6);
                            if (!mx.addon.world.WorldUtils06.IZ(var7)) {
                                this.ig(var8, var9);
                                mx.addon.world.WorldUtils06.Ja(var7, true);
                                this.ig(var9, var8);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    private native void zB();

    @EventSubscribe
    private void cr(mx.addon.event.PacketReceiveEvent event) {
        if ((this.mode.aq(HighJumpMode.ff) || this.mode.aq(HighJumpMode.fg)) && !bG() && event.o() instanceof ClientboundDamageEventPacket var3 && var3.entityId() == Bh.player.getId()) {
            this.Ke = true;
            this.Kd.a();
        }
    }

    @Override
    public void v() {
        if (!bG()) {
            this.Ke = false;
            if (!this.mode.aq(HighJumpMode.fh) || !this.always.u()) {
                this.zC();
            }
        }
    }

    static {
        NativeLoader.___(301, HighJump.class);
        NativeRegistration.___301_40(HighJump.class);
    }

    public HighJump() {
        super((String) "HighJump", mx.addon.module.Category.Movement);
        this.inventory = this.bA(new mx.addon.setting.BooleanSetting((String) "Inventory", false, () -> this.mode.aq(HighJumpMode.fe) || this.mode.aq(HighJumpMode.ff))).D((String) "背包交换");
        this.velocity = this.bz(new mx.addon.setting.DoubleSetting((String) "Velocity", 1.5, 0.1, 2.0)).Z((String) "速度");
        this.updateVelocity = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateVelocity", 1.0, 0.0, 10.0)).Z((String) "更新速度");
        this.hurtTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HurtTime", 250, 0, 500)).Z((String) "受击时间");
        this.always = this.bA(new mx.addon.setting.BooleanSetting((String) "Always", false, () -> this.mode.aq(HighJumpMode.fh))).D((String) "总是");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", false)).D((String) "自动禁用");
        this.Kd = new mx.addon.math.CooldownTimer();
        this.Ke = false;
        this.aU((String) "高跳");
        JZ = this;
    }

    private native int pv(Item item);

    private native void ig(int slot, int select);

    private native void zC();

    @EventSubscribe(c = 200)
    public void zA(mx.addon.event.PacketReceiveEvent event) {
        if ((this.mode.aq(HighJumpMode.fe) || this.mode.aq(HighJumpMode.fh)) && event.o() instanceof ClientboundExplodePacket var3) {
            if (this.mode.aq(HighJumpMode.fh) && var3.getExplosionSound() != SoundEvents.WIND_CHARGE_BURST) {
                return;
            }
            if (this.mode.aq(HighJumpMode.fe) && var3.getExplosionSound() != SoundEvents.GENERIC_EXPLODE) {
                return;
            }
            if (Bh.player.distanceToSqr(var3.getX(), var3.getY(), var3.getZ()) > 9.0) {
                return;
            }
            this.zB();
        }
    }

    @EventSubscribe(c = -200)
    public void cF(mx.addon.event.EntityVelocityEvent event) {
        if (event.h() == Bh.player && event.L() > 0.0) {
            ((Vec3Accessor) Bh.player.getDeltaMovement()).setY(Bh.player.getDeltaMovement().y() * this.updateVelocity.O());
        }
    }

    private native int xt();

    private static native Object zE(char var0);
}
