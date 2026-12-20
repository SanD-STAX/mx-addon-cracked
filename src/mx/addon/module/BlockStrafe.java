/*
 * [去混淆] 原类: a.a.a.b.a.a.g.s
 * [去混淆] 新类: mx.addon.module.BlockStrafe
 * [去混淆] 真实模块名: BlockStrafe
 * [去混淆] 角色: Movement 分类模块类（真实模块名: BlockStrafe）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BlockStrafe extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 10.0, 0.0, 20.0, 1.0).X((String) "%"));

    private final mx.addon.setting.DoubleSetting anchorSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "AnchorSpeed", 3.0, 0.0, 20.0, 1.0).X((String) "%"));

    public static BlockStrafe om;

    public static boolean $skidonion$265307389;

    @EventSubscribe
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (mx.addon.nativebridge.NativeBridge02.zn()) {
            double var2 = mx.addon.module.AutoAnchor.Bj.BI == null ? this.speed.O() : this.anchorSpeed.O();
            double var4 = 0.002873 * var2;
            double var6 = Bh.player.input.forwardImpulse;
            double var8 = Bh.player.input.leftImpulse;
            double var10 = Bh.player.getYRot();
            if (var6 == 0.0 && var8 == 0.0) {
                event.N(0.0);
                event.P(0.0);
            } else {
                if (var6 != 0.0 && var8 != 0.0) {
                    var6 *= Math.sin(Math.PI / 4);
                    var8 *= Math.cos(Math.PI / 4);
                }
                event.N(var6 * var4 * -Math.sin(Math.toRadians(var10)) + var8 * var4 * Math.cos(Math.toRadians(var10)));
                event.P(var6 * var4 * Math.cos(Math.toRadians(var10)) - var8 * var4 * -Math.sin(Math.toRadians(var10)));
            }
        }
    }

    static {
        NativeLoader.___(123, BlockStrafe.class);
        NativeRegistration.___123_10(BlockStrafe.class);
    }

    public BlockStrafe() {
        super((String) "BlockStrafe", mx.addon.module.Category.Movement);
        this.aU((String) "方块灵活移动");
        om = this;
    }

    private static native Object a(char var0);
}
