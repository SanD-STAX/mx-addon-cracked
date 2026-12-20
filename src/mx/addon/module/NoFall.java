/*
 * [去混淆] 原类: a.a.a.b.a.a.c.n
 * [去混淆] 新类: mx.addon.module.NoFall
 * [去混淆] 真实模块名: NoFall
 * [去混淆] 角色: Player 分类模块类（真实模块名: NoFall）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoFall extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", NoFallMode.iG));

    private final mx.addon.setting.DoubleSetting distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 3.0, 0.0, 8.0, 0.1));

    public static boolean $skidonion$1774655625;

    static {
        NativeLoader.___(249, NoFall.class);
        NativeRegistration.___249_00(NoFall.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (!bG() && !mx.addon.module.CrystalHammer.mN() && !mx.addon.module.VClipMace.mN() && !mx.addon.module.VoidMace.mN() && !mx.addon.module.VoidHammer.mN()) {
            if (this.mode.aq(NoFallMode.iH) && this.xP()) {
                Bh.getConnection().send(new PosRot(Bh.player.getX(), Bh.player.getY() + 1.0E-9, Bh.player.getZ(), Bh.player.getYRot(), Bh.player.getXRot(), false));
                Bh.player.resetFallDistance();
            }
        }
    }

    private native boolean xP();

    @Override
    public String ak() {
        return ((NoFallMode) this.mode.al()).name();
    }

    @EventSubscribe
    public void C(PacketSendEvent event) {
        if (!bG() && !mx.addon.module.CrystalHammer.mN() && !mx.addon.module.VClipMace.mN() && !mx.addon.module.VoidMace.mN() && !mx.addon.module.VoidHammer.mN()) {
            for (ItemStack var3 : Bh.player.getArmorSlots()) {
                if (var3.getItem() == Items.ELYTRA) {
                    return;
                }
            }
            if (this.mode.aq(NoFallMode.iG)) {
                if (event.o() instanceof ServerboundMovePlayerPacket var5 && Bh.player.fallDistance >= (float) this.distance.O() && !mx.addon.module.BowBomb.HJ) {
                    ((ServerboundMovePlayerPacketAccessor) var5).setOnGround(true);
                }
            }
        }
    }

    public NoFall() {
        super((String) "NoFall", (String) "Prevents fall damage.", mx.addon.module.Category.Player);
        this.aU((String) "没有摔落伤害");
    }

    private static native Object xQ(char var0);
}
