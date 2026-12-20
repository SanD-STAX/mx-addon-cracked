/*
 * [去混淆] 原类: a.a.a.b.a.a.g.W
 * [去混淆] 新类: mx.addon.module.AntiVoid
 * [去混淆] 真实模块名: AntiVoid
 * [去混淆] 角色: Movement 分类模块类（真实模块名: AntiVoid）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.level.block.Blocks;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiVoid extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting voidHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "VoidHeight", -64.0, -64.0, 319.0, 1.0));

    private final mx.addon.setting.DoubleSetting height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 100.0, -40.0, 256.0, 1.0));

    public static boolean $skidonion$1870668107;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        boolean var2 = true;
        for (int var3 = (int) Bh.player.getY(); var3 > this.voidHeight.Q() - 1; var3--) {
            if (!Bh.level.getBlockState(new mx.addon.world.WorldUtils02(Bh.player.getX(), var3, Bh.player.getZ())).isAir() && Bh.level.getBlockState(new mx.addon.world.WorldUtils02(Bh.player.getX(), var3, Bh.player.getZ())).getBlock() != Blocks.VOID_AIR) {
                var2 = false;
                break;
            }
        }
        if (Bh.player.getY() < this.height.O() + this.voidHeight.O() && var2) {
            mx.addon.nativebridge.NativeBridge01.af(0.0);
        }
    }

    static {
        NativeLoader.___(334, AntiVoid.class);
        NativeRegistration.___334_10(AntiVoid.class);
    }

    public AntiVoid() {
        super((String) "AntiVoid", (String) "Allows you to fly over void blocks", mx.addon.module.Category.Movement);
        this.aU((String) "反虚空");
    }

    private static native Object a(char var0);
}
