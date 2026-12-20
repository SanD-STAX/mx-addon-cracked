/*
 * [去混淆] 原类: a.a.a.b.a.a.i.q
 * [去混淆] 新类: mx.addon.module.FakeCoords
 * [去混淆] 真实模块名: FakeCoords
 * [去混淆] 角色: Client 分类模块类（真实模块名: FakeCoords）
 */
package mx.addon.module;

import java.util.Random;
import net.minecraft.world.level.Level;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FakeCoords extends mx.addon.module.Module {

    private long uj;

    private boolean uo;

    private int um;

    private int ul;

    private boolean un;

    private int uk;

    private long uh;

    public static FakeCoords uf;

    private final mx.addon.setting.DoubleSetting ug = this.bz(new mx.addon.setting.DoubleSetting((String) "百万偏移", 10.0, 1.0, 100.0, 1.0)).Z((String) "百万偏移");

    private long ui;

    private final Random lp = new Random();

    public static boolean $skidonion$563212842;

    @Override
    public void v() {
        if (Bh.player != null && Bh.level != null) {
            this.uo = Bh.level.dimension().equals(Level.NETHER);
            this.uk = Bh.player.getBlockX();
            this.ul = Bh.player.getBlockY();
            this.um = Bh.player.getBlockZ();
            long var1 = (long) this.ug.O() * 1000000L;
            this.uh = this.uk + (this.lp.nextBoolean() ? 1 : -1) * (this.lp.nextInt((int) Math.max(var1, 1L)) + 1);
            this.uj = this.um + (this.lp.nextBoolean() ? 1 : -1) * (this.lp.nextInt((int) Math.max(var1, 1L)) + 1);
            this.ui = this.ul;
            this.un = this.lp.nextBoolean();
        }
    }

    public FakeCoords() {
        super((String) "FakeCoords", mx.addon.module.Category.Client);
        this.aU((String) "假坐标");
        uf = this;
    }

    static {
        NativeLoader.___(164, FakeCoords.class);
        NativeRegistration.___164_20(FakeCoords.class);
    }

    public String pC() {
        if (Bh.player != null && Bh.level != null) {
            int var1 = Bh.player.getBlockX() - this.uk;
            int var2 = Bh.player.getBlockZ() - this.um;
            int var3 = Bh.player.getBlockY() - this.ul;
            int var4;
            int var5;
            if (this.un) {
                var4 = (int) (this.uh + var2);
                var5 = (int) (this.uj + var1);
            } else {
                var4 = (int) (this.uh + var1);
                var5 = (int) (this.uj + var2);
            }
            int var6 = (int) (this.ui + var3);
            float var7 = !this.uo ? 0.125F : 8.0F;
            int var8 = (int) ((double) var4 * var7);
            int var9 = (int) ((double) var5 * var7);
            return "XYZ §f" + (this.uo ? var4 + ", " + var6 + ", " + var5 + " §7[§f" + var8 + ", " + var9 + "§7]§f" : var4 + ", " + var6 + ", " + var5 + "§7 [§f" + var8 + ", " + var9 + "§7]");
        } else {
            return (String) "";
        }
    }

    private static native Object pD(char var0);
}
