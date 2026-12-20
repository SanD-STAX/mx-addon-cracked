/*
 * [去混淆] 原类: a.a.a.b.a.a.e.j
 * [去混淆] 新类: mx.addon.module.PlayerInfo
 * [去混淆] 真实模块名: PlayerInfo
 * [去混淆] 角色: HUD 分类模块类（真实模块名: PlayerInfo）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PlayerInfo extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(255, 255, 255, 255)));

    private final mx.addon.setting.BooleanSetting customFont = this.bA(new mx.addon.setting.BooleanSetting((String) "CustomFont", true));

    public static PlayerInfo tf;

    public static boolean $skidonion$904351064;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (!bG()) {
            PoseStack var3 = drawContext.pose();
            var3.pushPose();
            float var4 = MxAddon.A.OW.h();
            float var5 = MxAddon.A.OW.i();
            mx.addon.render.RenderUtils.eR(var3, var4, var5, 200.0F, 80.0F);
            mx.addon.render.RenderUtils.eR(var3, var4, var5, 200.0F, mx.addon.render.text.FontRegistry.g.l());
            mx.addon.render.text.FontRegistry.g.c(var3, (String) "Player Info", (float) (var4 + mx.addon.module.HudEditor.rD.rH.O() + 2.0), (float) (var5 + 2.0), Color.WHITE.getRGB());
            drawContext.blit(Bh.player.getSkin().texture(), (int) (var4 + 10.0F), (int) (var5 + 25.0F), 40, 40, 8.0F, 8.0F, 8, 8, 64, 64);
            if (this.customFont.u()) {
                mx.addon.render.text.FontRegistry.b.o(var3, Bh.player.getName().getString(), (float) (var4 + (200.0F - mx.addon.render.text.FontRegistry.b.k(Bh.player.getName().getString())) / 2.0), var5 + 15.0F, this.text.a().getRGB(), false);
            } else {
                mx.addon.render.TextRenderer.zL(drawContext, Bh.player.getName().getString(), (float) (var4 + (200.0F - mx.addon.render.text.FontRegistry.b.k(Bh.player.getName().getString())) / 2.0), var5 + 15.0F, this.text.a().getRGB(), false);
            }
            mx.addon.render.TextRenderer.zL(drawContext, "Pos: " + Bh.player.blockPosition().getX() + " " + Bh.player.blockPosition().getY() + " " + Bh.player.blockPosition().getZ(), var4 + 65.0F, var5 + 30.0F, this.text.a().getRGB(), this.customFont.u());
            mx.addon.render.TextRenderer.zL(drawContext, "NetherPos: " + Bh.player.blockPosition().getX() / 8 + " " + Bh.player.blockPosition().getY() / 8 + " " + Bh.player.blockPosition().getZ() / 8, var4 + 65.0F, var5 + 40.0F, this.text.a().getRGB(), this.customFont.u());
            mx.addon.render.TextRenderer.zL(drawContext, "Pop: " + MxAddon.o.pd(Bh.player.getName().getString()), var4 + 65.0F, var5 + 50.0F, this.text.a().getRGB(), this.customFont.u());
            var3.popPose();
        }
    }

    static {
        NativeLoader.___(159, PlayerInfo.class);
        NativeRegistration.___159_10(PlayerInfo.class);
    }

    public PlayerInfo() {
        super((String) "PlayerInfo", mx.addon.module.Category.HUD);
        this.aU((String) "玩家信息");
        tf = this;
    }

    private static native Object a(char var0);
}
