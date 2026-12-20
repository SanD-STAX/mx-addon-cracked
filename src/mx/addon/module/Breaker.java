/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ao
 * [去混淆] 新类: mx.addon.module.Breaker
 * [去混淆] 真实模块名: Breaker
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Breaker）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.client.player.LocalPlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Breaker extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting webCleaner;

    public final mx.addon.setting.DoubleSetting ew;

    public static Breaker NK;

    private final mx.addon.setting.BooleanSetting face;

    final double[] At;

    private final mx.addon.setting.BooleanSetting head;

    private final mx.addon.setting.BooleanSetting forceDouble;

    public static List NO;

    private final mx.addon.setting.BooleanSetting burrow;

    private final mx.addon.setting.BooleanSetting cevPause;

    private final mx.addon.setting.BooleanSetting down;

    public final mx.addon.setting.DoubleSetting cD = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 6.0, 0.0, 8.0, 0.1).X((String) "m"));

    private final mx.addon.setting.BooleanSetting surround;

    final double[] NP;

    public static boolean $skidonion$26554610;

    private native boolean Dd(BlockPos pos);

    static {
        NativeLoader.___(340, Breaker.class);
        NativeRegistration.___340_10(Breaker.class);
    }

    private native List De();

    private native boolean tZ(BlockPos pos);

    private native boolean Db(BlockPos pos);

    public Breaker() {
        super((String) "Breaker", mx.addon.module.Category.Combat);
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 6.0, 0.0, 8.0, 0.1).X((String) "m"));
        this.burrow = this.bA(new mx.addon.setting.BooleanSetting((String) "Burrow", true));
        this.head = this.bA(new mx.addon.setting.BooleanSetting((String) "Head", true));
        this.face = this.bA(new mx.addon.setting.BooleanSetting((String) "Face", true));
        this.down = this.bA(new mx.addon.setting.BooleanSetting((String) "Down", false));
        this.surround = this.bA(new mx.addon.setting.BooleanSetting((String) "Surround", true));
        this.webCleaner = this.bA(new mx.addon.setting.BooleanSetting((String) "WebCleaner", false)).D((String) "蛛网清理");
        this.cevPause = this.bA(new mx.addon.setting.BooleanSetting((String) "CevPause", true));
        this.forceDouble = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceDouble", false));
        this.NP = new double[] { -0.8, 0.3, 1.1 };
        this.At = new double[] { 0.3, -0.3 };
        this.aU((String) "自动挖掘");
        NK = this;
    }

    @Override
    public void am() {
        if (!CevBreaker.OP.bb() || !this.cevPause.u()) {
            if (!AntiCrawl.As.Aw) {
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    Player var1 = mx.addon.support.CombatTargetUtils.Ec(this.cD.O());
                    if (var1 != null) {
                        this.Da(var1);
                    }
                    LocalPlayer var17 = Bh.player;
                    if (this.webCleaner.u() && mx.addon.module.PacketMine.xg() == null && MxAddon.g.iA(var17)) {
                        List var2 = this.De();
                        Iterator var3 = var2.iterator();
                        while (var3.hasNext()) {
                            double var4 = ((Float) var3.next()).floatValue();
                            for (double var9 : this.At) {
                                for (double var14 : this.At) {
                                    mx.addon.world.WorldUtils02 var16 = new mx.addon.world.WorldUtils02(var17.getX() + var14, var17.getY() + var4, var17.getZ() + var9);
                                    if (mx.addon.world.WorldUtils06.py(var16) == Blocks.COBWEB) {
                                        mx.addon.module.PacketMine.Eu.xn(var16);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public native boolean Dc(BlockPos pos, boolean block);

    private native void Da(Player player);

    private static native Object Dh(char var0);
}
