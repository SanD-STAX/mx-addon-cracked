/*
 * [去混淆] 原类: a.a.a.c.a.v
 * [去混淆] 新类: mx.addon.manager.KitManager
 * [去混淆] 角色: KitManager - .kit 文件与 kits/cleaner 配置
 */
package mx.addon.manager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.commons.io.IOUtils;

public class KitManager extends mx.addon.config.MxPaths {

    private final ArrayList o = new ArrayList();

    public final File v = c("kits");

    static Object w;

    public boolean ad(String name) {
        File var2 = new File(this.v, name + ".kit");
        return var2.exists() && var2.delete();
    }

    public Map ab(String name) {
        HashMap var2 = new HashMap();
        try {
            File var3 = new File(this.v, name + ".kit");
            if (!var3.exists()) {
                return var2;
            } else {
                try (FileInputStream var4 = new FileInputStream(var3)) {
                    for (String var7 : IOUtils.readLines(var4, StandardCharsets.UTF_8)) {
                        String[] var8 = var7.split(":");
                        if (var8.length != 2) {
                            throw new IllegalArgumentException("Invalid kit config file");
                        }
                        try {
                            int var9 = Integer.parseInt(var8[0]);
                            int var10 = Integer.parseInt(var8[1]);
                            var2.put(var9, Item.byId(var10));
                        } catch (NumberFormatException var12) {
                            throw new IllegalArgumentException("Invalid kit config file");
                        }
                    }
                }
                return var2;
            }
        } catch (Exception var14) {
            var14.printStackTrace();
            return Map.of();
        }
    }

    static {
        // [deobfuscated] recovered string pool (8 entries)
      w = new Object[] { ":", "Invalid kit config file", ".kit", "block.minecraft.", "", "item.minecraft.", "cleaner.txt", "kits" };

    }

    public void H(String name) {
        name = name.replace("block.minecraft.", "").replace("item.minecraft.", "");
        this.o.remove(name);
    }

    public void J() {
        try {
            File var1 = a("cleaner.txt");
            if (!var1.exists()) {
                this.I(Items.NETHERITE_SWORD.getDescriptionId());
                this.I(Items.NETHERITE_PICKAXE.getDescriptionId());
                this.I(Items.NETHERITE_HELMET.getDescriptionId());
                this.I(Items.NETHERITE_CHESTPLATE.getDescriptionId());
                this.I(Items.NETHERITE_LEGGINGS.getDescriptionId());
                this.I(Items.NETHERITE_BOOTS.getDescriptionId());
                this.I(Items.OBSIDIAN.getDescriptionId());
                this.I(Items.ENDER_CHEST.getDescriptionId());
                this.I(Items.ENDER_PEARL.getDescriptionId());
                this.I(Items.ENCHANTED_GOLDEN_APPLE.getDescriptionId());
                this.I(Items.EXPERIENCE_BOTTLE.getDescriptionId());
                this.I(Items.COBWEB.getDescriptionId());
                this.I(Items.POTION.getDescriptionId());
                this.I(Items.SPLASH_POTION.getDescriptionId());
                this.I(Items.TOTEM_OF_UNDYING.getDescriptionId());
                this.I(Items.END_CRYSTAL.getDescriptionId());
                this.I(Items.ELYTRA.getDescriptionId());
                this.I(Items.FLINT_AND_STEEL.getDescriptionId());
                this.I(Items.PISTON.getDescriptionId());
                this.I(Items.STICKY_PISTON.getDescriptionId());
                this.I(Items.REDSTONE_BLOCK.getDescriptionId());
                this.I(Items.GLOWSTONE.getDescriptionId());
                this.I(Items.RESPAWN_ANCHOR.getDescriptionId());
                this.I(Items.ANVIL.getDescriptionId());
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

    public void Z(String name) throws FileNotFoundException {
        HashMap var2 = new HashMap();
        for (int var3 = 0; var3 < 36; var3++) {
            var2.put(var3, mx.addon.nativebridge.NativeBridge03.Aa(var3).getItem());
        }
        for (int var4 = 500; var4 < 504; var4++) {
            var2.put(var4, mx.addon.module.XCarry.Kz.AH(var4 - 500).getItem());
        }
        this.aa(name, var2);
    }

    public KitManager() {
        this.J();
    }

    public List ac() {
        ArrayList var1 = new ArrayList();
        if (this.v.exists() && this.v.isDirectory()) {
            File[] var2 = this.v.listFiles((dir, name) -> name.endsWith(".kit"));
            if (var2 == null) {
                return var1;
            } else {
                for (File var6 : var2) {
                    try {
                        var1.add(Integer.parseInt(var6.getName().replace(".kit", "")));
                    } catch (NumberFormatException var8) {
                    }
                }
                return var1;
            }
        } else {
            return var1;
        }
    }

    public ArrayList E() {
        return this.o;
    }

    public void K() {
        try {
            File var1 = a("cleaner.txt");
            PrintWriter var2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var1), StandardCharsets.UTF_8));
            for (String var4 : (java.lang.Iterable<String>) (this.o)) {
                var2.println(var4);
            }
            var2.close();
        } catch (Exception var5) {
            var5.printStackTrace();
        }
    }

    public void F() {
        this.o.clear();
    }

    public boolean Y(String name) {
        return this.o.contains(name) || this.o.contains(name.replace("block.minecraft.", "").replace("item.minecraft.", ""));
    }

    public void aa(String name, Map layout) throws FileNotFoundException {
        File var3 = new File(this.v, name + ".kit");
        var3.getParentFile().mkdirs();
        PrintWriter var4 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(var3), StandardCharsets.UTF_8));
        for (Entry var6 : (java.lang.Iterable<Entry>) (layout.entrySet())) {
            var4.println(var6.getKey() + ":" + Item.getId((Item) var6.getValue()));
        }
        var4.close();
    }

    private static Object af(char var0) {
        return ((Object[]) w)[var0];
    }
}
