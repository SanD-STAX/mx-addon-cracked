/*
 * [去混淆] 原类: a.a.a.b.c.c
 * [去混淆] 新类: mx.addon.gui.LoadingScreen
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

public class LoadingScreen extends Screen {

    private static long d;

    private static long e;

    private static long c;

    private final long b = System.currentTimeMillis();

    private long f = -1L;

    static Object g;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      g = new Object[] { "MX-Addon", "Loading", "mainmenu", "/assets/mx-addon/videos/mainmenu.mp4" };

        e = 800L;
        d = 3000L;
        c = 6000L;
    }

    private void e(GuiGraphics context, int w, int h) {
        String var4 = "MX-Addon";
        int var5 = h / 2 - 12;
        int var6 = this.font.width(var4);
        int var7 = w / 2 - var6 / 2;
        int var8 = var4.length();
        for (int var9 = 0; var9 < var8; var9++) {
            float var10 = var8 <= 1 ? 0.0F : (float) var9 / (var8 - 1);
            int var11 = this.f(7270655, 16739071, var10);
            String var12 = String.valueOf(var4.charAt(var9));
            context.drawString(this.font, var12, var7, var5, var11, false);
            var7 += this.font.width(var12);
        }
    }

    private int f(int from, int to, float t) {
        if (t <= 0.0F) {
            return from;
        } else if (t >= 1.0F) {
            return to;
        } else {
            int var4 = from >> 16 & 0xFF;
            int var5 = from >> 8 & 0xFF;
            int var6 = from & 0xFF;
            int var7 = to >> 16 & 0xFF;
            int var8 = to >> 8 & 0xFF;
            int var9 = to & 0xFF;
            int var10 = (int) (var4 + (var7 - var4) * t);
            int var11 = (int) (var5 + (var8 - var5) * t);
            int var12 = (int) (var6 + (var9 - var6) * t);
            return 0xFF000000 | var10 << 16 | var11 << 8 | var12;
        }
    }

    public LoadingScreen() {
        super(Component.literal("Loading"));
    }

    protected void init() {
        mx.addon.gui.video.VideoBackground var1 = mx.addon.gui.video.VideoBackground.a("mainmenu");
        if (!var1.g() && !var1.h() && !var1.i()) {
            var1.b("/assets/mx-addon/videos/mainmenu.mp4");
        }
    }

    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        int var5 = context.guiWidth();
        int var6 = context.guiHeight();
        context.fillGradient(0, 0, var5, var6, -16249037, -11068775);
        mx.addon.gui.video.VideoBackground var7 = mx.addon.gui.video.VideoBackground.a("mainmenu");
        boolean var8 = var7.g();
        long var9 = System.currentTimeMillis() - this.b;
        boolean var11 = var9 > 6000L;
        boolean var12 = var9 > 3000L;
        if ((var8 || var11) && var12 && this.f < 0L) {
            this.f = System.currentTimeMillis();
        }
        this.e(context, var5, var6);
        if (this.f >= 0L) {
            float var13 = (float) (System.currentTimeMillis() - this.f) / 800.0F;
            if (var13 >= 1.0F) {
                Minecraft.getInstance().setScreen(new MainMenuScreen());
                return;
            }
            int var14 = (int) (var13 * 255.0F);
            context.fill(0, 0, var5, var6, var14 << 24);
        }
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    private static Object g(char var0) {
        return ((Object[]) g)[var0];
    }
}
