/*
 * [去混淆] 原类: a.a.a.b.b.a.x
 * [去混淆] 新类: mx.addon.command.PeekCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.ShulkerViewer;
import java.util.List;
import net.minecraft.world.item.ItemStack;

public class PeekCommand extends mx.addon.command.Command {

    private static ItemStack[] Mk;

    static Object a;

    @Override
    public void J(String[] parameters) {
        ShulkerViewer.BV(Bh.player.getMainHandItem(), Mk, true);
    }

    public PeekCommand() {
        super("peek", "");
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "peek", "" };

        Mk = new ItemStack[27];
    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
