/*
 * [去混淆] 原类: a.a.a.b.c.a
 * [去混淆] 新类: mx.addon.gui.MainMenuScreen
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import java.awt.Color;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;

public class MainMenuScreen extends Screen {

    private final long a = System.currentTimeMillis();

    static Object b;

    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        int var5 = context.guiWidth();
        int var6 = context.guiHeight();
        mx.addon.gui.video.VideoBackground var7 = mx.addon.gui.video.VideoBackground.a("mainmenu");
        if (!var7.g() && !var7.h() && !var7.i()) {
            var7.b("/assets/mx-addon/videos/mainmenu.mp4");
        }
        if (var7.i() || !var7.g() && !var7.h()) {
            mx.addon.gui.video.NebulaShaderBackground var8 = mx.addon.gui.video.NebulaShaderBackground.a();
            var8.b();
            var8.c();
        } else {
            var7.d(context, var5, var6);
        }
        mx.addon.render.RenderUtils.dD(context.pose(), 0.0F, 0.0F, var5, var6, new Color(0, 0, 0, 110), new Color(0, 0, 0, 30));
        super.render(context, mouseX, mouseY, delta);
        long var9 = System.currentTimeMillis() - this.a;
        if (var9 < 350L) {
            float var11 = 1.0F - (float) var9 / 350.0F;
            int var12 = (int) (var11 * 255.0F);
            context.fill(0, 0, var5, var6, var12 << 24);
        }
    }

    public void renderBackground(GuiGraphics context, int mouseX, int mouseY, float delta) {
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      b = new Object[] { "mainmenu", "/assets/mx-addon/videos/mainmenu.mp4", "单人游戏", "多人游戏", "设置", "退出", "" };

    }

    protected void init() {
        byte var1 = 4;
        byte var2 = 96;
        byte var3 = 18;
        byte var4 = 10;
        int var5 = var1 * var2 + (var1 - 1) * var4;
        int var6 = this.width - var5 - 24;
        int var7 = this.height - 56;
        this.addRenderableWidget(new FlatButtonWidget(var6, var7, var2, var3, Component.literal("单人游戏"), btn -> this.minecraft.setScreen(new SelectWorldScreen(this))));
        this.addRenderableWidget(new FlatButtonWidget(var6 + var2 + var4, var7, var2, var3, Component.literal("多人游戏"), btn -> this.minecraft.setScreen(new JoinMultiplayerScreen(this))));
        this.addRenderableWidget(new FlatButtonWidget(var6 + (var2 + var4) * 2, var7, var2, var3, Component.literal("设置"), btn -> this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options))));
        this.addRenderableWidget(new FlatButtonWidget(var6 + (var2 + var4) * 3, var7, var2, var3, Component.literal("退出"), btn -> this.minecraft.stop()));
    }

    public MainMenuScreen() {
        super(Component.literal(""));
    }

    private static Object e(char var0) {
        return ((Object[]) b)[var0];
    }
}
