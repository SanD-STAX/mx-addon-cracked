/*
 * [去混淆] 原类: a.a.a.b.a.a.i.G
 * [去混淆] 新类: mx.addon.module.EnvironmentTest
 * [去混淆] 真实模块名: EnvironmentTest
 * [去混淆] 角色: Client 分类模块类（真实模块名: EnvironmentTest）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendPostEvent;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EnvironmentTest extends mx.addon.module.Module {

    private EnvironmentTestMode Mh;

    private final mx.addon.math.CooldownTimer hz = new mx.addon.math.CooldownTimer();

    public static boolean $skidonion$58083038;

    static {
        NativeLoader.___(326, EnvironmentTest.class);
        NativeRegistration.___326_00(EnvironmentTest.class);
    }

    @Override
    public void v() {
        this.Mh = EnvironmentTestMode.mj;
    }

    @EventSubscribe
    private void oA(PacketSendPostEvent event) {
        if (event.o() instanceof ServerboundUseItemOnPacket) {
            this.hz.a();
        }
    }

    @Override
    public String ak() {
        return this.Mh == null ? (String) "" : this.Mh.name();
    }

    @EventSubscribe
    private void BM(mx.addon.event.EntityAddEvent event) {
        if (event.h() instanceof EndCrystal) {
            mx.addon.manager.CommandManager.bm(String.format((String) "Passed %d ms", this.hz.b()));
        }
    }

    public EnvironmentTest() {
        super((String) "EnvironmentTest", mx.addon.module.Category.Client);
        this.aU((String) "环境测试");
    }

    private static native Object BN(char var0);
}
