/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ax
 * [去混淆] 新类: mx.addon.module.AimBot
 * [去混淆] 真实模块名: AimBot
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AimBot）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.entity.player.Player;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AimBot extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 10, 0, 32)).Z((String) "范围");

    private final mx.addon.setting.DoubleSetting steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 1, 0, 100)).Z((String) "步长");

    public static boolean $skidonion$728612228;

    @EventSubscribe
    private void al(mx.addon.event.RotationRequestEvent event) {
        Player var2 = mx.addon.support.CombatTargetUtils.Ec(this.range.O());
        if (var2 != null) {
            if (Bh.player.isPassenger()) {
                MxAddon.m.Cl(var2.getEyePosition());
            } else {
                event.g(var2.getEyePosition(), this.steps.P(), 10.0F);
            }
        }
    }

    static {
        NativeLoader.___(364, AimBot.class);
        NativeRegistration.___364_10(AimBot.class);
    }

    public AimBot() {
        super((String) "AimBot", mx.addon.module.Category.Combat);
        this.aU((String) "瞄准机器人");
    }

    private static native Object a(char var0);
}
