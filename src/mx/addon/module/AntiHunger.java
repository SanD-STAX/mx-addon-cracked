/*
 * [去混淆] 原类: a.a.a.b.a.a.d.d
 * [去混淆] 新类: mx.addon.module.AntiHunger
 * [去混淆] 真实模块名: AntiHunger
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: AntiHunger）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiHunger extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting bx = this.bA(new mx.addon.setting.BooleanSetting((String) "疾跑", false));

    private final mx.addon.setting.BooleanSetting by = this.bA(new mx.addon.setting.BooleanSetting((String) "地面", true));

    public static AntiHunger bw;

    public static boolean $skidonion$381694618;

    @EventSubscribe(c = -100)
    public void C(PacketSendEvent event) {
        if (!BowBomb.HJ) {
            if (!mx.addon.module.AutoPearl.bP && !Phase.Sc.bb()) {
                if (event.o() instanceof ServerboundPlayerCommandPacket var3 && this.bx.u() && var3.getAction() == Action.START_SPRINTING) {
                    event.p();
                }
                if (event.o() instanceof ServerboundMovePlayerPacket && this.by.u() && Bh.player.fallDistance <= 0.0F && !Bh.gameMode.isDestroying()) {
                    ((ServerboundMovePlayerPacketAccessor) event.o()).setOnGround(false);
                }
            }
        }
    }

    static {
        NativeLoader.___(35, AntiHunger.class);
        NativeRegistration.___35_10(AntiHunger.class);
    }

    public AntiHunger() {
        super((String) "AntiHunger", mx.addon.module.Category.Exploit);
        this.aU((String) "防掉饱食度");
        bw = this;
    }

    private static native Object a(char var0);
}
