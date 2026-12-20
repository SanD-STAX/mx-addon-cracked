/*
 * [去混淆] 原类: a.a.a.b.a.a.h.K
 * [去混淆] 新类: mx.addon.module.AntiCrawl
 * [去混淆] 真实模块名: AntiCrawl
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AntiCrawl）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiCrawl extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting whileSetting;

    private final mx.addon.setting.BooleanSetting web;

    final double[] At = new double[] { 0.0, 0.3, -0.3 };

    public static AntiCrawl As;

    public boolean Aw;

    public static boolean $skidonion$499522709;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.Aw = false;
        if (!Bh.player.isFallFlying()) {
            if (this.whileSetting.aq(AntiCrawlWhile.be) && mx.addon.world.WorldUtils06.py(Bh.player.blockPosition()) != Blocks.BEDROCK || Bh.player.isVisuallyCrawling() || this.whileSetting.aq(AntiCrawlWhile.bd) && MxAddon.n.kW(Bh.player.blockPosition())) {
                for (double var5 : this.At) {
                    for (double var10 : this.At) {
                        mx.addon.world.WorldUtils02 var12 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var5, Bh.player.getY() + 1.2, Bh.player.getZ() + var10);
                        if (this.tZ(var12)) {
                            mx.addon.module.PacketMine.Eu.xm(var12);
                            this.Aw = true;
                            return;
                        }
                        mx.addon.world.WorldUtils02 var13;
                        if (this.web.u() && Bh.level.getBlockState(var13 = new mx.addon.world.WorldUtils02(Bh.player.getX() + var5, Bh.player.getY(), Bh.player.getZ() + var10)).getBlock() == Blocks.COBWEB && this.tZ(var13)) {
                            mx.addon.module.PacketMine.Eu.xm(var13);
                            this.Aw = true;
                            return;
                        }
                    }
                }
            }
        }
    }

    public AntiCrawl() {
        super((String) "AntiCrawl", mx.addon.module.Category.Combat);
        this.whileSetting = this.bB(new mx.addon.setting.EnumSetting((String) "While", AntiCrawlWhile.bc));
        this.web = this.bA(new mx.addon.setting.BooleanSetting((String) "Web", true));
        this.Aw = false;
        this.aU((String) "反趴下");
        As = this;
    }

    static {
        NativeLoader.___(203, AntiCrawl.class);
        NativeRegistration.___203_20(AntiCrawl.class);
    }

    private native boolean tZ(BlockPos pos);

    private static native Object ua(char var0);
}
