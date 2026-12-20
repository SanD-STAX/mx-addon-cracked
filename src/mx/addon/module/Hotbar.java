/*
 * [去混淆] 原类: a.a.a.b.a.a.e.d
 * [去混淆] 新类: mx.addon.module.Hotbar
 * [去混淆] 真实模块名: Hotbar
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Hotbar）
 */
package mx.addon.module;

import java.awt.Color;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Hotbar extends mx.addon.module.Module {

    public final mx.addon.setting.ColorSetting I = this.by(new mx.addon.setting.ColorSetting((String) "TextColor", new Color(-1, true).getRGB()));

    public static Hotbar bS;

    public final mx.addon.setting.BooleanSetting bU;

    public final mx.addon.setting.EnumSetting leftHandMode = this.bB(new mx.addon.setting.EnumSetting((String) "LeftHandMode", LeftHandMode.k));

    public static boolean $skidonion$1864588129;

    static {
        NativeLoader.___(38, Hotbar.class);
        NativeRegistration.___38_00(Hotbar.class);
    }

    public static void bU(float tickDelta, GuiGraphics context) {
        LocalPlayer var2 = Bh.player;
        if (var2 != null) {
            PoseStack var3 = context.pose();
            int var4 = Bh.getWindow().getGuiScaledWidth() / 2;
            int var5 = Bh.getWindow().getGuiScaledHeight() - 16 - 3;
            if (!Bh.player.getOffhandItem().isEmpty()) {
                if (bS.leftHandMode.al() == LeftHandMode.k) {
                    bV(context, var4 - 109, var5 - 5, var2.getOffhandItem());
                } else {
                    bV(context, var4 - 111, var5 - 5, var2.getOffhandItem());
                }
            }
            for (int var6 = 0; var6 < 9; var6++) {
                int var7 = var4 - 90 + var6 * 20 + 2;
                if (var6 == Bh.player.getInventory().selected) {
                    bV(context, var7, var5 - 7, (ItemStack) var2.getInventory().items.get(var6));
                } else {
                    bV(context, var7, var5 - 5, (ItemStack) var2.getInventory().items.get(var6));
                }
            }
        }
    }

    private static void bV(GuiGraphics context, int i, int j, ItemStack itemStack) {
        if (!itemStack.isEmpty()) {
            context.pose().pushPose();
            context.pose().translate(i + 8, j + 12, 0.0F);
            context.pose().scale(0.9F, 0.9F, 1.0F);
            context.pose().translate(-(i + 8), -(j + 12), 0.0F);
            context.renderItem(itemStack, i, j);
            context.renderItemDecorations(Bh.font, itemStack, i, j);
            context.pose().popPose();
        }
    }

    @Override
    public void D(GuiGraphics context, float tickDelta) {
        LocalPlayer var3 = Bh.player;
        if (var3 != null) {
            PoseStack var4 = context.pose();
            int var5 = Bh.getWindow().getGuiScaledWidth() / 2;
            if (Bh.player.getOffhandItem().isEmpty()) {
                mx.addon.render.RenderUtils.eR(var4, var5 - 90, Bh.getWindow().getGuiScaledHeight() - 25, 180.0F, 20.0F);
            } else if (this.leftHandMode.al() == LeftHandMode.k) {
                mx.addon.render.RenderUtils.eR(var4, var5 - 111, Bh.getWindow().getGuiScaledHeight() - 25, 201.0F, 20.0F);
                if (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at)) {
                    mx.addon.render.RenderUtils.dI(context.pose(), var5 - 109 + 18, Bh.getWindow().getGuiScaledHeight() - 23, 0.5F, 15.0F, new Color(1157627903, true));
                } else {
                    mx.addon.render.RenderUtils.dD(var4, var5 - 109 + 18, Bh.getWindow().getGuiScaledHeight() - 22 + 1 - 4, var5 - 108 + 18 - 0.5F, Bh.getWindow().getGuiScaledHeight() - 11 + 1 - 4, mx.addon.render.RenderUtils.fs(this.I.a(), 0), this.I.a());
                    mx.addon.render.RenderUtils.dD(var4, var5 - 109 + 18, Bh.getWindow().getGuiScaledHeight() - 11 - 4, var5 - 108 + 18 - 0.5F, Bh.getWindow().getGuiScaledHeight() - 5, this.I.a(), mx.addon.render.RenderUtils.fs(this.I.a(), 0));
                }
            } else {
                mx.addon.render.RenderUtils.eR(var4, var5 - 90, Bh.getWindow().getGuiScaledHeight() - 25, 180.0F, 20.0F);
                mx.addon.render.RenderUtils.eR(var4, var5 - 112.5F, Bh.getWindow().getGuiScaledHeight() - 25, 20.0F, 20.0F);
            }
            Color var6 = mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at) ? new Color(2081756437, true) : new Color(2083467055, true);
            mx.addon.render.RenderUtils.eK(var4, var5 - 88 + var3.getInventory().selected * 19.8F, Bh.getWindow().getGuiScaledHeight() - 24, 17.0F, 17.0F, 0.7F, var6, var6, var6, var6);
        }
    }

    public static void bW(int x, PoseStack matrices) {
        Bh.getProfiler().push((String) "expBar");
        Bh.getProfiler().pop();
        if (Bh.player.experienceLevel > 0) {
            Bh.getProfiler().push((String) "expLevel");
            String var2 = Bh.player.experienceLevel + "";
            int var3 = (int) ((Bh.getWindow().getGuiScaledWidth() - mx.addon.render.text.FontRegistry.a.k(var2)) / 2.0F);
            int var4 = Bh.getWindow().getGuiScaledHeight() - 31 - 4;
            mx.addon.render.text.FontRegistry.a.c(matrices, var2, var3, var4, 8453920);
            Bh.getProfiler().pop();
        }
    }

    public Hotbar() {
        super((String) "Hotbar", mx.addon.module.Category.HUD);
        this.bU = this.bA(new mx.addon.setting.BooleanSetting((String) "HealthBar", false));
        this.aU((String) "物品栏");
        bS = this;
    }

    private static native Object bX(char var0);
}
