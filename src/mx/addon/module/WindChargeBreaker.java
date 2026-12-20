/*
 * [去混淆] 原类: a.a.a.b.a.a.b.G
 * [去混淆] 新类: mx.addon.module.WindChargeBreaker
 * [去混淆] 真实模块名: WindChargeBreaker
 * [去混淆] 角色: Misc 分类模块类（真实模块名: WindChargeBreaker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.entity.EntityType;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WindChargeBreaker extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 0.0, 0.0, 1.0, 0.01));

    public static boolean $skidonion$1646570194;

    @EventSubscribe
    public void EJ(mx.addon.event.EntityAddEvent event) {
        if (event.h().getType() == EntityType.WIND_CHARGE && event.h().distanceToSqr(Bh.player) < this.range.O() * this.range.O()) {
            MxAddon.m.Cn(MxAddon.m.MV + 180.0F, -MxAddon.m.MW);
            Bh.getConnection().send(ServerboundInteractPacket.createAttackPacket(event.h(), Bh.player.isShiftKeyDown()));
            Bh.getConnection().send(ServerboundInteractPacket.createAttackPacket(event.h(), Bh.player.isShiftKeyDown()));
            Bh.getConnection().send(ServerboundInteractPacket.createAttackPacket(event.h(), Bh.player.isShiftKeyDown()));
        }
    }

    static {
        NativeLoader.___(374, WindChargeBreaker.class);
        NativeRegistration.___374_10(WindChargeBreaker.class);
    }

    public WindChargeBreaker() {
        super((String) "WindChargeBreaker", mx.addon.module.Category.Misc);
    }

    private static native Object EK(char var0);
}
