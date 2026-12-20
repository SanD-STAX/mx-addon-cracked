/*
 * [去混淆] 原类: a.a.a.b.c.f.a
 * [去混淆] 新类: mx.addon.gui.screen.CustomWindowsScreen
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.screen;

import mx.addon.render.RenderUtils;
import mx.addon.gui.ClickGuiScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

public class CustomWindowsScreen extends Screen {

    public static CustomWindowsManager h;

    private List<CustomWindowsManager> i = new ArrayList<>();

    public static CustomWindowsManager g;

    static Object j;

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.i.forEach(w -> w.j(mouseX, mouseY, button));
        return super.mouseReleased(mouseX, mouseY, button);
    }

    public CustomWindowsScreen(CustomWindowsManager... windows) {
        super(Component.nullToEmpty("CustomWindows"));
        this.i.clear();
        g = null;
        this.i = Arrays.stream(windows).toList();
    }

    public boolean charTyped(char key, int keyCode) {
        this.i.stream().filter(CustomWindowsManager::v).forEach(w -> w.d(key, keyCode));
        return super.charTyped(key, keyCode);
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      j = new Object[] { "CustomWindows" };

    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        this.i.stream().filter(CustomWindowsManager::v).forEach(w -> w.c(keyCode, scanCode, modifiers));
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.i.stream().filter(CustomWindowsManager::v).forEach(w -> w.b(mouseX, mouseY, button));
        int var6 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth() / 2;
        float var7 = this.i.size() * 20.0F / -2.0F - 23.0F;
        if (RenderUtils.dM(mouseX, mouseY, var6 + var7 + 1.0F, mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() - 23, 15.0, 15.0)) {
            mx.addon.gui.ClickGuiScreen.o().z();
            mx.addon.render.MinecraftHolder.Bh.setScreen(mx.addon.gui.ClickGuiScreen.o());
        }
        var7 += 23.0F;
        for (CustomWindowsManager var9 : (java.lang.Iterable<CustomWindowsManager>) (this.i)) {
            if (RenderUtils.dM(mouseX, mouseY, var6 + var7, mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() - 24, 17.0, 17.0)) {
                var9.w(!var9.v());
            }
            var7 += 20.0F;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        this.i.stream().filter(CustomWindowsManager::v).forEach(w -> w.i((int) (verticalAmount * 5.0)));
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        if (mx.addon.module.Module.bG()) {
            this.renderBackground(context, mouseX, mouseY, delta);
        }
        this.i.stream().filter(CustomWindowsManager::v).forEach(w -> {
            if (w != g) {
                w.a(context, mouseX, mouseY);
            }
        });
        if (g != null && g.v()) {
            g.a(context, mouseX, mouseY);
        }
    }

    private static Object m(char var0) {
        return ((Object[]) j)[var0];
    }
}
