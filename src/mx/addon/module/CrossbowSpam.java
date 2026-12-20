/*
 * [去混淆] 原类: a.a.a.b.a.a.d.x
 * [去混淆] 新类: mx.addon.module.CrossbowSpam
 * [去混淆] 真实模块名: CrossbowSpam
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: CrossbowSpam）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CrossbowSpam extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 1, 0, 40)).Z((String) "延迟");

    public static boolean $skidonion$1476097176;

    @Override
    public void am() {
        if (Bh.player.isUsingItem() && Bh.player.getUsedItemHand() == InteractionHand.MAIN_HAND && Bh.player.getMainHandItem().getItem() == Items.CROSSBOW && Bh.player.getTicksUsingItem() >= this.delay.O()) {
            Bh.player.releaseUsingItem();
            bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.MV, MxAddon.m.MW));
        }
    }

    public CrossbowSpam() {
        super((String) "CrossbowSpam", mx.addon.module.Category.Exploit);
        this.aU((String) "快速弩");
    }

    static {
        NativeLoader.___(394, CrossbowSpam.class);
        NativeRegistration.___394_20(CrossbowSpam.class);
    }

    private static native Object a(char var0);
}
