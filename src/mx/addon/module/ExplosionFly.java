/*
 * [去混淆] 原类: a.a.a.b.a.a.g.S
 * [去混淆] 新类: mx.addon.module.ExplosionFly
 * [去混淆] 真实模块名: ExplosionFly
 * [去混淆] 角色: Movement 分类模块类（真实模块名: ExplosionFly）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.ClientboundExplodePacketAccessor;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ExplosionFly extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting verticalSpeed;

    private final mx.addon.setting.DoubleSetting horizontalSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "HorizontalSpeed", 0.5, 0.1, 3.0)).Z((String) "水平速度");

    private ClientboundExplodePacket Kh;

    private final mx.addon.setting.DoubleSetting gravity;

    public static boolean $skidonion$1343814717;

    @EventSubscribe
    public void P(mx.addon.event.KeyboardInputEvent event) {
        if (Bh.options.keyShift.isDown() && this.Kh != null) {
            Bh.player.input.shiftKeyDown = false;
        }
    }

    @Override
    public void am() {
        if (!bG()) {
            if (this.Kh != null) {
                ClientboundExplodePacketAccessor var1 = (ClientboundExplodePacketAccessor) this.Kh;
                double[] var2 = mx.addon.nativebridge.NativeBridge01.aa(this.horizontalSpeed.O());
                var1.setVelocityX((float) var2[0]);
                var1.setVelocityZ((float) var2[1]);
                if (Bh.options.keyShift.isDown()) {
                    var1.setVelocityY(-this.verticalSpeed.P());
                } else if (Bh.player.input.jumping) {
                    var1.setVelocityY(this.verticalSpeed.P());
                } else {
                    var1.setVelocityY(this.gravity.P());
                }
                this.Kh.handle(Bh.getConnection());
                this.Kh = null;
            }
        }
    }

    @EventSubscribe(c = 200)
    private void qj(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundExplodePacket var3) {
            ClientboundExplodePacketAccessor var5 = (ClientboundExplodePacketAccessor) var3;
            ClientboundExplodePacketAccessor var4 = (ClientboundExplodePacketAccessor) this.Kh;
            if (this.Kh == null || var5.getY() > var4.getY()) {
                this.Kh = var3;
                event.p();
            }
        }
    }

    public ExplosionFly() {
        super((String) "ExplosionFly", mx.addon.module.Category.Movement);
        this.verticalSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "VerticalSpeed", 0.5, 0.1, 3.0)).Z((String) "垂直速度");
        this.gravity = this.bz(new mx.addon.setting.DoubleSetting((String) "Gravity", 0.5, 0.1, 3.0)).Z((String) "重力");
        this.aU((String) "爆炸飞行");
    }

    static {
        NativeLoader.___(303, ExplosionFly.class);
        NativeRegistration.___303_40(ExplosionFly.class);
    }

    private static native Object a(char var0);
}
