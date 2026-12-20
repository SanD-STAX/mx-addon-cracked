/*
 * [去混淆] 原类: a.a.a.b.a.a.b.v
 * [去混淆] 新类: mx.addon.module.AntiDismount
 * [去混淆] 真实模块名: AntiDismount
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AntiDismount）
 */
package mx.addon.module;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiDismount extends mx.addon.module.Module {

    private VehicleEntity Im;

    public static boolean $skidonion$1648657231;

    @Override
    public void v() {
        this.Im = null;
    }

    public AntiDismount() {
        super((String) "AntiDismount", mx.addon.module.Category.Misc);
        this.aU((String) "防脱落");
    }

    static {
        NativeLoader.___(284, AntiDismount.class);
        NativeRegistration.___284_20(AntiDismount.class);
    }

    @Override
    public void am() {
        if (Bh.options.keyShift.isDown()) {
            this.Im = null;
        } else {
            if (Bh.player.isPassenger() && Bh.player.getVehicle() instanceof VehicleEntity var2) {
                this.Im = var2;
            }
            if (!Bh.player.isPassenger() && this.Im != null) {
                Bh.getConnection().send(ServerboundInteractPacket.createInteractionPacket(this.Im, false, InteractionHand.MAIN_HAND));
            }
        }
    }

    private static native Object a(char var0);
}
