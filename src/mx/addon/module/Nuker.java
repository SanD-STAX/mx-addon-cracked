/*
 * [去混淆] 原类: a.a.a.b.a.a.b.B
 * [去混淆] 新类: mx.addon.module.Nuker
 * [去混淆] 真实模块名: Nuker
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Nuker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Nuker extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting down;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 4.0, 0.0, 8.0, 0.1));

    private final mx.addon.setting.DoubleSetting breaks;

    private final mx.addon.setting.BooleanSetting sand;

    public static boolean $skidonion$194164719;

    static {
        NativeLoader.___(327, Nuker.class);
        NativeRegistration.___327_00(Nuker.class);
    }

    public Nuker() {
        super((String) "Nuker", mx.addon.module.Category.Misc);
        this.down = this.bA(new mx.addon.setting.BooleanSetting((String) "Down", false));
        this.sand = this.bA(new mx.addon.setting.BooleanSetting((String) "Sand", false));
        this.breaks = this.bz(new mx.addon.setting.DoubleSetting((String) "Breaks", 10, 0, 20, this.sand::u));
        this.aU((String) "范围挖掘");
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (mx.addon.module.PacketMine.xg() == null || Bh.level.isEmptyBlock(mx.addon.module.PacketMine.xg())) {
            if (this.sand.u()) {
                if (!Bh.player.onGround()) {
                    return;
                }
                int var2 = 0;
                for (BlockPos var4 : (java.lang.Iterable<BlockPos>) (mx.addon.world.WorldUtils06.Jz(this.range.P(), Bh.player.getEyePosition()))) {
                    Direction var5;
                    if ((Blocks.SAND == Bh.level.getBlockState(var4).getBlock() || Blocks.RED_SAND == Bh.level.getBlockState(var4).getBlock()) && (var5 = mx.addon.world.WorldUtils06.Jn(var4)) != null) {
                        mx.addon.module.PlaceRender.Xa.Ks(var4);
                        MxAddon.m.Co(var4.getCenter());
                        bI(id -> new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var4, var5, id));
                        bI(id -> new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var4, var5, id));
                        bI(id -> new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var4, var5, id));
                        MxAddon.m.Ck();
                        if (++var2 >= this.breaks.O()) {
                            return;
                        }
                    }
                }
            } else {
                BlockPos var6 = this.BN();
                if (var6 != null) {
                    mx.addon.module.PacketMine.Eu.xm(var6);
                }
            }
        }
    }

    private native BlockPos BN();

    private static native Object BR(char var0);
}
