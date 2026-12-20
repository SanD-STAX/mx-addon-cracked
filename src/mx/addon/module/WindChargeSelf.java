/*
 * [去混淆] 原类: a.a.a.b.a.a.c.o
 * [去混淆] 新类: mx.addon.module.WindChargeSelf
 * [去混淆] 真实模块名: WindChargeSelf
 * [去混淆] 角色: Player 分类模块类（真实模块名: WindChargeSelf）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WindChargeSelf extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 1.5, 0.0, 10.0, 0.01)).X((String) "s").Z((String) "延迟");

    public static WindChargeSelf Gk;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true)).D((String) "背包交换");

    public static boolean $skidonion$243951371;

    static {
        NativeLoader.___(253, WindChargeSelf.class);
        NativeRegistration.___253_00(WindChargeSelf.class);
    }

    private native int pv(Item item);

    public native boolean xV();

    public WindChargeSelf() {
        super((String) "WindChargeSelf", mx.addon.module.Category.Player);
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "自我风弹");
        Gk = this;
    }

    @Override
    public void am() {
        if (this.xV()) {
            this.O.a();
            MxAddon.g.hy = false;
            int var1 = this.pv(Items.WIND_CHARGE);
            if (var1 != -1) {
                Vec3 var2 = null;
                for (Direction var6 : Direction.values()) {
                    BlockPos var7 = Bh.player.blockPosition().relative(var6);
                    if (!Bh.level.isEmptyBlock(var7) && Bh.level.getBlockState(var7).isCollisionShapeFullBlock(Bh.level, var7)) {
                        var2 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var7, var6);
                    }
                }
                if (var2 == null) {
                    for (Direction var16 : Direction.values()) {
                        for (Direction var10 : Direction.values()) {
                            BlockPos var11 = Bh.player.blockPosition().relative(var16).relative(var10);
                            if (!Bh.level.isEmptyBlock(var11) && Bh.level.getBlockState(var11).isCollisionShapeFullBlock(Bh.level, var11)) {
                                var2 = mx.addon.math.GeometryUtils.r(Bh.player.getEyePosition(), var11, var10);
                            }
                        }
                    }
                }
                if (var2 != null) {
                    int var13 = mx.addon.nativebridge.NativeBridge03.Af();
                    MxAddon.m.Co(var2);
                    this.ig(var1, var13);
                    bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                    this.ig(var1, var13);
                    MxAddon.g.hy = true;
                }
            }
        }
    }

    private native void ig(int slot, int select);

    private static native Object xX(char var0);
}
