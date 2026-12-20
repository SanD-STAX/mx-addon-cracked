/*
 * [去混淆] 原类: a.a.a.b.a.a.f.B
 * [去混淆] 新类: mx.addon.module.PhaseESP
 * [去混淆] 真实模块名: PhaseESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: PhaseESP）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PhaseESP extends mx.addon.module.Module {

    final List Oa;

    private final mx.addon.setting.ColorSetting semiSafeBox;

    final List NZ;

    private final mx.addon.setting.ColorSetting safeBox;

    final int[] Oc;

    public static PhaseESP NR;

    final List Ob;

    private final mx.addon.setting.ColorSetting safeFill;

    private final mx.addon.setting.DoubleSetting distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 0.1, 0.0, 1.0, 0.1));

    private final mx.addon.setting.ColorSetting semiSafeFill;

    private final mx.addon.setting.ColorSetting unsafeBox;

    private final mx.addon.setting.DoubleSetting bevelDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "BevelDistance", 0.2, 0.0, 1.0, 0.1));

    private final mx.addon.setting.ColorSetting unsafeFill;

    public static boolean $skidonion$1566461089;

    @Override
    public void M(PoseStack matrixStack) {
        this.DA(matrixStack, this.NZ, this.safeFill, this.safeBox);
        this.DA(matrixStack, this.Ob, this.unsafeFill, this.unsafeBox);
        this.DA(matrixStack, this.Oa, this.semiSafeFill, this.semiSafeBox);
    }

    private void DA(PoseStack matrixStack, List list, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting box) {
        for (BlockPos var6 : (java.lang.Iterable<BlockPos>) (list)) {
            AABB var7 = new AABB(var6.getX(), var6.getY(), var6.getZ(), var6.getX() + 1, var6.getY(), var6.getZ() + 1);
            if (fill.f) {
                mx.addon.render.WorldRenderHelper.Dn(matrixStack, var7, fill.a());
            }
            if (box.f) {
                mx.addon.render.WorldRenderHelper.Do(matrixStack, var7, box.a());
            }
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.NZ.clear();
        this.Oa.clear();
        this.Ob.clear();
        for (int var5 : this.Oc) {
            for (int var9 : this.Oc) {
                BlockPos var10 = Bh.player.blockPosition().offset(var5, 0, var9);
                double var11 = Bh.player.position().distanceTo(var10.getBottomCenter());
                double var13 = var5 != 0 && var9 != 0 ? this.bevelDistance.O() + 1.0 : this.distance.O() + 0.8;
                if (var11 <= var13) {
                    BlockState var15 = Bh.level.getBlockState(var10);
                    BlockPos var16 = var10.below();
                    if (var15.getBlock() == Blocks.BEDROCK) {
                        Block var17 = Bh.level.getBlockState(var16).getBlock();
                        if (var17 == Blocks.BEDROCK) {
                            this.NZ.add(var10);
                        } else {
                            this.Ob.add(var10);
                        }
                    } else if (var15.isCollisionShapeFullBlock(Bh.level, var10)) {
                        Block var18 = Bh.level.getBlockState(var16).getBlock();
                        if (var18 == Blocks.BEDROCK) {
                            this.Oa.add(var10);
                        } else {
                            this.Ob.add(var10);
                        }
                    }
                }
            }
        }
    }

    public PhaseESP() {
        super((String) "PhaseESP", mx.addon.module.Category.Render);
        this.safeFill = this.by(new mx.addon.setting.ColorSetting((String) "SafeFill", new Color(0, 255, 0, 50)).f(true));
        this.safeBox = this.by(new mx.addon.setting.ColorSetting((String) "SafeBox", new Color(0, 255, 0, 100)).f(true));
        this.semiSafeFill = this.by(new mx.addon.setting.ColorSetting((String) "SemiSafeFill", new Color(244, 255, 0, 50)).f(true));
        this.semiSafeBox = this.by(new mx.addon.setting.ColorSetting((String) "SemiSafeBox", new Color(244, 255, 0, 100)).f(true));
        this.unsafeFill = this.by(new mx.addon.setting.ColorSetting((String) "UnsafeFill", new Color(148, 0, 0, 50)).f(true));
        this.unsafeBox = this.by(new mx.addon.setting.ColorSetting((String) "UnsafeBox", new Color(148, 0, 0, 100)).f(true));
        this.NZ = new ArrayList();
        this.Oa = new ArrayList();
        this.Ob = new ArrayList();
        this.Oc = new int[] { 1, 0, -1 };
        this.aU((String) "穿墙显示");
        NR = this;
    }

    static {
        NativeLoader.___(345, PhaseESP.class);
        NativeRegistration.___345_40(PhaseESP.class);
    }

    private static native Object DB(char var0);
}
