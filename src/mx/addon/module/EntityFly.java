/*
 * [去混淆] 原类: a.a.a.b.a.a.g.w
 * [去混淆] 新类: mx.addon.module.EntityFly
 * [去混淆] 真实模块名: EntityFly
 * [去混淆] 角色: Movement 分类模块类（真实模块名: EntityFly）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.Vec3Accessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EntityFly extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting rA;

    private final mx.addon.setting.DoubleSetting rB;

    private final mx.addon.setting.DoubleSetting ad;

    public static EntityFly rz;

    private final mx.addon.setting.BooleanSetting rC;

    public static boolean $skidonion$768049455;

    @EventSubscribe
    public void oK(mx.addon.event.EntityTickEvent event) {
        if (event.h() instanceof LivingEntity) {
            Entity var2 = event.h();
            if (var2.hasPassenger(Bh.player)) {
                LivingEntity var3 = (LivingEntity) var2;
                var3.yBodyRot = Bh.player.getYRot();
                var3.yHeadRot = Bh.player.getYRot();
                double[] var4 = mx.addon.nativebridge.NativeBridge01.aa(this.ad.O());
                double var5 = var4[0];
                double var7 = var4[1];
                double var9 = 0.0;
                if (Bh.options.keyJump.isDown()) {
                    var9 += this.rA.O() / 20.0;
                }
                if (Bh.options.keyShift.isDown()) {
                    var9 -= this.rA.O() / 20.0;
                }
                if (!Bh.options.keyJump.isDown() && !Bh.options.keyShift.isDown()) {
                    var9 -= this.rB.O() / 20.0;
                }
                ((Vec3Accessor) var3.getDeltaMovement()).setX(var5);
                ((Vec3Accessor) var3.getDeltaMovement()).setY(var9);
                ((Vec3Accessor) var3.getDeltaMovement()).setZ(var7);
            }
        }
    }

    public EntityFly() {
        super((String) "EntityFly", mx.addon.module.Category.Movement);
        this.aU((String) "实体飞行");
        this.ad = this.bz(new mx.addon.setting.DoubleSetting((String) "速度", 10.0, 0.0, 50.0, 0.1));
        this.rA = this.bz(new mx.addon.setting.DoubleSetting((String) "垂直速度", 6.0, 0.0, 20.0, 0.1));
        this.rB = this.bz(new mx.addon.setting.DoubleSetting((String) "下落速度", 0.1, 0.0, 20.0, 0.1));
        this.rC = this.bA(new mx.addon.setting.BooleanSetting((String) "取消服务器移动包", true));
        rz = this;
    }

    static {
        NativeLoader.___(147, EntityFly.class);
        NativeRegistration.___147_20(EntityFly.class);
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundMoveVehiclePacket && this.rC.u()) {
            event.p();
        }
    }

    private static native Object oL(char var0);
}
