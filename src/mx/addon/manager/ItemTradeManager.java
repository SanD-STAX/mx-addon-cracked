/*
 * [去混淆] 原类: a.a.a.c.a.j
 * [去混淆] 新类: mx.addon.manager.ItemTradeManager
 * [去混淆] 角色: ItemTradeManager - trades.txt 与物品本地化名映射
 */
package mx.addon.manager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.minecraft.world.item.Items;
import org.apache.commons.io.IOUtils;

public class ItemTradeManager extends mx.addon.config.MxPaths {

    private final ArrayList o = new ArrayList();

    static Object p;

    public boolean G(String name) {
        return this.o.contains(name) || this.o.contains(name.replace("block.minecraft.", "").replace("item.minecraft.", ""));
    }

    public void F() {
        this.o.clear();
    }

    public void J() {
        try {
            File var1 = a("trades.txt");
            if (!var1.exists()) {
                this.I(Items.ENCHANTED_BOOK.getDescriptionId());
                this.I(Items.DIAMOND_BLOCK.getDescriptionId());
                return;
            }
            try (FileInputStream var2 = new FileInputStream(var1)) {
                for (String var5 : IOUtils.readLines(var2, StandardCharsets.UTF_8)) {
                    this.I(var5);
                }
            }
        } catch (Exception var8) {
            var8.printStackTrace();
        }
    }

    public void I(String name) {
        if (!this.o.contains(name = name.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
            this.o.add(name);
        }
    }

    public void H(String name) {
        name = name.replace("block.minecraft.", "").replace("item.minecraft.", "");
        this.o.remove(name);
    }

    public void K() {
        try {
            File var1 = a("trades.txt");
            PrintWriter var2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var1), StandardCharsets.UTF_8));
            for (String var4 : (java.lang.Iterable<String>) (this.o)) {
                var2.println(var4);
            }
            var2.close();
        } catch (Exception var5) {
            var5.printStackTrace();
        }
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      p = new Object[] { "block.minecraft.", "", "item.minecraft.", "trades.txt" };

    }

    public ArrayList E() {
        return this.o;
    }

    public ItemTradeManager() {
        this.J();
    }

    private static Object L(char var0) {
        return ((Object[]) p)[var0];
    }
}
