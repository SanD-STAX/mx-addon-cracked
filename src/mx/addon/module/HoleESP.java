/*
 * [去混淆] 原类: a.a.a.b.a.a.f.e
 * [去混淆] 新类: mx.addon.module.HoleESP
 * [去混淆] 真实模块名: HoleESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: HoleESP）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HoleESP extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting fE;

    boolean gc;

    private final mx.addon.setting.ColorSetting wallSideBox;

    private final mx.addon.setting.ColorSetting safeFade;

    private final mx.addon.setting.ColorSetting wallSideFill;

    private List gh;

    private List ge;

    private final mx.addon.setting.ColorSetting wallBox;

    private final mx.addon.setting.ColorSetting wallFill;

    public final mx.addon.setting.DoubleSetting fF;

    public final mx.addon.setting.DoubleSetting fB;

    private final mx.addon.setting.ColorSetting unsafeFill;

    private final mx.addon.setting.ColorSetting unsafeFade;

    public final mx.addon.setting.DoubleSetting fA = this.bz(new mx.addon.setting.DoubleSetting((String) "StartFade", 5.0, 1.0, 20.0));

    private final mx.addon.setting.ColorSetting safeBox;

    private final mx.addon.setting.ColorSetting wallFade;

    private final mx.addon.math.CooldownTimer O;

    private List gg;

    private final List ga;

    private List gf;

    public final mx.addon.setting.BooleanSetting fG;

    private final mx.addon.setting.ColorSetting unsafeBox;

    public final mx.addon.setting.BooleanSetting fD;

    private final List fY;

    private final mx.addon.setting.DoubleSetting updateDelay;

    private final mx.addon.setting.ColorSetting safeFill;

    private final mx.addon.setting.ColorSetting airFill;

    private final List fZ;

    private final mx.addon.setting.ColorSetting airFade;

    private final List fX;

    private List gd;

    private final mx.addon.setting.ColorSetting wallSideFade;

    private final List gb;

    public final mx.addon.setting.DoubleSetting fC;

    private final mx.addon.setting.ColorSetting airBox;

    public static HoleESP fz;

    public static boolean $skidonion$13078454;

    static {
        NativeLoader.___(62, HoleESP.class);
        NativeRegistration.___62_00(HoleESP.class);
    }

    private boolean gT(BlockPos pos) {
        return Bh.level.getBlockState(pos).getBlock() == Blocks.BEDROCK;
    }

    HoleESPBlockType gU(BlockPos pos) {
        if (Bh.level.isEmptyBlock(pos) && (!this.fD.u() || pos.getY() == Bh.player.getBlockY() - 1 || pos.getY() == Bh.player.getBlockY()) && MxAddon.f.he(pos.above())) {
            return HoleESPBlockType.oo;
        } else {
            int var2 = 0;
            boolean var3 = true;
            for (Direction var7 : Direction.values()) {
                if (var7 != Direction.UP && var7 != Direction.DOWN && MxAddon.f.he(pos.relative(var7))) {
                    if (Bh.level.getBlockState(pos.relative(var7)).getBlock() != Blocks.BEDROCK) {
                        var3 = false;
                    }
                    var2++;
                }
            }
            if (Bh.level.isEmptyBlock(pos) && Bh.level.isEmptyBlock(pos.above()) && Bh.level.isEmptyBlock(pos.above(2)) && var2 > 3 && mx.addon.world.WorldUtils06.JF(Bh.player, new AABB(pos.below()))) {
                return var3 ? HoleESPBlockType.oq : HoleESPBlockType.op;
            } else {
                return MxAddon.f.hc(pos) ? HoleESPBlockType.op : HoleESPBlockType.on;
            }
        }
    }

    private void gV(PoseStack matrixStack, List list, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting fade, mx.addon.setting.ColorSetting box, double height) {
        for (BlockPos var9 : (java.lang.Iterable<BlockPos>) (list)) {
            double var10 = Bh.player.position().distanceTo(var9.getCenter());
            double var12 = var10 > this.fA.O() ? Math.max(Math.min(1.0, 1.0 - (var10 - this.fA.O()) / (this.fB.O() - this.fA.O())), 0.0) : 1.0;
            AABB var14 = new AABB(var9.getX(), var9.getY(), var9.getZ(), var9.getX() + 1, var9.getY() + height, var9.getZ() + 1);
            if (fill.f) {
                if (fade.f) {
                    mx.addon.render.WorldRenderHelper.Dt(matrixStack, var14, mx.addon.render.ColorGradientUtils.d(fill.a(), (int) (fill.a().getAlpha() * var12)), mx.addon.render.ColorGradientUtils.d(fade.a(), (int) (fade.a().getAlpha() * var12)));
                } else {
                    mx.addon.render.WorldRenderHelper.Dn(matrixStack, var14, mx.addon.render.ColorGradientUtils.d(fill.a(), (int) (fill.a().getAlpha() * var12)));
                }
            }
            if (box.f) {
                mx.addon.render.WorldRenderHelper.Do(matrixStack, var14, mx.addon.render.ColorGradientUtils.d(box.a(), (int) (box.a().getAlpha() * var12)));
            }
        }
    }

    public HoleESP() {
        super((String) "HoleESP", mx.addon.module.Category.Render);
        this.fB = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 6.0, 1.0, 20.0));
        this.fC = this.bz(new mx.addon.setting.DoubleSetting((String) "AirHeight", 1.0, -3.0, 3.0, 0.01));
        this.fD = this.bA(new mx.addon.setting.BooleanSetting((String) "AirYCheck", true));
        this.fE = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 1.0, -3.0, 3.0, 0.1));
        this.fF = this.bz(new mx.addon.setting.DoubleSetting((String) "WallHeight", 3.0, -3.0, 3.0, 0.1));
        this.fG = this.bA(new mx.addon.setting.BooleanSetting((String) "SideCheck", true));
        this.airFill = this.by(new mx.addon.setting.ColorSetting((String) "AirFill", new Color(148, 0, 0, 100)).f(true));
        this.airBox = this.by(new mx.addon.setting.ColorSetting((String) "AirBox", new Color(148, 0, 0, 100)).f(true));
        this.airFade = this.by(new mx.addon.setting.ColorSetting((String) "AirFade", new Color(148, 0, 0, 0)).f(true));
        this.unsafeFill = this.by(new mx.addon.setting.ColorSetting((String) "UnsafeFill", new Color(255, 0, 0, 50)).f(true));
        this.unsafeBox = this.by(new mx.addon.setting.ColorSetting((String) "UnsafeBox", new Color(255, 0, 0, 100)).f(true));
        this.unsafeFade = this.by(new mx.addon.setting.ColorSetting((String) "UnsafeFade", new Color(255, 0, 0, 0)).f(true));
        this.safeFill = this.by(new mx.addon.setting.ColorSetting((String) "SafeFill", new Color(8, 255, 79, 50)).f(true));
        this.safeBox = this.by(new mx.addon.setting.ColorSetting((String) "SafeBox", new Color(8, 255, 79, 100)).f(true));
        this.safeFade = this.by(new mx.addon.setting.ColorSetting((String) "SafeFade", new Color(8, 255, 79, 100)).f(true));
        this.wallFill = this.by(new mx.addon.setting.ColorSetting((String) "WallFill", new Color(0, 255, 255, 128)).f(true));
        this.wallBox = this.by(new mx.addon.setting.ColorSetting((String) "WallBox", new Color(0, 225, 255, 255)).f(true));
        this.wallFade = this.by(new mx.addon.setting.ColorSetting((String) "WallFade", new Color(0, 255, 255, 64)).f(true));
        this.wallSideFill = this.by(new mx.addon.setting.ColorSetting((String) "WallSideFill", new Color(0, 255, 255, 128)).f(true));
        this.wallSideBox = this.by(new mx.addon.setting.ColorSetting((String) "WallSideBox", new Color(0, 225, 255, 255)).f(true));
        this.wallSideFade = this.by(new mx.addon.setting.ColorSetting((String) "WallSideFade", new Color(0, 255, 255, 64)).f(true));
        this.updateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateDelay", 50, 0, 1000));
        this.fX = new ArrayList();
        this.fY = new ArrayList();
        this.fZ = new ArrayList();
        this.ga = new ArrayList();
        this.gb = new ArrayList();
        this.O = new mx.addon.math.CooldownTimer();
        this.gc = false;
        this.gd = new ArrayList();
        this.ge = new ArrayList();
        this.gf = new ArrayList();
        this.gg = new ArrayList();
        this.gh = new ArrayList();
        this.aU((String) "坑透视");
        fz = this;
    }

    @Override
    public void bq() {
        if (!bG() && !this.gc && this.O.e(this.updateDelay.O())) {
            this.gd = new ArrayList(this.fX);
            this.ge = new ArrayList(this.fY);
            this.gf = new ArrayList(this.fZ);
            this.gg = new ArrayList(this.ga);
            this.gh = new ArrayList(this.gb);
            this.O.a();
            this.fY.clear();
            this.fX.clear();
            this.fZ.clear();
            this.ga.clear();
            this.gb.clear();
            for (BlockPos var2 : (java.lang.Iterable<BlockPos>) (mx.addon.world.WorldUtils06.Jz(this.fB.P(), Bh.player.position()))) {
                if (this.gT(var2) && this.gT(var2.above(2)) && this.gT(var2.below())) {
                    Direction var3 = this.gS(var2);
                    if (var3 != null || !this.fG.u()) {
                        this.ga.add(var2);
                    }
                    if (var3 != null) {
                        this.gb.add(var2.relative(var3));
                    }
                }
                HoleESPBlockType var4;
                if ((var4 = this.gU(var2)) == HoleESPBlockType.oq) {
                    this.fY.add(var2);
                } else if (var4 == HoleESPBlockType.op) {
                    this.fX.add(var2);
                } else if (var4 == HoleESPBlockType.oo) {
                    this.fZ.add(var2);
                }
            }
        }
    }

    private Direction gS(BlockPos pos) {
        double var2 = Double.MAX_VALUE;
        Direction var4 = null;
        for (Direction var8 : Direction.values()) {
            BlockPos var9;
            if (var8 != Direction.UP && var8 != Direction.DOWN && mx.addon.world.WorldUtils06.JE(new AABB((var9 = pos.relative(var8)).below())) && !mx.addon.world.WorldUtils06.JE(new AABB(var9)) && !mx.addon.world.WorldUtils06.JE(new AABB(var9.above()))) {
                if (var4 == null) {
                    var4 = var8;
                    var2 = Bh.player.getEyePosition().distanceTo(var9.getCenter());
                } else if (Bh.player.getEyePosition().distanceTo(var9.getCenter()) < var2) {
                    var4 = var8;
                    var2 = Bh.player.getEyePosition().distanceTo(var9.getCenter());
                }
            }
        }
        return var4;
    }

    @Override
    public void M(PoseStack matrixStack) {
        this.gc = true;
        this.gV(matrixStack, this.ge, this.safeFill, this.safeFade, this.safeBox, this.fE.O());
        this.gV(matrixStack, this.gf, this.airFill, this.airFade, this.airBox, this.fC.O());
        this.gV(matrixStack, this.gd, this.unsafeFill, this.unsafeFade, this.unsafeBox, this.fE.O());
        this.gV(matrixStack, this.gg, this.wallFill, this.wallFade, this.wallBox, this.fF.O());
        this.gV(matrixStack, this.gh, this.wallSideFill, this.wallSideFade, this.wallSideBox, this.fE.O());
        this.gc = false;
    }

    private static native Object gW(char var0);
}
